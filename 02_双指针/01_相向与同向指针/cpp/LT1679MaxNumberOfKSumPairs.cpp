// LeetCode 1679 · K 和数对的最大数目 / Max Number of K-Sum Pairs · Medium
// 配套笔记  ../LT_1679_双指针_K_和数对的最大数目.md
// 每个数只能使用一次，匹配后扣减频次。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4],5] → 2
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #224
// https://leetcode.cn/problems/max-number-of-k-sum-pairs/
// 排序、哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1679.Max%20Number%20of%20K-Sum%20Pairs/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 每对数字之和为 $k$ 且每个数只用一次，求最多对数。 $n$ 达 $10^5$，排序后两指针：和等于 $k$ 则配一对，偏大收右，偏小抬左。 我们对 $nums$ 进行排序。然后 $l$, $r$ 分别指向 $nums$ 首尾元素，判断两整数之和 $s$ 与 $k$ 的大小关系。 - 若 $s = k$，说明找到了两个整数，满足和为 $k$，答案加一，然后 $l$, $r$ 向中间移动； - 若 $s \gt k$，则 $r$ 指针向左移动； - 若 $s \lt k$，则 $l$ 指针向右移动； - 继续循环判断，直至 $l ≥ r$。 循环结束，返回答案。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1679.Max%20Number%20of%20K-Sum%20Pairs/README.md
namespace method1 {
class Solution {
public:
    int maxOperations(vector<int>& nums, int k) {
        // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        sort(nums.begin(), nums.end());
        int cnt = 0;
        // 2. j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
        int i = 0, j = nums.size() - 1;
        while (i < j) {
            if (nums[i] + nums[j] == k) {
                i++;
                j--;
                cnt++;
            } else if (nums[i] + nums[j] > k) {
                j--;
            } else {
                i++;
            }
        }
        return cnt;
    }
};
}

// 解法 2 · 哈希表
// 方法一需要排序。哈希表记录尚未配对的频次：遇到 $x$ 若 $k-x$ 仍有剩余则配掉，否则把 $x$ 入库，线性时间。 我们使用哈希表 $cnt$ 记录当前剩余整数及其出现的次数。 遍历 $nums$，对于当前整数 $x$，判断 $k - x$ 是否在 $cnt$ 中，若存在，则说明找到了两个整数，满足和为 $k$，答案加一，然后将 $k - x$ 的出现次数减一；否则，将 $x$ 的出现次数加一。 遍历结束，返回答案。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1679.Max%20Number%20of%20K-Sum%20Pairs/README.md
namespace method2 {
class Solution {
public:
    int maxOperations(vector<int>& nums, int k) {
        unordered_map<int, int> cnt;
        int ans = 0;
        for (int& x : nums) {
            if (cnt[k - x]) {
                // 1. cnt 以 k - x 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                --cnt[k - x];
                ++ans;
            } else {
                // 2. cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                ++cnt[x];
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
