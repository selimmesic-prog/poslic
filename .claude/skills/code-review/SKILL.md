---
name: code-review
description: Review Kotlin/Android code for best practices, potential bugs, and improvements. Use when user asks for code review, wants to check code quality, or asks about best practices.
allowed-tools: Read, Grep, Glob
---

# Kotlin/Android Code Review Skill

This skill performs code reviews for Kotlin Android projects following best practices.

## Review Checklist

### 1. Null Safety
- [ ] Proper use of nullable types (`?`)
- [ ] Safe calls (`?.`) instead of `!!` where appropriate
- [ ] Elvis operator (`?:`) for default values
- [ ] Avoid `!!` (not-null assertion) unless absolutely necessary

### 2. Coroutines & Async
- [ ] Correct dispatcher usage (IO for network/disk, Main for UI)
- [ ] Proper scope management (viewModelScope, lifecycleScope)
- [ ] Exception handling in coroutines
- [ ] No blocking calls on Main thread

### 3. Architecture (MVVM/Clean)
- [ ] ViewModel doesn't hold View references
- [ ] Repository pattern for data access
- [ ] Use cases for business logic
- [ ] Proper separation of concerns

### 4. Android Specific
- [ ] No memory leaks (context references, listeners)
- [ ] Lifecycle awareness
- [ ] Proper resource management
- [ ] String resources instead of hardcoded strings

### 5. Kotlin Idioms
- [ ] Use `data class` for DTOs
- [ ] Prefer `val` over `var`
- [ ] Use scope functions appropriately (let, apply, run, with, also)
- [ ] Extension functions for utility methods

## Review Output Format

For each issue found, report:
```
[SEVERITY] File:Line - Description
  Suggestion: How to fix it
```

Severity levels:
- **CRITICAL**: Bugs, crashes, security issues
- **WARNING**: Performance issues, bad practices
- **INFO**: Style suggestions, minor improvements
