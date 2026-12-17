// LeetCode 1944 · 队列中可以看到的人数 / Number of Visible People in a Queue · Hard
// 06_栈与队列 / 02_单调栈与队列 · 全局 #540
// https://leetcode.cn/problems/number-of-visible-people-in-a-queue/
// 单调栈、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1944.Number%20of%20Visible%20People%20in%20a%20Queue/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-visible-people-in-a-queue.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 单调栈
// $i$ 能看到 $j$，当且仅当中间的人都更矮。对每个 $i$ 向右扫描最坏 $O(n^2)$。 从右向左看， $i$ 右侧可见者高度严格递增。单调栈自栈顶向栈底递增：弹出所有更矮者并计数，若栈仍非空再加一（被更高者挡住）。 每人至多入栈出栈一次，总时间线性。 我们观察发现，对于第 $i$ 个人来说，他能看到的人一定是按从左到右高度严格单调递增的。 因此，我们可以倒序遍历数组 $heights$，用一个从栈顶到栈底单调递增的栈 $stk$ 记录已经遍历过的人的高度。 对于第 $i$ 个人，如果栈不为空并且栈顶元素小于 $heights[i]$，累加当前第 $i$ 个人能看到的人数，然后将栈顶元素出栈，直到栈为空或者栈顶元素大于等于 $heights[i]$。如果此时栈不为空，说明栈顶元素大于等于 $heights[i]$，那么第 $i$ 个人能看到的人数还要再加 $1$。 接下来，我们将 $heights[i]$ 入栈，继续遍历下一个人。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 heights 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1944.Number%20of%20Visible%20People%20in%20a%20Queue/README.md
namespace method1 {
class Solution {
public:
    vector<int> canSeePersonsCount(vector<int>& heights) {
        int n = heights.size();
        vector<int> ans(n);
        stack<int> stk;
        for (int i = n - 1; ~i; --i) {
            while (stk.size() && stk.top() < heights[i]) {
                ++ans[i];
                stk.pop();
            }
            if (stk.size()) {
                ++ans[i];
            }
            stk.push(heights[i]);
        }
        return ans;
    }
};
}

// 解法 2 · 枚举所有候选
// For each person in the queue, we want to count how many people they can see to their right. Person `i` can see person `j` if there's no one taller than both of them standing in between. We track the maximum height seen so far as we scan rightward. If the minimum of the current person's height and the person we're checking is greater than the max height between them, they can see each other.
// 时间: O(n ^ 2) 空间: O(n) for the output array.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-visible-people-in-a-queue.md
namespace method2 {
class Solution {
public:
    vector<int> canSeePersonsCount(vector<int>& heights) {
        int n = heights.size();
        vector<int> res(n);
        for (int i = 0; i < n; i++) {
            int maxi = 0, cnt = 0;
            for (int j = i + 1; j < n; j++) {
                if (min(heights[i], heights[j]) > maxi) {
                    cnt++;
                }
                maxi = max(maxi, heights[j]);
            }
            res[i] = cnt;
        }
        return res;
    }
};
}

using Solution = method1::Solution;
