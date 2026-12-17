// LeetCode 1509 · 三次操作后最大值与最小值的最小差 / Minimum Difference Between Largest and Smallest Value in Three Moves · Medium
// 配套笔记  ../LT_1509_贪心_三次操作后最大值与最小值的最小差.md
// 手算样例 1（参数列表 → 参考结果）  [[5,3,2,4]] → 0
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1408
// https://leetcode.cn/problems/minimum-difference-between-largest-and-smallest-value-in-three-moves/
// 排序 + 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1509.Minimum%20Difference%20Between%20Largest%20and%20Smallest%20Value%20in%20Three%20Moves/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 贪心
// 最多改三个数，使最大值与最小值之差尽量小。 $n≤ 10^5$，不能枚举被改的三元组。长度不足 $5$ 时改三个数后只剩至多一个有效值，差为 $0$。 排序之后，未改动的值构成一段连续区间，三次修改等价于从两端一共丢掉三个极端值。枚举左边丢掉 $l\in\{0,1,2,3\}$ 个、右边丢掉 $3-l$ 个，取 $nums[n-1-r]-nums[l]$ 的最小值即可。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1509.Minimum%20Difference%20Between%20Largest%20and%20Smallest%20Value%20in%20Three%20Moves/README.md
namespace method1 {
class Solution {
public:
    int minDifference(vector<int>& nums) {
        int n = nums.size();
        if (n < 5) {
            return 0;
        }
        // 1. 先确定 nums 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        sort(nums.begin(), nums.end());
        long long ans = 1L << 60;
        for (int l = 0; l <= 3; ++l) {
            int r = 3 - l;
            // 2. ans 是滚动维护的历史最小值。新候选 1LL * nums[n - 1 - r] - nums[l] 不能改进时保留原值。
            ans = min(ans, 1LL * nums[n - 1 - r] - nums[l]);
        }
        return ans;
    }
};
}

// 解法 2 · 排序
// 时间 O(n + klogk)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-difference-between-largest-and-smallest-value-in-three-moves.cpp
namespace method2 {
// Time:  O(n + klogk)
// Space: O(1)

class Solution {
public:
    int minDifference(vector<int>& nums) {
        static const int k = 4;
        // 边界自测  令 nums.size() 恰好等于 k，仍会进入这一分支。若改变比较符号，最小反例是什么？
        if (nums.size() <= k) {
            return 0;
        }
        nth_element(begin(nums), begin(nums) + k, end(nums));
        sort(begin(nums), begin(nums) + k);
        nth_element(begin(nums) + k, max(begin(nums) + k, end(nums) - k), end(nums));
        sort(end(nums) - k, end(nums));
        int result = numeric_limits<int>::max();
        for (int i = 0; i < k; ++i) {
            result = min(result, nums[nums.size() - k + i] - nums[i]);
        }
        return result;
    }
};
}

using Solution = method1::Solution;
