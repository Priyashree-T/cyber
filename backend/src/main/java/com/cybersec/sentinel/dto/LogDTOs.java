package com.cybersec.sentinel.dto;

import lombok.*;
import java.util.List;

public class LogDTOs {

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class SystemLogsOverview {
        private List<Object> userAuditLogs;
        private List<Object> attackThreatLogs;
        private List<Object> systemHealthLogs;
        private List<Object> firewallQuarantineLogs;
        private List<Object> aiDecisionLogs;
    }
}
