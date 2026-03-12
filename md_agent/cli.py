"""
CLI entry point for the MD Agent.

Commands:
    python -m md_agent orchestrate <path>    # Full prompt orchestration (NEW)
    python -m md_agent generate <path>       # Legacy: both test cases + docs
    python -m md_agent testcases <path>      # Legacy: test cases only
    python -m md_agent docs <path>           # Legacy: documentation only
"""

from __future__ import annotations

import sys
from pathlib import Path

import click

from md_agent.java_parser import discover_java_files, parse_java_file
from md_agent.analyzer import generate_test_suite, generate_documentation
from md_agent.md_renderer import render_test_cases, render_documentation


@click.group()
@click.version_option(version="2.0.0")
def cli():
    """MD Agent — Prompt Orchestration System for Spring Boot Microservices.

    Analyzes Java/Spring Boot codebases and generates structured LLM prompts
    for test cases, documentation, C4 architecture diagrams, and run arguments.
    """
    pass


# ═══════════════════════════════════════════════════════════════════════
#  PRIMARY COMMAND: orchestrate
# ═══════════════════════════════════════════════════════════════════════

@cli.command()
@click.argument("path")
@click.option("--output-dir", "-o", default="output", help="Output directory for generated prompt files")
@click.option("--project-name", "-n", default=None, help="Project name (auto-detected if omitted)")
@click.option("--recursive/--no-recursive", "-r/-R", default=True, help="Recursively scan directories")
def orchestrate(path, output_dir, project_name, recursive):
    """🎯 Run the full Prompt Orchestration System.

    Analyzes a Spring Boot codebase and generates targeted LLM prompts
    for unit tests, integration tests, E2E tests, documentation,
    C4 architecture diagrams, and run arguments.
    """
    from md_agent.orchestrator import PromptOrchestrator

    java_files = discover_java_files(path, recursive=recursive)
    if not java_files:
        click.secho(f"⚠  No .java files found at: {path}", fg="yellow")
        sys.exit(1)

    click.echo(f"🔍 Found {len(java_files)} Java file(s)")

    # Parse all files
    all_classes = []
    for jf in java_files:
        click.echo(f"  📄 Parsing: {Path(jf).name}")
        try:
            classes = parse_java_file(jf)
            all_classes.extend(classes)
        except Exception as e:
            click.secho(f"     ✗ Parse error: {e}", fg="red")

    if not all_classes:
        click.secho("⚠  No Java classes found after parsing.", fg="yellow")
        sys.exit(1)

    click.echo(f"\n📦 Parsed {len(all_classes)} class(es) total")

    # Auto-detect project name from path
    if not project_name:
        project_name = Path(path).resolve().name
        if project_name in (".", "src", "main", "java"):
            project_name = Path(path).resolve().parent.name

    # Run orchestrator
    click.echo(f"\n🎯 Running Prompt Orchestrator for: {project_name}")
    click.echo("━" * 50)

    orchestrator = PromptOrchestrator(project_name=project_name)

    # Step 1: Analyze
    click.echo("\n📊 Step 1: Analyzing codebase...")
    analysis = orchestrator.analyze(all_classes)
    features = analysis.features
    click.echo(f"   Controllers: {features.controller_count}")
    click.echo(f"   Services:    {features.service_count}")
    click.echo(f"   Repositories:{features.repository_count}")
    click.echo(f"   Entities:    {features.entity_count}")
    click.echo(f"   Database:    {'✅ ' + ', '.join(features.database_types) if features.has_database else '❌'}")
    click.echo(f"   Messaging:   {'✅ Kafka' if features.has_kafka else '✅ RabbitMQ' if features.has_rabbitmq else '❌'}")
    click.echo(f"   Security:    {'✅' if features.has_security else '❌'}")

    # Step 2: Plan
    click.echo("\n📋 Step 2: Planning execution...")
    plan = orchestrator.plan_execution()
    click.echo(f"   Conditions evaluated: {len(plan.conditions_met)}")
    for cond, met in plan.conditions_met.items():
        status = click.style("✅", fg="green") if met else click.style("❌", fg="red")
        click.echo(f"   {status} {cond}")
    click.echo(f"   Prompts to generate: {len(plan.execution_order)}")
    for i, pt in enumerate(plan.execution_order, 1):
        click.echo(f"     {i}. {pt.value}")

    # Step 3: Generate
    click.echo("\n⚡ Step 3: Generating prompts...")
    prompts = orchestrator.generate_prompts()
    for p in prompts:
        click.secho(f"   ✓ {p.prompt_type.value}: {p.purpose}", fg="green")

    # Step 4: Write
    click.echo(f"\n💾 Step 4: Writing output to {output_dir}/...")
    written = orchestrator.write_output(output_dir)
    for filename, filepath in written.items():
        click.echo(f"   📄 {filename}")

    click.echo(f"\n{'═' * 50}")
    click.secho(
        f"✅ Done! Generated {len(prompts)} prompt(s) + orchestration report → {output_dir}/",
        fg="bright_green", bold=True,
    )


# ═══════════════════════════════════════════════════════════════════════
#  LEGACY COMMANDS (preserved for backward compatibility)
# ═══════════════════════════════════════════════════════════════════════

def _common_options(fn):
    fn = click.argument("path")(fn)
    fn = click.option("--output-dir", "-o", default="output",
                      help="Directory to write generated .md files (default: ./output)")(fn)
    fn = click.option("--recursive/--no-recursive", "-r/-R", default=True,
                      help="Recursively scan directories for .java files")(fn)
    fn = click.option("--template-dir", "-t", default=None,
                      help="Custom Jinja2 template directory (overrides built-in templates)")(fn)
    return fn


@cli.command()
@_common_options
def generate(path, output_dir, recursive, template_dir):
    """Generate BOTH test cases and documentation (legacy mode)."""
    _run(path, output_dir, recursive, template_dir, do_tests=True, do_docs=True)


@cli.command()
@_common_options
def testcases(path, output_dir, recursive, template_dir):
    """Generate test case Markdown files only (legacy mode)."""
    _run(path, output_dir, recursive, template_dir, do_tests=True, do_docs=False)


@cli.command()
@_common_options
def docs(path, output_dir, recursive, template_dir):
    """Generate documentation Markdown files only (legacy mode)."""
    _run(path, output_dir, recursive, template_dir, do_tests=False, do_docs=True)


def _run(path, output_dir, recursive, template_dir, do_tests, do_docs):
    java_files = discover_java_files(path, recursive=recursive)
    if not java_files:
        click.secho(f"⚠  No .java files found at: {path}", fg="yellow")
        sys.exit(1)

    click.echo(f"🔍 Found {len(java_files)} Java file(s)")
    total_tests = 0
    total_docs = 0

    for jf in java_files:
        click.echo(f"\n📄 Parsing: {Path(jf).name}")
        try:
            classes = parse_java_file(jf)
        except Exception as e:
            click.secho(f"   ✗ Parse error: {e}", fg="red")
            continue

        for cls in classes:
            click.echo(f"   📦 Class: {cls.name} ({len(cls.methods)} methods, {len(cls.fields)} fields)")
            if do_tests:
                suite = generate_test_suite(cls)
                out_path = render_test_cases(suite, output_dir, template_dir)
                click.secho(f"   ✓ Test cases ({len(suite.test_cases)} TCs) → {Path(out_path).name}", fg="green")
                total_tests += len(suite.test_cases)
            if do_docs:
                doc = generate_documentation(cls)
                out_path = render_documentation(doc, output_dir, template_dir)
                click.secho(f"   ✓ Documentation ({len(doc.sections)} sections) → {Path(out_path).name}", fg="green")
                total_docs += len(doc.sections)

    click.echo(f"\n{'═' * 50}")
    summary_parts = []
    if do_tests:
        summary_parts.append(f"{total_tests} test cases")
    if do_docs:
        summary_parts.append(f"{total_docs} doc sections")
    click.secho(f"✅ Done! Generated {' & '.join(summary_parts)} → {output_dir}/", fg="bright_green", bold=True)
