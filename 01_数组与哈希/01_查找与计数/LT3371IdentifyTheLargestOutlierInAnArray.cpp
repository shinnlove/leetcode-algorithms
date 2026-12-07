// LeetCode 3371 · 识别数组中的最大异常值 / Identify the Largest Outlier in an Array · Medium
// 01_数组与哈希 / 01_查找与计数 · 全局 #591
// https://leetcode.cn/problems/identify-the-largest-outlier-in-an-array/
// 哈希表 + 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3371.Identify%20the%20Largest%20Outlier%20in%20an%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 枚举
// 数组由若干普通元素、它们的和、以及一个异常值构成。 $n ≤ 10^5$，枚举异常值并 $O(1)$ 验证。 总和为 $s$。若 $x$ 是异常值，则 $s-x$ 必须是偶数，且 $(s-x)/2$ 作为「和」必须在其余元素中出现。 哈希表计频率：当「和」等于 $x$ 时需至少两份。取满足条件的最大 $x$。 我们用一个哈希表 $cnt$ 记录数组 $nums$ 中每个元素出现的次数。 接下来，我们枚举数组 $nums$ 中的每个元素 $x$ 作为可能的异常值，对于每个 $x$，我们计算数组 $nums$ 中除了 $x$ 之外的所有元素的和 $t$，如果 $t$ 不是偶数，或者 $t$ 的一半不在 $cnt$ 中，那么 $x$ 不满足条件，我们跳过这个 $x$。否则，如果 $x$ 不等于 $t$ 的一半，或者 $x$ 在 $cnt$ 中出现的次数大于 $1$，那么 $x$ 是一个可能的异常值，我们更新答案。 枚举结束后，返回答案即可。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3371.Identify%20the%20Largest%20Outlier%20in%20an%20Array/README.md
namespace method1 {
class Solution {
public:
    int getLargestOutlier(vector<int>& nums) {
        int s = 0;
        unordered_map<int, int> cnt;
        for (int x : nums) {
            s += x;
            cnt[x]++;
        }
        int ans = INT_MIN;
        for (auto [x, v] : cnt) {
            int t = s - x;
            if (t % 2 || !cnt.contains(t / 2)) {
                continue;
            }
            if (x != t / 2 || v > 1) {
                ans = max(ans, x);
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
