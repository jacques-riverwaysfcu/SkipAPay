#  Skip-A-Pay Engineering Guidelines

## Architecture
 - Use Java and Maven.
 - Follow SOLID principles.
 - Favor composition over inheritance.
 - Keep business rules separate from Corelation integration.

## Eligibility Engine
 - Implement eligibility using a composite rule evaluator.
 - Each rule implements a common EligibilityRule interface.
 - Rules are independent and order-independent.
 - All applicable rules must pass for eligibility.
 - Evaluate all rules to collect rejection reasons.
 - Rules must not modify application state.
 - Distinguish between PASS, FAIL and ERROR.
 - Errors must never result in approval.

## Engineering Constraints
 - Do not introduce design patterns without justification.
 - Preserve existing architecture unless a change is approved.
 - Write unit tests for every eligibility rule.
 - Keep financial record updates separate from eligibility evaluation.