// LeetCode 739 · 每日温度 / Daily Temperatures · Medium
// 06_栈与队列 / 02_单调栈与队列 · 全局 #45
// https://leetcode.cn/problems/daily-temperatures/
// 单调栈、动态规划、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0739.Daily%20Temperatures/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/daily-temperatures.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 单调栈
// 对每个位置求右侧下一个更高温度的距离。 $n≤ 10^5$，对每个下标向右扫描是 $O(n^2)$。 这是「右侧下一个更大元」：用单调栈保存尚未找到答案、温度递减的下标。从右往左扫时，弹出所有不大于当前温度的栈顶，新的栈顶即是下一个更暖的一天。 栈中下标对应温度从顶到底递增。每个下标进出一次，时间 $O(n)$。 本题需要我们找出每个元素右边第一个比它大的元素的位置，这是一个典型的单调栈应用场景。 我们从右往左遍历数组 $temperatures$，维护一个从栈顶到栈底温度单调递增的栈 $stk$，栈中存储的是数组元素的下标。对于每个元素 $temperatures[i]$，我们不断将其与栈顶元素进行比较，如果栈顶元素对应的温度小于等于 $temperatures[i]$，那么循环将栈顶元素弹出，直到栈为空或者栈顶元素对应的温度大于 $temperatures[i]$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 temperatures 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0739.Daily%20Temperatures/README.md
namespace method1 {
class Solution {
public:
    vector<int> dailyTemperatures(vector<int>& temperatures) {
        int n = temperatures.size();
        stack<int> stk;
        vector<int> ans(n);
        for (int i = n - 1; ~i; --i) {
            while (!stk.empty() && temperatures[stk.top()] <= temperatures[i]) {
                stk.pop();
            }
            if (!stk.empty()) {
                ans[i] = stk.top() - i;
            }
            stk.push(i);
        }
        return ans;
    }
};
}

// 解法 2 · 动态规划
// Instead of checking every future day one by one, we can reuse previously computed answers. If day `j` is not warmer than day `i`, we don’t need to move forward step-by-step — we can simply jump ahead by using the result already stored for day `j`. This lets us skip many unnecessary comparisons. By working backward and using these jumps, we efficiently find the next warmer day for each position.
// 时间: O(n) 空间:
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/daily-temperatures.md
namespace method2 {
class Solution {
public:
    vector<int> dailyTemperatures(vector<int>& temperatures) {
        int n = temperatures.size();
        vector<int> res(n, 0);

        for (int i = n - 2; i >= 0; i--) {
            int j = i + 1;
            while (j < n && temperatures[j] <= temperatures[i]) {
                if (res[j] == 0) {
                    j = n;
                    break;
                }
                j += res[j];
            }

            if (j < n) {
                res[i] = j - i;
            }
        }
        return res;
    }
};
}

// 解法 3 · 枚举所有候选
// For each day, we simply look forward to find the next day with a higher temperature. We compare the current day with every future day until we either find a warmer one or reach the end. If we find a warmer day, we record how many days it took. If not, the answer is `0`. This method is easy to understand but slow because every day may scan many days ahead.
// 时间: O(n ^ 2) 空间:
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/daily-temperatures.md
namespace method3 {
class Solution {
public:
    vector<int> dailyTemperatures(vector<int>& temperatures) {
        int n = temperatures.size();
        vector<int> res(n);

        for (int i = 0; i < n; i++) {
            int count = 1;
            int j = i + 1;
            while (j < n) {
                if (temperatures[j] > temperatures[i]) {
                    break;
                }
                j++;
                count++;
            }
            count = (j == n) ? 0 : count;
            res[i] = count;
        }
        return res;
    }
};
}

using Solution = method1::Solution;
