// LeetCode 1852 · 每个子数组的数字种类数 / Distinct Numbers in Each Subarray · Medium
// 配套笔记  ../LT_1852_滑动窗口_每个子数组的数字种类数.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,2,2,1,3],3] → [3,2,2,2,3]
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #1716
// https://leetcode.cn/problems/distinct-numbers-in-each-subarray/
// 滑动窗口 + 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1852.Distinct%20Numbers%20in%20Each%20Subarray/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 滑动窗口 + 哈希表
// 对每个长为 $k$ 的窗口统计不同数字个数。 $n≤ 10^5$，每个窗口单独用集合去重会超时。 维护窗口内的频次表：右端进入加一，左端离开减一至 $0$ 则删除。表的大小即当前窗口的不同个数，窗口滑动一遍即可。
// 时间复杂度 O(n)，空间复杂度 O(k)。其中 n 为数组 nums 的长度，而 k 为题目给定的参数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1852.Distinct%20Numbers%20in%20Each%20Subarray/README.md
namespace method1 {
class Solution {
public:
    vector<int> distinctNumbers(vector<int>& nums, int k) {
        unordered_map<int, int> cnt;
        for (int i = 0; i < k; ++i) {
            // cnt 以 nums[i] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[nums[i]];
        }
        int n = nums.size();
        vector<int> ans;
        ans.push_back(cnt.size());
        for (int i = k; i < n; ++i) {
            ++cnt[nums[i]];
            if (--cnt[nums[i - k]] == 0) {
                cnt.erase(nums[i - k]);
            }
            ans.push_back(cnt.size());
        }
        return ans;
    }
};
}

// 解法 2 · 滑动窗口 + 数组
// 方法一用哈希表，常数与哈希开销较大。数值范围不超过 $10^5$，可用数组代替映射。窗口逻辑不变，只是把计数下标换成数值本身。
// 时间复杂度 O(n)，空间复杂度 O(M)。其中 n 为数组 nums 的长度，而 M 为数组 nums 中的最大值，本题中 M ≤ 10^5。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1852.Distinct%20Numbers%20in%20Each%20Subarray/README.md
namespace method2 {
class Solution {
public:
    vector<int> distinctNumbers(vector<int>& nums, int k) {
        int m = *max_element(begin(nums), end(nums));
        int cnt[m + 1];
        memset(cnt, 0, sizeof(cnt));
        int n = nums.size();
        int v = 0;
        vector<int> ans(n - k + 1);
        for (int i = 0; i < k; ++i) {
            if (++cnt[nums[i]] == 1) {
                ++v;
            }
        }
        ans[0] = v;
        for (int i = k; i < n; ++i) {
            if (++cnt[nums[i]] == 1) {
                ++v;
            }
            if (--cnt[nums[i - k]] == 0) {
                --v;
            }
            ans[i - k + 1] = v;
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
