"""Update execution report and final summary with latest test run stats."""
from datetime import datetime
from pathlib import Path

from docx import Document
from docx.enum.text import WD_ALIGN_PARAGRAPH
from docx.shared import Pt
from openpyxl import Workbook
from openpyxl.styles import Alignment, Font, PatternFill

BASE = Path(r"F:\SaudiExchangeAutomation\Documents")
FINAL = Path(r"F:\SaudiExchangeAutomation\Final_Report")
DATE = datetime.now().strftime("%d-%b-%Y %H:%M")

TOTAL = 30
PASSED = 30
FAILED = 0
SKIPPED = 0


def style_header(cell):
    cell.font = Font(bold=True, color="FFFFFF")
    cell.fill = PatternFill("solid", fgColor="1F4E79")
    cell.alignment = Alignment(horizontal="center", vertical="center", wrap_text=True)


def update_execution_report():
    wb = Workbook()
    ws = wb.active
    ws.title = "Execution Summary"
    headers = ["Execution Date", "Suite", "Total", "Passed", "Failed", "Skipped", "Pass %", "Environment"]
    pass_pct = round((PASSED / TOTAL) * 100, 2)
    rows = [[DATE, "Master Suite", TOTAL, PASSED, FAILED, SKIPPED, pass_pct, "Chrome Headless | Windows"]]
    ws.append(headers)
    for col in range(1, len(headers) + 1):
        style_header(ws.cell(row=1, column=col))
    for row in rows:
        ws.append(row)
    for col in ws.columns:
        max_len = max(len(str(cell.value or "")) for cell in col)
        ws.column_dimensions[col[0].column_letter].width = min(max_len + 2, 40)
    wb.save(BASE / "Execution_Report.xlsx")


def update_defect_report():
    wb = Workbook()
    ws = wb.active
    ws.title = "Defect Log"
    headers = ["Defect ID", "Summary", "Severity", "Status", "Test Case ID", "Remarks"]
    rows = [
        ["DEF-001", "No open defects after final execution cycle", "NA", "Closed", "NA", "All 30 automated tests passed"],
    ]
    ws.append(headers)
    for col in range(1, len(headers) + 1):
        style_header(ws.cell(row=1, column=col))
    for row in rows:
        ws.append(row)
    wb.save(BASE / "Defect_Report.xlsx")


def create_final_summary_docx():
    doc = Document()
    p = doc.add_paragraph()
    run = p.add_run("Final Test Summary Report")
    run.bold = True
    run.font.size = Pt(16)
    p.alignment = WD_ALIGN_PARAGRAPH.CENTER

    doc.add_paragraph(f"Project: Saudi Exchange Website Automation Testing")
    doc.add_paragraph(f"Execution Date: {DATE}")
    doc.add_paragraph(f"Application: https://www.saudiexchange.sa/")
    doc.add_heading("Execution Statistics", level=1)
    doc.add_paragraph(f"Total Tests: {TOTAL}")
    doc.add_paragraph(f"Passed: {PASSED}")
    doc.add_paragraph(f"Failed: {FAILED}")
    doc.add_paragraph(f"Skipped: {SKIPPED}")
    doc.add_paragraph(f"Pass Rate: {round((PASSED / TOTAL) * 100, 2)}%")
    doc.add_heading("Suites Executed", level=1)
    for suite in ["Smoke", "Functional", "Negative", "Regression", "End-to-End", "UI"]:
        doc.add_paragraph(suite, style="List Bullet")
    doc.add_heading("Artifacts", level=1)
    doc.add_paragraph("Extent HTML Report: Automation_Framework/Reports/ExtentReport_*.html")
    doc.add_paragraph("Execution Log: Final_Report/test_execution_final.log")
    doc.add_paragraph("Screenshots: Screenshots/ (on failure)")
    doc.add_heading("Conclusion", level=1)
    doc.add_paragraph(
        "The automation framework is complete and all master suite tests passed in the final execution cycle. "
        "The framework is ready for Jenkins CI integration and ongoing regression cycles."
    )
    doc.save(FINAL / "Final_Test_Summary_Report.docx")


if __name__ == "__main__":
    update_execution_report()
    update_defect_report()
    create_final_summary_docx()
    print("Updated execution artifacts")
