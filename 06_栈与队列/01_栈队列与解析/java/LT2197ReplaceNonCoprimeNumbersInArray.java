package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 2197 · 替换数组中的非互质数 / Replace Non-Coprime Numbers in Array · Hard
 * 配套笔记  ../LT_2197_栈与队列_替换数组中的非互质数.md
 * 手算样例 1（参数列表 → 参考结果）  [[6,4,3,2,7,6,2]] → [12,7,6]
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #1543
 * https://leetcode.cn/problems/replace-non-coprime-numbers-in-array/
 * 栈、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2197.Replace%20Non-Coprime%20Numbers%20in%20Array/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2197.%20Replace%20Non-Coprime%20Numbers%20in%20Array
 */
public class LT2197ReplaceNonCoprimeNumbersInArray {
    public List<Integer> replaceNonCoprimes(int[] nums) {
        return new Method1.Solution().replaceNonCoprimes(nums);
    }

    public List<Integer> replaceNonCoprimesV2(int[] nums) {
        return new Method2.Solution().replaceNonCoprimes(nums);
    }

    /**
     * 解法 1 · 栈
     * 相邻不互质则换成它们的 LCM，并继续与两侧合并，直到不能再合。三个数的合并与结合律无关，结果都是 LCM，因而可以只向左合。 栈顶与新来的数若不互质，就弹出并用 LCM 替换栈顶，循环直到互质或栈中不足两个。 每元素至多入出栈一次，中间 $\gcd$ 的代价为对数。
     * 时间复杂度 O(n log M)，空间复杂度 O(n)。其中 M 为数组中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2197.Replace%20Non-Coprime%20Numbers%20in%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> replaceNonCoprimes(int[] nums) {
                List<Integer> stk = new ArrayList<>();
                for (int x : nums) {
                    // 样例 1 中，观察本行执行后 stk 的变化（节选）  [6] → [6,4] → [12,3] → [12,2]。
                    stk.add(x);
                    while (stk.size() > 1) {
                        x = stk.get(stk.size() - 1);
                        int y = stk.get(stk.size() - 2);
                        int g = gcd(x, y);
                        if (g == 1) {
                            break;
                        }
                        stk.remove(stk.size() - 1);
                        stk.set(stk.size() - 1, (int) ((long) x * y / g));
                    }
                }
                return stk;
            }

            private int gcd(int a, int b) {
                if (b == 0) {
                    return a;
                }
                return gcd(b, a % b);
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(nlog 10^8)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2197.%20Replace%20Non-Coprime%20Numbers%20in%20Array
     */
    public static class Method2 {
        public static class Solution {
          public List<Integer> replaceNonCoprimes(int[] nums) {
            LinkedList<Integer> ans = new LinkedList<>();

            for (int num : nums) {
              while (!ans.isEmpty() && gcd(ans.getLast(), num) > 1)
                num = lcm(ans.removeLast(), num);
              ans.addLast(num);
            }

            return ans;
          }

          private int gcd(int a, int b) {
            return b == 0 ? a : gcd(b, a % b);
          }

          private int lcm(int a, int b) {
            return a * (b / gcd(a, b));
          }
        }
    }


    /**
     * 解法 3 · 递归
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2101_2200/s2197_replace_non_coprime_numbers_in_array/Solution.java
     */
    public static class Method3 {
        @SuppressWarnings("java:S2234")
        public static class Solution {
            public List<Integer> replaceNonCoprimes(int[] nums) {
                ArrayList<Integer> res = new ArrayList<>();
                int i = 1;
                res.add(nums[0]);
                // 1. 边界自测  令 i 恰好等于 nums.length，不会进入循环体。若改变比较符号，最小反例是什么？
                while (i < nums.length) {
                    int first = res.get(res.size() - 1);
                    // 2. 样例 1 中，观察本行执行后 second 的变化（节选）  4 → 3 → 2 → 7。
                    int second = nums[i];
                    int gcd = gcd(first, second);
                    if (gcd > 1) {
                        long lcm = ((long) first * (long) second) / gcd;
                        if (!res.isEmpty()) {
                            res.remove(res.size() - 1);
                        }
                        res.add((int) lcm);
                        recursivelyCheck(res);
                    } else {
                        res.add(second);
                    }
                    i++;
                }
                return res;
            }

            private int gcd(int a, int b) {
                if (a > b) {
                    return gcd(b, a);
                }
                if (b % a == 0) {
                    return a;
                }
                return gcd(b % a, a);
            }

            private void recursivelyCheck(ArrayList<Integer> list) {
                if (list.size() < 2) {
                    return;
                }
                int a = list.remove(list.size() - 1);
                int b = list.remove(list.size() - 1);
                int gcd = gcd(a, b);
                if (gcd > 1) {
                    long lcm = ((long) (a) * (long) (b)) / gcd;
                    list.add((int) lcm);
                    recursivelyCheck(list);
                } else {
                    list.add(b);
                    list.add(a);
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2197, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2197,\"name\":\"replaceNonCoprimes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[6,4,3,2,7,6,2]],\"expected\":[12,7,6]},{\"inputs\":[[2,2,1,1,3,3,3]],\"expected\":[2,1,1,3]}]}";
}
