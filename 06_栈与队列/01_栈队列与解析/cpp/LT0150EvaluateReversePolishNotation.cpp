// LeetCode 150 · 逆波兰表达式求值 / Evaluate Reverse Polish Notation · Medium
// 配套笔记  ../LT_0150_栈与队列_逆波兰表达式求值.md
// 逆波兰表达式直接用数值栈，注意减除操作数顺序。
// 手算样例 1（参数列表 → 参考结果）  [["2","1","+","3","*"]] → 9
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #158
// https://leetcode.cn/problems/evaluate-reverse-polish-notation/
// 题解实现、递归、栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0150.Evaluate%20Reverse%20Polish%20Notation/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/evaluate-reverse-polish-notation.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 操作数栈求值
// 逆波兰式把运算符写在操作数后面，求值顺序已经确定，不必处理括号与优先级。 $n≤ 10^4$。遇到数字入栈，遇到运算符弹出两个操作数计算再压回，栈中始终是尚未消费的中间结果，最后只剩答案。
// 每个元素至多入栈和出栈各一次。时间 O(n)，辅助 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0150.Evaluate%20Reverse%20Polish%20Notation/README.md
namespace method1 {
class Solution {
public:
    int evalRPN(vector<string>& tokens) {
        stack<int> stk;
        for (auto& t : tokens) {
            if (t.size() > 1 || isdigit(t[0])) {
                stk.push(stoi(t));
            } else {
                int y = stk.top();
                stk.pop();
                int x = stk.top();
                stk.pop();
                if (t[0] == '+')
                    stk.push(x + y);
                else if (t[0] == '-')
                    stk.push(x - y);
                else if (t[0] == '*')
                    stk.push(x * y);
                else
                    stk.push(x / y);
            }
        }
        return stk.top();
    }
};
}

// 解法 2 · 递归
// 以 dfs(tokens) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// Reverse Polish Notation works naturally with recursion because every operator applies to the two most recent values that come before it. If we process the expression from the end, every time we see: - a number → it is simply returned as a value - an operator → we recursively evaluate the two values that belong to it This creates a natural evaluation tree: - Each operator becomes a recursive call, - Each number becomes a bas…
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/evaluate-reverse-polish-notation.md
namespace method2 {
class Solution {
public:
    int dfs(vector<string>& tokens) {
        string token = tokens.back();
        tokens.pop_back();

        if (token != "+" && token != "-" &&
             token != "*" && token != "/")
        {
            return stoi(token);
        }

        int right = dfs(tokens);
        int left = dfs(tokens);

        if (token == "+") {
            return left + right;
        } else if (token == "-") {
            return left - right;
        } else if (token == "*") {
            return left * right;
        } else {
            return left / right;
        }
    }

    int evalRPN(vector<string>& tokens) {
        return dfs(tokens);
    }
};
}

// 解法 3 · 栈
// A stack fits Reverse Polish Notation perfectly because the most recent numbers are always the ones used next. As we scan the tokens: - When we see a number, we push it onto the stack. - When we see an operator, we pop the top two numbers, apply the operation, and push the result back. This way, the stack always holds the intermediate results, and the final remaining value is the answer. It is clean, efficient, and directly …
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/evaluate-reverse-polish-notation.md
namespace method3 {
class Solution {
public:
    int evalRPN(vector<string>& tokens) {
        stack<int> stack;
        for (const string& c : tokens) {
            if (c == "+") {
                int a = stack.top(); stack.pop();
                int b = stack.top(); stack.pop();
                stack.push(b + a);
            } else if (c == "-") {
                int a = stack.top(); stack.pop();
                int b = stack.top(); stack.pop();
                stack.push(b - a);
            } else if (c == "*") {
                int a = stack.top(); stack.pop();
                int b = stack.top(); stack.pop();
                stack.push(b * a);
            } else if (c == "/") {
                int a = stack.top(); stack.pop();
                int b = stack.top(); stack.pop();
                stack.push(b / a);
            } else {
                stack.push(stoi(c));
            }
        }
        return stack.top();
    }
};
}

using Solution = method1::Solution;
