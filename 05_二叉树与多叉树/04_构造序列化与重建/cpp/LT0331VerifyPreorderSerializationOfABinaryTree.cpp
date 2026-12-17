// LeetCode 331 · 验证二叉树的前序序列化 / Verify Preorder Serialization of a Binary Tree · Medium
// 配套笔记  ../LT_0331_二叉树与多叉树_验证二叉树的前序序列化.md
// 手算样例 1（参数列表 → 参考结果）  ["9,3,4,#,#,1,#,#,2,#,6,#,#"] → true
// 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
// 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #1641
// https://leetcode.cn/problems/verify-preorder-serialization-of-a-binary-tree/
// 栈、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0331.Verify%20Preorder%20Serialization%20of%20a%20Binary%20Tree/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/331.%20Verify%20Preorder%20Serialization%20of%20a%20Binary%20Tree
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 栈
// 判断逗号分隔的先序序列是否对应一棵二叉树。结点有两个孩子，空孩子为 `#`。计数槽位可做，也可用栈归约。 遇到 `值 # #` 说明一棵叶子子树已完成，将其收成一个 `#`。反复归约后若只剩一个 `#`，则整棵树合法。非空结点后必须能配上两棵子树，否则栈无法收干净。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 preorder 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0331.Verify%20Preorder%20Serialization%20of%20a%20Binary%20Tree/README.md
namespace method1 {
class Solution {
public:
    bool isValidSerialization(string preorder) {
        vector<string> stk;
        stringstream ss(preorder);
        string s;
        while (getline(ss, s, ',')) {
            stk.push_back(s);
            while (stk.size() >= 3 && stk[stk.size() - 1] == "#" && stk[stk.size() - 2] == "#" && stk[stk.size() - 3] != "#") {
                stk.pop_back();
                stk.pop_back();
                stk.pop_back();
                stk.push_back("#");
            }
        }
        return stk.size() == 1 && stk[0] == "#";
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/331.%20Verify%20Preorder%20Serialization%20of%20a%20Binary%20Tree
namespace method2 {
class Solution {
 public:
  bool isValidSerialization(string preorder) {
    int degree = 1;  // out-degree (children) - in-degree (parent)
    istringstream iss(preorder);

    for (string node; getline(iss, node, ',');) {
      if (--degree < 0)
        return false;
      if (node != "#")
        degree += 2;
    }

    return degree == 0;
  }
};
}

// 解法 3 · 递归调用实现
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/verify-preorder-serialization-of-a-binary-tree.cpp
namespace method3 {
// Time:  O(n)
// Space: O(1)

class Solution {
public:
    bool isValidSerialization(string preorder) {
        if (preorder.empty()) {
            return false;
        }
        Tokenizer tokens(preorder);
        int depth = 0; 
        int i = 0;
        for (; i < tokens.size() && depth >= 0; ++i) {
            if (tokens.get_next() == "#") {
                --depth;
            } else {
                ++depth;
            }
        }
        return i == tokens.size() && depth < 0;  
    }

    class Tokenizer {
    public:
        Tokenizer(const string& str) : str_(str), i_(0), cnt_(0) {
            size_ = count(str_.cbegin(), str_.cend(), ',') + 1;
        }

        string get_next() {
            string next;
            // 边界自测  令 cnt_ 恰好等于 size_，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (cnt_ < size_) {
                size_t j =  str_.find(",", i_);
                next = str_.substr(i_, j - i_);
                i_ = j + 1;
                ++cnt_;
            }
            return next;
        }

        size_t size() {
            return size_;
        }

    private:
        const string& str_;
        size_t size_;
        size_t cnt_;
        size_t i_;
    };

};
}

using Solution = method1::Solution;
