// LeetCode 724 · 寻找数组的中心下标 / Find Pivot Index · Easy
// 配套笔记  ../LT_0724_前后缀与差分_寻找数组的中心下标.md
// 左和等于总和减前缀与当前值。
// 手算样例 1（参数列表 → 参考结果）  [[1,7,3,6,5,6]] → 3
// 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #159
// https://leetcode.cn/problems/find-pivot-index/
// 前缀和、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0724.Find%20Pivot%20Index/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-pivot-index.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和
// 寻找左侧和等于右侧和的下标。 $n≤ 10^4$，对每个位置重算左右和为 $O(n^2)$，可以再压一档。 左右两侧之和的总和是固定的：若已知数组总和 $S$，则下标 $i$ 满足 $2·left+nums[i]=S$。从左扫一遍维护左侧和即可。 实现上令 $right$ 初值为总和，遇到 $x$ 先从右侧减去，再与 $left$ 比较，最后把 $x$ 加入左侧。额外空间 $O(1)$。 我们定义变量 $left$ 表示数组 $nums$ 中下标 $i$ 左侧元素之和，变量 $right$ 表示数组 $nums$ 中下标 $i$ 右侧元素之和。初始时 $left = 0$, $right = \sum_{i = 0}^{n - 1} nums[i]$。 遍历数组 $nums$，对于当前遍历到的数字 $x$，我们更新 $right = right - x$，此时如果 $left=right$，说明当前下标 $i$ 就是中间位置，直接返回即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0724.Find%20Pivot%20Index/README.md
namespace method1 {
class Solution {
public:
    int pivotIndex(vector<int>& nums) {
        int left = 0, right = accumulate(nums.begin(), nums.end(), 0);
        for (int i = 0; i < nums.size(); ++i) {
            right -= nums[i];
            if (left == right) {
                return i;
            }
            left += nums[i];
        }
        return -1;
    }
};
}

// 解法 2 · 枚举所有候选
// The pivot index is where the sum of elements to the left equals the sum of elements to the right. The most straightforward approach is to check each index by computing both sums from scratch. For every potential pivot, sum all elements before it and all elements after it, then compare.
// 时间: O(n ^ 2) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-pivot-index.md
namespace method2 {
class Solution {
public:
    int pivotIndex(vector<int>& nums) {
        int n = nums.size();
        for (int i = 0; i < n; i++) {
            int leftSum = 0, rightSum = 0;
            for (int l = 0; l < i; l++) {
                leftSum += nums[l];
            }
            for (int r = i + 1; r < n; r++) {
                rightSum += nums[r];
            }
            if (leftSum == rightSum) {
                return i;
            }
        }
        return -1;
    }
};
}

// 解法 3 · 前缀和 (优化)
// We can eliminate the need for a separate prefix sum array by maintaining a running left sum and computing the right sum on the fly. First, calculate the total sum of the array. As we iterate, the right sum at any index equals `total - leftSum - nums[i]`. We update `leftSum` after each comparison, keeping space usage constant.
// 时间: O(n) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-pivot-index.md
namespace method3 {
class Solution {
public:
    int pivotIndex(vector<int>& nums) {
        int total = 0;
        for (int num : nums) {
            // 本轮对 total 的贡献是 num。手推时保留累加前后的两个值，检查是否多算了一次。
            total += num;
        }

        int leftSum = 0;
        for (int i = 0; i < nums.size(); i++) {
            int rightSum = total - leftSum - nums[i];
            if (leftSum == rightSum) {
                return i;
            }
            leftSum += nums[i];
        }
        return -1;
    }
};
}

using Solution = method1::Solution;
