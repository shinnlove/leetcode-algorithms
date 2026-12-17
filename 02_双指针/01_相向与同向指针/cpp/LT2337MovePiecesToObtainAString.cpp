// LeetCode 2337 · 移动片段得到字符串 / Move Pieces to Obtain a String · Medium
// 配套笔记  ../LT_2337_双指针_移动片段得到字符串.md
// 手算样例 1（参数列表 → 参考结果）  ["_L__R__R_","L______RR"] → true
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #513
// https://leetcode.cn/problems/move-pieces-to-obtain-a-string/
// 双指针、题解实现、Queue
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2337.Move%20Pieces%20to%20Obtain%20a%20String/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/move-pieces-to-obtain-a-string.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针
// `L` 只能左移、`R` 只能右移，且二者不能穿过对方。 $n ≤ 10^5$，模拟逐步移动过慢。去掉空位后，两串的字母序列必须相同。 抽出非 `_` 字符及其下标。对应字母不同则失败；`L` 的起点不能在目标右侧，`R` 不能在目标左侧。 替换操作实际上是将 `L` 往左移动（`L` 左边为 `_` 时才能移动），`R` 往右移动（`R` 右边是 `_` 时才能移动），但 `L` 无法穿过 `R`。所以，如果去掉 `start` 和 `target` 中的所有 `_`，剩下的字符应该是相同的，否则返回 `false`。 我们使用双指针 $i$ 和 $j$ 从头到尾遍历 `start` 和 `target`： - 如果当前字符为 `L` 且 $i\lt j$，那么这个 `L` 无法向右移动，返回 `false`； - 如果当前字符为 `R` 且 $i\gt j$，那么这个 `R` 无法向左移动，返回 `false`。
// 时间复杂度 O(n)。其中 n 表示字符串 start 或 target 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2337.Move%20Pieces%20to%20Obtain%20a%20String/README.md
namespace method1 {
using pii = pair<int, int>;

class Solution {
public:
    bool canChange(string start, string target) {
        auto a = f(start);
        auto b = f(target);
        if (a.size() != b.size()) return false;
        for (int i = 0; i < a.size(); ++i) {
            auto x = a[i], y = b[i];
            if (x.first != y.first) return false;
            if (x.first == 1 && x.second < y.second) return false;
            if (x.first == 2 && x.second > y.second) return false;
        }
        return true;
    }

    vector<pair<int, int>> f(string s) {
        vector<pii> res;
        for (int i = 0; i < s.size(); ++i) {
            if (s[i] == 'L')
                res.push_back({1, i});
            else if (s[i] == 'R')
                res.push_back({2, i});
        }
        return res;
    }
};
}

// 解法 2 · 逐项维护状态
// 方法一先物化两份位置列表。双指针同步跳过 `_`，在原串上做同一组下标比较，省去额外数组，逻辑不变。
// 两条读指针单调前进。时间 O(n+m)，辅助 O(1)，n、m 是两路输入规模。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2337.Move%20Pieces%20to%20Obtain%20a%20String/README.md
namespace method2 {
class Solution {
public:
    bool canChange(string start, string target) {
        int n = start.size();
        int i = 0, j = 0;
        while (true) {
            while (i < n && start[i] == '_') ++i;
            while (j < n && target[j] == '_') ++j;
            if (i == n && j == n) return true;
            if (i == n || j == n || start[i] != target[j]) return false;
            if (start[i] == 'L' && i < j) return false;
            if (start[i] == 'R' && i > j) return false;
            ++i;
            ++j;
        }
    }
};
}

// 解法 3 · Queue
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/move-pieces-to-obtain-a-string.md
namespace method3 {
class Solution {
public:
    bool canChange(string start, string target) {
        int n = start.size();
        queue<int> startQ, targetQ;
        for (int i = 0; i < n; i++) {
            if (start[i] != '_') {
                startQ.push(i);
            }
            if (target[i] != '_') {
                targetQ.push(i);
            }
        }

        if (startQ.size() != targetQ.size()) {
            return false;
        }

        while (!startQ.empty()) {
            int i = startQ.front();
            int j = targetQ.front();
            startQ.pop();
            targetQ.pop();
            if (start[i] != target[j]) {
                return false;
            }
            if (start[i] == 'L' && i < j) {
                return false;
            }
            if (start[i] == 'R' && i > j) {
                return false;
            }
        }
        return true;
    }
};
}

using Solution = method1::Solution;
