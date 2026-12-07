// LeetCode 962 · 最大宽度坡 / Maximum Width Ramp · Medium
// 06_栈与队列 / 02_单调栈与队列 · 全局 #649
// https://leetcode.cn/problems/maximum-width-ramp/
// 单调栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0962.Maximum%20Width%20Ramp/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 单调栈
// 求最宽的 $i<j$ 且 $nums[i]≤ nums[j]$。枚举所有对为平方级。可作为左端的下标必须构成从左开始的严格递减序列，否则更左且更小的值更优。单调栈记下这些候选，再从右往左用 $j$ 弹出能构成坡的栈顶，宽度取最大。 根据题意，我们可以发现，所有可能的 $nums[i]$ 所构成的子序列一定是单调递减的。为什么呢？我们不妨用反证法证明一下。 假设存在 $i_1<i_2$，并且 $nums[i_1]≤nums[i_2]$，那么实际上 $nums[i_2]$ 一定不可能是一个候选值，因为 $nums[i_1]$ 更靠左，会是一个更优的值。因此 $nums[i]$ 所构成的子序列一定单调递减，并且 $i$ 一定是从 0 开始。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 表示 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0962.Maximum%20Width%20Ramp/README.md
namespace method1 {
class Solution {
public:
    int maxWidthRamp(vector<int>& nums) {
        int n = nums.size();
        stack<int> stk;
        for (int i = 0; i < n; ++i) {
            if (stk.empty() || nums[stk.top()] > nums[i]) stk.push(i);
        }
        int ans = 0;
        for (int i = n - 1; i; --i) {
            while (!stk.empty() && nums[stk.top()] <= nums[i]) {
                ans = max(ans, i - stk.top());
                stk.pop();
            }
            if (stk.empty()) break;
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
