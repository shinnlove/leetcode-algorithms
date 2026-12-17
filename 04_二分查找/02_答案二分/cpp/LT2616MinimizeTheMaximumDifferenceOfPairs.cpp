// LeetCode 2616 · 最小化数对的最大差值 / Minimize the Maximum Difference of Pairs · Medium
// 配套笔记  ../LT_2616_二分查找_最小化数对的最大差值.md
// 手算样例 1（参数列表 → 参考结果）  [[10,1,2,7,1,3],2] → 1
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #594
// https://leetcode.cn/problems/minimize-the-maximum-difference-of-pairs/
// 二分查找 + 贪心、贪心 + 动态规划 (自顶向下) (May Exceed Time Limit)、贪心 + 动态规划 (自底向上)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2616.Minimize%20the%20Maximum%20Difference%20of%20Pairs/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimize-the-maximum-difference-of-pairs.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找 + 贪心
// 要选 $p$ 对不相交下标，最小化各对差值的最大值。搜索配对方案组合数过大； $n ≤ 10^5$ 需要多项式做法。 最大差值 $x$ 单调：能在上限 $x$ 下凑满 $p$ 对，则更大上限也可。排序后相邻更可能配对，从左到右能配则立刻配，以免占用后面的位置。 对 $x$ 二分，用该贪心检验能否选出 $p$ 对。 我们注意到，最大差值具备单调性，即如果最大差值 $x$ 满足条件，那么 $x-1$ 也一定满足条件。因此我们可以使用二分查找的方法，找到最小的满足条件的最大差值。 我们可以将数组 $nums$ 排序，然后枚举最大差值 $x$，判断是否存在 $p$ 个下标对，每个下标对对应数值取差值的最大值不超过 $x$。如果存在，那么我们就可以将 $x$ 减小，否则我们就将 $x$ 增大。 判断是否存在 $p$ 个下标对，每个下标对对应数值取差值的最大值不超过 $x$，可以使用贪心的方法。
// 时间复杂度 O(n(log n + log m))，空间复杂度 O(1)。其中 n 是数组 nums 的长度，而 m 是数组 nums 中的最大值与最小值的差值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2616.Minimize%20the%20Maximum%20Difference%20of%20Pairs/README.md
namespace method1 {
class Solution {
public:
    int minimizeMax(vector<int>& nums, int p) {
        // 1. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
        sort(nums.begin(), nums.end());
        int n = nums.size();
        int l = 0, r = nums[n - 1] - nums[0] + 1;
        auto check = [&](int diff) -> bool {
            int cnt = 0;
            for (int i = 0; i < n - 1; ++i) {
                if (nums[i + 1] - nums[i] <= diff) {
                    ++cnt;
                    ++i;
                }
            }
            return cnt >= p;
        };
        while (l < r) {
            // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            int mid = (l + r) >> 1;
            if (check(mid)) {
                // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
};
}

// 解法 2 · 贪心 + 动态规划 (自顶向下) (May Exceed Time Limit)
// To minimize the maximum difference among `p` pairs, we first sort the array. After sorting, optimal pairs are always adjacent elements because non-adjacent pairs would have larger differences. The problem becomes selecting `p` non-overlapping adjacent pairs to minimize the largest difference. This is a classic DP problem: at each position, we decide whether to pair the current element with the next one (taking them both) or…
// 时间: O(n * p) 空间: O(n * p)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimize-the-maximum-difference-of-pairs.md
namespace method2 {
class Solution {
    unordered_map<long long, int> dp;

public:
    int minimizeMax(vector<int>& nums, int p) {
        int n = nums.size();
        // 1. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
        sort(nums.begin(), nums.end());
        return dfs(0, 0, nums, p);
    }

private:
    int dfs(int i, int pairs, vector<int>& nums, int p) {
        if (pairs == p) return 0;
        if (i >= nums.size() - 1) return INT_MAX;
        long long key = i;
        key = (key << 31) | pairs;
        if (dp.count(key)) return dp[key];

        int take = max(nums[i + 1] - nums[i], dfs(i + 2, pairs + 1, nums, p));
        int skip = dfs(i + 1, pairs, nums, p);

        // 2. 写入 dp[key] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
        return dp[key] = min(take, skip);
    }
};
}

// 解法 3 · 贪心 + 动态规划 (自底向上)
// The same logic as the top-down approach, but we fill the DP table iteratively from the end of the array backward. At each position and pair count, we compute the minimum maximum difference achievable.
// 时间: O(n * p) 空间: O(n * p)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimize-the-maximum-difference-of-pairs.md
namespace method3 {
class Solution {
public:
    int minimizeMax(vector<int>& nums, int p) {
        int n = nums.size();
        // 1. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
        sort(nums.begin(), nums.end());

        vector<vector<int>> dp(n + 1, vector<int>(p + 1, INT_MAX));
        for (int i = 0; i <= n; i++) {
            dp[i][0] = 0;
        }

        for (int i = n - 2; i >= 0; i--) {
            for (int pairs = 1; pairs <= p; pairs++) {
                // 2. 给 take 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int take = INT_MAX;
                if (i + 1 < n) {
                    take = max(nums[i + 1] - nums[i], dp[i + 2][pairs - 1]);
                }
                int skip = dp[i + 1][pairs];
                // 3. 写入 dp[i][pairs] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[i][pairs] = min(take, skip);
            }
        }

        return dp[0][p];
    }
};
}

using Solution = method1::Solution;
