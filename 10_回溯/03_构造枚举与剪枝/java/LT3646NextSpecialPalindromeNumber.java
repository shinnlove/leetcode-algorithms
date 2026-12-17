package com.shinnlove.springall.algorithm.leetcode.backtracking_10.search;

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
 * LeetCode 3646 · 下一个特殊回文数 / Next Special Palindrome Number · Hard
 * 配套笔记  ../LT_3646_回溯_下一个特殊回文数.md
 * 手算样例 1（参数列表 → 参考结果）  [2] → 22
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #1995
 * https://leetcode.cn/problems/next-special-palindrome-number/
 * 合法数字集合与半边排列、枚举全排列、倒序贪心 + 0-1 背包
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/next-special-palindrome-number.cpp
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/462/d/README.md
 */
public class LT3646NextSpecialPalindromeNumber {
    public long specialPalindrome(long n) {
        return new Method1.Solution().specialPalindrome(n);
    }

    public long specialPalindromeV2(long num) {
        return new Method2.Solution().specialPalindrome(num);
    }

    public long specialPalindromeV3(long num) {
        return new Method3.Solution().specialPalindrome(num);
    }

    /**
     * 解法 1 · 合法数字集合与半边排列
     * 选定出现的数字集合后，每个数字 d 恰好出现 d 次。至多一个奇数计数可放中心，只枚举左半边的多重排列并镜像。
     * 枚举 2⁹ 个数字集合并生成 P 个可行半边排列。设 L≤16，Java 单次 O(2⁹·9 + PL)，栈 O(L)。Python/C++ 预处理 O(PL + P log P)，查询 O(log P)，表 O(P)。
     * 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/next-special-palindrome-number.cpp
     */
    public static class Method1 {
        public static class Solution {
            private long best;private long lower;
            public long specialPalindrome(long n){lower=n;best=Long.MAX_VALUE;
                for(int mask=1;mask<512;mask++){int[] count=new int[10];int odd=0,mid=0,len=0;
                    for(int d=1;d<=9;d++)if((mask&(1<<(d-1)))!=0){len+=d;count[d]=d/2;if((d&1)!=0){odd++;mid=d;}}
                    if(odd<=1&&len<=16)gen(count,len/2,mid,0);
                }return best;
            }
            private void gen(int[] c,int left,int mid,long half){if(left==0){long v=mid==0?half:half*10+mid;
                for(long r=half;r>0;r/=10)v=v*10+r%10;if(v>lower&&v<best)best=v;return;}
                for(int d=1;d<=9;d++)if(c[d]>0){c[d]--;gen(c,left-1,mid,half*10+d);c[d]++;}
            }
        }
    }

    /**
     * 解法 2 · 枚举全排列
     * 由于 $0$ 出现 $0$ 次，不算，所以回文数由 $1$ 到 $9$ 中的数字组成。 如果回文数包含奇数，那么奇数出现奇数次，必须在回文中心放一个奇数。如果有多个奇数，无法对称放置，所以至多有一个奇数。 所以回文数由 $\{2,4,6,8\}$ 加上至多一个奇数组成，有 $2^4· 6 - 1 = 95$ 种非空组合。其中 $6$ 表示从 $5$ 种奇数中选一个，或者不选奇数。这就很少了，考虑暴力枚举。 枚举集合 $\{1,2,3,\dots,9\}$ 的至多包含一个奇数的非空子集。 对于每个子集，枚举回文数左半边的所有排列。比如子集 $\{2,3,4\}$ 生成的最小回文数是 $234434432$，保留左半边（奇数长度不含回文中心）的序列是 $[2,3,4,4]$。枚举这个序列的 47. 全排列 II，就枚举了子集 $\{2,3,4\}$ 生成的所有回文数。
     * 时间复杂度：O(K· (m/2)!· m)，其中 K=10，m=log n。至多有 K 个子集，能生成长度恰好为 m 的回文串。每个子集需要 O((m/2)!) 的时间枚举排列。对于长度等于 m+1 的子集，算出最小的回文数后，就立刻结束了。最后，对于每个回文数，需要 O(m) 的时间计算（反转左半）。注：如果在回溯过程中同时计算反转后的结果，可以把 O(m) 优化为 O(1)。 空间复杂度：O(m)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/462/d/README.md
     */
    public static class Method2 {
        public static class Solution {
            private static final int ODD_MASK = 0x155;
            private static final int D = 9;

            private static final int[] size = new int[1 << D];

            static {
                // 预处理 size 数组，详细解释见视频讲解
                for (int mask = 1; mask < (1 << D); mask++) {
                    int t = mask & ODD_MASK;
                    if ((t & (t - 1)) > 0) { // 至少有两个奇数
                        continue;
                    }
                    for (int i = 0; i < D; i++) {
                        if ((mask >> i & 1) != 0) {
                            size[mask] += i + 1;
                        }
                    }
                }
            }

            public long specialPalindrome(long num) {
                int targetSize = String.valueOf(num).length();
                for (int mask = 1; mask < (1 << D); mask++) {
                    // 1. 样例 1 中，观察本行执行后 sz 的变化（节选）  1 → 2 → 3 → 3。
                    int sz = size[mask];
                    if (sz != targetSize && sz != targetSize + 1) {
                        continue;
                    }

                    // 构造排列 perm
                    int[] perm = new int[sz / 2];
                    int idx = 0;
                    int odd = 0;
                    for (int x = 1; x <= D; x++) {
                        if ((mask >> (x - 1) & 1) > 0) {
                            for (int k = 0; k < x / 2; k++) {
                                perm[idx++] = x;
                            }
                            if (x % 2 != 0) {
                                odd = x;
                            }
                        }
                    }

                    boolean[] onPath = new boolean[perm.length];
                    // 枚举 perm 的所有排列，生成对应的回文数
                    dfs(0, 0, onPath, perm, odd, num);
                }
                return ans;
            }

            private long ans = Long.MAX_VALUE;

            // i 表示当前要填 perm 的第几个数，res 表示回文数的左半边
            private boolean dfs(int i, long res, boolean[] onPath, int[] perm, int odd, long num) {
                if (i == perm.length) {
                    long v = res;
                    // 2. 边界自测  令 odd 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (odd > 0) {
                        res = res * 10 + odd;
                    }
                    // 反转 x 的左半，拼在 x 后面
                    while (v > 0) {
                        res = res * 10 + v % 10;
                        v /= 10;
                    }
                    if (res >= ans) { // 最优性剪枝：答案不可能变小
                        return true;
                    }
                    if (res > num) { // 满足要求
                        ans = res;
                        return true;
                    }
                    return false;
                }

                // 见 47. 全排列 II
                for (int j = 0; j < perm.length; j++) {
                    if (onPath[j] || (j > 0 && perm[j] == perm[j - 1] && !onPath[j - 1])) {
                        continue;
                    }
                    onPath[j] = true;
                    if (dfs(i + 1, res * 10 + perm[j], onPath, perm, odd, num)) {
                        return true;
                    }
                    onPath[j] = false;
                }
                return false;
            }
        }
    }

    /**
     * 解法 3 · 倒序贪心 + 0-1 背包
     * 不计入预处理的时间和空间。 - 时间复杂度：$O(log N)$，其中 $N=2296$。 - 空间复杂度：$O(1)$。 做法同 2048. 下一个更大的数值平衡数，我的题解。那题是从最右边开始遍历，本题是从中间开始往左遍历。 当字符串是奇数长度时，可以枚举正中间填的数字，这样逻辑就和 2048 题一样了。
     * 时间复杂度：O(D^3log^2 n)，其中 D=10，log n 是 n 的十进制长度。枚举 O(Dlog n) 种把 s[i] 增大的情况，枚举 O(D) 种修改正中间数字的情况，每次需要 O(Dlog n) 的时间计算 0-1 背包。 空间复杂度：O(Dlog n)。0-1 背包需要的空间。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/462/d/README.md
     */
    public static class Method3 {
        public static class Solution {
            private static final int MX = 10;

            public long specialPalindrome(long num) {
                // 1. 样例 1 中，观察本行执行后 numS 的变化（节选）  "2" → "10"。
                String numS = String.valueOf(num);
                char[] s = numS.toCharArray();
                int m = s.length;
                int mid = (m - 1) / 2;

                int[] cnt = new int[MX];
                for (int i = 0; i <= mid; i++) {
                    cnt[s[i] - '0'] += 2;
                }

                // 首先，单独处理中间位置
                StringBuilder tmp = new StringBuilder(numS.substring(0, m / 2)).reverse();
                long pal = Long.parseLong(numS.substring(0, mid + 1) + tmp);
                if (m % 2 == 0) {
                    // 不修改
                    if (pal > num && isValid(cnt)) {
                        return pal;
                    }
                } else {
                    // 修改正中间
                    cnt[s[mid] - '0'] -= 2;
                    for (int j = s[mid] - '0'; j < MX; j++) {
                        cnt[j]++;
                        if (pal > num && isValid(cnt)) {
                            return pal;
                        }
                        cnt[j]--;
                        pal += (long) Math.pow(10, m / 2);
                    }
                }

                // 从右往左尝试
                for (int i = m / 2 - 1; i >= 0; i--) {
                    cnt[s[i] - '0'] -= 2; // 撤销

                    // 增大 s[i] 为 j
                    for (int j = s[i] - '0' + 1; j < MX; j++) {
                        cnt[j] += 2;
                        if (m % 2 == 0) {
                            long ans = solve(i, j, 0, s, cnt);
                            if (ans != -1) {
                                return ans;
                            }
                        } else {
                            long ans = Long.MAX_VALUE;
                            // 枚举正中间填 d
                            for (int d = 1; d < MX; d += 2) {
                                cnt[d]++;
                                long res = solve(i, j, d, s, cnt);
                                if (res != -1) {
                                    // 2. ans 是滚动维护的历史最小值。新候选 res 不能改进时保留原值。
                                    ans = Math.min(ans, res);
                                }
                                cnt[d]--;
                            }
                            if (ans != Long.MAX_VALUE) {
                                return ans;
                            }
                        }
                        cnt[j] -= 2;
                    }
                }

                // 没找到，返回长为 m+1 的最小回文数
                return specialPalindrome((long) Math.pow(10, m));
            }

            private boolean isValid(int[] cnt) {
                for (int i = 0; i < cnt.length; i++) {
                    if (cnt[i] > 0 && cnt[i] != i) {
                        return false;
                    }
                }
                return true;
            }

            // 下标 i 填 j，正中间填 midD（如果 m 是偶数则 midD 是 0）
            private long solve(int i, int j, int midD, char[] s, int[] cnt) {
                int m = s.length;
                // 中间 [i+1, m-2-i] 需要补满 0 < cnt[k] < k 的数字 k，然后左半剩余数位可以随便填
                int free = m / 2 - 1 - i; // 统计左半（不含正中间）可以随便填的数位个数
                int odd = 0;
                for (int k = 0; k < MX; k++) {
                    int c = cnt[k];
                    if (k < c) { // 不合法
                        free = -1;
                        break;
                    }
                    if (c > 0) {
                        odd += k % 2;
                        free -= (k - c) / 2;
                    }
                }
                if (free < 0 || odd > m % 2) {
                    return -1;
                }

                // 对于可以随便填的数位，计算字典序最小的填法
                List<Integer> a = new ArrayList<>();
                for (int k = 2; k < MX; k += 2) {
                    if (cnt[k] == 0) {
                        a.add(k / 2); // 左半需要填 k/2 个数
                    }
                }
                List<Integer> missing = zeroOneKnapsack(a, free);
                if (missing == null) {
                    return -1;
                }

                for (int v : missing) {
                    cnt[v * 2] = -v * 2; // 用负数表示可以随便填的数
                }

                StringBuilder t = new StringBuilder();
                for (int k = 0; k < i; k++) {
                    t.append(s[k]);
                }
                t.append((char) ('0' + j));

                for (int k = 0; k < MX; k++) {
                    int c = cnt[k];
                    if (c > 0) {
                        c = k - c;
                    } else {
                        c = -c;
                        cnt[k] = 0; // 还原
                    }
                    t.repeat('0' + k, c / 2); // 只考虑左半
                }

                StringBuilder right = new StringBuilder(t).reverse();
                if (midD > 0) {
                    t.append((char) ('0' + midD));
                }
                t.append(right);

                return Long.parseLong(t.toString());
            }

            // 从 a 中选一个字典序最小的、元素和等于 target 的子序列
            // a 已经从小到大排序
            // 无解返回 null
            private List<Integer> zeroOneKnapsack(List<Integer> a, int target) {
                int n = a.size();
                boolean[][] f = new boolean[n + 1][target + 1];
                f[n][0] = true;

                // 倒着 DP，这样后面可以正着（从小到大）选
                for (int i = n - 1; i >= 0; i--) {
                    int v = a.get(i);
                    for (int j = 0; j <= target; j++) {
                        if (j < v) {
                            f[i][j] = f[i + 1][j];
                        } else {
                            f[i][j] = f[i + 1][j] || f[i + 1][j - v];
                        }
                    }
                }

                if (!f[0][target]) {
                    return null;
                }

                List<Integer> ans = new ArrayList<>();
                int j = target;
                for (int i = 0; i < n; i++) {
                    int v = a.get(i);
                    if (j >= v && f[i + 1][j - v]) {
                        ans.add(v);
                        j -= v;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3646, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3646,\"name\":\"specialPalindrome\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2],\"expected\":22},{\"inputs\":[33],\"expected\":212}]}";
}
