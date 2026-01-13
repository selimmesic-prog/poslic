---
name: android-build
description: Build, compile, and manage Android project tasks. Use when user asks to build the app, run gradle commands, check for compilation errors, or manage APK generation.
allowed-tools: Bash, Read, Grep, Glob
---

# Android Build Helper

This skill assists with building and managing the Android project.

## Available Commands

### Build Debug APK
```bash
./gradlew assembleDevDebug
```

### Compile Kotlin Only (faster feedback)
```bash
./gradlew compileDevDebugKotlin
```

### Clean and Rebuild
```bash
./gradlew clean assembleDevDebug
```

### Check Dependencies
```bash
./gradlew dependencies --configuration devDebugCompileClasspath
```

### List All Tasks
```bash
./gradlew tasks
```

## Workflow

1. **Before building**: Check for any uncommitted changes with `git status`
2. **Compile first**: Run `compileDevDebugKotlin` for quick syntax checks
3. **Full build**: Run `assembleDevDebug` for complete APK
4. **On errors**: Parse the error output and identify the file:line causing issues

## Error Handling

When build fails:
1. Read the error message carefully
2. Identify the file and line number
3. Use Read tool to examine the problematic code
4. Suggest specific fixes based on the error type (type mismatch, missing import, null safety, etc.)
