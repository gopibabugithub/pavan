package com.spring_boot_employee_app.SpringBootEmployeeApp.exception;

import java.time.LocalDateTime;

public class ErrorResponse {

        private LocalDateTime timestamp;
        private int status;
        private String message;

        // 4-argument constructor
        public ErrorResponse(LocalDateTime timestamp, int status, String message, String exMessage) {
            this.timestamp = timestamp;
            this.status = status;
            this.message = message + " - " + exMessage;
        }

        // 3-argument constructor
        public ErrorResponse(LocalDateTime timestamp, int status, String message) {
            this.timestamp = timestamp;
            this.status = status;
            this.message = message;
        }

        public LocalDateTime getTimestamp() {
            return timestamp;
        }

        public int getStatus() {
            return status;
        }

        public String getMessage() {
            return message;
        }
    }
