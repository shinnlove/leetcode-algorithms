// LeetCode 2366 · 将数组排序的最少替换次数 / Minimum Replacements to Sort the Array · Hard
// 配套笔记  ../LT_2366_贪心_将数组排序的最少替换次数.md
// 手算样例 1（参数列表 → 参考结果）  [[3,9,3]] → 2
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1946
// https://leetcode.cn/problems/minimum-replacements-to-sort-the-array/
// 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2366.Minimum%20Replacements%20to%20Sort%20the%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 把一个数拆成若干正整数之和，目标是最终非递减，且拆分次数最少。 $n ≤ 10^5$，须从右往左确定上界。 右侧已确定的最大值 $mx$ 不应再被拆小。若 $nums[i] ≤ mx$ 则更新 $mx$；否则拆成 $k=⌈ nums[i]/mx ⌉$ 段，次数加 $k-1$，并把新的上界改成 $⌊ nums[i]/k ⌋$，以便左侧仍尽量大。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2366.Minimum%20Replacements%20to%20Sort%20the%20Array/README.md
namespace method1 {
class Solution {
public:
    long long minimumReplacement(vector<int>& nums) {
        long long ans = 0;
        int n = nums.size();
        int mx = nums[n - 1];
        for (int i = n - 2; i >= 0; --i) {
            if (nums[i] <= mx) {
                mx = nums[i];
                continue;
            }
            int k = (nums[i] + mx - 1) / mx;
            // 本轮对 ans 的贡献是 k - 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += k - 1;
            mx = nums[i] / k;
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
