# Parallel Execution Setup

## 1. Objective

Run automation on multiple browsers simultaneously and support multi-thread execution.

## 2. Parallel Browser Execution

Enable in master job:

- Parameter: `PARALLEL_BROWSERS = true`

Pipeline logic:

```groovy
parallel(
  chrome:  { runMavenTests(... browser: 'chrome' ...) },
  firefox: { runMavenTests(... browser: 'firefox' ...) },
  edge:    { runMavenTests(... browser: 'edge' ...) }
)
```

## 3. Prerequisites

- Jenkins agent with enough CPU/RAM
- All browsers installed on agent
- Headless mode recommended

## 4. Thread Count Parameter

Master job exposes:

```
THREAD_COUNT = 1 | 2 | 3 | 4
```

Use with TestNG parallel execution in suite XML when enabling method-level parallelism.

Example suite change:

```xml
<suite name="Regression Test Suite" parallel="methods" thread-count="2">
```

## 5. Recommended Usage

| Scenario | Parallel Browsers | Thread Count |
|----------|-------------------|--------------|
| Smoke | No | 1 |
| Sanity | No | 1 |
| Regression nightly | Optional | 1-2 |
| Cross-browser validation | Yes | 1 |

## 6. Retry Mechanism

Failed tests rerun once using:

- Java `RetryAnalyzer`
- Pipeline parameter `ENABLE_RETRY`
- Maven property `-Dretry.count=1`

## 7. Artifact Handling

Each browser run should publish:

- Extent report
- Surefire XML
- Screenshots

Note: Parallel runs in the same workspace may overwrite report filenames. For production parallel CI, use separate agents or sequential browser stages.

## 8. Scaling with Jenkins Agents

1. Configure multiple Jenkins agents
2. Label agents: `windows`, `chrome`, `firefox`
3. Assign jobs based on labels for distributed execution
