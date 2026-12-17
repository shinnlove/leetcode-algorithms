// LeetCode 16 · 最接近的三数之和 / 3Sum Closest · Medium
// 配套笔记  ../LT_0016_双指针_最接近的三数之和.md
// 目标改为距离最小，保留当前最优和。
// 手算样例 1（参数列表 → 参考结果）  [[-1,2,1,-4],1] → 2
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #203
// https://leetcode.cn/problems/3sum-closest/
// 排序 + 双指针
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0016.3Sum%20Closest/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 双指针
// 若枚举所有三元组并记录与 $target$ 最接近的和，时间复杂度为 $O(n^3)$。 $n ≤ 1000$，无法通过。 固定一个数后，问题退化为在剩余数组中找两个数，使其和最接近给定值。我们并不需要全部三元组，只要最接近 $target$ 的那个和。将数组排序后：若当前和偏大，只能缩小右端；若偏小，只能增大左端；若恰好等于 $target$，已经是最优。 因此枚举第一个数，在右侧用双指针按与 $target$ 的大小夹逼，并维护最小偏差。题目保证答案唯一，不必处理重复。 我们将数组排序，然后遍历数组，对于每个元素 $nums[i]$，我们使用指针 $j$ 和 $k$ 分别指向 $i+1$ 和 $n-1$，计算三数之和，如果三数之和等于 $target$，则直接返回 $target$，否则根据与 $target$ 的差值更新答案。如果三数之和大于 $target$，则将 $k$ 向左移动一位，否则将 $j$ 向右移动一位。
// 时间复杂度 O(n^2)，空间复杂度 O(log n)。其中 n 为数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0016.3Sum%20Closest/README.md
namespace method1 {
class Solution {
public:
    int threeSumClosest(vector<int>& nums, int target) {
        // 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        sort(nums.begin(), nums.end());
        int ans = 1 << 30;
        int n = nums.size();
        for (int i = 0; i < n; ++i) {
            int j = i + 1, k = n - 1;
            while (j < k) {
                int t = nums[i] + nums[j] + nums[k];
                if (t == target) return t;
                if (abs(t - target) < abs(ans - target)) ans = t;
                if (t > target)
                    --k;
                else
                    ++j;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 排序
// 时间 O(n^2)，辅助 O(1)
// 参考 https://github.com/zqfang/leetcode/blob/e9deacf0082492474a2576ac662e4a601e233f21/C%2B%2B/3sum-closest.cpp
namespace method2 {
// Time:  O(n^2)
// Space: O(1)

class Solution {
public:
    /**
     * @param numbers: Give an array numbers of n integer
     * @param target: An integer
     * @return: return the sum of the three integers, the sum closest target.
     */
    int threeSumClosest(vector<int> nums, int target) {
        int ans = numeric_limits<int>::max();
        int min_diff = numeric_limits<int>::max();

        // Make nums in increasing order. Time: O(nlogn)
        // 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        sort(nums.begin(), nums.end());

        for (int i = 0; i < static_cast<int>(nums.size()) - 2; ++i) {
            if (i == 0 || nums[i] != nums[i - 1]) {  // Skip duplicated.
                int j = i + 1;
                int k = nums.size() - 1;
    
                while (j < k) {  // Time: O(n) for each i.
                    const auto sum = nums[i] + nums[j] + nums[k];
    
                    if (sum > target) {  // Should decrease sum.
                        --k;
                    } else if (sum < target) {  // Should increase sum.
                        ++j;
                    } else {
                        return target;
                    }
    
                    if (abs(sum - target) < min_diff) {
                        min_diff = abs(sum - target);
                        ans = sum;
                    }
                }
            }
        }

        return ans;
    }
};
}

using Solution = method1::Solution;
