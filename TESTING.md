# Command Completion - Exploratory Testing Documentation

**Feature:** Command Completion (IntelliJ IDEA)  
**Date:** 2026-04-28
**Tester:** Marko Mladenovic 
**IDEA Version:** 2026.1  
**Build:** `#IU-261.23567.138, built on April 23, 2026`  
**OS:** Windows 11  
**JDK:** 21  

---

## Overall Assessment

Core command completion is solid: invocation, dismissal, filtering, navigation, refactoring, and read-only behavior all work as documented (55/68 pass, ~81%).

The most significant gap is **framework-specific suggestions for Spring** — the documentation explicitly advertises Spring bean-wiring suggestions, but 5 of 7 Spring test cases produced no Spring-aware actions at all (TestCase-11.1, 11.2, 11.4, 11.5, 11.6). 

Several common IDE actions are also absent from the `..` popup despite being available via the regular Generate / Alt+Enter menus — notably Implement/Override methods, Inline Variable, and structural quick-fixes for raw types and unchecked casts. 

One concrete defect: typing `..` while text is selected silently overwrites the selection (TestCase-9.4), which can destroy work without warning. 

Overall the feature is usable day-to-day but feels incomplete around code-generation parity and framework integration.

---

## Areas Covered

| # | Area | TCs | Pass | Fail |
|---|------|-----|------|------|
| 1 | Invocation mechanisms | 13 | 13 | 0 |
| 2 | Code generation commands | 10 | 8 | 2 |
| 3 | Quick-fixes and intentions | 7 | 5 | 2 |
| 4 | Code transformations | 4 | 3 | 1 |
| 5 | Block-level operations | 5 | 4 | 1 |
| 6 | Refactoring commands | 5 | 5 | 0 |
| 7 | Navigation commands | 4 | 3 | 1 |
| 8 | Read-only file behavior | 5 | 5 | 0 |
| 9 | Edge cases | 6 | 5 | 1 |
| 10 | Settings verification | 2 | 2 | 0 |
| 11 | Spring framework integration | 7 | 2 | 5 |
| **Total** | | **68** | **55** | **13** |

---

## How to Use This Document

1. Work through each testing area in order
2. For each test case, fill in **Actual Result** and **Status**
3. When you find a bug, add it to the Bug Reports section at the bottom
4. Fill in the Session Summary at the very end

**Status values:** PASS | FAIL | BLOCKED | SKIPPED

---

## Area 1: Invocation Mechanisms

### TestCase-1.1: Invoke with double dot on empty line
- **File:** Any `.java` file
- **Precondition:** Cursor on empty line inside a method body
- **Steps:** Type `..`
- **Expected:** Full command completion popup appears with context-aware IDE actions
- **Actual:** As expected
- **Status:** PASS

### TestCase-1.2: Single dot after variable (regular completion context)
- **File:** EmptyPlayground.java
- **Precondition:** Cursor after `playground` in main()
- **Steps:** Type `.` after `playground`
- **Expected:** Regular completion appears; check if command completion items appear alongside or as separate group
- **Actual:** As expected
- **Status:** PASS

### TestCase-1.3: Single dot on empty line
- **File:** Any `.java` file
- **Precondition:** Cursor on empty line inside method body
- **Steps:** Type `.` (single dot, not after an identifier)
- **Expected:** Check whether command completion suggestions appear alongside regular completion
- **Actual:** As expected
- **Status:** PASS

### TestCase-1.4: Dismiss popup with Escape
- **File:** Any `.java` file
- **Steps:** Type `..`, then press Escape
- **Expected:** Popup dismisses cleanly, `..` text remains in editor
- **Actual:** As expected
- **Status:** PASS

### TestCase-1.5: Filter commands by typing
- **File:** Any `.java` file
- **Steps:** Type `..`, then type `gen` to filter
- **Expected:** Command list filters to show only commands matching "gen" (e.g., Generate...)
- **Actual:** As expected
- **Status:** PASS

### TestCase-1.6: Navigate and select with keyboard
- **File:** Any `.java` file
- **Steps:** Type `..`, use arrow keys to navigate, press Enter to select
- **Expected:** Selected command executes correctly
- **Actual:** As expected
- **Status:** PASS

### TestCase-1.7: Double dot inside a comment
- **File:** EmptyPlayground.java
- **Steps:** Place cursor inside a `//` comment, type `..`
- **Expected:** Command completion should NOT activate (dots become part of comment text)
- **Actual:** As expected
- **Status:** PASS

### TestCase-1.8: Double dot inside a string literal
- **File:** EmptyPlayground.java
- **Steps:** Place cursor inside the string in `methodWithString()`, type `..`
- **Expected:** Command completion should NOT activate (dots become part of string)
- **Actual:** As expected
- **Status:** PASS

### TestCase-1.9: Double dot inside Javadoc
- **File:** EmptyPlayground.java
- **Steps:** Place cursor inside the Javadoc comment, type `..`
- **Expected:** Command completion should NOT activate
- **Actual:** As expected
- **Status:** PASS

### TestCase-1.10: Double dot at very beginning of file
- **File:** Any `.java` file
- **Steps:** Place cursor before `package` statement, type `..`
- **Expected:** Check what commands are offered (likely none at all should appear)
- **Actual:** No commands are shown at all
- **Status:** PASS

### TestCase-1.11: Tab to accept selection
- **File:** Any `.java` file
- **Steps:** Type `..`, navigate to a command, press Tab instead of Enter
- **Expected:** Check if Tab also accepts the selection
- **Actual:** As expected
- **Status:** PASS

### TestCase-1.12: Triple dot
- **File:** Any `.java` file
- **Steps:** Type `...` (three dots) on an empty line
- **Expected:** Check behavior - does it trigger command completion? Any unexpected behavior?
- **Actual:** Command completion pop-up is still available but only "No suggestions is being show", so seems like its filtering
- **Status:** PASS

### TestCase-1.13: Rapid repeated invocation
- **File:** Any `.java` file
- **Steps:** Quickly type `..` multiple times in succession
- **Expected:** No flickering, duplicate popups, or UI glitches
- **Actual:** If we type `..` then space bar, then yet again `..` and space bar again the command completion pop-up is still available
- **Status:** PASS

---

## Area 2: Code Generation Commands

### TestCase-2.1: Generate Constructor
- **File:** UserProfile.java
- **Precondition:** No constructor exists, cursor inside class body
- **Steps:** Type `..`, look for "Generate Constructor", select it
- **Expected:** Constructor generation dialog opens, allows selecting fields
- **Actual:** We see the "All-args constructor and the one where we get to select the fields"
- **Status:** PASS

### TestCase-2.2: Generate Constructor with all fields
- **File:** UserProfile.java
- **Precondition:** TestCase-2.1 dialog open
- **Steps:** Select all 6 fields, confirm
- **Expected:** Constructor with 6 parameters created with correct assignments
- **Actual:** As expected
- **Status:** PASS

### TestCase-2.3: Generate Getter
- **File:** UserProfile.java
- **Precondition:** Fields exist without getters
- **Steps:** Type `..`, look for getter generation command
- **Expected:** Offers to generate getters; boolean field uses `isActive()` naming
- **Actual:** As expected
- **Status:** PASS

### TestCase-2.4: Generate Setter
- **File:** UserProfile.java
- **Steps:** Type `..`, look for setter generation command
- **Expected:** Offers to generate setters for fields
- **Actual:** As expected
- **Status:** PASS

### TestCase-2.5: Generate toString
- **File:** UserProfile.java
- **Steps:** Type `..`, look for "Generate toString"
- **Expected:** toString generation dialog; output includes all fields
- **Actual:** We can choose which in dialog which fields are included in toString
- **Status:** PASS

### TestCase-2.6: Generate equals and hashCode
- **File:** UserProfile.java
- **Steps:** Type `..`, look for "Generate equals and hashCode"
- **Expected:** Dialog asks which fields to include; generates both methods
- **Actual:** As expected
- **Status:** PASS

### TestCase-2.7: Implement methods (Comparable.compareTo)
- **File:** Order.java
- **Precondition:** compareTo() is not implemented (compile error)
- **Steps:** Place cursor inside Order class body, type `..`, look for "Implement methods"
- **Expected:** Offers to implement compareTo(Order); generates method stub
- **Actual:** There is no "Implement methods" option in pop-up
- **Status:** FAIL

### TestCase-2.8: Override methods
- **File:** ShapeHierarchy.java (Circle class)
- **Steps:** Place cursor inside Circle class, type `..`, look for "Override methods"
- **Expected:** Shows overridable methods from ShapeHierarchy and Object (toString, equals, etc.)
- **Actual:** There is no "Override methods" option in pop-up
- **Status:** FAIL

### TestCase-2.9: Generation in empty class
- **File:** EmptyPlayground.java (InnerEmpty class)
- **Steps:** Place cursor inside InnerEmpty class body, type `..`
- **Expected:** Check which generation commands are available for an empty class
- **Actual:** Available commands are for constructor generation, toString, optimize imports, reformat code, go to members
- **Status:** PASS

### TestCase-2.10: Re-invoke after generating
- **File:** UserProfile.java
- **Precondition:** Already generated a constructor
- **Steps:** Type `..` again, look for constructor generation
- **Expected:** Check if it offers another constructor or if the option changed/disappeared
- **Actual:** Only if all-args constructor is generated then only that option is not shown in pop-up, we still have option to generate constructor with fields we select
- **Status:** PASS

---

## Area 3: Quick-Fixes and Intentions

### TestCase-3.1: Remove unused variable
- **File:** UserProfile.java
- **Precondition:** `String unused = "this is never used";` exists in printInfo()
- **Steps:** Place cursor on `unused` variable, type `..`
- **Expected:** Offers "Remove unused variable" or "Safe delete"
- **Actual:** As expected
- **Status:** PASS

### TestCase-3.2: Fix raw type warning
- **File:** UserProfile.java
- **Precondition:** `private List hobbies;` (raw type)
- **Steps:** Place cursor on `List hobbies`, type `..`
- **Expected:** Offers "Add type parameter" or "Parameterize type"
- **Actual:** None of these options are offered
- **Status:** FAIL

### TestCase-3.3: Fix unchecked cast
- **File:** UserProfile.java
- **Precondition:** `this.hobbies = (List) obj;` in setHobbies()
- **Steps:** Place cursor on the cast, type `..`
- **Expected:** Offers to add @SuppressWarnings or add type parameter
- **Actual:** This option is not shown at all
- **Status:** FAIL

### TestCase-3.4: Convert to try-with-resources
- **File:** DataService.java
- **Precondition:** BufferedReader is created in try block but not as a resource
- **Steps:** Place cursor on `new BufferedReader(...)`, type `..`
- **Expected:** Offers "Convert to try-with-resources"
- **Actual:** As expected
- **Status:** PASS

### TestCase-3.5: Add @Override annotation
- **File:** ShapeHierarchy.java (Rectangle class)
- **Precondition:** area() and perimeter() override parent but lack @Override
- **Steps:** Place cursor on `public double area()` in Rectangle, type `..`
- **Expected:** Offers "Add @Override annotation"
- **Actual:** As expected
- **Status:** PASS

### TestCase-3.6: Import missing class
- **File:** Any `.java` file
- **Steps:** Type a class name that isn't imported (e.g., `HashMap`), place cursor on it, type `..`
- **Expected:** Offers "Import class" with correct package suggestion
- **Actual:** As expected
- **Status:** PASS

### TestCase-3.7: Create non-existent class
- **File:** EmptyPlayground.java
- **Steps:** In main(), type `NonExistentClass obj;`, place cursor on `NonExistentClass`, type `..`
- **Expected:** Offers "Create class 'NonExistentClass'"
- **Actual:** As expected
- **Status:** PASS

---

## Area 4: Code Transformations

### TestCase-4.1: Inline Variable
- **File:** OrderProcessor.java
- **Precondition:** `double itemTotal = ...` variable exists in calculateTotal()
- **Steps:** Place cursor on `itemTotal`, type `..`
- **Expected:** Offers "Inline Variable"; replaces variable with expression at usage site
- **Actual:** Doesnt show the option
- **Status:** FAIL

### TestCase-4.2: Reformat badly formatted code
- **File:** DataService.java
- **Precondition:** File has intentionally bad formatting
- **Steps:** Type `..`, look for "Reformat Code" or "Reformat File"
- **Expected:** Offers reformat; executing it fixes indentation and spacing
- **Actual:** As expected
- **Status:** PASS

### TestCase-4.3: Convert for-each to stream
- **File:** DataService.java
- **Precondition:** processData() has a for-each loop that could be a stream
- **Steps:** Place cursor on the for-each loop, type `..`
- **Expected:** Offers "Replace with stream" or "Convert to stream"
- **Actual:** As expected
- **Status:** PASS

### TestCase-4.4: Convert old-style switch to enhanced switch
- **File:** DataService.java
- **Precondition:** categorize() has old-style switch statement
- **Steps:** Place cursor on `switch`, type `..`
- **Expected:** Offers "Replace with enhanced switch" (Java 21 feature)
- **Actual:** As expected
- **Status:** PASS

---

## Area 5: Block-Level Operations

### TestCase-5.1: Commands on for-each loop
- **File:** OrderProcessor.java
- **Precondition:** for-each loop in calculateTotal()
- **Steps:** Place cursor on `for (Order order : orders)`, type `..`
- **Expected:** Block-level commands: extract to method or surround with try/catch
- **Actual:** Neither of these
- **Status:** FAIL

### TestCase-5.2: Commands on if-statement
- **File:** OrderProcessor.java
- **Precondition:** `if (order.getQuantity() > 0)` in calculateTotal()
- **Steps:** Place cursor on the if-statement, type `..`
- **Expected:** Offers: invert condition
- **Actual:** As expected
- **Status:** PASS

### TestCase-5.3: Invert if condition
- **File:** OrderProcessor.java
- **Steps:** On TestCase-5.2's if-statement, select "Invert if condition"
- **Expected:** Condition becomes `order.getQuantity() <= 0`, logic is correctly inverted
- **Actual:** As expected
- **Status:** Pass

### TestCase-5.4: Merge nested if-statements
- **File:** OrderProcessor.java
- **Precondition:** Nested ifs in filterExpensiveOrders()
- **Steps:** Place cursor on outer if, type `..`
- **Expected:** Offers "Merge with nested if" to combine conditions with &&
- **Actual:** As expected
- **Status:** PASS

### TestCase-5.5: Convert indexed for-loop to for-each
- **File:** OrderProcessor.java
- **Precondition:** `for (int i = 0; i < orders.size(); i++)` in filterExpensiveOrders()
- **Steps:** Place cursor on the for-loop, type `..`
- **Expected:** Offers "Convert to for-each" or "Replace with enhanced for"
- **Actual:** As expected
- **Status:** PASS

---

## Area 6: Refactoring Commands

### TestCase-6.1: Rename parameter
- **File:** ShapeHierarchy.java (Rectangle class)
- **Steps:** Place cursor on parameter `x` in fitsInside(), type `..`, select "Rename"
- **Expected:** Rename dialog appears; renaming to `maxWidth` updates all references in method
- **Actual:** As expected
- **Status:** PASS

### TestCase-6.2: Rename field
- **File:** ShapeHierarchy.java (Triangle class)
- **Steps:** Place cursor on field `a`, type `..`, select "Rename"
- **Expected:** Renaming to `sideA` updates constructor, area(), perimeter()
- **Actual:** As expected
- **Status:** PASS

### TestCase-6.3: Rename method
- **File:** ShapeHierarchy.java
- **Steps:** Place cursor on `describe()` method name, type `..`, select "Rename"
- **Expected:** All call sites updated
- **Actual:** As expected
- **Status:** PASS

### TestCase-6.4: Change Signature
- **File:** ShapeHierarchy.java (Rectangle class)
- **Steps:** Place cursor on `fitsInside()`, type `..`, look for "Change Signature"
- **Expected:** Dialog allows adding/removing/reordering parameters; callers updated
- **Actual:** As expected
- **Status:** PASS

### TestCase-6.5: Rename class
- **File:** OrderProcessor.java
- **Steps:** Place cursor on class name `OrderProcessor`, type `..`
- **Expected:** Offers "Rename" which would also rename the file
- **Actual:** As expected
- **Status:** PASS

---

## Area 7: Navigation Commands

### TestCase-7.1: Go to Declaration
- **File:** OrderProcessor.java
- **Steps:** Place cursor on `Order` type reference, type `..`
- **Expected:** Offers "Go to Declaration"; navigates to Order.java
- **Actual:** As expected
- **Status:** PASS

### TestCase-7.2: Go to Implementation (abstract method)
- **File:** ShapeHierarchy.java
- **Steps:** Place cursor on `area()` abstract method in ShapeHierarchy, type `..`
- **Expected:** Offers "Go to Implementation"; shows Circle, Rectangle, Triangle implementations
- **Actual:** As expected
- **Status:** PASS

### TestCase-7.3: Find Usages
- **File:** ShapeHierarchy.java
- **Steps:** Place cursor on `ShapeHierarchy` class name, type `..`
- **Expected:** Offers "Find Usages"; shows all subclasses and references
- **Actual:** As expected
- **Status:** PASS

### TestCase-7.4: Navigate to JDK source
- **File:** Order.java
- **Steps:** Place cursor on `Comparable<Order>`, type `..`
- **Expected:** Offers navigation to Comparable interface (JDK source - read-only)
- **Actual:** Doesnt show navigation to Comparable interface
- **Status:** FAIL

---

## Area 8: Read-Only File Behavior

### TestCase-8.1: Command completion in read-only JDK file
- **Precondition:** Navigate to a JDK source file (e.g., java.util.ArrayList via Ctrl+Click)
- **Steps:** In the read-only file, type `..`
- **Expected:** Shows only navigation/search commands, NOT code modification commands
- **Actual:** As expected
- **Status:** PASS

### TestCase-8.2: Verify no code generation in read-only
- **Precondition:** In a read-only JDK file
- **Steps:** Type `..`, check for generation commands
- **Expected:** Code generation commands should be absent
- **Actual:** As expected
- **Status:** PASS

### TestCase-8.3: Verify no refactoring in read-only
- **Precondition:** In a read-only JDK file
- **Steps:** Type `..`, check for refactoring commands
- **Expected:** Refactoring commands should be absent
- **Actual:** As expected
- **Status:** PASS

### TestCase-8.4: Toggle read-only setting off
- **Steps:** Settings > Editor > General > Code Completion > disable "Enable for read-only files"
- **Expected:** In read-only file, `..` should NOT activate command completion at all
- **Actual:** As expected
- **Status:** PASS

### TestCase-8.5: Toggle read-only setting back on
- **Steps:** Re-enable "Enable for read-only files", return to read-only file, type `..`
- **Expected:** Command completion activates again with navigation commands
- **Actual:** As expected
- **Status:** PASS

---

## Area 9: Edge Cases

### TestCase-9.1: Cursor at end of line (after semicolon)
- **File:** Any `.java` file
- **Steps:** Place cursor at very end of a line (after `;`), type `..`
- **Expected:** Check what context commands are offered
- **Actual:** For some fields i have option to make them final, in methods i have option to surround with some code block
- **Status:** PASS

### TestCase-9.2: Between method declarations
- **File:** Any `.java` file
- **Steps:** Place cursor on blank line between two methods, type `..`
- **Expected:** Should offer class-level commands (generate methods, etc.)
- **Actual:** As expected
- **Status:** PASS

### TestCase-9.3: On annotation
- **File:** ShapeHierarchy.java
- **Steps:** Place cursor on `@Override` annotation, type `..`
- **Expected:** Check what commands are available
- **Actual:** I get "Annotate overriding methods as @Override" command
- **Status:** PASS

### TestCase-9.4: With text selected
- **File:** OrderProcessor.java
- **Steps:** Select a large block of code (entire method body), then type `..`
- **Expected:** Selection-aware commands appear (extract method, surround with)
- **Actual:** Actually the selected block of code get overriden by `..`
- **Status:** FAIL

### TestCase-9.5: On brace characters
- **File:** Any `.java` file
- **Steps:** Place cursor on a `{` or `}`, type `..`
- **Expected:** Check context detection -- should relate to the enclosing construct
- **Actual:** Yes, first commands shown are related to enclosing construct
- **Status:** PASS

### TestCase-9.6: Numeric literal followed by dots
- **File:** Any `.java` file
- **Steps:** Type `int x = 1..` (cursor after `1.`)
- **Expected:** Check if this triggers command completion or creates a conflict with numeric literal parsing
- **Actual:** On second dot the command completion gets triggered
- **Status:** PASS

---

## Area 10: Settings Verification

### TestCase-10.1: Disable Command Completion
- **Steps:** Uncheck "Enable command completion", apply, type `..` in a `.java` file
- **Expected:** `..` inserts literal dots, no popup appears
- **Actual:** As expected
- **Status:** PASS

### TestCase-10.2: Re-enable Command Completion
- **Steps:** Check "Enable command completion" again, apply, type `..`
- **Expected:** Command completion popup appears again
- **Actual:** As expected
- **Status:** PASS

---

## Area 11: Spring Framework Integration

This area tests the documented behavior: *"Framework-specific suggestions: when working with frameworks like Spring, IntelliJ IDEA may suggest relevant actions, for example, Spring bean wiring."*

**Setup:** Spring 6.1 dependencies (`spring-context`, `spring-web`) are on the classpath. Example classes live in `src/main/java/org/example/spring/`. Requires IntelliJ IDEA Ultimate (Spring plugin enabled).

### TestCase-11.1: Add Spring stereotype annotation to plain class
- **File:** IncompleteSpringService.java
- **Precondition:** Class has no Spring stereotype annotation
- **Steps:** Place cursor on the class name `IncompleteSpringService`, type `..`
- **Expected:** Command completion offers Spring-specific suggestions such as "Annotate class with @Service" / "@Component" / "@Repository"
- **Actual:** Doesnt show any Spring specific suggestions
- **Status:** FAIL

### TestCase-11.2: Suggest @Autowired field for known bean
- **File:** IncompleteSpringService.java
- **Precondition:** Class is annotated as `@Service`, no field for `MessageService` exists
- **Steps:** Place cursor inside class body (above `processMessage`), type `..`
- **Expected:** Offers a Spring bean wiring suggestion such as "Inject dependency" or "Add @Autowired field" listing known beans (`MessageService`)
- **Actual:** Doesnt show any Spring specific suggestions
- **Status:** FAIL

### TestCase-11.3: Generate constructor injection
- **File:** UserController.java
- **Precondition:** `messageService` is injected as a `@Autowired` field
- **Steps:** Place cursor on the class body, type `..`, look for constructor generation
- **Expected:** Offers "Generate constructor" that produces a constructor injecting `messageService` (or offers "Convert field injection to constructor injection")
- **Actual:** As expected
- **Status:** PASS

### TestCase-11.4: Generate @Bean method in @Configuration class
- **File:** AppConfig.java
- **Precondition:** Class has a `@Bean messageService()` but no bean for `UserController`
- **Steps:** Place cursor inside the class body below the existing `@Bean` method, type `..`
- **Expected:** Offers "Generate @Bean method" (or similar Spring-aware generation suggestion)
- **Actual:** There are no Spring specific suggestions
- **Status:** FAIL

### TestCase-11.5: Navigate to bean definition
- **File:** UserController.java
- **Steps:** Place cursor on the `messageService` field reference, type `..`
- **Expected:** Offers a navigation command pointing to the bean definition (the `@Service`-annotated `MessageService` class) or to the `@Bean` factory method in `AppConfig`
- **Actual:** There are no Spring specific suggestions
- **Status:** FAIL

### TestCase-11.6: Suggest @RequestMapping path completion / mapping action on controller
- **File:** UserController.java
- **Steps:** Place cursor inside the class body of `UserController` (a `@RestController`), type `..`
- **Expected:** Offers Spring-MVC-aware suggestions such as "Generate request mapping method" or quick navigation to URL mappings view
- **Actual:** There are no Spring specific suggestions
- **Status:** FAIL

### TestCase-11.7: Rename autowired bean updates references
- **File:** MessageService.java
- **Steps:** Place cursor on the class name `MessageService`, type `..`, choose "Rename" and rename to `MessagingService`
- **Expected:** Rename refactoring updates the `@Autowired` field type in `UserController`, the `@Bean` factory method in `AppConfig`, and the file itself — Spring references stay consistent
- **Actual:** As expected
- **Status:** PASS

---

## Bug Reports

## Session Summary

**Test Cases Executed:** 68 / 68  
**Passed:** 55  
**Failed:** 13  
**Blocked:** 0  
**Skipped:** 0  
