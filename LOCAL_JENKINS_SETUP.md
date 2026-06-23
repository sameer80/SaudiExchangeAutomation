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

| Job | Purpose | Trigger |
|-----|---------|---------|
| **SaudiExchange-Automation-Master** | Full parameterized pipeline (all suites) | Manual / SCM poll |
| **SaudiExchange-Client-Live-Demo** | 3 live-site smoke scenarios (TC01–TC03) | **Auto on Git push** (every 2 min) |
| **SaudiExchange-Smoke** | Live site smoke suite | Daily 8 AM |
| **SaudiExchange-UAT-Demo-Smoke** | Demo HTML page (`saudi-exchange-demo.html`) | **Auto on Git push** |
| **SaudiExchange-Sanity** | Sanity suite | Every 4 hours |
| **SaudiExchange-Regression** | Regression suite | Nightly 11 PM |
| **SaudiExchange-E2E** | End-to-end suite | Nightly 1 AM |

## Part 2 Demo Flow (Push → Demo HTML Tests)

### Full client demo (recommended — one batch file)

Double-click to run the **complete story** for the customer:

```bat
F:\SaudiExchangeAutomation\run-full-client-demo-flow.bat
```

| Phase | What happens | Customer sees |
|-------|----------------|---------------|
| **1** | Original HTML restored → same 11 tests run locally | **PASS** — all green |
| **2** | **You** break the HTML → `git commit` → `git push` | "Developer pushed a change" |
| **3** | Jenkins runs **same tests** on changed HTML | Browser opens → **FAIL** |
| **4** | **Customer Comparison Report** opens automatically | Expected vs Actual — **why it failed** |

After Phase 2, press **Enter** in the batch window only when push is done — then Jenkins starts.

**Demo URL:** `file:///F:/SaudiExchangeAutomation/DemoWebPage/saudi-exchange-demo.html`

```bat
F:\SaudiExchangeAutomation\push-and-run-demo-tests.bat
```

This will:
1. Commit your changes (optional)
2. Push to GitHub (`origin master`)
3. Trigger **SaudiExchange-UAT-Demo-Smoke** on Jenkins against the demo HTML file

### Manual way:

```bat
cd F:\SaudiExchangeAutomation
git add .
git commit -m "your message"
git push origin master
```

Then open **SaudiExchange-UAT-Demo-Smoke** in Jenkins → **Build Now**  
(or wait up to 2 minutes — SCM poll detects local commits automatically)

**Browser opens automatically** (HEADLESS=false by default) showing the demo HTML page.

### Part 3 — Break demo page → push → FAIL

1. Run `run-part3-failure-demo.bat` (auto-breaks search button + push + Jenkins) **OR** manually edit `DemoWebPage/saudi-exchange-demo.html`
2. Jenkins runs **SaudiExchange-UAT-Demo-Smoke** — browser opens visibly, tests **FAIL**
3. Show client: **Customer Comparison Report** on build page (Expected vs Actual + business impact + screenshot)

## Quick Setup

Double-click:

```bat
F:\SaudiExchangeAutomation\setup-jenkins-project.bat
```

This starts Jenkins (if stopped) and opens http://localhost:8080

## Run Your First Build

1. Open http://localhost:8080
2. Login with admin / SaudiExchange@2026
3. Open **SaudiExchange-Client-Live-Demo** (recommended) or **SaudiExchange-Smoke**
4. Click **Build Now** or **Build with Parameters**
5. Keep defaults: QA / chrome / **browser visible** (HEADLESS unchecked)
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
