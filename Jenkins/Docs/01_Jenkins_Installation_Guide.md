# Jenkins Installation Guide

## 1. Purpose

Install and prepare Jenkins to execute the Saudi Exchange Selenium automation framework with one-click CI/CD execution.

## 2. Prerequisites

| Component | Version |
|-----------|---------|
| Operating System | Windows Server 2019+ or Windows 10/11 |
| Java JDK | 17+ |
| Maven | 3.9+ |
| Git | Latest |
| Chrome / Edge / Firefox | Latest stable |
| Jenkins | 2.440+ LTS recommended |

## 3. Install Jenkins on Windows

1. Download Jenkins Windows installer from https://www.jenkins.io/download/
2. Install Jenkins as a Windows service
3. Unlock Jenkins using the initial admin password
4. Install suggested plugins:
   - Git
   - Pipeline
   - Email Extension
   - HTML Publisher
   - JUnit
   - Credentials Binding

## 4. Install Required Tools on Jenkins Agent

### Java JDK 17
1. Install Temurin JDK 17
2. Jenkins → Manage Jenkins → Global Tool Configuration
3. Add JDK name: `jdk-17`

### Maven 3.9
1. Download Apache Maven 3.9.x
2. Add Maven name: `Maven-3.9`

### Git
Ensure Git is available in PATH on the agent machine.

### Browsers
Install Chrome, Edge, and Firefox on the Jenkins node. WebDriverManager resolves drivers automatically at runtime.

## 5. Required Jenkins Plugins

- Pipeline
- Git
- Email Extension Plugin
- HTML Publisher Plugin
- JUnit Plugin
- Timestamper
- Workspace Cleanup (optional)
- Build Timeout (optional)

## 6. Post-Installation Validation

Run on the Jenkins agent:

```bat
java -version
mvn -version
git --version
```

## 7. Repository Access

Configure Git credentials:

1. Jenkins → Manage Jenkins → Credentials
2. Add username/password or PAT credential
3. ID: `github-sameer80-credentials`
4. Repository: `https://github.com/sameer80/SaudiExchangeAutomation.git`

## 8. Smoke Validation Job

Create one Pipeline job pointing to root `Jenkinsfile`, run with:

- TEST_SUITE = smoke
- ENVIRONMENT = QA
- BROWSER = chrome
- HEADLESS = true

Successful build confirms Jenkins is ready.
