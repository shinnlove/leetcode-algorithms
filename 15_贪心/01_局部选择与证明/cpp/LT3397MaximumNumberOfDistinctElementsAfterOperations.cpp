// LeetCode 3397 · 执行操作后不同元素的最大数量 / Maximum Number of Distinct Elements After Operations · Medium
// 配套笔记  ../LT_3397_贪心_执行操作后不同元素的最大数量.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,2,3,3,4],2] → 6
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #759
// https://leetcode.cn/problems/maximum-number-of-distinct-elements-after-operations/
// 贪心 + 排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3397.Maximum%20Number%20of%20Distinct%20Elements%20After%20Operations/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 排序
// 每个 $x$ 可变成 $[x-k,x+k]$ 内任一整数，求最多能得到多少个不同值。 $n ≤ 10^5$，排序后从左往右贪心占最小还能用的整数。 已用最大值记为 $pre$。当前 $x$ 取 $min(x+k,max(x-k,pre+1))$，若仍大于 $pre$ 则占用并计数。 先占较小值给后面更大的区间留下空位，因此必须先排序。 我们不妨对数组 $nums$ 排序，然后从左到右考虑每个元素 $x$。 对于第一个元素，我们可以贪心地将其变为 $x - k$，这样可以使得 $x$ 尽可能小，给后续的元素留下更多的空间。我们用变量 $pre$ 当前使用到的元素的最大值，初始化为负无穷大。 对于后续的元素 $x$，我们可以贪心地将其变为 $min(x + k, max(x - k, pre + 1))$。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3397.Maximum%20Number%20of%20Distinct%20Elements%20After%20Operations/README.md
namespace method1 {
class Solution {
public:
    int maxDistinctElements(vector<int>& nums, int k) {
        // 先确定 nums 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        ranges::sort(nums);
        int ans = 0, pre = INT_MIN;
        for (int x : nums) {
            int cur = min(x + k, max(x - k, pre + 1));
            if (cur > pre) {
                ++ans;
                pre = cur;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
