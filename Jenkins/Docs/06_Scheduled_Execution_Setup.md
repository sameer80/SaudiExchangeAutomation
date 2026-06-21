# Scheduled Execution Setup

## 1. Objective

Automate daily smoke, sanity, regression, and nightly end-to-end execution through Jenkins CRON triggers.

## 2. Recommended Schedule

| Time | Job | Suite | Environment |
|------|-----|-------|-------------|
| 08:00 | Smoke | smoke | QA |
| Every 4 hours | Sanity | sanity | QA |
| 23:00 | Regression | regression | QA |
| 01:00 | E2E / Master | master | QA |

## 3. Configure in Dedicated Jobs

Each file under `Jenkins/pipelines/` contains its own `triggers { cron(...) }` block.

Example from smoke job:

```groovy
triggers { cron('0 8 * * *') }
```

## 4. Configure in Master Job

Root `Jenkinsfile` includes:

```groovy
triggers {
    cron('0 8 * * *')
    pollSCM('H/15 * * * *')
}
```

## 5. Time Zone Consideration

Jenkins CRON uses server time zone. Confirm Jenkins system clock and time zone before scheduling.

## 6. Nightly Regression Procedure

1. Use `SaudiExchange-Regression` job
2. CRON: `0 23 * * *`
3. Parameters:
   - ENVIRONMENT = QA
   - BROWSER = chrome
   - HEADLESS = true
   - PARALLEL_BROWSERS = false (or true for cross-browser)

## 7. Monitoring Scheduled Runs

Use Jenkins dashboard:

- Last build status
- Build history trend
- Email notifications

## 8. Disable Schedule Temporarily

In job configuration, remove or comment CRON trigger, or disable the job.
