# Execution Report Sample

## 1. Jenkins Build Summary

Sample build result from final project execution:

```
Build         : #12
Status        : SUCCESS
Suite         : Master
Environment   : QA
Browser       : Chrome (Headless)
Duration      : ~15 minutes
Total Tests   : 30
Passed        : 30
Failed        : 0
Skipped       : 0
Pass %        : 100%
```

Full sample file:

`Final_Report/Jenkins_Execution_Summary_Sample.txt`

## 2. Extent HTML Report

Location after execution:

```
Automation_Framework/Reports/ExtentReport_YYYYMMDD_HHMMSS.html
```

Sample from local run:

```
Automation_Framework/Reports/ExtentReport_20260621_212501.html
```

Includes:
- Execution summary
- Pass/fail statistics
- Test descriptions
- Failure screenshots (when applicable)

## 3. TestNG Report

Location:

```
Automation_Framework/Source_Code/target/surefire-reports/index.html
```

## 4. Maven Surefire Report

XML files:

```
Automation_Framework/Source_Code/target/surefire-reports/TEST-TestSuite.xml
Automation_Framework/Source_Code/target/surefire-reports/testng-results.xml
```

## 5. Jenkins Published Reports

After pipeline execution, open from build page:

- **Extent HTML Report**
- **TestNG Report**
- **JUnit Results**

## 6. Metrics Extracted by Pipeline

`Jenkins/scripts/parse-test-results.groovy` generates:

- Total Test Cases
- Passed
- Failed
- Skipped
- Pass Percentage

Output file:

```
Final_Report/Jenkins_Execution_Summary.txt
```

## 7. Dashboard Metrics

Recommended Jenkins views:

- Last build status per job
- Test trend graph from JUnit plugin
- Pass/fail history by suite

## 8. Archived Artifacts

Pipeline archives:

- HTML reports
- Screenshots
- Surefire XML/HTML
- Execution summary text file

Retention: 30 builds / 90 days
