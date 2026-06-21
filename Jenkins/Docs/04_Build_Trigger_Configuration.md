# Build Trigger Configuration

## 1. Supported Trigger Types

| Trigger | Purpose |
|---------|---------|
| Manual Build | On-demand execution |
| Scheduled CRON | Daily smoke/regression/nightly E2E |
| SCM Polling | Run after Git commits |
| Webhook (optional) | Immediate execution after push |

## 2. CRON Examples

| Job | CRON | Description |
|-----|------|-------------|
| Smoke | `0 8 * * *` | Daily 8:00 AM |
| Regression | `0 23 * * *` | Daily 11:00 PM |
| E2E Master | `0 1 * * *` | Nightly 1:00 AM |
| Sanity | `0 */4 * * *` | Every 4 hours |

## 3. Root Jenkinsfile Triggers

```groovy
triggers {
    cron('0 8 * * *')
    pollSCM('H/15 * * * *')
}
```

- Daily smoke trigger at 8 AM
- Poll Git every 15 minutes for new commits

## 4. Manual Trigger

1. Open Jenkins job
2. Click **Build with Parameters**
3. Choose suite/browser/environment
4. Click **Build**

## 5. Git Commit Trigger

### Option A: Poll SCM
Already configured in root Jenkinsfile:

```
H/15 * * * *
```

### Option B: GitHub Webhook
1. GitHub repo → Settings → Webhooks
2. Payload URL: `http://<jenkins-url>/github-webhook/`
3. Event: Push
4. Install **GitHub plugin** in Jenkins

## 6. Nightly Regression Strategy

Use `Jenkins/pipelines/regression.Jenkinsfile` with:

```
cron('0 23 * * *')
```

Parameters:
- ENVIRONMENT = QA or UAT
- BROWSER = chrome
- HEADLESS = true

## 7. Production Read-Only Trigger

Schedule sanity suite only:

- ENVIRONMENT = Production
- TEST_SUITE = sanity
- Frequency: once daily off-peak

## 8. Best Practices

- Avoid overlapping full master and regression jobs
- Use separate agents for parallel browser execution
- Keep smoke fast (< 10 min) for morning health checks
