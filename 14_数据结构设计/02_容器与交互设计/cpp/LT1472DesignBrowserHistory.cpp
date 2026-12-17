// LeetCode 1472 · 设计浏览器历史记录 / Design Browser History · Medium
// 配套笔记  ../LT_1472_数据结构设计_设计浏览器历史记录.md
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #763
// https://leetcode.cn/problems/design-browser-history/
// 双栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1472.Design%20Browser%20History/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双栈
// $visit$ 会丢掉前进历史， $back$/$forward$ 在一条时间线上移动。用栈 $stk1$ 保存到当前页的路径， $stk2$ 保存前进页。访问新页时压入 $stk1$ 并清空 $stk2$；后退把页弹到 $stk2$，前进则反向弹回。 我们可以使用两个栈 $stk1$ 和 $stk2$ 分别存储浏览后退页面和前进页面。初始时 $stk1$ 包含 $homepage$，而 $stk2$ 为空。
// 调用 visit(url) 时，我们将 url 加入 stk1，并清空 stk2。时间复杂度 O(1)。 调用 back(steps) 时，我们将 stk1 的栈顶元素弹出并加入 stk2，重复这一操作 steps 次，直到 stk1 的长度为 1 或者 steps 为 0。最后返回 stk1 的栈顶元素。时间复杂度 O(steps)。 调用 forward(steps) 时，我们将 stk2 的栈顶元素弹出并加入 stk1，重复这一操作 steps 次，直到 stk2 为空或者 steps 为 0。最后返回 stk1 的栈顶元素。时间复杂度 O(steps)。 空间复杂度 O(n)。其中 n 是浏览历史记录的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1472.Design%20Browser%20History/README.md
namespace method1 {
class BrowserHistory {
public:
    stack<string> stk1;
    stack<string> stk2;

    BrowserHistory(string homepage) {
        visit(homepage);
    }

    void visit(string url) {
        stk1.push(url);
        stk2 = stack<string>();
    }

    string back(int steps) {
        for (; steps && stk1.size() > 1; --steps) {
            stk2.push(stk1.top());
            stk1.pop();
        }
        return stk1.top();
    }

    string forward(int steps) {
        for (; steps && !stk2.empty(); --steps) {
            stk1.push(stk2.top());
            stk2.pop();
        }
        return stk1.top();
    }
};

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory* obj = new BrowserHistory(homepage);
 * obj->visit(url);
 * string param_2 = obj->back(steps);
 * string param_3 = obj->forward(steps);
 */
}

using BrowserHistory = method1::BrowserHistory;
