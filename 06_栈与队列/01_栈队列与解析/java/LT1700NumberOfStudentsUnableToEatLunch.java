package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;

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
 * LeetCode 1700 · 无法吃午餐的学生数量 / Number of Students Unable to Eat Lunch · Easy
 * 配套笔记  ../LT_1700_栈与队列_无法吃午餐的学生数量.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,1,0,0],[0,1,0,1]] → 0
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #589
 * https://leetcode.cn/problems/number-of-students-unable-to-eat-lunch/
 * 计数、Queue、Iteration
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1700.Number%20of%20Students%20Unable%20to%20Eat%20Lunch/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-students-unable-to-eat-lunch.md
 */
public class LT1700NumberOfStudentsUnableToEatLunch {
    public int countStudents(int[] students, int[] sandwiches) {
        return new Method1.Solution().countStudents(students, sandwiches);
    }

    public int countStudentsV2(int[] students, int[] sandwiches) {
        return new Method2.Solution().countStudents(students, sandwiches);
    }

    public int countStudentsV3(int[] students, int[] sandwiches) {
        return new Method3.Solution().countStudents(students, sandwiches);
    }

    /**
     * 解法 1 · 计数
     * 若用队列模拟学生轮转，每次比较队首与栈顶，不匹配则把学生送到队尾，最坏情况下每人反复绕圈，实现冗长且依赖顺序。 注意到三明治顺序固定、学生可以任意调位：一旦栈顶种类在剩余学生中为零，后续三明治都无法被取走。因此只需统计两种喜好的人数，再按三明治顺序消耗计数。 当 $cnt[v]=0$ 时，剩余学生全部偏好另一种三明治，即 $cnt[v\oplus 1]$。线性扫完即可得到无法用餐的人数。 我们观察发现，学生位置可调整，而三明治位置不可调整。也就是说，若前面的三明治没被拿走，则往后的所有三明治也无法被拿走。 因此，我们先用计数器 $cnt$ 统计学生喜欢的三明治种类和对应的数量。 然后遍历三明治，若在 $cnt$ 中找不到喜欢此三明治的学生，说明后面的三明治也无法被拿走，返回当前剩余的学生数量。 遍历结束。，说明所有学生都有三明治吃，返回 $0$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为三明治数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1700.Number%20of%20Students%20Unable%20to%20Eat%20Lunch/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countStudents(int[] students, int[] sandwiches) {
                int[] cnt = new int[2];
                for (int v : students) {
                    ++cnt[v];
                }
                for (int v : sandwiches) {
                    if (cnt[v]-- == 0) {
                        return cnt[v ^ 1];
                    }
                }
                return 0;
            }
        }
    }

    /**
     * 解法 2 · Queue
     * We simulate the lunch process exactly as described. Students form a queue and take the top sandwich only if it matches their preference; otherwise, they go to the back of the queue. The process stops when the top sandwich cannot be taken by anyone remaining in the queue. A queue data structure naturally models students rotating until a match is found.
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-students-unable-to-eat-lunch.md
     */
    public static class Method2 {
        public static class Solution {
            public int countStudents(int[] students, int[] sandwiches) {
                int n = students.length;
                Queue<Integer> q = new LinkedList<>();
                for (int student : students) {
                    // 样例 1 中，观察本行执行后 q 的变化（节选）  [1] → [1,1] → [1,1,0] → [1,1,0,0]。
                    q.offer(student);
                }

                int res = n;
                for (int sandwich : sandwiches) {
                    int cnt = 0;
                    while (cnt < n && q.peek() != sandwich) {
                        q.offer(q.poll());
                        cnt++;
                    }
                    if (q.peek() == sandwich) {
                        q.poll();
                        res--;
                    } else {
                        break;
                    }
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 逐项维护状态
     * Instead of using a separate queue, we can simulate the rotation using a circular index on the original students array. When a student takes a sandwich, we mark their position as served (using `-1`). This avoids the overhead of queue operations while achieving the same behavior.
     * 时间: O(n ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-students-unable-to-eat-lunch.md
     */
    public static class Method3 {
        public static class Solution {
            public int countStudents(int[] students, int[] sandwiches) {
                int n = students.length;
                int idx = 0;

                int res = n;
                for (int sandwich : sandwiches) {
                    int cnt = 0;
                    while (cnt < n && students[idx] != sandwich) {
                        // 样例 1 中，观察本行执行后 idx 的变化（节选）  1 → 2 → 3 → 4。
                        idx++;
                        idx %= n;
                        cnt++;
                    }
                    if (students[idx] == sandwich) {
                        students[idx] = -1;
                        res--;
                    } else {
                        break;
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1700, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1700,\"name\":\"countStudents\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,1,0,0],[0,1,0,1]],\"expected\":0},{\"inputs\":[[1,1,1,0,0,1],[1,0,0,0,1,1]],\"expected\":3}]}";
}
