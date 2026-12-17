package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;
import java.util.Deque;
import java.util.ArrayDeque;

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
 * LeetCode 2211 · 统计道路上的碰撞次数 / Count Collisions on a Road · Medium
 * 配套笔记  ../LT_2211_栈与队列_统计道路上的碰撞次数.md
 * 手算样例 1（参数列表 → 参考结果）  ["RLRSLL"] → 5
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #1862
 * https://leetcode.cn/problems/count-collisions-on-a-road/
 * 脑筋急转弯
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2211.Count%20Collisions%20on%20a%20Road/README.md
 */
public class LT2211CountCollisionsOnARoad {
    public int countCollisions(String directions) {
        return new Method1.Solution().countCollisions(directions);
    }

    /**
     * 解法 1 · 脑筋急转弯
     * 相向而行记 $2$ 次碰撞，与静止车相撞记 $1$ 次，最终所有会相遇的车都停下。 $n ≤ 10^5$，不宜逐步模拟每对碰撞。 前缀中一直向左开的车左边没有障碍，后缀中一直向右开的车右边没有障碍，这两段永远不会撞上。去掉它们之后，中间剩下的每个非静止车最终都会停下来，各贡献 $1$。 因此先剥去前缀 $L$ 与后缀 $R$，再统计剩余串中非 $S$ 的个数。
     * 时间复杂度 O(n)，空间复杂度 O(n) 或 O(1)。其中 n 是字符串 directions 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2211.Count%20Collisions%20on%20a%20Road/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countCollisions(String directions) {
                char[] s = directions.toCharArray();
                int n = s.length;
                int l = 0, r = n - 1;
                while (l < n && s[l] == 'L') {
                    ++l;
                }
                while (r >= 0 && s[r] == 'R') {
                    --r;
                }
                int ans = r - l + 1;
                for (int i = l; i <= r; ++i) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  6 → 6 → 6 → 5。
                    ans -= s[i] == 'S' ? 1 : 0;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 单调栈
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2201_2300/s2211_count_collisions_on_a_road/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int countCollisions(String directions) {
                if (directions == null || directions.length() == 1) {
                    return 0;
                }
                Deque<Character> stack = new ArrayDeque<>();
                char[] direction = directions.toCharArray();
                char prevc = '0';
                int collision = 0;
                for (int i = 0; i < direction.length; i++) {
                    if (direction[i] == 'R') {
                        stack.push(direction[i]);
                    } else {
                        if ((direction[i] == 'S' && prevc == 'R')) {
                            if (!stack.isEmpty()) {
                                stack.pop();
                            }
                            collision += 1;
                            direction[i] = 'S';
                            // 1. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                            while (!stack.isEmpty()) {
                                collision++;
                                stack.pop();
                            }
                        }
                        if ((direction[i] == 'L' && prevc == 'R')) {
                            stack.pop();
                            collision += 2;
                            direction[i] = 'S';
                            while (!stack.isEmpty()) {
                                collision++;
                                stack.pop();
                            }
                        }
                        if (direction[i] == 'L' && prevc == 'S') {
                            collision++;
                            direction[i] = 'S';
                        }
                    }
                    // 2. 样例 1 中，观察本行执行后 prevc 的变化（节选）  R → S → R → S。
                    prevc = direction[i];
                }
                return collision;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2211, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2211,\"name\":\"countCollisions\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"RLRSLL\"],\"expected\":5},{\"inputs\":[\"LLRR\"],\"expected\":0}]}";
}
