# Tutorial8_Testing
This project is used for Tutorial 8 in course 159.251.
1. Overview

This project is part of 159.251 Software Design and Construction at Massey University.
The goal of the tutorial is to practice writing JUnit5 test cases that:

intentionally fail to expose incorrect implementations,

successfully pass to confirm correct behavior,

verify contracts such as equals/hashCode,

analyze differences between HashMap and IdentityHashMap,

and examine the behavior of Collections.unmodifiableList.

All tests are written in JUnit 5 and organized under src/test/java/testingTutorial.

2. Project Structure
   src/
   ├── main/
   │    └── java/
   │         └── testingTutorial/
   │             ├── Lecturer.java
   │             └── Student.java
   └── test/
   └── java/
   └── testingTutorial/
   ├── TestEqualsAndHashcode.java
   ├── TestMaps.java
   └── TestUnmodifiableLists.java


Maven is used to manage dependencies and run test cases.

3. Requirements
   Software

Java 11

Maven 3.x

JUnit Jupiter 5.x (configured in pom.xml)

Dependencies

The following testing dependency is required (already included):

<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.10.0</version>
    <scope>test</scope>
</dependency>

4. Test Descriptions
### 4.1 TestEqualsAndHashcode.java
✔ Purpose:

To verify the correctness of the equals/hashCode contract in:

Lecturer.java — incorrect implementation

Student.java — correct implementation

✔ Results:
Class	Expected Outcome	Explanation
Lecturer	❌ FAIL	equals() uses only (id, firstName), but hashCode() also uses name. Contract broken.
Student	✅ PASS	Both equals() and hashCode() use the same fields; contract holds.
✔ What this test demonstrates:

How to construct a failing test intentionally to expose a flaw.

How assumptions (assumeTrue) are used to ensure valid preconditions.

4.2 TestMaps.java
✔ Purpose:

To compare behavior between:

HashMap — respects equals()

IdentityHashMap — uses reference equality (==)

✔ Results:
Map Type	Expected Result	Reason
IdentityHashMap	❌ FAIL	Two equal Strings with different references cannot retrieve each other’s values.
HashMap	✅ PASS	Equal keys (via equals()) retrieve the same values.
✔ What this test demonstrates:

IdentityHashMap intentionally violates the general Map contract.

Why it should be used only in rare cases requiring identity comparison.

4.3 TestUnmodifiableLists.java
✔ Purpose:

To examine the behavior of Collections.unmodifiableList.

✔ Results:
Test Case	Expected	Explanation
add() throws exception	✅ PASS	Modifying the list is not allowed.
iteration allowed	✅ PASS	The list remains iterable.
✔ What this test demonstrates:

The difference between modification methods vs read-only access.

How to use assertThrows and assertDoesNotThrow.

5. How to Run Tests
   Using Maven:
   mvn test

In IntelliJ IDEA:

Right-click the test folder → Run 'All Tests'

6. Summary of Outcomes
   Test File	Passing	Failing	Notes
   TestEqualsAndHashcode	1	1	Lecturer fails intentionally
   TestMaps	1	1	IdentityHashMap fails intentionally
   TestUnmodifiableLists	2	0	Correct behavior

The failing tests are expected and demonstrate understanding of:

Contract violations

API behavior differences

Proper use of JUnit assertions

7. Conclusion

This tutorial demonstrates key unit testing concepts:

Writing failing tests to expose incorrect implementations.

Verifying contract correctness (equals/hashCode).

Understanding Map behaviors and collection immutability.

Using assumptions, assertions, and exception testing.

The project satisfies all learning objectives and produces expected test outcomes.