# Constraints for EligibilityEvaluator

## Class Definition
 - EligibilityEvaluator will be a final class
 - EligibilityEvaluator will container a final field that is a list of EligibilityRules called rules
 - EligibilityEvaluator will populate its field via its constructor
 - EligibilityEvaluator will contain a method called evaluate that returns an EligibilityDecision and takes a SkipContext called context

## Constructor definition
 - Takes a list of EligibilityRules, this list cannot be null or empty
 - Makes a copy of the argument and passes it to the field called rules

## evaluate() requirements
 - Creates a list of RuleResults by evaluating each rule in rules against the context argument
 - Creates a boolean to determine eligibility if the results of evaluating all rules are RuleStatus.PASS
 - Returns an EligibilityDecision using the eligibility boolean and results as arguments for EligibilityDecision's constructor