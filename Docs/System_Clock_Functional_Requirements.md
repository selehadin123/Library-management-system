# System Clock Functional Requirements

## 1. Functional Requirements

### 1.1 Date and Time Management

### 1.2 Due Dates and Scheduled Events

| ID | Requirement |
| --- | --- |
| CLK-01 | The system shall use a consistent system date and time when recording account, loan, return, reservation, and notification events. |
| CLK-02 | The system shall display dates and times in the format configured by the Administrator. |
| CLK-03 | The system shall use the configured time zone when displaying dates, calculating due dates, and scheduling notifications. |
| CLK-04 | The system shall record the date and time when each loan is created, renewed, or returned. |

| ID | Requirement |
| --- | --- |
| CLK-05 | The system shall calculate loan due dates using the loan period configured for the applicable Member or book. |
| CLK-06 | The system shall identify loans as overdue when the current date and time pass the due date and the book has not been returned. |
| CLK-07 | The system shall use the system clock to determine when scheduled email reminders are due. |
| CLK-08 | The system shall apply configured library rules for weekends, holidays, and non-operating days when calculating due dates. |
