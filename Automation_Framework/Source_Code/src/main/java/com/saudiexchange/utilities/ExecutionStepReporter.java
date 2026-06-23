package com.saudiexchange.utilities;

import com.saudiexchange.config.ConfigReader;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;
import java.util.List;

/**
 * Shows a large on-screen execution panel in the browser during client demos.
 */
public final class ExecutionStepReporter {

    private static final ThreadLocal<String> TEST_ID = new ThreadLocal<>();
    private static final ThreadLocal<String> TEST_TITLE = new ThreadLocal<>();
    private static final ThreadLocal<Integer> TOTAL_STEPS = new ThreadLocal<>();
    private static final ThreadLocal<List<String>> STEP_HISTORY = ThreadLocal.withInitial(ArrayList::new);

    private static final String PANEL_SCRIPT = """
            (function(html) {
              var panel = document.getElementById('automation-execution-panel');
              if (!panel) {
                panel = document.createElement('div');
                panel.id = 'automation-execution-panel';
                panel.style.cssText = [
                  'position:fixed',
                  'top:0',
                  'left:0',
                  'width:400px',
                  'height:100vh',
                  'z-index:2147483647',
                  'font-family:Segoe UI,Arial,sans-serif',
                  'box-shadow:4px 0 24px rgba(0,0,0,.35)',
                  'overflow-y:auto'
                ].join(';');
                document.body.appendChild(panel);
              }
              panel.innerHTML = html;
            })(arguments[0]);
            """;

    private ExecutionStepReporter() {
    }

    public static void beginTest(WebDriver driver, String testCaseId, String title, int totalSteps) {
        TEST_ID.set(testCaseId);
        TEST_TITLE.set(title);
        TOTAL_STEPS.set(totalSteps);
        STEP_HISTORY.get().clear();

        String message = testCaseId + " started - " + title;
        System.out.println("========================================");
        System.out.println("[TEST START] " + message);
        System.out.println("========================================");
        ExtentReportListener.logInfo(message);
        renderPanel(driver, 0, "Preparing test execution...", "RUNNING");
        pauseForReading();
    }

    public static void showStep(WebDriver driver, int stepNumber, String message) {
        String formatted = "Step " + stepNumber + ": " + message;
        System.out.println("[EXECUTION] " + formatted);
        ExtentReportListener.logInfo(formatted);
        STEP_HISTORY.get().add(formatted);
        renderPanel(driver, stepNumber, message, "RUNNING");
        pauseForReading();
    }

    public static void showResult(WebDriver driver, String resultMessage) {
        System.out.println("[RESULT] " + resultMessage);
        ExtentReportListener.logPassStep(resultMessage);
        STEP_HISTORY.get().add(resultMessage);
        renderPanel(driver, TOTAL_STEPS.get() != null ? TOTAL_STEPS.get() : 0, resultMessage,
                resultMessage.toUpperCase().contains("FAIL") ? "FAILED" : "PASSED");
        pauseForReading();
    }

    /** Backward compatible helpers */
    public static void showTestStart(WebDriver driver, String testCaseId, String title) {
        beginTest(driver, testCaseId, title, 5);
    }

    private static void renderPanel(WebDriver driver, int currentStep, String currentMessage, String status) {
        if (!ConfigReader.getBoolean("demo.show.steps", true)) {
            return;
        }
        try {
            String html = buildPanelHtml(currentStep, currentMessage, status);
            ((JavascriptExecutor) driver).executeScript(PANEL_SCRIPT, html);
        } catch (Exception exception) {
            System.out.println("[PANEL] Could not render on-screen panel: " + exception.getMessage());
        }
    }

    private static String buildPanelHtml(int currentStep, String currentMessage, String status) {
        String testId = TEST_ID.get() != null ? TEST_ID.get() : "TEST";
        String title = TEST_TITLE.get() != null ? TEST_TITLE.get() : "Automation Execution";
        int total = TOTAL_STEPS.get() != null ? TOTAL_STEPS.get() : 0;

        String statusColor = switch (status) {
            case "PASSED" -> "#1f8a4c";
            case "FAILED" -> "#c0392b";
            default -> "#c9a227";
        };

        StringBuilder stepsHtml = new StringBuilder();
        List<String> history = STEP_HISTORY.get();
        for (int index = 0; index < history.size(); index++) {
            String stepText = escapeHtml(history.get(index));
            boolean isCurrent = index == history.size() - 1 && !"PASSED".equals(status) && !"FAILED".equals(status);
            boolean isPass = stepText.toUpperCase().contains("PASSED");
            boolean isFail = stepText.toUpperCase().contains("FAIL");

            String icon = isPass ? "&#10004;" : isFail ? "&#10008;" : isCurrent ? "&#9654;" : "&#10004;";
            String color = isFail ? "#c0392b" : isCurrent ? "#c9a227" : "#1f8a4c";
            String weight = isCurrent ? "700" : "500";

            stepsHtml.append("<div style='margin:0 0 10px 0;padding:10px 12px;border-radius:8px;background:")
                    .append(isCurrent ? "#fff8e6" : "#f4f7f6")
                    .append(";border-left:4px solid ").append(color).append(";'>")
                    .append("<span style='color:").append(color).append(";font-weight:700;margin-right:8px;'>")
                    .append(icon).append("</span>")
                    .append("<span style='font-weight:").append(weight).append(";color:#1f2a2e;'>")
                    .append(stepText).append("</span></div>");
        }

        if (history.isEmpty()) {
            stepsHtml.append("<div style='padding:10px 12px;color:#5f6b73;'>Waiting for first step...</div>");
        }

        String progress = total > 0 && currentStep > 0
                ? "Step " + currentStep + " of " + total
                : status;

        return """
                <div style='background:#0b5c3b;color:#fff;padding:18px 16px;'>
                  <div style='font-size:12px;letter-spacing:1px;opacity:.85;'>AUTOMATION EXECUTION LIVE</div>
                  <div style='font-size:22px;font-weight:700;margin-top:6px;'>%s</div>
                  <div style='font-size:14px;margin-top:6px;opacity:.95;'>%s</div>
                </div>
                <div style='padding:14px 16px;background:%s;color:#fff;font-weight:700;text-align:center;'>
                  STATUS: %s
                </div>
                <div style='padding:16px;background:#ffffff;min-height:300px;'>
                  <div style='font-size:13px;font-weight:700;color:#0b5c3b;margin-bottom:12px;'>EXECUTION STEPS</div>
                  %s
                </div>
                <div style='padding:14px 16px;background:#edf5f1;border-top:1px solid #d9e2df;font-weight:700;color:#0b5c3b;'>
                  %s
                </div>
                <div style='padding:12px 16px;background:#fafafa;color:#5f6b73;font-size:12px;'>
                  Saudi Exchange Automation Demo
                </div>
                """.formatted(
                escapeHtml(testId),
                escapeHtml(title),
                statusColor,
                escapeHtml(status),
                stepsHtml,
                escapeHtml(currentStep > 0 ? progress + " - " + currentMessage : currentMessage)
        );
    }

    private static String escapeHtml(String value) {
        if (value == null) {
            return "";
        }
        return value
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }

    private static void pauseForReading() {
        int pauseMs = ConfigReader.getInt("demo.step.pause.ms", 0);
        if (pauseMs <= 0 || ConfigReader.getBoolean("headless", true)) {
            return;
        }
        try {
            Thread.sleep(pauseMs);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
    }
}
