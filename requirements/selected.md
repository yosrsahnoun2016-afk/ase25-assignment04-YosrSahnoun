## Selected Requirements

### Functional Requirement
As a user, I want to order ingredients for a selected meal so that I can obtain all required ingredients without manually selecting each item.
### Non-Functional Requirement
As a user, I want my order details to be preserved even if the system crashes so that I do not lose my order information.

### Rationale for Selection
We chose the ingredient-ordering feature because it represents the core purpose of SmartCater: allowing users to obtain the ingredients they need to prepare meals. Without this functionality, the platform would only support browsing, which would not meet the expectations of a catering ingredient service.

Reliability was selected as the supporting non-functional requirement because users need to trust that their order information is handled correctly. Making sure that orders are consistently stored and available directly supports the main ordering feature and helps build confidence in the system.
### Relationship Between FR and NFR
If order details were lost, the system would fail to deliver its main function. Reliability ensures the ordering process remains dependable.
### Scope Justification
Focusing on one functional requirement supported by reliability keeps the prototype simple and manageable. It demonstrates a complete ordering process without adding unnecessary complexity such as delivery scheduling or databases.