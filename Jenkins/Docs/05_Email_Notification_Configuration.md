# Email Notification Configuration

## 1. Purpose

Send execution summary to QA Team, Automation Team, and Project Manager after each Jenkins build.

## 2. Required Plugin

Install **Email Extension Plugin** in Jenkins.

## 3. SMTP Configuration

Path: **Manage Jenkins → System → Extended E-mail Notification**

| Setting | Example |
|---------|---------|
| SMTP server | smtp.office365.com |
| SMTP Port | 587 |
| Use TLS | true |
| Username | automation@yourcompany.com |
| Password | Use Jenkins credential |

## 4. Default Recipients

Configure environment variables in Jenkins job or globally:

```
QA_TEAM_EMAIL=softeware.sameer@gmail.com
AUTOMATION_TEAM_EMAIL=softeware.sameer@gmail.com
PM_EMAIL=softeware.sameer@gmail.com
REPORT_EMAIL=softeware.sameer@gmail.com
```

## 5. Pipeline Email Integration

Root `Jenkinsfile` sends HTML email on:

- SUCCESS
- FAILURE
- UNSTABLE

Included fields:

- Build number
- Execution status
- Suite and environment
- Browser
- Build URL
- Extent report link
- Execution summary text

## 6. Email Template

Reference template file:

`Jenkins/email-template.html`

## 7. Sample Email Content

Subject:
```
[SUCCESS] Saudi Exchange Automation - Build #12
```

Body includes:
- Build Number
- Execution Time
- Passed Count
- Failed Count
- Report Link

## 8. Optional Integrations

### Microsoft Teams
Use **Office 365 Connector** or webhook post-build step.

### Slack
Use Slack Notification Plugin with webhook URL.

## 9. Troubleshooting

| Issue | Resolution |
|-------|------------|
| No email received | Verify SMTP settings and recipient addresses |
| Empty summary | Confirm `parse-test-results.groovy` ran successfully |
| Spam filtering | Whitelist Jenkins sender address |
