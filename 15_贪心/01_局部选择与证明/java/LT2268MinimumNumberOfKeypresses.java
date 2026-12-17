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
 * LeetCode 2268 · 最少按键次数 / Minimum Number of Keypresses · Medium
 * 配套笔记  ../LT_2268_贪心_最少按键次数.md
 * 手算样例 1（参数列表 → 参考结果）  ["apple"] → 5
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1719
 * https://leetcode.cn/problems/minimum-number-of-keypresses/
 * 计数 + 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2268.Minimum%20Number%20of%20Keypresses/README.md
 */
public class LT2268MinimumNumberOfKeypresses {
    public int minimumKeypresses(String s) {
        return new Method1.Solution().minimumKeypresses(s);
    }

    /**
     * 解法 1 · 计数 + 贪心
     * 九个按键，每个最多映射三个字母，按键次数等于该字母在映射中的位置。 $|s| ≤ 10^5$，应让出现次数多的字母占用靠前的键位。 统计频率后从大到小排列：前 $9$ 个字母各按 $1$ 次，接下来 $9$ 个按 $2$ 次，以此类推。第 $i$ 个频率乘当前层数 $k$，每放满 $9$ 个就把 $k$ 加一。
     * 时间复杂度 O(n + ／\Sigma／ log ／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 s 的长度，而 \Sigma 是字符串 s 中出现的字符集合，本题中 \Sigma 是小写字母集合，因此 ／\Sigma／ = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2268.Minimum%20Number%20of%20Keypresses/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumKeypresses(String s) {
                int[] cnt = new int[26];
                for (int i = 0; i < s.length(); ++i) {
                    // 1. cnt 以 s.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[s.charAt(i) - 'a'];
                }
                // 2. 先确定 cnt 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
                Arrays.sort(cnt);
                int ans = 0, k = 1;
                for (int i = 1; i <= 26; ++i) {
                    // 3. 样例 1 中，观察本行执行后 ans 的变化（节选）  2 → 3 → 4 → 5。
                    ans += k * cnt[26 - i];
                    if (i % 9 == 0) {
                        ++k;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2268, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2268,\"name\":\"minimumKeypresses\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"apple\"],\"expected\":5},{\"inputs\":[\"abcdefghijkl\"],\"expected\":15}]}";
}
