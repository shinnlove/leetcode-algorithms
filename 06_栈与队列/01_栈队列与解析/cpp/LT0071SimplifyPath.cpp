// LeetCode 71 · 简化路径 / Simplify Path · Medium
// 配套笔记  ../LT_0071_栈与队列_简化路径.md
// 路径段栈处理点与双点。
// 手算样例 1（参数列表 → 参考结果）  ["/home/"] → "/home"
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #111
// https://leetcode.cn/problems/simplify-path/
// 栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0071.Simplify%20Path/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 栈
// Unix 风格路径由目录名与斜杠组成，规范过程需要消除多余斜杠、当前目录 `'.'` 以及返回上级 `'..'`。反复字符串替换在 $n ≤ 3000$ 时时间上可以接受，但连续斜杠与连续 `'..'` 叠加时规则交叉，顺序不易一次写对。 路径的本质是目录的进退：有效名字应能被 `'..'` 撤销，空段与 `'.'` 不改变当前位置。这是后进先出的结构，因此用栈保存从根到当前的目录序列。按 `'/'` 切分后逐段处理，根之上不能再退，最后将栈中目录拼成规范路径。 我们先将路径按照 `'/'` 分割成若干个子串，然后遍历每个子串，根据子串的内容进行如下操作： - 若子串为空，或者为 `'.'`，则不做任何操作，因为 `'.'` 表示当前目录； - 若子串为 `'..'`，则需要将栈顶元素弹出，因为 `'..'` 表示上一级目录； - 若子串为其他字符串，则将该子串入栈，因为该子串表示当前目录的子目录。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为路径的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0071.Simplify%20Path/README.md
namespace method1 {
class Solution {
public:
    string simplifyPath(string path) {
        deque<string> stk;
        stringstream ss(path);
        string t;
        while (getline(ss, t, '/')) {
            if (t == "" || t == ".") {
                continue;
            }
            if (t == "..") {
                if (!stk.empty()) {
                    stk.pop_back();
                }
            } else {
                stk.push_back(t);
            }
        }
        if (stk.empty()) {
            return "/";
        }
        string ans;
        for (auto& s : stk) {
            ans += "/" + s;
        }
        return ans;
    }
};
}

// 解法 2 · 栈 - I
// A Unix-style path can contain special directory references: `.` means the current directory (stay in place), and `..` means the parent directory (go up one level). Multiple slashes should be treated as a single separator. A stack is ideal here because navigating to a parent directory is just like popping from a stack, while entering a subdirectory is like pushing onto it.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/simplify-path.md
namespace method2 {
class Solution {
public:
    string simplifyPath(string path) {
        vector<string> stack;
        string cur;

        for (char c : path + "/") {
            if (c == '/') {
                if (cur == "..") {
                    if (!stack.empty()) stack.pop_back();
                } else if (!cur.empty() && cur != ".") {
                    stack.push_back(cur);
                }
                cur.clear();
            } else {
                cur += c;
            }
        }

        string result = "/";
        for (int i = 0; i < stack.size(); ++i) {
            if (i > 0) result += "/";
            result += stack[i];
        }

        return result;
    }
};
}

// 解法 3 · 递归调用实现
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/simplify-path.cpp
namespace method3 {
// Time:  O(n)
// Space: O(n)

class Solution {
public:
    string simplifyPath(string path) {
        vector<string> names;
        vector<string> tokens(move(split(path, '/')));
        for (const auto& token : tokens) {
            if (token == ".." && !names.empty()) {
                names.pop_back();
            } else if (token != ".." && token != "." && !token.empty()) {
                names.emplace_back(token);
            }
        }
        return string("/").append(join(names, '/'));
    }

private:
    // Split string by delimitor.
    vector<string> split(const string& s, const char delim) {
        vector<string> tokens;
        stringstream ss(s);
        string token;
        while (getline(ss, token, delim)) {
            tokens.emplace_back(token);
        }
        return tokens;
    }

    // Join strings with delimitor.
    string join(const vector<string>& names, const char delim) {
        ostringstream ss;
        if (!names.empty()) {
            const string delim_str(1, delim);
            copy(names.cbegin(), prev(names.cend()),
                 ostream_iterator<string>(ss, delim_str.c_str()));
            ss << names.back();
        }
        return ss.str();
    }
};
}

using Solution = method1::Solution;
