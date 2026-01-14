# Code Review Rules

## General
- Keep constructors free of direct field assignments when a setter exists.
- Prefer explicit validation methods and reuse them in constructors and setters.
- Avoid null unless explicitly allowed; validate inputs early.
- ...Demo.java files have @slf4j
- The names of fieds and parameters should have meaning basing designer's intension.
- Avoid magic number


## Tests
- Name tests as `methodOrScenario_expectedBehavior`.
- Cover boundary, invalid, and default cases.
- Keep tests small and focused on one behavior.
