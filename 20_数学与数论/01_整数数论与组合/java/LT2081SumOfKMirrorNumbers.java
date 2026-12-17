package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;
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
 * LeetCode 2081 · k 镜像数字的和 / Sum of k-Mirror Numbers · Hard
 * 配套笔记  ../LT_2081_数学与数论_k_镜像数字的和.md
 * 手算样例 1（参数列表 → 参考结果）  [2,5] → 25
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1598
 * https://leetcode.cn/problems/sum-of-k-mirror-numbers/
 * 折半枚举 + 数学、前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2081.Sum%20of%20k-Mirror%20Numbers/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/268/d/2081.md
 */
public class LT2081SumOfKMirrorNumbers {
    public long kMirror(int k, int n) {
        return new Method1.Solution().kMirror(k, n);
    }

    public long kMirrorV2(int k, int n) {
        return new Method2.Solution().kMirror(k, n);
    }

    /**
     * 解法 1 · 折半枚举 + 数学
     * $n ≤ 30$，但 $k$ 镜像数随长度稀疏，不能从 $1$ 扫到很大。十进制回文可由前半段唯一确定，枚举量小得多。 按长度折半枚举前半，镜像生成十进制回文，再检验 $k$ 进制是否回文。凑满 $n$ 个后求和。
     * 时间复杂度主要取决于枚举的长度和前半部分的范围。由于 n 的最大值为 30，因此在实际操作中，枚举的次数是有限的。空间复杂度 O(1)，因为我们只使用了常数级别的额外空间。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2081.Sum%20of%20k-Mirror%20Numbers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long kMirror(int k, int n) {
                long ans = 0;
                for (int l = 1;; l++) {
                    int x = (int) Math.pow(10, (l - 1) / 2);
                    int y = (int) Math.pow(10, (l + 1) / 2);
                    for (int i = x; i < y; i++) {
                        long v = i;
                        int j = (l % 2 == 0) ? i : i / 10;
                        while (j > 0) {
                            // 1. v 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                            v = v * 10 + j % 10;
                            j /= 10;
                        }
                        if (check(v, k)) {
                            // 2. 本轮对 ans 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
                            ans += v;
                            n--;
                            if (n == 0) {
                                return ans;
                            }
                        }
                    }
                }
            }

            private boolean check(long x, int k) {
                List<Integer> s = new ArrayList<>();
                while (x > 0) {
                    // 3. 样例 1 中，观察本行执行后 s 的变化（节选）  [1] → [0] → [0,1] → [1]。
                    s.add((int) (x % k));
                    x /= k;
                }
                for (int i = 0, j = s.size() - 1; i < j; ++i, --j) {
                    if (!s.get(i).equals(s.get(j))) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 前缀和
     * 由于数据范围很小，可以直接把 $k$ 在 $[2,9]$，$n$ 在 $[1,30]$ 中的所有答案预处理出来，这一共有 $8· 30=240$ 个。 从小到大枚举回文数，构造方法如下： - 枚举 $base=10^0,10^1,10^2,…$ - 枚举回文数的左半边。 - 对于 $[base,10· base)$ 范围内的每个数，将除了末尾数位的其余部分反转，拼到原数字末尾，这样可以生成奇数长度回文数。例如 $base=10$，可以生成在 $[101,999]$ 中的所有回文数。 - 对于 $[base,10· base)$ 范围内的每个数，将所有数位反转，拼到原数字末尾，这样可以生成偶数长度回文数。例如 $base=10$，可以生成在 $[1001,9999]$ 中的所有回文数。 对每个回文数，判断其是否为 $k=2,3,\ldots,9$ 镜像数字。做法见 9. 回文数，我的题解。也可以转成字符串再判断。
     * 时间复杂度：O(1)。 空间复杂度：O(1)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/268/d/2081.md
     */
    public static class Method2 {
        public static class Solution {
            private static final int MAX_N = 30;
            private static final List<Long>[] ans = new ArrayList[10];
            private static boolean initialized = false;

            // 这样写比 static block 快
            private void init() {
                if (initialized) {
                    return;
                }
                initialized = true;

                Arrays.setAll(ans, i -> new ArrayList<>());
                for (int base = 1; ; base *= 10) {
                    // 生成奇数长度回文数，例如 base = 10，生成的范围是 101 ~ 999
                    for (int i = base; i < base * 10; i++) {
                        long x = i;
                        for (int t = i / 10; t > 0; t /= 10) {
                            // 1. x 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                            x = x * 10 + t % 10;
                        }
                        if (doPalindrome(x)) {
                            return;
                        }
                    }
                    // 生成偶数长度回文数，例如 base = 10，生成的范围是 1001 ~ 9999
                    for (int i = base; i < base * 10; i++) {
                        long x = i;
                        for (int t = i; t > 0; t /= 10) {
                            x = x * 10 + t % 10;
                        }
                        if (doPalindrome(x)) {
                            return;
                        }
                    }
                }
            }

            private boolean doPalindrome(long x) {
                boolean done = true;
                for (int k = 2; k < 10; k++) {
                    if (ans[k].size() < MAX_N && isKPalindrome(x, k)) {
                        ans[k].add(x);
                    }
                    if (ans[k].size() < MAX_N) {
                        done = false;
                    }
                }
                if (!done) {
                    return false;
                }

                for (int k = 2; k < 10; k++) {
                    // 原地求前缀和
                    List<Long> s = ans[k];
                    for (int i = 1; i < MAX_N; i++) {
                        s.set(i, s.get(i) + s.get(i - 1));
                    }
                }
                return true;
            }

            // 力扣 9. 回文数
            private boolean isKPalindrome(long x, int k) {
                if (x % k == 0) {
                    return false;
                }
                int rev = 0;
                while (rev < x / k) {
                    // 2. 样例 1 中，观察本行执行后 rev 的变化（节选）  1 → 1 → 1 → 2。
                    rev = rev * k + (int) (x % k);
                    x /= k;
                }
                return rev == x || rev == x / k;
            }

            public long kMirror(int k, int n) {
                init();
                return ans[k].get(n - 1);
            }
        }
    }


    /**
     * 解法 3 · 双指针、递归
     * 按状态计：若实际展开 S 个调用、所有调用合计枚举 E 个转移，则时间 O(S+E+C)，C 为容器操作、复制及字符串处理的总成本；调用深度 D，活跃表项及缓冲 M，辅助 O(D+M)。该补充实现未单独核实仅用输入长度表示的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2001_2100/s2081_sum_of_k_mirror_numbers/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public long kMirror(int k, int n) {
                List<Long> result = new ArrayList<>();
                int len = 1;
                while (result.size() < n) {
                    backtrack(result, new char[len++], k, n, 0);
                }
                long sum = 0;
                for (Long num : result) {
                    // 1. 本轮对 sum 的贡献是 num。手推时保留累加前后的两个值，检查是否多算了一次。
                    sum += num;
                }
                return sum;
            }

            private void backtrack(List<Long> result, char[] arr, int k, int n, int index) {
                if (result.size() == n) {
                    return;
                }
                if (index >= (arr.length + 1) / 2) {
                    // Number in base-10
                    Long number = Long.parseLong(String.valueOf(arr), k);

                    if (isPalindrome(number)) {
                        result.add(number);
                    }
                    return;
                }
                // Generate base-k palindrome number in arr.length without leading zeros
                for (char i = 0; i < k; i++) {
                    if (index == 0 && i == 0) {
                        // Leading zeros
                        continue;
                    }
                    char c = (char) (i + '0');
                    arr[index] = c;
                    arr[arr.length - 1 - index] = c;
                    backtrack(result, arr, k, n, index + 1);
                }
            }

            private boolean isPalindrome(Long number) {
                // 2. 样例 1 中，观察本行执行后 strNum 的变化（节选）  "1" → "3" → "5" → "7"。
                String strNum = String.valueOf(number);
                int left = 0;
                // 3. right 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int right = strNum.length() - 1;
                while (left < right) {
                    if (strNum.charAt(left) == strNum.charAt(right)) {
                        left++;
                        right--;
                    } else {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2081, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2081,\"name\":\"kMirror\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,5],\"expected\":25},{\"inputs\":[3,7],\"expected\":499},{\"inputs\":[7,17],\"expected\":20379000}]}";
}
