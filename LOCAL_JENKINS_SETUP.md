# Local Jenkins Setup Complete

Jenkins has been installed and configured on this machine for the Saudi Exchange automation project.

## Access Jenkins

| Item | Value |
|------|-------|
| URL | http://localhost:8080 |
| Username | admin |
| Password | SaudiExchange@2026 |

## Start / Stop

```bat
F:\SaudiExchangeAutomation\tools\jenkins\start-jenkins.bat
F:\SaudiExchangeAutomation\tools\jenkins\stop-jenkins.bat
```

## Pre-configured Jobs

- **SaudiExchange-Automation-Master** — full parameterized pipeline
- **SaudiExchange-Smoke** — daily smoke (8 AM)
- **SaudiExchange-Sanity** — every 4 hours
- **SaudiExchange-Regression** — nightly 11 PM
- **SaudiExchange-E2E** — nightly 1 AM

## Run Your First Build

1. Open http://localhost:8080
2. Login with admin / SaudiExchange@2026
3. Open **SaudiExchange-Smoke**
4. Click **Build with Parameters**
5. Keep defaults: QA / chrome / headless
6. Click **Build**
7. After completion, open **Extent HTML Report** from the build page

## What Was Installed

| Component | Location |
|-----------|----------|
| Jenkins 2.555.3 (Java 21) | `tools/jenkins/jenkins.war` |
| Jenkins home / jobs / config | `tools/jenkins/jenkins-home/` |
| Maven (portable) | `tools/apache-maven-3.9.9/` |
| JDK 17 | System install (Temurin) |
| Project source (local Git) | `F:\SaudiExchangeAutomation` |

## Global Tools Configured

- JDK name: `jdk-17`
- Maven name: `Maven-3.9`

## Notes

- Jobs use **local Git repo** (`file:///F:/SaudiExchangeAutomation`) — no GitHub login needed locally
- Email notifications are sent to **softeware.sameer@gmail.com** when builds complete
- Configure Gmail SMTP once in Jenkins (see below) for emails to actually send
- Jenkins logs: `tools/jenkins/logs/jenkins.log`
- Full Jenkins docs: `Jenkins/Docs/`

## Email Reports

**Recipient:** softeware.sameer@gmail.com

After each build, Jenkins sends pass/fail summary and report links to this address when **Send execution report email** is enabled (default: on).

### One-time Gmail SMTP setup (required for emails to send)

1. Open **Manage Jenkins** → **System**
2. **Extended E-mail Notification**:
   - SMTP server: `smtp.gmail.com`
   - SMTP Port: `587`
   - Use TLS: checked
   - Default Recipients: `softeware.sameer@gmail.com`
3. **E-mail Notification** (Jenkins Location):
   - System Admin e-mail address: `softeware.sameer@gmail.com`
4. SMTP credentials are loaded from `tools/jenkins/jenkins-home/secrets/smtp-credentials.properties` (not committed to Git).
   - Copy `smtp-credentials.properties.example` if you need to recreate it
   - Use a Gmail **App Password** if normal Gmail login is blocked
5. Restart Jenkins after updating credentials
6. Send a test email from **Manage Jenkins → System**

## Change Admin Password

After first login: **admin** → **Security** → change password

## Troubleshooting

| Issue | Fix |
|-------|-----|
| Port 8080 in use | Run `stop-jenkins.bat`, then start again |
| Jobs not visible | Restart Jenkins |
| Build fails on Git checkout | Confirm Jenkins was started with `start-jenkins.bat` (enables local `file://` Git checkout) |
| Local Git checkout blocked | Restart Jenkins using `stop-jenkins.bat` then `start-jenkins.bat` |
| Browser tests fail | Ensure Chrome is installed |
