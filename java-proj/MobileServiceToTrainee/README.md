# MobileServiceToTrainee — Assignment Roadmap

A beginner-friendly, priority-ordered guide to crack this assignment and learn hands-on Java as fast as possible.

---

## What this assignment actually is

It's a classic **layered Java SE project** (Infosys-style "Mobile Service" app). You must implement **6 unfinished files** (all marked `//your code goes here` or returning `null`), and a hidden **verification suite** grades you:

| Area | Tests | Your work |
|---|---|---|
| `model/ServiceReport` | 10 structural | Build the whole class (fields, ctor, getters/setters) |
| `validator/Validator` | 6 structural + 26 logical | 6 validation methods (mostly **regex**) |
| `service/MobileServiceImpl` | 5 structural + 11 logical | `registerRequest`, `calculateEstimateCost`, `getServices` |
| `exception/MobileServiceException` | 2 structural | Already done ✅ (just don't break it) |
| `MobileServiceTester` | manual | Uncomment `main()` lines to see output |

**Key insight:** test sources are compiled-only (`.class` files), so **the failing test output IS your specification**. `target/surefire-reports/*.txt` already lists exact expected values (e.g., `calculateEstimateCost` must return `0.0, 10.0, 5.0, 15.0, 15.0, 30.0, 35.0` for given inputs — reverse-engineer the cost table from these).

---

## Priority-ordered topics

### 🔴 Priority 1 — Do these first (80% of the assignment)

1. **Class, object, fields, constructor, getters/setters** → `ServiceReport` is pure POJO boilerplate. Structural tests use *reflection*, so exact names/types matter: `Integer serviceId`, `String brand`, `List<String> issues`, `Float serviceFee`, ctor `(Integer, String, List, Float)`.
2. **String methods + Regex (`Pattern.matches`)** → the entire `Validator`: brand = `^[A-Z][a-zA-Z]+$`, IMEI = 16 digits, contact = 10 digits & not 10-repetitive, name = each space-separated word starts uppercase.
3. **Collections + Streams** → `List`, `Arrays.asList`, `list.stream().filter(...).collect(Collectors.toList())` for `getServices` filtering by `Status`.
4. **null/empty checks & throwing exceptions** → `if (x == null || x.isEmpty()) throw new MobileServiceException("message")`. Tests assert exceptions are *thrown*.

### 🟠 Priority 2 — Needed to wire it together

5. **Interfaces & `implements`** → understand `MobileService → MobileServiceImpl` and `MobileServiceDAO → MobileServiceDAOImpl`. This is the layered architecture: *Tester → Service → Validator/DAO*.
6. **Checked exceptions** (`throws`, `try/catch`) — note `validate()` throws but `isValidBrand()` doesn't; match signatures exactly.
7. **Enums** (`Status.ACCEPTED, REJECTED, COMPLETED, IN_PROGRESS`) and **`LocalDateTime`** (set `timeOfRequest` in `registerRequest` — the tester formats it).

### 🟡 Priority 3 — Run & verify

8. **Maven basics** — `pom.xml`, `mvn test` (runs only `*Verification.java`), `mvn compile`. Java 11, JUnit 5.
9. **Reading test failures** — `expected: <true> but was: <null>` = "your method returns null instead of a value". This feedback loop is your fastest teacher.
10. **JUnit 5 basics** (`@Test`, `assertEquals`, `assertThrows`) — you won't write tests, but reading them teaches you the contract.

### 🟢 Priority 4 — Depth (after tests pass)

11. Log4j2 logging, PMD rules (code-quality gate in grading), Guava/Gson (present in pom but likely unused by your code), `@Descriptive` Javadoc annotations the checker looks for.

---

## Suggested implementation order (fastest path to green)

1. **`ServiceReport`** → unlocks 10 structural + fixes the `NoSuchMethodError` blocking 1 logical test
2. **`Validator`** (each `isValidX` → then `validate()` which calls them) → 32 tests
3. **`MobileServiceImpl`**:
   - `calculateEstimateCost` (derive cost table from test expectations)
   - `registerRequest` (validate → dao call → set status/time)
   - `getServices` (filter → map to `ServiceReport` → throw if empty)
4. Uncomment `MobileServiceTester.main()` and run it manually
5. Run `mvn test`, read reports, iterate

---

## Suggested pace (~1–1.5 weeks, hands-on heavy)

- **Days 1–2:** Java syntax crash course *only as needed*: types, getters/setters, String/regex, List. Implement `ServiceReport` same day — don't read theory without coding.
- **Days 3–4:** Regex + collections deeply; implement `Validator`; run `mvn test` and burn down the 26 failures.
- **Days 5–6:** Interfaces, exceptions, streams; implement `MobileServiceImpl`; use surefire reports to derive exact logic.
- **Day 7:** Polish, PMD/Descriptive checks, manual tester run, full `mvn test` green.

---

## The golden loop

> **Change code → `mvn test` → read the *first* failure → fix → repeat.**

Never study a topic for more than ~30 min without applying it in this repo. The failing tests tell you exactly what to build — treat every assertion message as a TODO.

---
---

# Priority 1 & 2 — Concept Guide + Practice + Q&A

This section clears every concept in Priority 1 and Priority 2 from scratch, ties it directly to *this* assignment, and gives you practice tasks and interview-style Q&A.

---

## 🔴 P1.1 — Class, Object, Fields, Constructor, Getters/Setters

### Concept clearing

- **Class** = a blueprint. It only *describes* what an object will have (fields) and what it can do (methods). Writing the class does NOT create anything in memory.
- **Object** = an actual instance created from the blueprint with `new`. Example: `new ServiceReport(...)` creates one real object in memory.
- **Fields** (member variables) = the data/state stored inside an object (`serviceId`, `brand`, ...). Usually `private` so outside code can't corrupt them.
- **Constructor** = a special method with the *same name as the class*, no return type, runs automatically when you call `new`. Used to set initial values.
- **Getter / Setter** = public methods that let other classes *read* (`getServiceId()`) and *write* (`setServiceId(...)`) private fields safely. The name convention matters because tools (and your verification tests, via reflection) look for exact names like `getServiceId`.

Why this is 80% of Priority 1: `ServiceReport.java` is completely empty, and the structural tests check for **exact field names, exact types, and an exact constructor signature** via reflection.

### The exact shape tests expect

```java
package com.infy.model;

import java.util.List;

public class ServiceReport {
    private Integer serviceId;
    private String brand;
    private List<String> issues;
    private Float serviceFee;

    // exact constructor signature the tests reflect for:
    // (java.lang.Integer, java.lang.String, java.util.List, java.lang.Float)
    public ServiceReport(Integer serviceId, String brand, List<String> issues, Float serviceFee) {
        this.serviceId = serviceId;
        this.brand = brand;
        this.issues = issues;
        this.serviceFee = serviceFee;
    }

    public Integer getServiceId() { return serviceId; }
    public void setServiceId(Integer serviceId) { this.serviceId = serviceId; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public List<String> getIssues() { return issues; }
    public void setIssues(List<String> issues) { this.issues = issues; }

    public Float getServiceFee() { return serviceFee; }
    public void setServiceFee(Float serviceFee) { this.serviceFee = serviceFee; }
}
```

> **Gotcha:** getters for wrapper types are named `getServiceId()` returning `Integer` — NOT `getserviceId()` and NOT `int`. A typo here = `NoSuchMethodException` in the report.

### Practice (do it, don't just read)

1. Fill in `ServiceReport` exactly as above.
2. In `MobileServiceTester.registerRequest()`, after `service.registerRequest(obj)` works, add `System.out.println(obj2.getBrand());` style experiments on a `ServiceReport` object you build yourself.
3. Run `mvn test` → the `structural.ServiceReportVerification` failures (10) should drop to ~0. Watch one failure disappear — that's your reward loop.

### Q&A

**Q1. What's the difference between a class and an object?**
A1. A class is the blueprint (code, no memory). An object is an instance created with `new` (has memory, holds actual values). `ServiceReport` = class; `new ServiceReport(1001, "TwoMinus", issues, 15f)` = object.

**Q2. Why are the fields `Integer`/`Float` instead of `int`/`float`?**
A2. Two reasons: (a) the tests reflect for `java.lang.Integer` exactly — primitives would fail; (b) wrapper types can be `null`, which lets you distinguish "no value set" from `0`.

**Q3. What does `this.serviceId = serviceId` mean?**
A3. `this` refers to the object being created; the right side refers to the constructor parameter. It copies the parameter into the object's field.

**Q4. Why do we need getters if the field is right there?**
A4. Fields are `private`. Getters give controlled read access — you can later add logic (e.g., return a copy of the list) without breaking other classes. Tests also *require* them by name.

**Q5. What happens if I delete the constructor?**
A5. Java gives you a default no-arg constructor — and the tests calling `new ServiceReport(Integer, String, List, Float)` will fail with `NoSuchMethodException`.

---

## 🔴 P1.2 — String Methods + Regex (the whole Validator)

### Concept clearing

- **String basics:** `s.length()`, `s.isEmpty()`, `s.equals(other)`, `s.charAt(i)`, `s.substring(a,b)`, `s.replace(...)`, `String.valueOf(longValue)` (converts number → text).
- **`==` vs `.equals()`:** `==` compares references (memory addresses), `.equals()` compares content. Always use `.equals()` for Strings.
- **Null vs empty:** `"abc" == null` → false; `"".isEmpty()` → true. A `null` String has **no** methods — calling `.isEmpty()` on `null` throws `NullPointerException`. So always check `x == null` FIRST.
- **Regex (Regular Expression)** = a pattern that describes valid text. In Java: `String.matches(regex)` or `Pattern.matches(regex, input)` — both return a `boolean`, perfect for your `isValidX` methods.

### Regex survival kit (only what you need)

| Token | Meaning | Example |
|---|---|---|
| `^` / `$` | start / end of text | `^[A-Z]$` = the WHOLE text is one uppercase letter |
| `[A-Z]` | any one uppercase letter | `[0-9]` = any digit |
| `a+` | one or more of a | `a*` = zero or more |
| `{16}` | exactly 16 times | `[0-9]{16}` = exactly 16 digits |
| `.` | any character | `\s` = whitespace |
| `(...)` | group | `(abc)+` = "abc" repeated |

### The four patterns this assignment needs

```java
// 1. Brand: starts with 1 uppercase, followed by one or more letters
public Boolean isValidBrand(String brand) {
    if (brand == null) return false;
    return brand.matches("^[A-Z][a-zA-Z]+$");
    // If a test with a single-letter brand like "A" fails, change + to *
}

// 2. IMEI: exactly 16 digits (convert Long to String first)
public Boolean isValidIMEINumber(Long iMEINumber) {
    if (iMEINumber == null) return false;
    return String.valueOf(iMEINumber).matches("^[0-9]{16}$");
}

// 3. Contact: exactly 10 digits AND not all 10 digits the same
public Boolean isValidContactNumber(Long contactNumber) {
    if (contactNumber == null) return false;
    String s = String.valueOf(contactNumber);
    if (!s.matches("^[0-9]{10}$")) return false;
    // all same? e.g. 9999999999 -> reject
    return !s.chars().allMatch(c -> c == s.charAt(0));
}

// 4. Customer name: words separated by single spaces, each word starts uppercase
public Boolean isValidCustomerName(String customerName) {
    if (customerName == null) return false;
    return customerName.matches("^[A-Z][a-zA-Z]*( [A-Z][a-zA-Z]*)*$");
}
```

> **Golden rule:** the surefire reports are the boss. If a test says `expected: <true> but was: <false>` for input `"Abc"`, adjust the pattern until *that* input passes — never guess in the dark.

### Practice

1. Write all four `isValidX` methods in `Validator.java`.
2. Before running tests, mentally trace: `"TwoMinus"` → passes brand? `"twoMinus"` → fails (lowercase start)? `9999999999` → fails (repetitive)? `1234567890123456` → passes IMEI?
3. Run `mvn test` → `logical.ValidatorVerification` (26 tests) and burn down failures one pattern at a time.
4. Bonus: open any Java sandbox and print `System.out.println("Abc".matches("^[A-Z][a-zA-Z]+$"))` for 10 inputs you invent.

### Q&A

**Q1. Why does `validate()` need `isValidX` methods at all — why not one big method?**
A1. Single responsibility: each method answers exactly one question. It's testable in isolation (the 26 logical tests call `isValidBrand` etc. *directly*), reusable, and readable.

**Q2. `"908070605L".matches(...)` — do I strip the `L`?**
A2. There is no `L` in the value; `L` is only Java syntax for a `long` literal. The actual value is the digits. But note: a 10-digit contact stored as `Long` is fine, while leading zeros would be lost — that's a `Long` design quirk, not yours to fix.

**Q3. What's the difference between `matches` and `Pattern.matches`?**
A3. Functionally the same. `s.matches(r)` is the convenient instance method; `Pattern.matches(r, s)` is the static form. Both return `boolean` and match the **entire** string (that's why `^` and `$` are included).

**Q4. Why check `null` before calling `.matches()`?**
A4. `null.matches(...)` throws `NullPointerException`. Tests often include `null` inputs expecting `false`, not a crash.

**Q5. What does `[a-z]*` mean vs `[a-z]+`?**
A5. `*` = zero or more (allows empty), `+` = one or more (requires at least one). This is exactly the `+`/`*` decision in the brand pattern.

---

## 🔴 P1.3 — Collections + Streams (getServices filtering)

### Concept clearing

- **`List<String>`** = an ordered sequence that allows duplicates. You rarely create it directly; you use `ArrayList` or `Arrays.asList(...)`.
- **`Arrays.asList("Battery", "Camera")`** = quick way to turn values into a List (used all over `MobileServiceDAOImpl`).
- **`list.isEmpty()` / `list.size()` / `list.get(i)` / `list.contains(x)`** = the 4 methods you'll actually use.
- **null vs empty list:** `list == null` means "no list object at all"; `list.isEmpty()` means "a list with 0 items". Check null first — `isEmpty()` on `null` throws NPE.

### Streams in 60 seconds

A stream is a pipeline over a collection. You chain steps; nothing happens until a terminal action (`collect`, `count`, `forEach`...).

```java
import java.util.stream.Collectors;

// Keep only COMPLETED services, then convert each ServiceRequest -> ServiceReport
List<ServiceReport> result = dao.getServices()          // source: List<ServiceRequest>
        .stream()                                       // open pipeline
        .filter(r -> r.getStatus() == status)           // keep matching ones
        .map(r -> new ServiceReport(                    // convert each element
                r.getServiceId(), r.getBrand(), r.getIssues(), r.getServiceFee()))
        .collect(Collectors.toList());                  // terminal: gather into List
```

Word-by-word: **for each** request `r`, **keep** it if its status equals the requested status, **transform** it into a `ServiceReport`, **collect** all results into a new `List`.

Also know `forEach` (used in the tester): `list.stream().forEach(obj -> System.out.println(obj.getBrand()));`

### Practice

1. Write `getServices(Status status)` in `MobileServiceImpl` using the pipeline above.
2. Handle the "nothing found" case: if the filtered list is empty → `throw new MobileServiceException("...")` (a test literally named `NoRecordsFound` expects this).
3. Invent a mini-drill: given `Arrays.asList(1,2,3,4,5)`, write streams for (a) only evens, (b) each number ×10, (c) sum. Check answers with `System.out.println`.

### Q&A

**Q1. Difference between `List` and `ArrayList`?**
A1. `List` is the interface (the contract); `ArrayList` is the common implementation backed by an array. Program to `List` so you can swap implementations later — the DAO returns `Arrays.asList(...)`, which is a `List`.

**Q2. Does `filter` modify the original list?**
A2. No — streams never modify the source. `filter` builds a *new* result you collect at the end. The original DAO data stays untouched.

**Q3. `r.getStatus() == status` vs `.equals(status)`?**
A3. For enums `==` is safe and idiomatic (enums are singletons). For String/objects use `.equals()`.

**Q4. Why does the tester use `.stream().forEach(...)` instead of a `for` loop?**
A4. It's a compact style. A plain `for (ServiceReport r : list) { ... }` is equally valid — know both.

**Q5. Where do I create the `ServiceReport` objects?**
A5. Inside the `map` step of `getServices` — converting the stored `ServiceRequest` model into the output `ServiceReport` model is exactly why `ServiceReport` exists.

---

## 🔴 P1.4 — null/empty Checks & Throwing Exceptions

### Concept clearing

- **Throwing = signaling "this is invalid"** and immediately exiting the method:
  ```java
  if (issues == null || issues.isEmpty()) {
      throw new MobileServiceException("Issues list cannot be empty");
  }
  ```
- **`throw` vs `throws`:** `throw` *raises* an exception (one place, inside a method). `throws` *declares* in the signature that a method *might* raise one (caller must be prepared).
- **`try/catch`** = how the caller survives:
  ```java
  try {
      service.registerRequest(obj);
  } catch (MobileServiceException e) {
      System.out.println(e.getMessage());   // your message shows up here
  }
  ```
- The message matters: tests and the tester print `e.getMessage()`, so write something meaningful.

### The pattern this assignment uses everywhere

```java
public void validate(ServiceRequest service) throws MobileServiceException {
    if (service == null)
        throw new MobileServiceException("Service request cannot be null");
    if (!isValidBrand(service.getBrand()))
        throw new MobileServiceException("Invalid brand name");
    if (!isValidIssues(service.getIssues()))
        throw new MobileServiceException("Invalid issues");
    if (!isValidIMEINumber(service.getiMEINumber()))
        throw new MobileServiceException("Invalid IMEI number");
    if (!isValidContactNumber(service.getContactNumber()))
        throw new MobileServiceException("Invalid contact number");
    if (!isValidCustomerName(service.getCustomerName()))
        throw new MobileServiceException("Invalid customer name");
}
```

### Practice

1. Implement `validate()` as above (adjust messages if a test checks them — most just check *that* it throws).
2. In `registerRequest`, call `validator.validate(service)` first — that alone satisfies the `InvalidIssuesException` test.
3. Drill: write a method `int parseAge(String s)` that throws `MobileServiceException` for null/non-numeric input; call it from `main` with try/catch and print the message.

### Q&A

**Q1. What happens if I forget `throws` on a checked exception?**
A1. **Compile error.** The compiler refuses to build code that can throw a checked exception without declaring or catching it. This is the difference between checked and unchecked.

**Q2. Difference between an exception and an error return like `return null`?**
A2. `return null` hides the problem — the caller may forget to check and crash later with NPE. Throwing forces the caller to deal with it *now* via try/catch. Tests literally assert "exception expected but nothing was thrown" — `return null` fails them.

**Q3. Can I throw an exception I didn't declare?**
A3. Unchecked exceptions (subclass of `RuntimeException`) — yes, no declaration needed. Checked ones like `MobileServiceException extends Exception` — no, you must declare `throws` or wrap in try/catch.

**Q4. Does `throw` stop the method immediately?**
A4. Yes. Nothing after the `throw` line executes. That's why you validate *before* calling the DAO, not after.

**Q5. Should I use one `if` or nested `if`s in `validate()`?**
A5. Sequential independent `if`s (as above) — first failure throws and exits. Nested ifs would skip later checks unnecessarily and read worse.

---

## 🟠 P2.5 — Interfaces & Implements (the layered architecture)

### Concept clearing

- **Interface** = a contract: method *signatures* only, no logic. `public ServiceRequest registerRequest(...) throws MobileServiceException;` promises "I can do this" without saying how.
- **`implements`** = a class signs the contract and MUST provide bodies for every method:
  ```java
  public class MobileServiceImpl implements MobileService { ... }
  ```
- **Why bother?** The tester only knows `MobileService`, not the details. It can be handed any implementation (real, fake, test-double) — this is what Mockito in your pom exploits later.
- **Program to the interface, instantiate the concrete class:**
  ```java
  MobileService service = new MobileServiceImpl();   // reference type = interface, object = impl
  ```

### The architecture of THIS project

```
MobileServiceTester (main — manual testing / UI layer)
        │  calls
        ▼
MobileService (interface)  ──►  MobileServiceImpl (business logic)
        │                                │
        │                                ├── Validator (input validation, returns booleans / throws)
        │                                │
        ▼                                ▼
MobileServiceDAO (interface) ──►  MobileServiceDAOImpl (in-memory "database")
```

Data flow for `registerRequest`:
`Tester → MobileServiceImpl.registerRequest → validator.validate(service) → dao.registerRequest(service) (assigns serviceId) → set status + timeOfRequest → return to Tester`

Data flow for `getServices`:
`Tester → Impl.getServices(status) → dao.getServices() → filter + map to ServiceReport → return`

### Practice

1. Trace both flows above **on paper with a pencil** — write each method call in order. Do this once; the whole project stops feeling mysterious.
2. Write a toy example outside the project: interface `Greeter { String greet(String name); }`, class `EnglishGreeter implements Greeter`, and a `main` that stores it in a `Greeter` variable.
3. Implement `registerRequest` and `getServices` following the flows.

### Q&A

**Q1. Can an interface have fields?**
A1. Only `public static final` constants (implicitly). No instance state — state lives in implementing classes.

**Q2. Abstract class vs interface?**
A2. A class can `implements` multiple interfaces but `extends` only one abstract class. Interfaces = pure contract; abstract classes = partial implementation + shared state. Start with interfaces here.

**Q3. Why does `MobileServiceImpl` create its own `dao` and `validator` with `new`?**
A3. Simple wiring for a beginner project: `private Validator validator = new Validator();`. (In enterprise Spring projects a framework injects these instead — same idea, different tool.)

**Q4. What does `@Override` mean?**
A4. Tells the compiler "this method must match one from the parent/interface". If you typo the name, `@Override` turns a silent bug into a compile error. Use it always when implementing.

**Q5. Can I call interface methods without `implements`?**
A5. No — an interface has no code to run. You always execute the implementing class's version; the interface type just tells the compiler what's callable.

---

## 🟠 P2.6 — Checked Exceptions (`throws`, `try/catch`)

### Concept clearing

| Kind | Example | Compiler enforces? |
|---|---|---|
| **Checked** | `MobileServiceException` (extends `Exception`) | YES — must `throws` or `catch` |
| **Unchecked** | `NullPointerException`, `IllegalArgumentException` (extend `RuntimeException`) | No |
| **Error** | `OutOfMemoryError` | Don't handle |

- Signature rule: `public Float calculateEstimateCost(List<String> issues) throws MobileServiceException` — the `throws` part is part of the method's contract; callers must react.
- Callers react with `try { ... } catch (MobileServiceException e) { System.out.println(e.getMessage()); }`.
- Custom exception = a class you write (already provided here):
  ```java
  public class MobileServiceException extends Exception {
      public MobileServiceException(String message) { super(message); }
  }
  ```
  `super(message)` passes the text up to `Exception`, so `e.getMessage()` returns it.

### The signature rule that trips beginners

```java
public Boolean isValidBrand(String brand)          // no throws — it just returns true/false
public void validate(ServiceRequest s) throws MobileServiceException  // throws — it signals failure
```
Copy method signatures **exactly** from the interface/tests. A missing `throws` = compile error or test failure.

### Practice

1. Implement `validate()` throwing `MobileServiceException` (see P1.4).
2. In `MobileServiceTester`, confirm the existing `catch (MobileServiceException e)` blocks print your message — trigger one deliberately (e.g., invalid brand `"abc"`) and see it appear.
3. Drill: write `divide(int a, int b)` that throws `MobileServiceException("Division by zero")` when `b == 0`, and call it from `main` with try/catch.

### Q&A

**Q1. Why not just return `null` on invalid input?**
A1. `null` fails silently and pushes NPE risk downstream. Throwing makes failure loud and *testable* — the verification suite explicitly asserts exceptions are thrown.

**Q2. Can I catch a broader type, like `Exception`?**
A2. You can (`catch (Exception e)`), but catching the specific `MobileServiceException` is better — precise, and won't swallow unrelated bugs.

**Q3. Does `throws` in an interface force every implementer to throw?**
A3. It *permits* it; an implementer may declare fewer exceptions (but never more/checked ones the caller wasn't told about).

**Q4. What's the difference between `throw` and `throws`?**
A4. `throw new MobileServiceException("x");` = raise it now (inside a method body). `throws MobileServiceException` = declare possibility (in the signature). One raises, one advertises.

**Q5. Why does `registerRequest` in the tester compile even though the service throws?**
A5. Because the call sits inside `try { } catch (MobileServiceException e) { }` — that's the compiler being satisfied.

---

## 🟠 P2.7 — Enums & LocalDateTime

### Concept clearing

- **Enum** = a special class whose values are a fixed set of constants:
  ```java
  public enum Status { ACCEPTED, REJECTED, COMPLETED, IN_PROGRESS }
  ```
  Benefits: type-safe (can't pass `"COMPLETED"` String by mistake), self-documenting, usable in `switch`, and safe to compare with `==`.
- **`LocalDateTime`** = date + time without timezone (`2026-12-02T14:05:30`). Related: `LocalDate` (date only), `LocalTime` (time only).
- **Formatting** = converting the object to a display string with a pattern:
  ```java
  DateTimeFormatter.ofPattern("dd/MMM/yyyy  hh:mm:ss")
  // 02/Dec/2026  02:05:30
  ```

### Where each is used in the assignment

- `Status` flows everywhere: `ServiceRequest.status`, DAO's `setStatus(Status.COMPLETED)`, `getServices(Status status)`, and the tester calls `service.getServices(Status.REJECTED)`.
- `registerRequest` must set `service.setTimeOfRequest(LocalDateTime.now())` — the tester immediately formats it:
  ```java
  obj.getTimeOfRequest().format(DateTimeFormatter.ofPattern("dd/MMM/yyyy  hh:mm:ss"))
  ```
  If you forget to set it → `NullPointerException` in the tester.
- `registerRequest` should also set an initial status (e.g., `Status.ACCEPTED` — confirm via the test expecting status true/false).

### Practice

1. In `registerRequest`: validate → call DAO (gets `serviceId`) → set status → set `LocalDateTime.now()` → return.
2. Run the tester's `registerRequest()` method and confirm the printed line shows a real date, not a crash.
3. Mini-drill: print `LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MMM/yyyy"))` and play with patterns (`HH` = 24h, `hh` = 12h, `mm`, `ss`).

### Q&A

**Q1. Is an enum a class under the hood?**
A1. Yes — each constant is a static singleton instance. That's why `==` works for comparison.

**Q2. Why use an enum instead of `String status = "COMPLETED"`?**
A2. Typos become compile errors, the compiler suggests valid values, and `switch` can enforce handling all cases. Strings fail only at runtime, if at all.

**Q3. Can an enum have constructors and fields?**
A3. Yes (private ones), e.g., each constant carrying a code/label. You don't need that here — knowing it exists is enough.

**Q4. `LocalDateTime` vs `Date`?**
A4. `java.util.Date` is old, clunky, and timezone-confusing. `java.time` (Java 8+) is immutable and thread-safe — use it. Your project already imports `java.time.LocalDateTime`.

**Q5. What happens if `timeOfRequest` is never set?**
A5. It stays `null`, and the tester's `obj.getTimeOfRequest().format(...)` throws `NullPointerException`. Always set it during registration.

**Q6. Why does `getServices` throw when the filtered list is empty?**
A6. "No results" is a meaningful outcome the caller must acknowledge — the test `getServices$NoRecordsFound` asserts exactly that. Returning an empty list silently would fail it.

---

## ✅ Pre-flight checklist (run after Priority 1 + 2)

- [ ] `ServiceReport`: 4 fields, exact 4-arg constructor, 4 getters + 4 setters — `mvn test` structural = green
- [ ] `Validator`: 4 `isValidX` return real booleans (never `null`), `validate()` throws on first bad field
- [ ] `MobileServiceImpl`: no method returns `null` anymore
- [ ] `registerRequest`: validate → dao → status → `LocalDateTime.now()` → return
- [ ] `getServices`: filter → map to `ServiceReport` → throw if empty
- [ ] `MobileServiceTester.main()`: uncomment and see real output
- [ ] `mvn test` — read the *first* remaining failure, fix, repeat until zero

---
---

# Priority 3 — Run & Verify (Eclipse IDE edition)

You are new to Eclipse, so this section explains *where to click* and *what you're looking at*.

## P3.1 — Maven basics in Eclipse

### What is Maven and why is it here?

Maven is a **build tool**. It does three jobs for you:

1. **Downloads libraries** (JUnit, Log4j2, Gson...) listed in `pom.xml` so you don't manually add JARs.
2. **Compiles** your `.java` files into `.class` files.
3. **Runs the verification tests** that grade your assignment.

`pom.xml` (Project Object Model) is Maven's config file. You mostly **read** it, not edit it. The important bits:

| pom.xml section | Meaning for you |
|---|---|
| `<java.version>11</java.version>` | Code must be Java 11 compatible — no newer syntax |
| `<dependencies>` | Libraries available in your code (JUnit, Log4j2, Gson, Guava, Mockito, PMD) |
| `maven-surefire-plugin` → `<include>**/*Verification.java</include>` | **Only** files ending in `Verification.java` run as tests — that's your grading suite |
| `build-helper-maven-plugin` | Adds `src/verification/java` as an extra test folder |
| `<testFailureIgnore>true</testFailureIgnore>` | Tests that fail don't abort the build — the report is generated anyway |

### The three Maven commands you need

Open the Eclipse terminal: **Window → Show View → Terminal** (or `Alt+Shift+Q`, then search "Terminal"). Make sure the terminal's folder is the project root (where `pom.xml` lives). Type:

```bash
mvn compile        # 1. Compile only — fastest way to check for syntax errors
mvn test           # 2. Compile + run ALL *Verification tests → writes reports
mvn clean          # 3. Delete target/ folder — use when things feel "weird/stale"
```

**Rule of thumb:** `mvn compile` while writing code (fast feedback), `mvn test` when you want to know your score.

> First `mvn` run downloads dependencies and can take minutes — subsequent runs are fast. If `mvn` is "not recognized", you need the Eclipse bundled one or a standalone install; alternatively use **Run As → Maven build...** (explained below) which doesn't need a terminal.

### Running Maven without the terminal (pure Eclipse clicks)

1. Right-click `pom.xml` in **Package Explorer**
2. **Run As → Maven build...**
3. In **Goals**, type `test` (or `compile`)
4. Click **Run** — output appears in the **Console** view

To reuse it: **Run As → Maven build** (it remembers the last goal).

### Importing/opening this project correctly

This is an Eclipse project (`.project` + `.classpath` files exist):

1. **File → Open Projects from File System... → Directory** → pick `MobileServiceToTrainee`
2. If Eclipse asks "Maven project?", say **Yes** (it will convert and read `pom.xml`)
3. In **Package Explorer**, expand: `src/main/java` = your code, `target/` = build output & test reports

### Where everything lives in the Eclipse UI

| View | How to open | What you use it for |
|---|---|---|
| **Package Explorer** | `Alt+Shift+E`, Q | Navigate files |
| **Console** | `Alt+Shift+Q`, C | Program output + Maven output |
| **Problems** | `Alt+Shift+Q`, W | Compile errors — fix ALL red ✗ first |
| **Terminal** | `Alt+Shift+Q`, T | Type `mvn test` manually |
| **Javadoc** | hover over a method | Inline docs |

### Running the manual tester (main method)

1. Open `MobileServiceTester.java`
2. Uncomment lines inside `main()` (e.g., `registerRequest();`)
3. **Right-click in editor → Run As → Java Application**
4. See output in **Console**
5. **Ctrl+F11** = re-run instantly — your fastest manual loop

> ⚠️ Always check the **Problems** view is empty of errors before running. Red ✗ on a file = fix compile errors first; a single typo breaks everything downstream.

---

## P3.2 — Reading test failures (your fastest teacher)

### Where to find the reports

**Two places, same information:**

1. **Console** (after `mvn test`) — scroll up, failures are printed live
2. **Surefire text reports** — in `target/surefire-reports/*.txt`, one per test class. In Eclipse: `F5` refresh the project, then expand `target/surefire-reports/`

Also generated at project root: `OverallReport.json` (your scorecard — categories × passed/failed) and `DetailedReport.json` (per-test detail).

### Decoding the four failure types you'll see

**Type 1 — You returned `null`:**
```
AssertionFailedError: expected: <true> but was: <null>
```
→ Your method has `return null;` (stub) — it must return `true`/`false`. **This is the most common failure at the start.**

**Type 2 — You didn't throw:**
```
Expected com.infy.exception.MobileServiceException to be thrown, but nothing was thrown.
```
→ Input was invalid but your code accepted it silently — add/fix the `throw` in `validate()`.

**Type 3 — Wrong value:**
```
AssertionFailedError: expected: <10.0> but was: <null>
```
→ Your logic returns the wrong answer (or null). For `calculateEstimateCost`, these expected numbers *are* your spec.

**Type 4 — Missing method/field (structural):**
```
java.lang.NoSuchMethodException: com.infy.model.ServiceReport.getServiceFee()
```
→ A method name/type/constructor doesn't exist or is misspelled — reflection couldn't find it. Check spelling, capitalization, parameter types.

### The reading recipe (do this in order, always)

```
1. Read ONLY the first failure (the rest often cascade from it)
2. Note the test method name  → e.g. isValidContactNumber[3]
3. Note expected vs actual   → e.g. expected <false> actual <null>
4. Open the source file the stack trace points to
5. Fix ONE thing
6. Re-run (Ctrl+Shift+F11 or mvn test)
7. Repeat
```

### Anatomy of a stack trace (don't panic)

```
org.opentest4j.AssertionFailedError: expected: <true> but was: <null>
	at com.verification.logical.ValidatorVerification.isValidContactNumber(ValidatorVerification.java:156)
```
- **Line 1:** what went wrong (the message)
- **`at com.verification...`:** WHERE it happened — test file `ValidatorVerification.java` line 156
- The test file itself is compiled-only — you **cannot** open it, and you shouldn't need to: the message tells you everything
- Your own code appears in traces as `at com.infy...` — that's the file to fix

### The scorecard: OverallReport.json

```json
"Logical": {
  "Validator": { "Validator": [26, 0, 26] }   // [run, passed, failed]
}
```
→ `[26, 0, 26]` = 26 tests, 0 passed, 26 failed. Goal: middle number = first number. Refresh (`F5`) after each `mvn test` to see it update.

### Common beginner pitfalls

| Symptom | Cause | Fix |
|---|---|---|
| `mvn` output looks unchanged | Stale build | `mvn clean` then `mvn test` |
| Edited code, same failure | Not recompiled | `Ctrl+Shift+B`? No — just run Maven again; or Project → Clean... |
| Eclipse shows error, terminal doesn't | Eclipse hasn't refreshed | `F5` on project, check **Problems** view |
| `failIfNoTests` error | No `*Verification` test found | You (or a cleanup) moved/renamed verification files — restore them |
| Tests run but 0 failures AND 0 passes | Nothing implemented yet is fine; but if files are missing, see above | Verify `verification/` folder intact |

---

## P3.3 — JUnit 5 basics (reading, not writing)

You won't write tests, but the verification suite IS JUnit 5 — reading its vocabulary lets you predict what it wants.

### The 3 annotations/assertions that matter here

```java
@Test                                          // "this method is a test"
assertEquals(expected, actual);                 // values must be equal
assertThrows(MobileServiceException.class, () -> service.registerRequest(badInput));  // must throw
assertTrue(booleanCondition);                   // must be true
```

### How tests map to YOUR methods

Your `Validator` methods return `Boolean`. Tests wrap them like:

```java
assertEquals(true, validator.isValidBrand("TwoMinus"));    // your code must return true
assertEquals(false, validator.isValidBrand("twoMinus"));   // ...and false here
assertEquals(true, validator.isValidIMEINumber(1234567890123456L));
```

And for `validate()`:

```java
assertThrows(MobileServiceException.class, () -> validator.validate(invalidRequest));
```
→ This is why a silent `return` fails: **nothing was thrown**.

### Parameterized tests (the `[1] [2] [3]` numbers)

```
isValidContactNumber{Long, Boolean, String}[3]
```
That `[3]` = 3rd row of a test-data table (a `@ParameterizedTest`). One method, many inputs — which is why a single wrong pattern causes many failures at once. Fix the method, several failures disappear together.

### Mental model

```
Your method  ←asserts←  Test method (hidden, compiled-only)
     │
     └── returns value / throws exception / returns null (✗)
```

Three possible outcomes per test: **pass**, **fail with message** (your logic wrong), **error with exception** (your code crashed — e.g., NPE, missing method). Always identify which of the three you have before touching code.

### Mini practice (5 min, no project changes)

1. Open `target/surefire-reports/com.verification.logical.ValidatorVerification.txt` (`F5` first)
2. Count failures → should be 26 (matches OverallReport)
3. Find one `expected: <true> but was: <false>` → guess which input caused it before opening your code
4. Run `mvn test` after your next fix and watch that number drop

---

---

# Priority 4 — Depth (after tests pass)

Do **not** start here. Only after `mvn test` is (nearly) green.

## P4.1 — Log4j2 logging (print statements, but professional)

### What it is

`System.out.println` is for learners; real apps use a **logger**: it writes messages with timestamps, severity levels, and can be redirected to files. Your `pom.xml` already includes `log4j-api`, `log4j-core`, `log4j-jcl`.

### Concept clearing

| Level | Use for |
|---|---|
| `ERROR` | something failed (exception caught) |
| `WARN` | suspicious but survivable |
| `INFO` | "registerRequest called for id 1001" — normal milestones |
| `DEBUG` | step-by-step tracing while developing |

### How to use it (3 lines)

```java
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class MobileServiceImpl implements MobileService {
    private static final Logger logger = LogManager.getLogger(MobileServiceImpl.class);

    public ServiceRequest registerRequest(ServiceRequest service) throws MobileServiceException {
        logger.info("Registering request for brand: {}", service.getBrand());
        try {
            validator.validate(service);
            // ...
        } catch (MobileServiceException e) {
            logger.error("Validation failed: {}", e.getMessage());
            throw e;   // log AND re-throw — don't swallow
        }
    }
}
```

`{}` = placeholder (like `?` in SQL) — safer than string concatenation.

### Practice

1. Add `logger.info(...)` at the start of each `MobileServiceImpl` method
2. Run the tester — see formatted log lines in Console
3. Change one to `logger.error(...)` inside a catch block

### Q&A

**Q1. Logger vs System.out.println?**
A1. Logger has levels, timestamps, configurable destinations (console/file), and `{}` placeholders. `println` is fine for the tester's *user-facing* messages; use logger for *diagnostic* messages.

**Q2. `private static final Logger` — why static final?**
A2. One logger per class (`static`), never reassigned (`final`). Convention everywhere in Java.

**Q3. Do I NEED logging to pass?**
A3. Almost certainly not — but a `@Descriptive`/quality gate may reward clean code. Add it last, keep it light.

---

## P4.2 — PMD rules (the code-quality gate)

### What it is

**PMD** is a static analyzer: it reads your source and flags *bad style* even though the code compiles and tests pass. Your pom pins `pmd-java 6.23.0` and the suite includes a **PMDReport** test — so quality violations can cost you points.

### The rules you'll actually trip (beginner edition)

| Rule | Bad | Good |
|---|---|---|
| Avoid unused variables | `int x = 5;` (never used) | delete it |
| Avoid unused imports | `import java.util.ArrayList;` (unused) | delete it |
| Method complexity / too many statements | one giant `validate()` with 40 lines | small helper methods |
| Avoid literals / magic numbers | `if (n == 16)` scattered | `private static final int IMEI_LENGTH = 16;` |
| Naming conventions | `myVar`, `BRAND2` | `myVar` → `brand` style, camelCase |
| Missing `@Override` | implementing without it | add `@Override` |
| Empty catch blocks | `catch (Exception e) {}` | log or re-throw |

### How to check PMD in Eclipse

1. Right-click project → **Run As → PMD → Check Code**
2. Results appear in **Problems** view prefixed `PMD:`
3. Or after `mvn test`, look for `PMDReport` output in Console / `verification/` report files

### Practice

1. After tests go green, run PMD Check
2. Fix warnings in *your* files only (`com.infy.*`) — don't touch `verification/`
3. Re-run `mvn test` to confirm nothing broke

### Q&A

**Q1. PMD says "warning" — will tests fail anyway?**
A1. Depends on how the grading harness weights it — treat warnings as points you can lose. Fix cheap ones (unused imports/variables) for sure.

**Q2. Can PMD fail compilation?**
A2. No — PMD only *reports*; your code still compiles. That's why it's a separate gate.

**Q3. Why does it complain about code that works?**
A3. PMD checks *maintainability*, not correctness. "Works" and "clean" are different axes.

---

## P4.3 — Guava & Gson (know what they are; probably don't need them)

### What's in the pom and why

| Library | What it does | Do YOU need it? |
|---|---|---|
| **Guava** (Google) | Rich collections, caches, utilities beyond the JDK | **No** — `List`/`streams` are enough |
| **Gson** (Google) | Convert objects ↔ JSON text | **No** — no JSON in this assignment |
| **Mockito** | Create fake objects for unit tests | **No** — you don't write tests |
| **commons-lang3 / text / collections** | Apache utility grab-bag (`StringUtils`, etc.) | Optional — `StringUtils.isBlank(x)` is a nice alternative to null checks |

### Concept clearing (30 seconds each)

- **Gson:** `String json = new Gson().toJson(serviceRequest);` → `'{"brand":"Abc",...}'`, and `Gson.fromJson(json, ServiceRequest.class)` to parse back. Used in web APIs.
- **Guava:** `Lists.newArrayList(...)`, `Maps.newHashMap()`, immutable collections. Just fancier JDK collections.
- **Why are they in the pom if unused?** Template projects ship a standard library list. Unused dependencies = harmless.

### The one temptation to avoid

Don't import Guava/Gson "to look professional". **Use only what the task needs** — extra imports can even trip PMD's unused-import rule.

### Q&A

**Q1. Should I remove unused dependencies from pom.xml?**
A1. **No.** The verification harness may expect that pom. Leave it untouched.

**Q2. If the assignment ever asked for JSON, which would I use?**
A2. Gson: `new Gson().toJson(obj)` / `new Gson().fromJson(str, Class)`. Two lines, that's all you'd need.

**Q3. Is commons `StringUtils.isEmpty` better than `x == null || x.isEmpty()`?**
A3. Equivalent — but stick to plain Java in `Validator` unless told otherwise; fewer moving parts.

---

## P4.4 — `@Descriptive` Javadoc annotations (the checker reads your docs)

### What it is

Your verification suite includes `Descriptive.class`, `DescriptiveCheck.class`, `DescriptiveAnnotationNotFoundException.class` — strong signal: the grader expects **documented code**, not just working code. (Similar to an annotation like `@Descriptive` or standard Javadoc — check `DetailedReport.json` / Console output for the exact expectation.)

### What good documentation looks like here

```java
/**
 * Validates the IMEI number of the mobile service request.
 * The IMEI must be exactly 16 digits.
 *
 * @param iMEINumber the IMEI to validate
 * @return true if the IMEI is a 16-digit number, false otherwise
 */
public Boolean isValidIMEINumber(Long iMEINumber) {
    ...
}
```

Rules that keep PMD + doc checkers happy:
- Every public method gets a `/** ... */` block
- `@param` for each parameter, `@return` for return value
- Class-level doc on `ServiceReport`: `/** Report of a completed/registered mobile service. */`

### Practice

1. Add Javadoc to all methods you wrote in `Validator`, `MobileServiceImpl`, `ServiceReport`
2. Hover over the method in Eclipse — your text appears (Javadoc view / hover)
3. Re-run `mvn test` and check whether the Descriptive/PMD test results improve

### Q&A

**Q1. Why grade comments at all?**
A1. In real teams, code is read far more often than written — clear docs = cheaper maintenance. Many corporate training assessments weight this deliberately.

**Q2. `//` vs `/* */` vs `/** */`?**
A2. `//` = single-line note; `/* */` = block note; `/** */` = **Javadoc** — the only one tools recognize as API documentation.

**Q3. Can Javadoc be wrong?**
A3. Yes, and stale docs are worse than none — update the doc when you change the method.

---

## 🏁 Final acceptance sequence

```bash
1. F5 refresh project          → Problems view = 0 errors
2. mvn compile                 → BUILD SUCCESS
3. mvn test                    → read first failure (if any) → fix → repeat
4. Run As → Java Application   → tester prints real output (ID, status, date, table)
5. Run As → PMD Check          → fix warnings in com.infy.* files
6. Add Javadoc to your methods → re-run mvn test
7. OverallReport.json          → middle number == first number everywhere → DONE ✅
```
