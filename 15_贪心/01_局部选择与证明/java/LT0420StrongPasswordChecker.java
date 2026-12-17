package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 420 · 强密码检验器 / Strong Password Checker · Hard
 * 配套笔记  ../LT_0420_贪心_强密码检验器.md
 * 手算样例 1（参数列表 → 参考结果）  ["a"] → 5
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1104
 * https://leetcode.cn/problems/strong-password-checker/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0420.Strong%20Password%20Checker/README.md
 */
public class LT0420StrongPasswordChecker {
    public int strongPasswordChecker(String password) {
        return new Method1.Solution().strongPasswordChecker(password);
    }

    /**
     * 解法 1 · 按连续段、长度和字符类修正密码
     * 强密码同时约束长度、字符种类与连续三段。插入、删除、替换对三类缺口的收益不同，不能只算一种操作。 按长度分类： $n<6$ 时插入既补长度也补种类； $6≤ n≤ 20$ 时用替换拆开长度为 $3$ 的连续段，并与缺的种类取最大； $n>20$ 必须先删除，且优先删掉「长度 $\bmod 3=0$」的连续段，因为一次删除就能少一次替换。 分类讨论把互相耦合的三种操作拆开，使每种长度只处理当时真正必需的修改。
     * 固定字符种类，统计重复段并计算删除与替换。时间 O(n)，计数辅助 O(1)，若保存全部段长则为 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0420.Strong%20Password%20Checker/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int strongPasswordChecker(String password) {
                int types = countTypes(password);
                int n = password.length();
                // 边界自测  令 n 恰好等于 6，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (n < 6) {
                    return Math.max(6 - n, 3 - types);
                }
                char[] chars = password.toCharArray();
                if (n <= 20) {
                    int replace = 0;
                    int cnt = 0;
                    char prev = '~';
                    for (char curr : chars) {
                        if (curr == prev) {
                            ++cnt;
                        } else {
                            replace += cnt / 3;
                            cnt = 1;
                            prev = curr;
                        }
                    }
                    replace += cnt / 3;
                    return Math.max(replace, 3 - types);
                }
                int replace = 0, remove = n - 20;
                int remove2 = 0;
                int cnt = 0;
                char prev = '~';
                for (char curr : chars) {
                    if (curr == prev) {
                        ++cnt;
                    } else {
                        if (remove > 0 && cnt >= 3) {
                            if (cnt % 3 == 0) {
                                --remove;
                                --replace;
                            } else if (cnt % 3 == 1) {
                                ++remove2;
                            }
                        }
                        replace += cnt / 3;
                        cnt = 1;
                        prev = curr;
                    }
                }
                if (remove > 0 && cnt >= 3) {
                    if (cnt % 3 == 0) {
                        --remove;
                        --replace;
                    } else if (cnt % 3 == 1) {
                        ++remove2;
                    }
                }
                replace += cnt / 3;

                int use2 = Math.min(Math.min(replace, remove2), remove / 2);
                replace -= use2;
                remove -= use2 * 2;

                int use3 = Math.min(replace, remove / 3);
                replace -= use3;
                remove -= use3 * 3;
                return (n - 20) + Math.max(replace, 3 - types);
            }

            private int countTypes(String s) {
                int a = 0, b = 0, c = 0;
                for (char ch : s.toCharArray()) {
                    if (Character.isLowerCase(ch)) {
                        a = 1;
                    } else if (Character.isUpperCase(ch)) {
                        b = 1;
                    } else if (Character.isDigit(ch)) {
                        c = 1;
                    }
                }
                return a + b + c;
            }
        }
    }


    /**
     * 解法 2 · 省去递归调用的实现
     * 与首解相比，省去递归调用。 完整实现位于本题的 Java 文件。返回处 `return res` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0401_0500/s0420_strong_password_checker/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int strongPasswordChecker(String s) {
                int res = 0;
                int a1 = 1;
                int a2 = 1;
                int d = 1;
                char[] carr = s.toCharArray();
                int[] arr = new int[carr.length];
                int i1 = 0;
                while (i1 < arr.length) {
                    if (Character.isLowerCase(carr[i1])) {
                        a1 = 0;
                    }
                    if (Character.isUpperCase(carr[i1])) {
                        a2 = 0;
                    }
                    if (Character.isDigit(carr[i1])) {
                        d = 0;
                    }
                    int j = i1;
                    while (i1 < carr.length && carr[i1] == carr[j]) {
                        i1++;
                    }
                    arr[j] = i1 - j;
                }
                int totalMissing = (a1 + a2 + d);
                if (arr.length < 6) {
                    res += totalMissing + Math.max(0, 6 - (arr.length + totalMissing));
                } else {
                    int overLen = Math.max(arr.length - 20, 0);
                    int leftOver = 0;
                    // 本轮对 res 的贡献是 overLen。手推时保留累加前后的两个值，检查是否多算了一次。
                    res += overLen;
                    for (int k = 1; k < 3; k++) {
                        for (int i = 0; i < arr.length && overLen > 0; i++) {
                            if (arr[i] < 3 || arr[i] % 3 != (k - 1)) {
                                continue;
                            }
                            arr[i] -= Math.min(overLen, k);
                            overLen -= k;
                        }
                    }
                    for (int i = 0; i < arr.length; i++) {
                        if (arr[i] >= 3 && overLen > 0) {
                            int need = arr[i] - 2;
                            arr[i] -= overLen;
                            overLen -= need;
                        }
                        if (arr[i] >= 3) {
                            leftOver += arr[i] / 3;
                        }
                    }
                    res += Math.max(totalMissing, leftOver);
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(420, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":420,\"name\":\"strongPasswordChecker\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"a\"],\"expected\":5},{\"inputs\":[\"aA1\"],\"expected\":3},{\"inputs\":[\"1337C0d3\"],\"expected\":0}]}";
}
