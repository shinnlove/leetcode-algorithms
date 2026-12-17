// LeetCode 1991 · 找到数组的中间位置 / Find the Middle Index in Array · Easy
// 配套笔记  ../LT_1991_前后缀与差分_找到数组的中间位置.md
// 手算样例 1（参数列表 → 参考结果）  [[2,3,-1,8,4]] → 3
// 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1500
// https://leetcode.cn/problems/find-the-middle-index-in-array/
// 前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1991.Find%20the%20Middle%20Index%20in%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和
// 中间下标使左右和相等。预计算总和后从左扫描：先从右侧减去当前值再比较，相等则返回，否则累加到左侧。 避免每次重新求和，空间常数。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1991.Find%20the%20Middle%20Index%20in%20Array/README.md
namespace method1 {
class Solution {
public:
    int findMiddleIndex(vector<int>& nums) {
        int l = 0, r = accumulate(nums.begin(), nums.end(), 0);
        for (int i = 0; i < nums.size(); ++i) {
            r -= nums[i];
            if (l == r) {
                return i;
            }
            l += nums[i];
        }
        return -1;
    }
};
}

// 解法 2 · 逐项维护状态
// 设 $nums$ 的元素之和为 $s$。 设中心下标为 $i$，其左侧元素和为 $leftS = nums[0] + nums[1] + … + nums[i-1]$，那么右侧元素和为 $s - nums[i] - leftS$。 由于左侧元素和等于右侧元素和，所以有 $$ leftS = s - nums[i] - leftS $$ 即 $$ 2· leftS + nums[i] = s $$ 从左到右遍历数组，一边遍历，一边累加元素更新 $leftS$。每次累加前，检查是否满足上式，满足则返回 $i$。 如果不存在这样的 $i$，返回 $-1$。
// 时间复杂度：O(n)，其中 n 是 nums 的长度。 空间复杂度：O(1)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/60/a/1991.md
namespace method2 {
class Solution {
public:
    int findMiddleIndex(vector<int>& nums) {
        int s = reduce(nums.begin(), nums.end());
        int left_s = 0;
        for (int i = 0; i < nums.size(); i++) {
            if (left_s * 2 == s - nums[i]) {
                return i;
            }
            left_s += nums[i];
        }
        return -1;
    }
};
}

using Solution = method1::Solution;
