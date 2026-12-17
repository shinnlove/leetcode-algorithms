// LeetCode 682 · 棒球比赛 / Baseball Game · Easy
// 配套笔记  ../LT_0682_栈与队列_棒球比赛.md
// 栈保存有效回合得分。
// 手算样例 1（参数列表 → 参考结果）  [["5","2","C","D","+"]] → 30
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #482
// https://leetcode.cn/problems/baseball-game/
// 栈 + 模拟、栈 - I、栈 - II
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0682.Baseball%20Game/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/baseball-game.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 栈 + 模拟
// 操作依赖「上一分」「上两分」或撤销，顺序扫描时必须能取到最近记录。 栈保存每回合得分：`+` 取栈顶两项之和，`D` 翻倍栈顶，`C` 弹出，数字入栈。最后求和。 我们可以使用栈来模拟这个过程。 遍历 $operations$，对于每个操作： - 如果是 `+`，则将栈顶两个元素相加，然后将结果入栈； - 如果是 `D`，则将栈顶元素的值乘以 2，然后将结果入栈； - 如果是 `C`，则将栈顶元素出栈； - 如果是数字，将数字入栈。 最后，将栈中的所有元素求和即为答案。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 operations 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0682.Baseball%20Game/README.md
namespace method1 {
class Solution {
public:
    int calPoints(vector<string>& operations) {
        vector<int> stk;
        for (auto& op : operations) {
            int n = stk.size();
            if (op == "+") {
                stk.push_back(stk[n - 1] + stk[n - 2]);
            } else if (op == "D") {
                stk.push_back(stk[n - 1] << 1);
            } else if (op == "C") {
                stk.pop_back();
            } else {
                stk.push_back(stoi(op));
            }
        }
        return accumulate(stk.begin(), stk.end(), 0);
    }
};
}

// 解法 2 · 栈 - I
// A stack is perfect for this problem because each operation depends on the most recent scores. When we see `+`, we need the last two scores. When we see `D`, we need the last score. When we see `C`, we need to remove the last score. A stack gives us efficient access to these recent elements.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/baseball-game.md
namespace method2 {
class Solution {
public:
    int calPoints(vector<string>& operations) {
        vector<int> stack;
        for (const string& op : operations) {
            if (op == "+") {
                int top = stack.back(); stack.pop_back();
                int newTop = top + stack.back();
                stack.push_back(top);
                stack.push_back(newTop);
            } else if (op == "D") {
                stack.push_back(2 * stack.back());
            } else if (op == "C") {
                stack.pop_back();
            } else {
                stack.push_back(stoi(op));
            }
        }
        return accumulate(stack.begin(), stack.end(), 0);
    }
};
}

// 解法 3 · 栈 - II
// This approach is similar to the first one, but we maintain a running total as we process operations instead of computing the sum at the end. Whenever we add a score, we add it to our result. When we remove a score with `C`, we subtract it. This gives us the same answer but avoids a final pass through the stack.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/baseball-game.md
namespace method3 {
class Solution {
public:
    int calPoints(vector<string>& ops) {
        stack<int> stack;
        int res = 0;
        for (const string& op : ops) {
            if (op == "+") {
                int top = stack.top(); stack.pop();
                int newTop = top + stack.top();
                stack.push(top);
                stack.push(newTop);
                res += newTop;
            } else if (op == "D") {
                stack.push(2 * stack.top());
                res += stack.top();
            } else if (op == "C") {
                res -= stack.top();
                stack.pop();
            } else {
                stack.push(stoi(op));
                res += stack.top();
            }
        }
        return res;
    }
};
}

using Solution = method1::Solution;
