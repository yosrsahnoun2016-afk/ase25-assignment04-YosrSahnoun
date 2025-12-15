## Non-Functional Requirement Explanation

### Reliability

This system is designed to be reliable by keeping all order details in memory during a session, so any orders placed remain available and can be reviewed right away. Input validation helps prevent common user errors that could otherwise cause the program to crash, allowing it to run smoothly and consistently. Once an order is placed, it can be viewed immediately, showing that the system successfully retains data while it is running.

**Limitations and Assumptions:**

 - Orders are not saved permanently and will be lost when the program is closed.

- The system is built as a single-user prototype.

- Features such as delivery scheduling and handling multiple users at the same time are not included.

- The system expects users to enter meal selections in the correct format.