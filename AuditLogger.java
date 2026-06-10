package com.tit.tit_exam_workflow.util;

import java.time.LocalDateTime;

public class AuditLogger {
    public static void log (String message) {
        System.out.println("(LOG " + LocalDateTime.now() + ") " +message);
        
    }

}
