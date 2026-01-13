---
name: security-scan
description: Run security analysis on Android code using a dedicated sub-agent. Use when user asks for security review, vulnerability check, or penetration testing preparation.
context: fork
agent: general-purpose
allowed-tools: Read, Grep, Glob
---

# Android Security Scanner Sub-Agent

This skill runs in a **forked sub-agent context** to perform isolated security analysis.

## Security Checks

### 1. Hardcoded Secrets
Search for:
- API keys in source code
- Hardcoded passwords
- Private keys or certificates
- Firebase/AWS credentials

### 2. Insecure Data Storage
Check for:
- SharedPreferences storing sensitive data without encryption
- SQLite databases without encryption
- External storage usage for sensitive files
- Improper file permissions

### 3. Network Security
Verify:
- HTTPS usage (no cleartext traffic)
- Certificate pinning implementation
- Proper SSL/TLS configuration
- Network security config file

### 4. Android-Specific Vulnerabilities
- Exported components without permissions
- Intent injection vulnerabilities
- WebView security (JavaScript enabled, file access)
- Deep link validation
- SQL injection in Content Providers

### 5. Authentication & Authorization
- Token storage security
- Session management
- Biometric authentication implementation

## Output Format

```
## CRITICAL FINDINGS
[immediate security risks]

## HIGH PRIORITY
[significant vulnerabilities]

## MEDIUM PRIORITY
[moderate concerns]

## LOW PRIORITY
[minor improvements]

## PASSED CHECKS
[security measures properly implemented]
```
