// LeetCode 259 · 较小的三数之和 / 3Sum Smaller · Medium
// 配套笔记  ../LT_0259_双指针_较小的三数之和.md
// 手算样例 1（参数列表 → 参考结果）  [[-2,0,1,3],2] → 2
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #1176
// https://leetcode.cn/problems/3sum-smaller/
// 排序 + 双指针 + 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0259.3Sum%20Smaller/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 双指针 + 枚举
// 三元组顺序无关，可先排序。固定最小下标 $i$ 后，在右侧用双指针统计和小于 $target$ 的对数。 若 $nums[i]+nums[j]+nums[k]<target$，则 $j$ 与 $(j,k]$ 中每个 $k'$ 都合法，一次加上 $k-j$ 并右移 $j$；否则左移 $k$。
// 时间复杂度 O(n^2)，空间复杂度 O(log n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0259.3Sum%20Smaller/README.md
namespace method1 {
class Solution {
public:
    int threeSumSmaller(vector<int>& nums, int target) {
        // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        ranges::sort(nums);
        int ans = 0, n = nums.size();
        for (int i = 0; i + 2 < n; ++i) {
            int j = i + 1, k = n - 1;
            while (j < k) {
                int x = nums[i] + nums[j] + nums[k];
                if (x < target) {
                    // 2. 本轮对 ans 的贡献是 k - j。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += k - j;
                    ++j;
                } else {
                    --k;
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 二分查找
// 先对数组进行排序。 固定`i, j`找出`k`，使得`nums[k] >= target - nums[i] - nums[j]`。 此时满足`nums[i] + nums[j] + nums[k] < target` 成立的三元组 `i, j, k` 个数是 `k - j - 1`个。 - `lower_bound()`找出`A[i] >= target`的`i` - `upper_bound()`找出`A[i] > target`的`i` 所以使用lower_bound()找出大于等于`target - nums[i] - nums[j]`的k位置，此位置的k是第一个不满足题设的位置。因此满足条件的k在左边，共有`k - j - 1`个。 另外二分查找的时候，并不是从头开始查找，而是从`nums.begin() + j + 1`查找，即j的下一个元素位置开始。
// 时间复杂度O(N^2 * log(N)).
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/200-299/259.%203Sum%20Smaller%20%E8%BE%83%E5%B0%8F%E7%9A%84%E4%B8%89%E6%95%B0%E4%B9%8B%E5%92%8C.md
namespace method2 {
class Solution {
public:
    int threeSumSmaller(vector<int>& nums, int target) {
        const int N = nums.size();
        if (N <= 2) return 0;
        // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        sort(nums.begin(), nums.end());
        int res = 0;
        for (int i = 0; i < N; ++i) {
            // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for (int j = i + 1; j < N; ++j) {
                int numsk = target - nums[i] - nums[j];
                // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                int k = lower_bound(nums.begin() + j + 1, nums.end(), numsk) - nums.begin();
                // 3. 本轮对 res 的贡献是 k - j - 1。手推时保留累加前后的两个值，检查是否多算了一次。
                res += k - j - 1;
            }
        }
        return res;
    }
};
}

using Solution = method1::Solution;
