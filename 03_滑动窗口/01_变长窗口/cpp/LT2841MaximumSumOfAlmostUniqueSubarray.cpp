// LeetCode 2841 · 几乎唯一子数组的最大和 / Maximum Sum of Almost Unique Subarray · Medium
// 配套笔记  ../LT_2841_滑动窗口_几乎唯一子数组的最大和.md
// 手算样例 1（参数列表 → 参考结果）  [[2,6,7,3,1,7],3,4] → 18
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #1723
// https://leetcode.cn/problems/maximum-sum-of-almost-unique-subarray/
// 滑动窗口 + 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2841.Maximum%20Sum%20of%20Almost%20Unique%20Subarray/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 滑动窗口 + 哈希表
// 长度为 $k$ 且不同元素不少于 $m$ 的子数组中，要求和最大。固定长度适合滑动窗口：用哈希表维护窗口内频次与元素和，种类数达到 $m$ 时更新答案。
// 时间复杂度 O(n)，空间复杂度 O(k)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2841.Maximum%20Sum%20of%20Almost%20Unique%20Subarray/README.md
namespace method1 {
class Solution {
public:
    long long maxSum(vector<int>& nums, int m, int k) {
        unordered_map<int, int> cnt;
        long long s = 0;
        int n = nums.size();
        for (int i = 0; i < k; ++i) {
            // 1. cnt 以 nums[i] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[nums[i]]++;
            s += nums[i];
        }
        long long ans = cnt.size() >= m ? s : 0;
        for (int i = k; i < n; ++i) {
            cnt[nums[i]]++;
            if (--cnt[nums[i - k]] == 0) {
                cnt.erase(nums[i - k]);
            }
            // 2. 本轮对 s 的贡献是 nums[i] - nums[i - k]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += nums[i] - nums[i - k];
            if (cnt.size() >= m) {
                // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, s);
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
