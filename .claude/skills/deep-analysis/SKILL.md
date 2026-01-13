---
name: deep-analysis
description: Perform deep codebase analysis using a dedicated sub-agent. Use when user asks for thorough code analysis, architecture review, or wants to understand complex code patterns.
context: fork
agent: Explore
allowed-tools: Read, Grep, Glob, Bash
---

# Deep Codebase Analysis Sub-Agent

This skill runs in an **isolated sub-agent context** for thorough analysis without cluttering the main conversation.

## Analysis Tasks

When invoked, perform these analyses:

### 1. Architecture Overview
- Identify the project structure (Clean Architecture, MVVM, etc.)
- Map dependencies between modules
- Document the data flow

### 2. Code Patterns
- Find common patterns used (Repository, Factory, Singleton, etc.)
- Identify anti-patterns or code smells
- List areas for potential refactoring

### 3. Dependency Analysis
- List external libraries and their purposes
- Check for outdated or deprecated dependencies
- Identify potential security vulnerabilities in dependencies

## Output Format

Return a structured report:
```
## Architecture
[findings]

## Patterns Found
[findings]

## Dependencies
[findings]

## Recommendations
[prioritized list]
```
