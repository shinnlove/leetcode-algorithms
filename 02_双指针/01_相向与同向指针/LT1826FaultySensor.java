package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 1826 · 有缺陷的传感器 / Faulty Sensor · Easy
 * 02_双指针 / 01_相向与同向指针 · 全局 #1901
 * https://leetcode.cn/problems/faulty-sensor/
 * 遍历、双指针、双指针 (单次扫描)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1826.Faulty%20Sensor/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/faulty-sensor.md
 */
public class LT1826FaultySensor {
    public int badSensor(int[] sensor1, int[] sensor2) {
        return new Method1.Solution().badSensor(sensor1, sensor2);
    }

    public int badSensorV2(int[] sensor1, int[] sensor2) {
        return new Method2.Solution().badSensor(sensor1, sensor2);
    }

    public int badSensorV3(int[] sensor1, int[] sensor2) {
        return new Method3.Solution().badSensor(sensor1, sensor2);
    }

    /**
     * 解法 1 · 遍历
     * 一个传感器会丢掉某个值并把后续数据前移，另一个保持正确。需要判断哪一个损坏，或无法区分。两数组只在错位后不同，暴力对齐所有丢弃位置为 $O(n^2)$，而 $n$ 虽不大，结构上只需一次错位比较。 先找到第一个不同下标 $i$，此后把 $sensor1[i+1:]$ 与 $sensor2[i:]$、以及反过来的一对比较。哪一侧无法对齐，即对应传感器丢失了数据；两边都能对齐则无法判定。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1826.Faulty%20Sensor/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int badSensor(int[] sensor1, int[] sensor2) {
                int i = 0;
                int n = sensor1.length;
                for (; i < n - 1 && sensor1[i] == sensor2[i]; ++i) {
                }
                for (; i < n - 1; ++i) {
                    if (sensor1[i + 1] != sensor2[i]) {
                        return 1;
                    }
                    if (sensor1[i] != sensor2[i + 1]) {
                        return 2;
                    }
                }
                return -1;
            }
        }
    }

    /**
     * 解法 2 · 双指针
     * 完整实现位于本题的 Java 文件。返回处 `return one ? 1 : 2` 给出了这一版最终取值的位置。
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/faulty-sensor.md
     */
    public static class Method2 {
        public static class Solution {
            public int badSensor(int[] sensor1, int[] sensor2) {
                int n = sensor1.length;
                int i = 0;
                while (i < n && sensor1[i] == sensor2[i]) {
                    i++;
                }

                boolean one = true, two = true;
                for (int j = i; j < n - 1; j++) {
                    if (sensor1[j] != sensor2[j + 1]) {
                        one = false;
                    }
                    if (sensor2[j] != sensor1[j + 1]) {
                        two = false;
                    }
                }

                if (one == two) {
                    return -1;
                }
                return one ? 1 : 2;
            }
        }
    }

    /**
     * 解法 3 · 双指针 (单次扫描)
     * 完整实现位于本题的 Java 文件。返回处 `return sensor1[i] == sensor2[i + 1] ? 1 : 2` 给出了这一版最终取值的位置。
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/faulty-sensor.md
     */
    public static class Method3 {
        public static class Solution {
            public int badSensor(int[] sensor1, int[] sensor2) {
                int n = sensor1.length;
                int i = 0;
                while (i < n && sensor1[i] == sensor2[i]) {
                    i++;
                }
                while (i + 1 < n && sensor1[i] == sensor2[i + 1] && sensor1[i + 1] == sensor2[i]) {
                    i++;
                }

                if (i >= n - 1) {
                    return -1;
                }
                return sensor1[i] == sensor2[i + 1] ? 1 : 2;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1826, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1826,\"name\":\"badSensor\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,4,5],[2,1,3,4]],\"expected\":1},{\"inputs\":[[2,2,2,2,2],[2,2,2,2,5]],\"expected\":-1},{\"inputs\":[[2,3,2,2,3,2],[2,3,2,3,2,7]],\"expected\":2}]}";
}
