// LeetCode 2327 · 知道秘密的人数 / Number of People Aware of a Secret · Medium
// 配套笔记  ../LT_2327_动态规划_知道秘密的人数.md
// 手算样例 1（参数列表 → 参考结果）  [6,2,4] → 5
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #1323
// https://leetcode.cn/problems/number-of-people-aware-of-a-secret/
// 差分数组、动态规划、前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2327.Number%20of%20People%20Aware%20of%20a%20Secret/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2327.%20Number%20of%20People%20Aware%20of%20a%20Secret
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/300/c/2327.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 差分数组
// 每人在得知后的 $[delay, forget)$ 天内每天各传给一人，第 $forget$ 天遗忘。 $n ≤ 1000$，按天模拟可行。 用 $cnt[i]$ 记第 $i$ 天新知情的人数，他们会在后续区间内每天复制自身份数。差分数组 $d$ 记录「仍记得」的人数增减，前 $n$ 天的前缀和即答案。
// 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为题目给定的整数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2327.Number%20of%20People%20Aware%20of%20a%20Secret/README.md
namespace method1 {
class Solution {
public:
    int peopleAwareOfSecret(int n, int delay, int forget) {
        const int mod = 1e9 + 7;
        int m = (n << 1) + 10;
        vector<long long> d(m), cnt(m);
        cnt[1] = 1;
        for (int i = 1; i <= n; i++) {
            if (cnt[i]) {
                d[i] = (d[i] + cnt[i]) % mod;
                d[i + forget] = (d[i + forget] - cnt[i] + mod) % mod;
                int nxt = i + delay;
                while (nxt < i + forget) {
                    cnt[nxt] = (cnt[nxt] + cnt[i]) % mod;
                    nxt++;
                }
            }
        }
        long long ans = 0;
        for (int i = 0; i <= n; i++) {
            // 本轮对 ans 的贡献是 d[i]。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += d[i];
        }
        return ans % mod;
    }
};
}

// 解法 2 · 动态规划
// 推演 dp[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2327.%20Number%20of%20People%20Aware%20of%20a%20Secret
namespace method2 {
class Solution {
 public:
  int peopleAwareOfSecret(int n, int delay, int forget) {
    constexpr int kMod = 1'000'000'007;
    long share = 0;
    // dp[i] := the number of people know the secret at day i
    vector<int> dp(n);  // Maps day i to i + 1.
    dp[0] = 1;

    for (int i = 1; i < n; ++i) {
      if (i - delay >= 0)
        share += dp[i - delay];
      if (i - forget >= 0)
        share -= dp[i - forget];
      share += kMod;
      share %= kMod;
      dp[i] = share;
    }

    // People before day `n - forget - 1` already forget the secret.
    return accumulate(dp.end() - forget, dp.end(), 0,
                      [&](int acc, int d) { return (acc + d) % kMod; });
  }
};
}

// 解法 3 · 前缀和
// - 时间复杂度：$O(n)$。 - 空间复杂度：$O(n)$。 横看成岭侧成峰，对于 $known[j]$ 来说，它会被哪些 $known[i]$ 更新？ 根据 $i$ 和 $j$ 的关系 $$ i+delay≤ j≤ i+forget-1 $$ 解得 $$ j-forget +1 ≤ i≤ j - delay $$ 那么计算 $[j-forget + 1,j - delay]$ 的子数组和，就能直接得到 $known[j]$。 子数组和可以用前缀和优化，请看 原理讲解。
// 数组长度 n，询问 q。前后向预处理 O(n)，查询或区间更新 O(q)，总 O(n+q)，辅助 O(n)。没有询问时取 q=0。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/300/c/2327.md
namespace method3 {
class Solution {
public:
    int peopleAwareOfSecret(int n, int delay, int forget) {
        const int MOD = 1'000'000'007;
        vector<int> sum(n + 1); // known 数组的前缀和
        sum[1] = 1;

        for (int j = 2; j <= n; j++) {
            int known = (sum[max(j - delay, 0)] - sum[max(j - forget, 0)]) % MOD;
            sum[j] = (sum[j - 1] + known) % MOD;
        }

        int ans = sum[n] - sum[max(n - forget, 0)];
        return (ans % MOD + MOD) % MOD; // 保证答案非负
    }
};
}

using Solution = method1::Solution;
