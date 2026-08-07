package com.cybersec.sentinel.controller;

import com.cybersec.sentinel.entity.Report;
import com.cybersec.sentinel.service.ExportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/v1/reports")
@Tag(name = "Reports & Export Module", description = "Generate executive PDF reports, CSV exports, scheduled reports, and audit history.")
public class ReportController {

    private final ExportService exportService;

    public ReportController(ExportService exportService) {
        this.exportService = exportService;
    }

    @GetMapping("/export/pdf")
    @PreAuthorize("hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Export Executive PDF Report")
    public ResponseEntity<byte[]> exportPdf() {
        byte[] pdfBytes = exportService.generatePdfReport();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=sentinel_executive_report.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdfBytes);
    }

    @GetMapping("/export/csv")
    @PreAuthorize("hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Export Threat Data CSV / Excel")
    public ResponseEntity<byte[]> exportCsv() {
        byte[] csvBytes = exportService.generateCsvReport();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=sentinel_threat_logs.csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(csvBytes);
    }

    @PostMapping("/schedule")
    @PreAuthorize("hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Schedule Automated Report", description = "Schedule Daily, Weekly, or Monthly automated PDF/CSV report generation.")
    public ResponseEntity<Report> scheduleReport(@RequestParam(required = false) String title,
                                                @RequestParam(required = false, defaultValue = "EXECUTIVE") String reportType,
                                                @RequestParam(required = false, defaultValue = "PDF") String fileFormat,
                                                @RequestParam(required = false, defaultValue = "DAILY") String frequency,
                                                Authentication authentication) {
        String username = authentication != null ? authentication.getName() : "ANALYST";
        Report report = exportService.createScheduledReport(title, reportType, fileFormat, frequency, username);
        return ResponseEntity.ok(report);
    }

    @GetMapping("/history")
    @PreAuthorize("hasRole('ANALYST') or hasRole('ADMIN')")
    @Operation(summary = "Get Generated Report History")
    public ResponseEntity<List<Report>> getReportHistory() {
        return ResponseEntity.ok(exportService.getReportHistory());
    }
}
