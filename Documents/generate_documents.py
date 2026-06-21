"""
Generate all Word and Excel deliverables for Saudi Exchange Automation project.
"""
from datetime import datetime
from pathlib import Path

from docx import Document
from docx.enum.text import WD_ALIGN_PARAGRAPH
from docx.shared import Pt
from openpyxl import Workbook
from openpyxl.styles import Alignment, Font, PatternFill

BASE = Path(r"F:\SaudiExchangeAutomation\Documents")
BASE.mkdir(parents=True, exist_ok=True)

PROJECT = "Saudi Exchange Website Automation Testing"
WEBSITE = "https://www.saudiexchange.sa/"
DATE = datetime.now().strftime("%d-%b-%Y")


def style_header(cell):
    cell.font = Font(bold=True, color="FFFFFF")
    cell.fill = PatternFill("solid", fgColor="1F4E79")
    cell.alignment = Alignment(horizontal="center", vertical="center", wrap_text=True)


def add_title(doc, text):
    p = doc.add_paragraph()
    run = p.add_run(text)
    run.bold = True
    run.font.size = Pt(16)
    p.alignment = WD_ALIGN_PARAGRAPH.CENTER


def create_requirement_spec():
    doc = Document()
    add_title(doc, "Requirement Specification")
    doc.add_paragraph(f"Project: {PROJECT}")
    doc.add_paragraph(f"Website: {WEBSITE}")
    doc.add_paragraph(f"Date: {DATE}")
    doc.add_heading("1. Introduction", level=1)
    doc.add_paragraph(
        "This document defines functional and non-functional requirements for automating "
        "end-to-end testing of the Saudi Exchange public website."
    )
    doc.add_heading("2. Scope", level=1)
    for item in [
        "Homepage validation",
        "Navigation menu validation",
        "Search functionality",
        "Market data validation",
        "Company information pages",
        "News and announcements",
        "Contact pages",
        "Language switching (Arabic/English)",
        "Responsive validation",
        "Negative and security input validation",
    ]:
        doc.add_paragraph(item, style="List Bullet")
    doc.add_heading("3. Functional Requirements", level=1)
    requirements = [
        ("FR-01", "System shall load homepage within configured timeout."),
        ("FR-02", "System shall display logo and primary navigation."),
        ("FR-03", "User shall search companies using valid keywords."),
        ("FR-04", "Market summary and index values shall be visible."),
        ("FR-05", "News and announcements sections shall be accessible."),
        ("FR-06", "Language toggle shall switch between Arabic and English."),
        ("FR-07", "Contact/support pages shall be reachable from navigation."),
        ("FR-08", "Invalid search inputs shall not crash the application."),
    ]
    table = doc.add_table(rows=1, cols=3)
    hdr = table.rows[0].cells
    hdr[0].text = "Req ID"
    hdr[1].text = "Description"
    hdr[2].text = "Priority"
    for req_id, desc in requirements:
        row = table.add_row().cells
        row[0].text = req_id
        row[1].text = desc
        row[2].text = "High"
    doc.add_heading("4. Non-Functional Requirements", level=1)
    doc.add_paragraph("NFR-01: Framework shall use Java, Selenium, TestNG, Maven, and POM.")
    doc.add_paragraph("NFR-02: Execution shall produce HTML Extent reports and failure screenshots.")
    doc.add_paragraph("NFR-03: Framework shall support Chrome, Firefox, and Edge.")
    doc.add_paragraph("NFR-04: Framework shall be Jenkins-ready.")
    doc.save(BASE / "Requirement_Specification.docx")


def create_test_plan():
    doc = Document()
    add_title(doc, "Test Plan")
    doc.add_paragraph(f"Project: {PROJECT}")
    doc.add_paragraph(f"Date: {DATE}")
    doc.add_heading("1. Test Objectives", level=1)
    doc.add_paragraph("Validate critical user journeys, UI consistency, and resilience against invalid inputs.")
    doc.add_heading("2. Test Strategy", level=1)
    doc.add_paragraph("Automation-first approach using Page Object Model with layered test suites.")
    doc.add_heading("3. Test Levels", level=1)
    for level in ["Smoke", "Functional", "Negative", "Regression", "End-to-End", "UI"]:
        doc.add_paragraph(level, style="List Bullet")
    doc.add_heading("4. Entry Criteria", level=1)
    doc.add_paragraph("Application URL accessible, browser and WebDriver available, test data prepared.")
    doc.add_heading("5. Exit Criteria", level=1)
    doc.add_paragraph("All critical and high-priority tests executed with reports archived.")
    doc.add_heading("6. Test Environment", level=1)
    doc.add_paragraph("OS: Windows 10/11 | Browser: Chrome/Firefox/Edge | JDK 17 | Maven 3.9")
    doc.add_heading("7. Deliverables", level=1)
    for item in [
        "Automation framework source code",
        "Test scenarios and detailed test cases",
        "RTM",
        "Execution and final summary reports",
        "Defect log",
    ]:
        doc.add_paragraph(item, style="List Bullet")
    doc.save(BASE / "Test_Plan.docx")


def create_framework_design():
    doc = Document()
    add_title(doc, "Automation Framework Design Document")
    doc.add_paragraph(f"Project: {PROJECT}")
    doc.add_paragraph(f"Date: {DATE}")
    doc.add_heading("1. Architecture", level=1)
    doc.add_paragraph(
        "Layered framework: Config -> Utilities -> Page Objects -> Test Scripts -> Reports."
    )
    doc.add_heading("2. Design Patterns", level=1)
    doc.add_paragraph("Page Object Model (POM), Factory pattern for WebDriver, ThreadLocal driver management.")
    doc.add_heading("3. Folder Structure", level=1)
    doc.add_paragraph(r"F:\SaudiExchangeAutomation\Automation_Framework\Source_Code")
    doc.add_heading("4. Reporting", level=1)
    doc.add_paragraph("ExtentReports HTML output with screenshots on failure and TestNG listener integration.")
    doc.add_heading("5. CI/CD", level=1)
    doc.add_paragraph("Jenkins pipeline with suite/browser parameters and HTML report publishing.")
    doc.save(BASE / "Automation_Framework_Design.docx")


def write_sheet(ws, headers, rows):
    ws.append(headers)
    for col in range(1, len(headers) + 1):
        style_header(ws.cell(row=1, column=col))
    for row in rows:
        ws.append(row)
    for col in ws.columns:
        max_len = max(len(str(cell.value or "")) for cell in col)
        ws.column_dimensions[col[0].column_letter].width = min(max_len + 2, 45)


def create_test_scenarios():
    wb = Workbook()
    ws = wb.active
    ws.title = "Test Scenarios"
    headers = ["Scenario ID", "Module", "Scenario Description", "Type", "Priority"]
    rows = [
        ["TS-001", "Homepage", "Verify homepage loads successfully", "Smoke", "High"],
        ["TS-002", "Navigation", "Verify main menu links are visible", "Smoke", "High"],
        ["TS-003", "Search", "Search valid company keyword", "Functional", "High"],
        ["TS-004", "Search", "Search invalid keyword", "Negative", "Medium"],
        ["TS-005", "Market Data", "Validate TASI/market summary", "Functional", "High"],
        ["TS-006", "News", "Open news/announcements section", "Functional", "Medium"],
        ["TS-007", "Language", "Switch Arabic/English", "Functional", "Medium"],
        ["TS-008", "Contact", "Navigate to contact page", "Functional", "Medium"],
        ["TS-009", "E2E", "Search to company to market flow", "E2E", "High"],
        ["TS-010", "UI", "Responsive layout validation", "UI", "Medium"],
        ["TS-011", "Security", "SQL injection style input", "Negative", "High"],
        ["TS-012", "Regression", "Critical homepage elements", "Regression", "High"],
    ]
    write_sheet(ws, headers, rows)
    wb.save(BASE / "Test_Scenarios.xlsx")


def create_test_cases():
    wb = Workbook()
    ws = wb.active
    ws.title = "Test Cases"
    headers = ["Test Case ID", "Scenario ID", "Test Case Title", "Steps", "Expected Result", "Automation Class"]
    rows = [
        ["TC-001", "TS-001", "Homepage load", "Open base URL", "Homepage loads with title and URL", "HomePageSmokeTest.verifyHomepageLoads"],
        ["TC-002", "TS-001", "Logo visible", "Open homepage", "Logo displayed", "HomePageSmokeTest.verifyLogoDisplayed"],
        ["TC-003", "TS-002", "Navigation visible", "Open homepage", "Navigation menu displayed", "NavigationSmokeTest.verifyMainNavigationDisplayed"],
        ["TC-004", "TS-003", "Valid search", "Search Aramco", "Results/page loads without error", "FunctionalTest.verifyValidSearch"],
        ["TC-005", "TS-004", "Invalid search", "Search invalid keyword", "No crash/no misleading success", "NegativeTest.verifyInvalidSearchKeyword"],
        ["TC-006", "TS-004", "Blank search", "Submit empty search", "Graceful handling", "NegativeTest.verifyBlankSearch"],
        ["TC-007", "TS-005", "Market summary", "Open market section", "Market data visible", "FunctionalTest.verifyMarketNavigation"],
        ["TC-008", "TS-006", "News section", "Open news module", "News page accessible", "FunctionalTest.verifyNewsSection"],
        ["TC-009", "TS-007", "Arabic switch", "Click Arabic link", "Arabic content/URL applied", "FunctionalTest.verifyArabicLanguageSwitch"],
        ["TC-010", "TS-009", "E2E flow", "Search->Company->Market", "End journey succeeds", "EndToEndUserJourneyTest.verifySearchToCompanyToMarketFlow"],
        ["TC-011", "TS-010", "Mobile responsive", "Set mobile viewport", "Layout remains usable", "UiValidationTest.verifyMobileResponsiveLayout"],
        ["TC-012", "TS-011", "Security input", "Search SQL payload", "Input sanitized", "NegativeTest.verifySecurityInputValidation"],
        ["TC-013", "TS-012", "Regression homepage", "Validate critical UI", "Logo/nav/market stable", "CriticalFlowRegressionTest.verifyHomepageCriticalElements"],
    ]
    write_sheet(ws, headers, rows)
    wb.save(BASE / "Test_Cases.xlsx")


def create_rtm():
    wb = Workbook()
    ws = wb.active
    ws.title = "RTM"
    headers = ["Requirement ID", "Requirement Description", "Test Case ID", "Test Case Title", "Status"]
    rows = [
        ["FR-01", "Homepage load", "TC-001", "Homepage load", "Automated"],
        ["FR-02", "Logo and navigation", "TC-002", "Logo visible", "Automated"],
        ["FR-02", "Logo and navigation", "TC-003", "Navigation visible", "Automated"],
        ["FR-03", "Valid search", "TC-004", "Valid search", "Automated"],
        ["FR-04", "Market data", "TC-007", "Market summary", "Automated"],
        ["FR-05", "News section", "TC-008", "News section", "Automated"],
        ["FR-06", "Language switch", "TC-009", "Arabic switch", "Automated"],
        ["FR-08", "Invalid input handling", "TC-005", "Invalid search", "Automated"],
        ["FR-08", "Invalid input handling", "TC-006", "Blank search", "Automated"],
        ["NFR-02", "Reporting", "TC-001", "Extent report generation", "Automated"],
    ]
    write_sheet(ws, headers, rows)
    wb.save(BASE / "RTM.xlsx")


def create_defect_report():
    wb = Workbook()
    ws = wb.active
    ws.title = "Defect Log"
    headers = ["Defect ID", "Summary", "Severity", "Status", "Test Case ID", "Remarks"]
    rows = [
        ["DEF-001", "No critical defects logged during initial automation run", "NA", "Closed", "NA", "Populate during execution cycles"],
    ]
    write_sheet(ws, headers, rows)
    wb.save(BASE / "Defect_Report.xlsx")


def create_execution_report(total=0, passed=0, failed=0, skipped=0):
    wb = Workbook()
    ws = wb.active
    ws.title = "Execution Summary"
    headers = ["Execution Date", "Suite", "Total", "Passed", "Failed", "Skipped", "Pass %"]
    pass_pct = round((passed / total) * 100, 2) if total else 0
    rows = [[DATE, "Master Suite", total, passed, failed, skipped, pass_pct]]
    write_sheet(ws, headers, rows)
    wb.save(BASE / "Execution_Report.xlsx")


if __name__ == "__main__":
    create_requirement_spec()
    create_test_plan()
    create_framework_design()
    create_test_scenarios()
    create_test_cases()
    create_rtm()
    create_defect_report()
    create_execution_report()
    print("Documents generated in", BASE)
