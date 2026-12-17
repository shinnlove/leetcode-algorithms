// LeetCode 503 · 下一个更大元素 II / Next Greater Element II · Medium
// 配套笔记  ../LT_0503_栈与队列_下一个更大元素_II.md
// 环形数组扫描两轮，只在首轮入栈。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,1]] → [2,-1,2]
// 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
// 06_栈与队列 / 02_单调栈与队列 · 全局 #231
// https://leetcode.cn/problems/next-greater-element-ii/
// 单调栈、从右到左
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0503.Next%20Greater%20Element%20II/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/problems/503.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 单调栈
// 对每个位置找右侧第一个更大元素，朴素向右扫描是 $O(n^2)$，在 $n ≤ 10^4$ 的循环数组上偏紧。循环意味着下标 $n$ 之后要回到开头。 从右往左维护单调递减栈，栈中存放「尚未被更小元素消耗」的候选。数组走两遍即可把环展开成线性下标，取模写回原位置。栈保证每个元素至多进出一次，因此是线性时间。 题目需要我们找到每个元素的下一个更大元素，那么我们可以从后往前遍历数组，这样可以将问题为求上一个更大元素。另外，由于数组是循环的，我们可以将数组遍历两次。 具体地，我们从下标 $n × 2 - 1$ 开始向前遍历数组，其中 $n$ 是数组的长度。然后，我们记 $j = i \bmod n$，其中 $\bmod$ 表示取模运算。如果栈不为空且栈顶元素小于等于 $nums[j]$，那么我们就不断地弹出栈顶元素，直到栈为空或者栈顶元素大于 $nums[j]$。此时，栈顶元素就是 $nums[j]$ 的上一个更大元素，我们将其赋给 $ans[j]$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0503.Next%20Greater%20Element%20II/README.md
namespace method1 {
class Solution {
public:
    vector<int> nextGreaterElements(vector<int>& nums) {
        int n = nums.size();
        vector<int> ans(n, -1);
        // 1. 栈内保留尚有可能参与后续比较的项。观察压入的是下标还是数值，二者能恢复的信息不同。
        stack<int> stk;
        for (int i = n * 2 - 1; ~i; --i) {
            int j = i % n;
            // 2. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while (stk.size() && stk.top() <= nums[j]) {
                stk.pop();
            }
            if (stk.size()) {
                ans[j] = stk.top();
            }
            stk.push(nums[j]);
        }
        return ans;
    }
};
}

// 解法 2 · 从右到左
// 本题 $nums$ 是一个循环数组，$nums[n-1]$ 右边是 $nums[0]$。我们可以把 $nums$ 复制一份，拼在 $nums$ 右边，这样就把环形数组变成一般数组了。例如 $[1,2,1]$ 变成 $[1,2,1,1,2,1]$。 本题要计算每个元素的下一个更大元素的值（注意是值不是下标），这是单调栈的标准应用，请看 单调栈【基础算法精讲 26】。 从右往左遍历，栈中记录下一个更大元素的「候选项」。 由于左边更大元素会「挡住」右边更小的元素，所以右边更小的元素是无用信息（不会成为左边元素的下一个更大元素），这会导致栈底（右边）大，栈顶（左边）小。 代码实现时，无需真的把数组复制一份，而是用下标模 $n$ 的方式取到对应的元素值。
// 每个元素至多入栈和出栈各一次。时间 O(n)，辅助 O(n)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/problems/503.md
namespace method2 {
class Solution {
public:
    vector<int> nextGreaterElements(vector<int>& nums) {
        int n = nums.size();
        vector<int> ans(n, -1);
        stack<int> st;

        for (int i = n * 2 - 1; i >= 0; i--) {
            int x = nums[i % n];
            while (!st.empty() && x >= st.top()) {
                // 由于 x 的出现，栈顶元素永远不会是左边元素的「下一个更大元素」
                st.pop();
            }
            if (i < n && !st.empty()) {
                ans[i] = st.top();
            }
            st.push(x);
        }

        return ans;
    }
};
}

using Solution = method1::Solution;
