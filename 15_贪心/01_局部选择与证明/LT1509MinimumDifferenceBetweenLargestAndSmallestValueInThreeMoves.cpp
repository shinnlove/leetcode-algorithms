// LeetCode 1509 · 三次操作后最大值与最小值的最小差 / Minimum Difference Between Largest and Smallest Value in Three Moves · Medium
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
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(nums.begin(), nums.end());
        long long ans = 1L << 60;
        for (int l = 0; l <= 3; ++l) {
            int r = 3 - l;
            ans = min(ans, 1LL * nums[n - 1 - r] - nums[l]);
        }
        return ans;
    }
};
}

// 解法 2 · 排序
// 代码使用选择算法。与首解相比，省去位集合、字符排序键。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
// 时间 O(n + klogk)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-difference-between-largest-and-smallest-value-in-three-moves.cpp
namespace method2 {
// Time:  O(n + klogk)
// Space: O(1)

class Solution {
public:
    int minDifference(vector<int>& nums) {
        static const int k = 4;
        if (nums.size() <= k) {
            return 0;
        }
        nth_element(begin(nums), begin(nums) + k, end(nums));
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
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
