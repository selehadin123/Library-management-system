# Email and Notification System Functional Requirements

## 1. Functional Requirements

### 1.1 Notification Management

### 1.2 Notification Timing and Content

| ID | Requirement |
| --- | --- |
| NOT-01 | The system shall create notifications for relevant library events, including loans, returns, due dates, overdue books, reservations, and account updates. |
| NOT-02 | The system shall send email notifications to users with a valid email address. |
| NOT-03 | The system shall allow users to view notifications within their account. |
| NOT-04 | The system shall display the date, time, subject, and status of each notification. |
| NOT-05 | The system shall allow users to mark notifications as read. |
| NOT-06 | The system shall record whether each email notification was sent successfully or failed. |

| ID | Requirement |
| --- | --- |
| NOT-07 | The system shall notify Members before a loan’s due date according to the configured reminder schedule. |
| NOT-08 | The system shall notify Members when a loan becomes overdue. |
| NOT-09 | The system shall notify Members when a reservation is ready for collection. |
| NOT-10 | The system shall notify users when their account details or password are changed. |
| NOT-11 | The system shall include relevant details, such as the book title and due date, in applicable loan notifications. |
| NOT-12 | The system shall avoid sending duplicate notifications for the same event unless a new notification is required. |
