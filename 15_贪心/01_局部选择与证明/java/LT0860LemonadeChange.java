package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 860 · 柠檬水找零 / Lemonade Change · Easy
 * 配套笔记  ../LT_0860_贪心_柠檬水找零.md
 * 优先用大面额找零以保留五元钞票。
 * 手算样例 1（参数列表 → 参考结果）  [[5,5,5,10,20]] → true
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #472
 * https://leetcode.cn/problems/lemonade-change/
 * 贪心 + 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0860.Lemonade%20Change/README.md
 */
public class LT0860LemonadeChange {
    public boolean lemonadeChange(int[] bills) {
        return new Method1.Solution().lemonadeChange(bills);
    }

    /**
     * 解法 1 · 贪心 + 模拟
     * 只有 $5$、 $10$、 $20$，找零必须用手头已有的钞票。 $n≤ 10^5$，应贪心：收 $20$ 时优先配一张 $10$ 加一张 $5$，否则三张 $5$。 维护 $5$ 与 $10$ 的张数，任一步 $5$ 变为负数即失败。无需保存整段交易历史。 我们从前往后遍历账单数组 $bills$，对于当前遍历到的账单： - 如果是 $5$ 美元，那么直接收下即可； - 如果是 $10$ 美元，那么需要找零 $5$ 美元； - 如果是 $20$ 美元，那么需要找零 $15$ 美元，此时有两种找零方式：找零 $1$ 张 $10$ 美元 + $1$ 张 $5$ 美元；找零 $3$ 张 $5$ 美元。我们优先用第一种找零方式，如果没有足够的 $10$ 美元，那么用第二种方式； - 如果发现 $5$ 美元的数量不够，直接返回 `false`。 遍历结束，说明我们没有遇到无法找零的情况，返回 `true` 即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为账单数组 bills 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0860.Lemonade%20Change/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean lemonadeChange(int[] bills) {
                int five = 0, ten = 0;
                for (int v : bills) {
                    switch (v) {
                        case 5: ++five; break;
                        case 10: {
                            ++ten;
                            --five;
                            break;
                        }
                        case 20: {
                            // 边界自测  令 ten 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                            if (ten > 0) {
                                --ten;
                                --five;
                            } else {
                                five -= 3;
                            }
                        }
                    }
                    if (five < 0) {
                        return false;
                    }
                }
                return true;
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_860.java
     */
    public static class Method2 {
        public static class Solution {
        public boolean lemonadeChange(int[] bills) {
            Map<Integer, Integer> map = new HashMap<>();
            for (int bill : bills) {
                if (bill == 5) {
                    // 1. 查 map 时，键 5 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    map.put(5, map.getOrDefault(5, 0) + 1);
                } else if (bill == 10) {
                    if (!map.containsKey(5)) {
                        return false;
                    } else {
                        map.put(5, map.get(5) - 1);
                        if (map.get(5) == 0) {
                            map.remove(5);
                        }
                        // 2. 查 map 时，键 10 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        map.put(10, map.getOrDefault(10, 0) + 1);
                    }
                } else {
                    if (!map.containsKey(5)) {
                        return false;
                    } else {
                        if (!map.containsKey(10)) {
                            if (!map.containsKey(5) || map.get(5) < 3) {
                                return false;
                            } else {
                                map.put(5, map.get(5) - 3);
                                if (map.get(5) == 0) {
                                    map.remove(5);
                                }
                            }
                        } else {
                            if (!map.containsKey(5)) {
                                return false;
                            } else {
                                map.put(5, map.get(5) - 1);
                                if (map.get(5) == 0) {
                                    map.remove(5);
                                }
                                map.put(10, map.get(10) - 1);
                                if (map.get(10) == 0) {
                                    map.remove(10);
                                }
                            }
                        }
                    }
                    // 3. 查 map 时，键 20 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    map.put(20, map.getOrDefault(20, 0) + 1);
                }
            }
            return true;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(860, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":860,\"name\":\"lemonadeChange\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,5,5,10,20]],\"expected\":true},{\"inputs\":[[5,5,10,10,20]],\"expected\":false},{\"inputs\":[[5,5,10,10,20]],\"expected\":false}]}";
}
