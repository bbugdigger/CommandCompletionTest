# Command Completion - Exploratory Testing Documentation

**Feature:** Command Completion (IntelliJ IDEA)  
**Date:** 2026-04-27  
**Tester:** [Your Name]  
**IDEA Version:** [Fill in - e.g., 2026.1]  
**Build:** [Fill in - Help > About]  
**OS:** Windows 11  
**JDK:** 21  

---

## How to Use This Document

1. Work through each testing area in order
2. For each test case, fill in **Actual Result** and **Status**
3. When you find a bug, add it to the Bug Reports section at the bottom
4. Fill in the Session Summary at the very end

**Status values:** PASS | FAIL | BLOCKED | SKIPPED

---

## Area 1: Invocation Mechanisms

### TC-1.1: Invoke with double dot on empty line
- **File:** Any `.java` file
- **Precondition:** Cursor on empty line inside a method body
- **Steps:** Type `..`
- **Expected:** Full command completion popup appears with context-aware IDE actions
- **Actual:** 
- **Status:** 

### TC-1.2: Single dot after variable (regular completion context)
- **File:** EmptyPlayground.java
- **Precondition:** Cursor after `playground` in main()
- **Steps:** Type `.` after `playground`
- **Expected:** Regular completion appears; check if command completion items appear alongside or as separate group
- **Actual:** 
- **Status:** 

### TC-1.3: Single dot on empty line
- **File:** Any `.java` file
- **Precondition:** Cursor on empty line inside method body
- **Steps:** Type `.` (single dot, not after an identifier)
- **Expected:** Check whether command completion suggestions appear alongside regular completion
- **Actual:** 
- **Status:** 

### TC-1.4: Dismiss popup with Escape
- **File:** Any `.java` file
- **Steps:** Type `..`, then press Escape
- **Expected:** Popup dismisses cleanly, `..` text remains in editor
- **Actual:** 
- **Status:** 

### TC-1.5: Filter commands by typing
- **File:** Any `.java` file
- **Steps:** Type `..`, then type `gen` to filter
- **Expected:** Command list filters to show only commands matching "gen" (e.g., Generate...)
- **Actual:** 
- **Status:** 

### TC-1.6: Navigate and select with keyboard
- **File:** Any `.java` file
- **Steps:** Type `..`, use arrow keys to navigate, press Enter to select
- **Expected:** Selected command executes correctly
- **Actual:** 
- **Status:** 

### TC-1.7: Double dot inside a comment
- **File:** EmptyPlayground.java
- **Steps:** Place cursor inside a `//` comment, type `..`
- **Expected:** Command completion should NOT activate (dots become part of comment text)
- **Actual:** 
- **Status:** 

### TC-1.8: Double dot inside a string literal
- **File:** EmptyPlayground.java
- **Steps:** Place cursor inside the string in `methodWithString()`, type `..`
- **Expected:** Command completion should NOT activate (dots become part of string)
- **Actual:** 
- **Status:** 

### TC-1.9: Double dot inside Javadoc
- **File:** EmptyPlayground.java
- **Steps:** Place cursor inside the Javadoc comment, type `..`
- **Expected:** Command completion should NOT activate
- **Actual:** 
- **Status:** 

### TC-1.10: Double dot at very beginning of file
- **File:** Any `.java` file
- **Steps:** Place cursor before `package` statement, type `..`
- **Expected:** Check what commands are offered (likely limited set)
- **Actual:** 
- **Status:** 

### TC-1.11: Tab to accept selection
- **File:** Any `.java` file
- **Steps:** Type `..`, navigate to a command, press Tab instead of Enter
- **Expected:** Check if Tab also accepts the selection
- **Actual:** 
- **Status:** 

### TC-1.12: Triple dot
- **File:** Any `.java` file
- **Steps:** Type `...` (three dots) on an empty line
- **Expected:** Check behavior - does it trigger command completion? Any unexpected behavior?
- **Actual:** 
- **Status:** 

### TC-1.13: Rapid repeated invocation
- **File:** Any `.java` file
- **Steps:** Quickly type `..` multiple times in succession
- **Expected:** No flickering, duplicate popups, or UI glitches
- **Actual:** 
- **Status:** 

### TC-1.14: Interaction with standard completion (Ctrl+Space)
- **File:** Any `.java` file
- **Steps:** Type `..`, then press Ctrl+Space
- **Expected:** Check interaction - does standard completion override or coexist?
- **Actual:** 
- **Status:** 

---

## Area 2: Code Generation Commands

### TC-2.1: Generate Constructor
- **File:** UserProfile.java
- **Precondition:** No constructor exists, cursor inside class body
- **Steps:** Type `..`, look for "Generate Constructor", select it
- **Expected:** Constructor generation dialog opens, allows selecting fields
- **Actual:** 
- **Status:** 

### TC-2.2: Generate Constructor with all fields
- **File:** UserProfile.java
- **Precondition:** TC-2.1 dialog open
- **Steps:** Select all 6 fields, confirm
- **Expected:** Constructor with 6 parameters created with correct assignments
- **Actual:** 
- **Status:** 

### TC-2.3: Generate Getter
- **File:** UserProfile.java
- **Precondition:** Fields exist without getters
- **Steps:** Type `..`, look for getter generation command
- **Expected:** Offers to generate getters; boolean field uses `isActive()` naming
- **Actual:** 
- **Status:** 

### TC-2.4: Generate Setter
- **File:** UserProfile.java
- **Steps:** Type `..`, look for setter generation command
- **Expected:** Offers to generate setters for fields
- **Actual:** 
- **Status:** 

### TC-2.5: Generate toString
- **File:** UserProfile.java
- **Steps:** Type `..`, look for "Generate toString"
- **Expected:** toString generation dialog; output includes all fields
- **Actual:** 
- **Status:** 

### TC-2.6: Generate equals and hashCode
- **File:** UserProfile.java
- **Steps:** Type `..`, look for "Generate equals and hashCode"
- **Expected:** Dialog asks which fields to include; generates both methods
- **Actual:** 
- **Status:** 

### TC-2.7: Implement methods (Comparable.compareTo)
- **File:** Order.java
- **Precondition:** compareTo() is not implemented (compile error)
- **Steps:** Place cursor inside Order class body, type `..`, look for "Implement methods"
- **Expected:** Offers to implement compareTo(Order); generates method stub
- **Actual:** 
- **Status:** 

### TC-2.8: Override methods
- **File:** ShapeHierarchy.java (Circle class)
- **Steps:** Place cursor inside Circle class, type `..`, look for "Override methods"
- **Expected:** Shows overridable methods from ShapeHierarchy and Object (toString, equals, etc.)
- **Actual:** 
- **Status:** 

### TC-2.9: Generation in empty class
- **File:** EmptyPlayground.java (InnerEmpty class)
- **Steps:** Place cursor inside InnerEmpty class body, type `..`
- **Expected:** Check which generation commands are available for an empty class
- **Actual:** 
- **Status:** 

### TC-2.10: Re-invoke after generating
- **File:** UserProfile.java
- **Precondition:** Already generated a constructor
- **Steps:** Type `..` again, look for constructor generation
- **Expected:** Check if it offers another constructor or if the option changed/disappeared
- **Actual:** 
- **Status:** 

---

## Area 3: Quick-Fixes and Intentions

### TC-3.1: Remove unused variable
- **File:** UserProfile.java
- **Precondition:** `String unused = "this is never used";` exists in printInfo()
- **Steps:** Place cursor on `unused` variable, type `..`
- **Expected:** Offers "Remove unused variable" or "Safe delete"
- **Actual:** 
- **Status:** 

### TC-3.2: Fix raw type warning
- **File:** UserProfile.java
- **Precondition:** `private List hobbies;` (raw type)
- **Steps:** Place cursor on `List hobbies`, type `..`
- **Expected:** Offers "Add type parameter" or "Parameterize type"
- **Actual:** 
- **Status:** 

### TC-3.3: Fix unchecked cast
- **File:** UserProfile.java
- **Precondition:** `this.hobbies = (List) obj;` in setHobbies()
- **Steps:** Place cursor on the cast, type `..`
- **Expected:** Offers to add @SuppressWarnings or add type parameter
- **Actual:** 
- **Status:** 

### TC-3.4: Convert to try-with-resources
- **File:** DataService.java
- **Precondition:** BufferedReader is created in try block but not as a resource
- **Steps:** Place cursor on `new BufferedReader(...)`, type `..`
- **Expected:** Offers "Convert to try-with-resources"
- **Actual:** 
- **Status:** 

### TC-3.5: Add @Override annotation
- **File:** ShapeHierarchy.java (Rectangle class)
- **Precondition:** area() and perimeter() override parent but lack @Override
- **Steps:** Place cursor on `public double area()` in Rectangle, type `..`
- **Expected:** Offers "Add @Override annotation"
- **Actual:** 
- **Status:** 

### TC-3.6: Import missing class
- **File:** Any `.java` file
- **Steps:** Type a class name that isn't imported (e.g., `HashMap`), place cursor on it, type `..`
- **Expected:** Offers "Import class" with correct package suggestion
- **Actual:** 
- **Status:** 

### TC-3.7: Create non-existent class
- **File:** EmptyPlayground.java
- **Steps:** In main(), type `NonExistentClass obj;`, place cursor on `NonExistentClass`, type `..`
- **Expected:** Offers "Create class 'NonExistentClass'"
- **Actual:** 
- **Status:** 

---

## Area 4: Code Transformations

### TC-4.1: Extract Variable from complex expression
- **File:** OrderProcessor.java
- **Precondition:** `order.getPrice() * order.getQuantity() * (1 - order.getDiscount())` in calculateTotal()
- **Steps:** Select the expression, type `..`
- **Expected:** Offers "Extract Variable"; creates variable with reasonable name
- **Actual:** 
- **Status:** 

### TC-4.2: Extract Method from loop body
- **File:** OrderProcessor.java
- **Steps:** Select entire body of for-each loop in processOrders(), type `..`
- **Expected:** Offers "Extract Method"; creates method with correct parameters and return type
- **Actual:** 
- **Status:** 

### TC-4.3: Inline Variable
- **File:** OrderProcessor.java
- **Precondition:** `double itemTotal = ...` variable exists in calculateTotal()
- **Steps:** Place cursor on `itemTotal`, type `..`
- **Expected:** Offers "Inline Variable"; replaces variable with expression at usage site
- **Actual:** 
- **Status:** 

### TC-4.4: Reformat badly formatted code
- **File:** DataService.java
- **Precondition:** File has intentionally bad formatting
- **Steps:** Type `..`, look for "Reformat Code" or "Reformat File"
- **Expected:** Offers reformat; executing it fixes indentation and spacing
- **Actual:** 
- **Status:** 

### TC-4.5: Convert for-each to stream
- **File:** DataService.java
- **Precondition:** processData() has a for-each loop that could be a stream
- **Steps:** Place cursor on the for-each loop, type `..`
- **Expected:** Offers "Replace with stream" or "Convert to stream"
- **Actual:** 
- **Status:** 

### TC-4.6: Convert old-style switch to enhanced switch
- **File:** DataService.java
- **Precondition:** categorize() has old-style switch statement
- **Steps:** Place cursor on `switch`, type `..`
- **Expected:** Offers "Replace with enhanced switch" (Java 21 feature)
- **Actual:** 
- **Status:** 

---

## Area 5: Block-Level Operations

### TC-5.1: Commands on for-each loop
- **File:** OrderProcessor.java
- **Precondition:** for-each loop in calculateTotal()
- **Steps:** Place cursor on `for (Order order : orders)`, type `..`
- **Expected:** Block-level commands: extract to method, surround with try/catch, etc.
- **Actual:** 
- **Status:** 

### TC-5.2: Commands on if-statement
- **File:** OrderProcessor.java
- **Precondition:** `if (order.getQuantity() > 0)` in calculateTotal()
- **Steps:** Place cursor on the if-statement, type `..`
- **Expected:** Offers: extract to method, invert condition, split/merge if
- **Actual:** 
- **Status:** 

### TC-5.3: Invert if condition
- **File:** OrderProcessor.java
- **Steps:** On TC-5.2's if-statement, select "Invert if condition"
- **Expected:** Condition becomes `order.getQuantity() <= 0`, logic is correctly inverted
- **Actual:** 
- **Status:** 

### TC-5.4: Merge nested if-statements
- **File:** OrderProcessor.java
- **Precondition:** Nested ifs in filterExpensiveOrders()
- **Steps:** Place cursor on outer if, type `..`
- **Expected:** Offers "Merge with nested if" to combine conditions with &&
- **Actual:** 
- **Status:** 

### TC-5.5: Convert indexed for-loop to for-each
- **File:** OrderProcessor.java
- **Precondition:** `for (int i = 0; i < orders.size(); i++)` in filterExpensiveOrders()
- **Steps:** Place cursor on the for-loop, type `..`
- **Expected:** Offers "Convert to for-each" or "Replace with enhanced for"
- **Actual:** 
- **Status:** 

### TC-5.6: Surround with try/catch
- **File:** OrderProcessor.java
- **Steps:** Select a loop body, type `..`
- **Expected:** Offers "Surround with try/catch"
- **Actual:** 
- **Status:** 

### TC-5.7: Block commands on non-block code
- **File:** Any file
- **Precondition:** Cursor on a simple return statement
- **Steps:** Place cursor on a `return` statement, type `..`
- **Expected:** Block-level operations for loops/if should NOT appear
- **Actual:** 
- **Status:** 

---

## Area 6: Refactoring Commands

### TC-6.1: Rename parameter
- **File:** ShapeHierarchy.java (Rectangle class)
- **Steps:** Place cursor on parameter `x` in fitsInside(), type `..`, select "Rename"
- **Expected:** Rename dialog appears; renaming to `maxWidth` updates all references in method
- **Actual:** 
- **Status:** 

### TC-6.2: Rename field
- **File:** ShapeHierarchy.java (Triangle class)
- **Steps:** Place cursor on field `a`, type `..`, select "Rename"
- **Expected:** Renaming to `sideA` updates constructor, area(), perimeter()
- **Actual:** 
- **Status:** 

### TC-6.3: Rename method
- **File:** ShapeHierarchy.java
- **Steps:** Place cursor on `describe()` method name, type `..`, select "Rename"
- **Expected:** All call sites updated
- **Actual:** 
- **Status:** 

### TC-6.4: Change Signature
- **File:** ShapeHierarchy.java (Rectangle class)
- **Steps:** Place cursor on `fitsInside()`, type `..`, look for "Change Signature"
- **Expected:** Dialog allows adding/removing/reordering parameters; callers updated
- **Actual:** 
- **Status:** 

### TC-6.5: Rename class
- **File:** OrderProcessor.java
- **Steps:** Place cursor on class name `OrderProcessor`, type `..`
- **Expected:** Offers "Rename" which would also rename the file
- **Actual:** 
- **Status:** 

---

## Area 7: Navigation Commands

### TC-7.1: Go to Declaration
- **File:** OrderProcessor.java
- **Steps:** Place cursor on `Order` type reference, type `..`
- **Expected:** Offers "Go to Declaration"; navigates to Order.java
- **Actual:** 
- **Status:** 

### TC-7.2: Go to Implementation (abstract method)
- **File:** ShapeHierarchy.java
- **Steps:** Place cursor on `area()` abstract method in ShapeHierarchy, type `..`
- **Expected:** Offers "Go to Implementation"; shows Circle, Rectangle, Triangle implementations
- **Actual:** 
- **Status:** 

### TC-7.3: Find Usages
- **File:** ShapeHierarchy.java
- **Steps:** Place cursor on `ShapeHierarchy` class name, type `..`
- **Expected:** Offers "Find Usages"; shows all subclasses and references
- **Actual:** 
- **Status:** 

### TC-7.4: Navigate to JDK source
- **File:** Order.java
- **Steps:** Place cursor on `Comparable<Order>`, type `..`
- **Expected:** Offers navigation to Comparable interface (JDK source - read-only)
- **Actual:** 
- **Status:** 

---

## Area 8: Read-Only File Behavior

### TC-8.1: Command completion in read-only JDK file
- **Precondition:** Navigate to a JDK source file (e.g., java.util.ArrayList via Ctrl+Click)
- **Steps:** In the read-only file, type `..`
- **Expected:** Shows only navigation/search commands, NOT code modification commands
- **Actual:** 
- **Status:** 

### TC-8.2: Verify no code generation in read-only
- **Precondition:** In a read-only JDK file
- **Steps:** Type `..`, check for generation commands
- **Expected:** Code generation commands should be absent
- **Actual:** 
- **Status:** 

### TC-8.3: Verify no refactoring in read-only
- **Precondition:** In a read-only JDK file
- **Steps:** Type `..`, check for refactoring commands
- **Expected:** Refactoring commands should be absent
- **Actual:** 
- **Status:** 

### TC-8.4: Toggle read-only setting off
- **Steps:** Settings > Editor > General > Code Completion > disable "Enable for read-only files"
- **Expected:** In read-only file, `..` should NOT activate command completion at all
- **Actual:** 
- **Status:** 

### TC-8.5: Toggle read-only setting back on
- **Steps:** Re-enable "Enable for read-only files", return to read-only file, type `..`
- **Expected:** Command completion activates again with navigation commands
- **Actual:** 
- **Status:** 

---

## Area 9: Edge Cases

### TC-9.1: Cursor at end of line (after semicolon)
- **File:** Any `.java` file
- **Steps:** Place cursor at very end of a line (after `;`), type `..`
- **Expected:** Check what context commands are offered
- **Actual:** 
- **Status:** 

### TC-9.2: Cursor at beginning of a code line
- **File:** Any `.java` file
- **Steps:** Place cursor at column 0 on a code line, type `..`
- **Expected:** Check context sensitivity compared to end-of-line
- **Actual:** 
- **Status:** 

### TC-9.3: Between method declarations
- **File:** Any `.java` file
- **Steps:** Place cursor on blank line between two methods, type `..`
- **Expected:** Should offer class-level commands (generate methods, etc.)
- **Actual:** 
- **Status:** 

### TC-9.4: On annotation
- **File:** ShapeHierarchy.java
- **Steps:** Place cursor on `@Override` annotation, type `..`
- **Expected:** Check what commands are available
- **Actual:** 
- **Status:** 

### TC-9.5: With text selected
- **File:** OrderProcessor.java
- **Steps:** Select a large block of code (entire method body), then type `..`
- **Expected:** Selection-aware commands appear (extract method, surround with)
- **Actual:** 
- **Status:** 

### TC-9.6: On brace characters
- **File:** Any `.java` file
- **Steps:** Place cursor on a `{` or `}`, type `..`
- **Expected:** Check context detection -- should relate to the enclosing construct
- **Actual:** 
- **Status:** 

### TC-9.7: In empty file
- **Steps:** Create a completely empty `.java` file, type `..`
- **Expected:** Check what commands are offered (create class, etc.)
- **Actual:** 
- **Status:** 

### TC-9.8: Numeric literal followed by dots
- **File:** Any `.java` file
- **Steps:** Type `int x = 1..` (cursor after `1.`)
- **Expected:** Check if this triggers command completion or creates a conflict with numeric literal parsing
- **Actual:** 
- **Status:** 

### TC-9.9: Multiple editor tabs
- **Steps:** Open multiple files, invoke `..` in each
- **Expected:** Each shows context-appropriate commands for its file
- **Actual:** 
- **Status:** 

---

## Area 10: Settings Verification

### TC-10.1: Locate settings
- **Steps:** Open Settings (Ctrl+Alt+S) > Editor > General > Code Completion
- **Expected:** Find Command Completion settings: enable/disable, separate group, read-only files
- **Actual:** 
- **Status:** 

### TC-10.2: Disable Command Completion
- **Steps:** Uncheck "Enable command completion", apply, type `..` in a `.java` file
- **Expected:** `..` inserts literal dots, no popup appears
- **Actual:** 
- **Status:** 

### TC-10.3: Re-enable Command Completion
- **Steps:** Check "Enable command completion" again, apply, type `..`
- **Expected:** Command completion popup appears again
- **Actual:** 
- **Status:** 

### TC-10.4: Show as separate group - enabled
- **Steps:** Enable "Show command completion as a separate group", type `.` after a variable
- **Expected:** Command completion items appear in a visually distinct/separated group
- **Actual:** 
- **Status:** 

### TC-10.5: Show as separate group - disabled
- **Steps:** Disable "Show command completion as a separate group", type `.` after a variable
- **Expected:** Command completion items intermixed with regular completion
- **Actual:** 
- **Status:** 

### TC-10.6: Settings persist after restart
- **Steps:** Change a setting, close IntelliJ, reopen, check setting
- **Expected:** Setting retained across restart
- **Actual:** 
- **Status:** 

---

## Bug Reports

<!-- Copy this template for each bug found -->

<!--
### BUG-XXX: [Short descriptive title]

- **Severity:** Critical / Major / Minor / Trivial
- **Component:** Command Completion
- **Found in:** IntelliJ IDEA [version], Windows 11, JDK 21
- **Reproducibility:** Always / Sometimes / Rarely
- **Related TC:** TC-X.X

**Description:**
[1-3 sentence summary]

**Steps to Reproduce:**
1. Open [file]
2. Place cursor at [position]
3. Type `..`
4. Select [command]
5. ...

**Expected Behavior:**
[What should happen]

**Actual Behavior:**
[What actually happens]

**Workaround:**
[If one exists]

**Attachments:**
[Screenshots, logs (Help > Show Log in Explorer)]
-->

---

## Session Summary

**Test Cases Executed:** __ / 65  
**Passed:** __  
**Failed:** __  
**Blocked:** __  
**Skipped:** __  

**Bugs Filed:** __  
- Critical: __  
- Major: __  
- Minor: __  
- Trivial: __  

### Key Findings
1. 
2. 
3. 

### Areas Covered
- [x] Invocation mechanisms (14 TCs)
- [x] Code generation commands (10 TCs)
- [x] Quick-fixes and intentions (7 TCs)
- [x] Code transformations (6 TCs)
- [x] Block-level operations (7 TCs)
- [x] Refactoring commands (5 TCs)
- [x] Navigation commands (4 TCs)
- [x] Read-only file behavior (5 TCs)
- [x] Edge cases (9 TCs)
- [x] Settings verification (6 TCs)

### Suggested Directions for Deeper Testing
1. 
2. 
3. 

### Overall Assessment
[2-3 sentences on the quality of the Command Completion feature]
