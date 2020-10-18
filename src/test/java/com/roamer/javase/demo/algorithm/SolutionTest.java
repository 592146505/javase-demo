package com.roamer.javase.demo.algorithm;

import org.junit.jupiter.api.Test;

import static com.roamer.javase.demo.algorithm.Solution.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author roamer
 * @version v1.0
 * @date 2019/9/23 14:15
 */
class SolutionTest {


    @Test
    void twoSum() {
        int[] result = Solution.twoSum(new int[]{2, 7, 11, 15}, 9);
        assertArrayEquals(new int[]{0, 1}, result);
        int[] result1 = Solution.twoSum(new int[]{2, 7, 11, 15}, 17);
        assertArrayEquals(new int[]{0, 3}, result1);
    }

    @Test
    void twoSum1() {
        int[] result = Solution.twoSum1(new int[]{2, 7, 11, 15}, 18);
        assertArrayEquals(new int[]{1, 2}, result);
        int[] result1 = Solution.twoSum1(new int[]{0, 4, 3, 0}, 0);
        assertArrayEquals(new int[]{0, 3}, result1);
    }

    @Test
    void addTwoNumbers() {
        ListNode l1 = new ListNode(1);
        ListNode l2 = new ListNode(9);
        l2.addNext(9);
        ListNode result = Solution.addTwoNumbers(l1, l2);
        assertEquals(result.val, 0);
        assertEquals((result = result.next).val, 0);
        assertEquals(result.next.val, 1);
    }

    @Test
    void lengthOfLongestSubstring() {
        assertEquals(2, Solution.lengthOfLongestSubstring("abba"));
    }

    @Test
    void lengthOfLongestSubstring1() {
        assertEquals(6, Solution.lengthOfLongestSubstring1("abbaweasdb"));
    }

    @Test
    void lengthOfLongestSubstring2() {
        assertEquals(6, Solution.lengthOfLongestSubstring2("abbaweasdb"));
    }

    @Test
    void reverse() {
        assertEquals(-3621, Solution.reverse(-12630));
        ;
    }

    @Test
    void r() {
        assertTrue("-1234".matches("-?[1-9]\\d*|0"));
    }
}