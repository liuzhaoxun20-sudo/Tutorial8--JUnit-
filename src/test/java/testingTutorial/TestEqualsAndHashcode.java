package testingTutorial;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;

public class TestEqualsAndHashcode {

    /**
     * Lecturer 中 hashCode 使用 (id + firstName + name)
     * equals 使用 (id + firstName)
     *
     * name 字段未参与 equals，却参与 hashCode
     * → 可以找到 equals=true 但 hashCode 不同的例子
     *
     * 这个测试应该 FAIL（红色）
     */
    @Test
    void lecturerHashcodeContractIsBroken() {
        // same id + same firstName → equals returns true
        Lecturer l1 = new Lecturer(1, "Alice", "Smith");
        Lecturer l2 = new Lecturer(1, "Alice", "Brown"); // name 不同

        // 前提：两个对象 equals 必须为 true
        assumeTrue(l1.equals(l2), "equals 前提不成立");

        // 按契约这里应该相等 → 但实际不相等 → 测试 FAIL（符合题目要求）
        assertEquals(l1.hashCode(), l2.hashCode(),
                "equals 相等的对象必须具有相同的 hashCode（Lecturer 违反此契约）");
    }

    /**
     * Student 使用 id + firstName + name 三个字段同时用于 equals 和 hashCode
     * → 合法实现
     *
     * 这个测试应该 PASS（绿色）
     */
    @Test
    void studentHashcodeContractHolds() {
        Student s1 = new Student(2, "Bob", "Miller");
        Student s2 = new Student(2, "Bob", "Miller");

        assumeTrue(s1.equals(s2));

        assertEquals(s1.hashCode(), s2.hashCode(),
                "Student 实现是正确的：equals 相等时 hashCode 也必须相等");
    }
}
