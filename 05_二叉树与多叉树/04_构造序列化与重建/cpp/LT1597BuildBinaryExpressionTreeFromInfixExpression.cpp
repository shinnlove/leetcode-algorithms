// LeetCode 1597 · 根据中缀表达式构造二叉表达式树 / Build Binary Expression Tree From Infix Expression · Hard
// 配套笔记  ../LT_1597_二叉树与多叉树_根据中缀表达式构造二叉表达式树.md
// 手算样例 1（参数列表 → 参考结果）  ["2+3*4"] → ["+","2","*",null,null,"3","4"]
// 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
// 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #1958
// https://leetcode.cn/problems/build-binary-expression-tree-from-infix-expression/
// 运算符优先级与双栈
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/build-binary-expression-tree-from-infix-expression.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 运算符优先级与双栈
// 数字压入操作数栈。同级的左结合运算先归约，右括号使归约持续到左括号；每次弹出右子树后再弹左子树。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/build-binary-expression-tree-from-infix-expression.cpp
namespace method1 {
// Time:  O(n)
// Space: O(n)

// Support +, -, *, /.
class Solution {
public:
    Node* expTree(string s) {
        static const unordered_map<char, int> precedence = {{'+', 0}, {'-', 0}, {'*', 1}, {'/', 1}};

        stack<Node *> operands;
        stack<char> operators;
        int64_t operand = 0;
        for (int i = 0; i < size(s); ++i) {
            if (isdigit(s[i])) {
                operand = operand * 10 + s[i] - '0';
                if (i + 1 == size(s) || !isdigit(s[i + 1])) {
                    operands.emplace(new Node(operand + '0'));
                    operand = 0;
                }
            } else if (s[i] == '(') {
                operators.emplace(s[i]);
            } else if (s[i] == ')') {
                while (!empty(operators) && operators.top() != '(') {
                    compute(&operands, &operators);
                }
                operators.pop();
            } else if (precedence.count(s[i])) {
                while (!empty(operators) && precedence.count(operators.top()) && 
                       precedence.at(operators.top()) >= precedence.at(s[i])) {
                     compute(&operands, &operators);
                }
                operators.emplace(s[i]);
            }
        }
        while (!empty(operators)) {
            compute(&operands, &operators);
        }
        return operands.top();
    }

private:
    template<typename T>
    void compute(stack<T> *operands, stack<char> *operators) {
        const auto right = operands->top(); operands->pop();
        const auto left = operands->top(); operands->pop();
        const char op = operators->top(); operators->pop();
        operands->emplace(new Node(op, left, right));
    }
};
}

using Solution = method1::Solution;
