# Code Review Rules

## General
- Keep constructors free of direct field assignments when a setter exists.
- Prefer explicit validation methods and reuse them in constructors and setters.
- Avoid null unless explicitly allowed; validate inputs early.
- ...Demo.java files have @slf4j
- The names of fieds and parameters should have meaning basing designer's intension.
- Avoid magic number
- When adding JavaFX Application classes, ensure `module-info.java` exports their packages (or opens if reflection is required).
- Overloaded constructors should delegate to another constructor to avoid code duplication.


## Tests
- Name tests as `methodOrScenario_expectedBehavior`.
- Cover boundary, invalid, and default cases.
- Keep tests small and focused on one behavior.
