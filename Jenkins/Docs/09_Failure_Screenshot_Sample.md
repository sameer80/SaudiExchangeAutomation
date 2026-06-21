# Failure Screenshot Sample

Jenkins and the automation framework capture screenshots on test failure.

## Storage Location

```
Automation_Framework/Reports/Screenshots/
```

## Naming Convention

```
<testMethodName>_<yyyyMMdd_HHmmss>.png
```

## Example Files (from local execution)

- `verifyValidSearch_20260621_205251.png`
- `verifySecurityInputValidation_20260621_211422.png`
- `verifyMarketNavigation_20260621_203357.png`

## Extent Report Integration

Failure screenshots are linked automatically in the HTML Extent report through
`ExtentReportListener` when `screenshot.on.failure=true` in config.

## Jenkins Artifact Archiving

The pipeline archives screenshots using:

```
Automation_Framework/Reports/Screenshots/**/*.png
```

Open archived artifacts from the Jenkins build page after execution.

## Sample Reference

See project folder:

`F:\SaudiExchangeAutomation\Screenshots\`

and Jenkins target folder after CI run:

`Automation_Framework\Reports\Screenshots\`
