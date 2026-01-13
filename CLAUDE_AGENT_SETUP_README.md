# Claude Code Agent Configuration Documentation

**Project:** poslic-android-burch
**Environment:** macOS Darwin 25.2.0
**Documentation Date:** January 12, 2026
**Author:** Selim Mesic

---

## Executive Summary

This document details the custom configuration of a Claude Code agent environment for Android development. The setup includes external service integrations, custom automation skills, and delegated sub-agent configurations.

### Integration Summary Table

| Component | Count | Description |
|-----------|-------|-------------|
| MCP Servers | 1 | External service integrations via Model Context Protocol |
| Custom Skills | 4 | Project-specific automation workflows |
| Available Tools | 35+ | Core, MCP, and IDE tool categories |
| Sub-Agents | 6 | Delegated agent types for specialized tasks |
| Plugins | 1 | Language server integration |

### Quick Reference

| Skill Command | Purpose | Uses Sub-Agent |
|---------------|---------|----------------|
| `/android-build` | Build and compile Android project | No |
| `/code-review` | Kotlin/Android code quality review | No |
| `/deep-analysis` | Thorough codebase architecture analysis | Yes (Explore) |
| `/security-scan` | Security vulnerability scanning | Yes (general-purpose) |

---

## 1. MCP Servers

Model Context Protocol (MCP) servers extend Claude's capabilities by connecting to external services and APIs.

### 1.1 Atlassian Jira Server

| Property | Value |
|----------|-------|
| **Server Name** | `atlassian-jira` |
| **Package** | `@aashari/mcp-server-atlassian-jira` |
| **Command** | `npx -y @aashari/mcp-server-atlassian-jira` |
| **Instance** | mini-redis.atlassian.net |
| **Authentication** | API Token |

#### Configuration

```json
{
  "mcpServers": {
    "atlassian-jira": {
      "command": "npx",
      "args": ["-y", "@aashari/mcp-server-atlassian-jira"],
      "env": {
        "ATLASSIAN_SITE_NAME": "mini-redis",
        "ATLASSIAN_USER_EMAIL": "selim.mesic@stu.ibu.edu.ba",
        "ATLASSIAN_API_TOKEN": "[REDACTED]"
      }
    }
  }
}
```

#### Exposed Capabilities

| Category | Functions |
|----------|-----------|
| **Issue Management** | Create, read, update, delete issues; transitions; comments |
| **Search** | JQL queries across projects and filters |
| **Agile** | Boards, sprints, backlog management |
| **Project Admin** | Versions, components, project metadata |
| **Time Tracking** | Worklogs, time estimates |
| **Linking** | Issue links, epic associations, remote links |

#### Tool Inventory (24 tools)

| Tool Name | Operation |
|-----------|-----------|
| `jira_search` | Query issues using JQL |
| `jira_get_issue` | Retrieve single issue details |
| `jira_create_issue` | Create new issue |
| `jira_update_issue` | Modify existing issue |
| `jira_delete_issue` | Remove issue |
| `jira_transition_issue` | Change issue status |
| `jira_get_transitions` | List available status transitions |
| `jira_add_comment` | Add comment to issue |
| `jira_edit_comment` | Modify existing comment |
| `jira_get_worklog` | Retrieve time entries |
| `jira_add_worklog` | Log time on issue |
| `jira_get_agile_boards` | List agile boards |
| `jira_get_board_issues` | Get issues from board |
| `jira_get_sprints_from_board` | List sprints |
| `jira_get_sprint_issues` | Get sprint contents |
| `jira_create_sprint` | Create new sprint |
| `jira_update_sprint` | Modify sprint |
| `jira_get_all_projects` | List accessible projects |
| `jira_get_project_issues` | Get project issues |
| `jira_get_project_versions` | List fix versions |
| `jira_create_version` | Create fix version |
| `jira_link_to_epic` | Associate issue with epic |
| `jira_create_issue_link` | Link two issues |
| `jira_get_user_profile` | Retrieve user information |

---

## 2. Custom Skills

Custom skills are located in: `.claude/skills/`

Skills provide reusable, project-specific workflows that Claude can invoke automatically based on context or explicitly via slash commands.

### 2.1 Android Build Helper

| Property | Value |
|----------|-------|
| **Name** | `android-build` |
| **Path** | `.claude/skills/android-build/SKILL.md` |
| **Invocation** | `/android-build` or automatic |
| **Context** | Main (no fork) |
| **Allowed Tools** | Bash, Read, Grep, Glob |

#### Trigger Keywords
`build`, `gradle`, `compile`, `APK`, `assembleDebug`, `build errors`

#### Capabilities

| Command | Gradle Task | Purpose |
|---------|-------------|---------|
| Build Debug | `./gradlew assembleDevDebug` | Generate debug APK |
| Quick Compile | `./gradlew compileDevDebugKotlin` | Syntax validation |
| Clean Build | `./gradlew clean assembleDevDebug` | Fresh rebuild |
| Dependencies | `./gradlew dependencies` | Analyze dependency tree |
| Task List | `./gradlew tasks` | Show available tasks |

#### Workflow

1. Pre-build: Check git status for uncommitted changes
2. Compile: Run Kotlin compilation for quick feedback
3. Build: Execute full APK assembly
4. Error Handling: Parse errors, identify file:line, suggest fixes

---

### 2.2 Code Review

| Property | Value |
|----------|-------|
| **Name** | `code-review` |
| **Path** | `.claude/skills/code-review/SKILL.md` |
| **Invocation** | `/code-review` or automatic |
| **Context** | Main (no fork) |
| **Allowed Tools** | Read, Grep, Glob |

#### Trigger Keywords
`review`, `code quality`, `best practices`, `check code`, `code smell`

#### Review Checklist

| Category | Checks |
|----------|--------|
| **Null Safety** | Nullable types, safe calls (`?.`), elvis operator, `!!` usage |
| **Coroutines** | Dispatcher usage, scope management, exception handling |
| **Architecture** | MVVM compliance, repository pattern, separation of concerns |
| **Android** | Memory leaks, lifecycle awareness, resource management |
| **Kotlin Idioms** | Data classes, val vs var, scope functions, extensions |

#### Output Format

```
[SEVERITY] File:Line - Description
  Suggestion: How to fix it
```

Severity Levels: `CRITICAL` | `WARNING` | `INFO`

---

### 2.3 Deep Analysis (Sub-Agent)

| Property | Value |
|----------|-------|
| **Name** | `deep-analysis` |
| **Path** | `.claude/skills/deep-analysis/SKILL.md` |
| **Invocation** | `/deep-analysis` or automatic |
| **Context** | Fork (isolated) |
| **Agent Type** | Explore |
| **Allowed Tools** | Read, Grep, Glob, Bash |

#### Trigger Keywords
`deep analysis`, `architecture review`, `understand codebase`, `complex patterns`

#### Analysis Scope

| Analysis Type | Description |
|---------------|-------------|
| Architecture Overview | Project structure, module dependencies, data flow |
| Code Patterns | Design patterns, anti-patterns, code smells |
| Dependency Analysis | External libraries, outdated deps, security concerns |

#### Sub-Agent Behavior

- Runs in **isolated context** (forked conversation)
- Uses **Explore** agent type optimized for codebase navigation
- Returns structured report without polluting main conversation
- Autonomous execution with comprehensive output

---

### 2.4 Security Scan (Sub-Agent)

| Property | Value |
|----------|-------|
| **Name** | `security-scan` |
| **Path** | `.claude/skills/security-scan/SKILL.md` |
| **Invocation** | `/security-scan` or automatic |
| **Context** | Fork (isolated) |
| **Agent Type** | general-purpose |
| **Allowed Tools** | Read, Grep, Glob |

#### Trigger Keywords
`security`, `vulnerability`, `penetration test`, `security review`, `audit`

#### Security Check Categories

| Category | Specific Checks |
|----------|-----------------|
| **Hardcoded Secrets** | API keys, passwords, private keys, credentials |
| **Data Storage** | SharedPreferences encryption, SQLite security, file permissions |
| **Network Security** | HTTPS enforcement, certificate pinning, SSL/TLS config |
| **Android Vulnerabilities** | Exported components, intent injection, WebView security, deep links |
| **Authentication** | Token storage, session management, biometrics |

#### Output Classification

| Priority | Description |
|----------|-------------|
| CRITICAL | Immediate security risks requiring urgent action |
| HIGH | Significant vulnerabilities |
| MEDIUM | Moderate security concerns |
| LOW | Minor improvements |
| PASSED | Properly implemented security measures |

---

## 3. Available Tools

### 3.1 Core Tools (Built-in)

| Tool | Category | Description |
|------|----------|-------------|
| `Read` | File I/O | Read file contents with line numbers |
| `Write` | File I/O | Create or overwrite files |
| `Edit` | File I/O | Targeted string replacement in files |
| `Glob` | Search | Pattern-based file discovery |
| `Grep` | Search | Regex content search (ripgrep-based) |
| `Bash` | System | Execute shell commands |
| `Task` | Agents | Launch sub-agents for complex operations |
| `TodoWrite` | Planning | Task list management and tracking |
| `AskUserQuestion` | Interaction | Prompt user for decisions/input |
| `WebSearch` | Web | Internet search queries |
| `WebFetch` | Web | Fetch and process web content |
| `NotebookEdit` | Jupyter | Edit Jupyter notebook cells |
| `KillShell` | System | Terminate background processes |
| `TaskOutput` | Agents | Retrieve sub-agent results |
| `EnterPlanMode` | Planning | Enter implementation planning mode |
| `ExitPlanMode` | Planning | Complete planning phase |
| `Skill` | Skills | Invoke custom skills |
| `ListMcpResourcesTool` | MCP | List MCP server resources |
| `ReadMcpResourceTool` | MCP | Read specific MCP resource |

### 3.2 MCP Tools by Category

#### Issue Operations (atlassian-jira)

| Tool | Input | Output |
|------|-------|--------|
| `jira_search` | JQL query, fields, limit | Issue list with pagination |
| `jira_get_issue` | Issue key, fields, expand | Full issue object |
| `jira_create_issue` | Project, summary, type, fields | Created issue |
| `jira_update_issue` | Issue key, fields | Updated issue |
| `jira_delete_issue` | Issue key | Confirmation |
| `jira_transition_issue` | Issue key, transition ID | Updated issue |
| `jira_batch_create_issues` | JSON array of issues | Created issues |
| `jira_batch_get_changelogs` | Issue keys, fields | Changelog entries |

#### Comments & Time Tracking

| Tool | Input | Output |
|------|-------|--------|
| `jira_add_comment` | Issue key, comment text | Comment object |
| `jira_edit_comment` | Issue key, comment ID, text | Updated comment |
| `jira_get_worklog` | Issue key | Worklog entries |
| `jira_add_worklog` | Issue key, time spent | Worklog entry |

#### Agile Management

| Tool | Input | Output |
|------|-------|--------|
| `jira_get_agile_boards` | Board name/type/project | Board list |
| `jira_get_board_issues` | Board ID, JQL | Issue list |
| `jira_get_sprints_from_board` | Board ID, state | Sprint list |
| `jira_get_sprint_issues` | Sprint ID | Issue list |
| `jira_create_sprint` | Board ID, name, dates | Sprint object |
| `jira_update_sprint` | Sprint ID, fields | Updated sprint |

#### Project & Linking

| Tool | Input | Output |
|------|-------|--------|
| `jira_get_all_projects` | Include archived | Project list |
| `jira_get_project_issues` | Project key | Issue list |
| `jira_get_project_versions` | Project key | Version list |
| `jira_create_version` | Project, name, dates | Version object |
| `jira_link_to_epic` | Issue key, epic key | Updated issue |
| `jira_create_issue_link` | Link type, issue keys | Confirmation |
| `jira_create_remote_issue_link` | Issue key, URL, title | Link object |
| `jira_remove_issue_link` | Link ID | Confirmation |
| `jira_get_link_types` | None | Link type list |

### 3.3 IDE Tools

| Tool | Source | Description |
|------|--------|-------------|
| `getDiagnostics` | mcp__ide | Retrieve IDE diagnostic information |

---

## 4. Sub-Agents

Sub-agents are specialized Claude instances launched via the `Task` tool or through skills with `context: fork`.

### 4.1 Available Agent Types

| Agent Type | Specialization | Available Tools |
|------------|----------------|-----------------|
| `Bash` | Command execution | Bash only |
| `general-purpose` | Multi-step complex tasks | All tools |
| `Explore` | Codebase navigation and search | All tools |
| `Plan` | Architecture and implementation design | All tools |
| `claude-code-guide` | Documentation and feature questions | Glob, Grep, Read, WebFetch, WebSearch |
| `statusline-setup` | UI configuration | Read, Edit |

### 4.2 Sub-Agent Invocation Methods

#### Method 1: Task Tool (Direct)

```
Task tool parameters:
- subagent_type: "Explore"
- prompt: "Find all authentication-related files"
- model: (optional) "sonnet" | "opus" | "haiku"
- run_in_background: (optional) true/false
```

#### Method 2: Skill with Forked Context

```yaml
# In SKILL.md frontmatter
---
name: my-skill
context: fork
agent: Explore
---
```

### 4.3 Configured Sub-Agent Skills

| Skill | Agent Type | Isolation | Use Case |
|-------|------------|-----------|----------|
| `deep-analysis` | Explore | Forked | Architecture analysis |
| `security-scan` | general-purpose | Forked | Vulnerability scanning |

### 4.4 Sub-Agent Execution Model

```
┌─────────────────────────────────────────────────────┐
│                  Main Claude Agent                   │
├─────────────────────────────────────────────────────┤
│  User Request → Skill Match → Fork Decision         │
│                      │                               │
│         ┌───────────┴───────────┐                   │
│         ▼                       ▼                   │
│  ┌─────────────┐         ┌─────────────┐           │
│  │ Direct Exec │         │ Forked Exec │           │
│  │ (same ctx)  │         │ (isolated)  │           │
│  └─────────────┘         └──────┬──────┘           │
│                                 │                   │
│                    ┌────────────┴────────────┐     │
│                    ▼                         ▼     │
│              ┌──────────┐             ┌──────────┐ │
│              │ Explore  │             │ General  │ │
│              │  Agent   │             │ Purpose  │ │
│              └────┬─────┘             └────┬─────┘ │
│                   │                        │       │
│                   └────────┬───────────────┘       │
│                            ▼                       │
│                    Return Results                  │
└─────────────────────────────────────────────────────┘
```

---

## 5. Plugins

| Plugin ID | Name | Function |
|-----------|------|----------|
| `clangd-lsp@claude-plugins-official` | Clangd LSP | C/C++ language server protocol support |

---

## 6. Configuration Files Reference

| File | Scope | Purpose |
|------|-------|---------|
| `~/.claude/settings.json` | Global | MCP servers, plugins, global preferences |
| `.claude/settings.local.json` | Project | Tool permissions, project-specific settings |
| `.claude/skills/*/SKILL.md` | Project | Custom skill definitions |

### Permission Configuration (settings.local.json)

The project has pre-authorized the following tool patterns:

| Category | Authorized Patterns |
|----------|---------------------|
| File Operations | `cat`, `find`, `grep`, `wc`, `ls`, `xargs`, `sort` |
| Git | `git push`, `git add`, `git commit`, `git check-ignore` |
| Build | `./gradlew *` (all Gradle commands) |
| Network | `curl`, `npm`, `npx` |
| Web | `WebSearch`, `WebFetch(github.com)`, `WebFetch(raw.githubusercontent.com)` |
| MCP | `mcp__atlassian-jira__*` |

---

## Appendix A: Skill File Structure

```
.claude/
└── skills/
    ├── android-build/
    │   └── SKILL.md
    ├── code-review/
    │   └── SKILL.md
    ├── deep-analysis/
    │   └── SKILL.md
    └── security-scan/
        └── SKILL.md
```

## Appendix B: SKILL.md Template

```yaml
---
name: skill-name                    # Required: lowercase, hyphens
description: What it does...        # Required: trigger keywords
allowed-tools: Read, Grep, Glob     # Optional: tool restrictions
context: fork                       # Optional: isolated execution
agent: Explore                      # Optional: sub-agent type
user-invocable: true               # Optional: show in slash menu
---

# Skill Title

Instructions for Claude to follow when this skill is activated.

## Sections as needed
```

---

*End of Documentation*
