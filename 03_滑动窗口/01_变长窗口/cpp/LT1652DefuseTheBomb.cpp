// LeetCode 1652 · 拆炸弹 / Defuse the Bomb · Easy
// 配套笔记  ../LT_1652_滑动窗口_拆炸弹.md
// 手算样例 1（参数列表 → 参考结果）  [[5,7,1,4],3] → [12,10,16,13]
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #782
// https://leetcode.cn/problems/defuse-the-bomb/
// 模拟、前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1652.Defuse%20the%20Bomb/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 环形数组上每个位置替换为后 $k$ 项或前 $\lvert k \rvert$ 项之和， $k=0$ 则全零。 $n$ 与 $\lvert k \rvert$ 都很小，直接按定义累加即可。 下标对 $n$ 取模处理环；正 $k$ 扫 $[i+1,i+k]$，负 $k$ 扫 $[i+k,i)$。
// 时间复杂度 O(n／k／)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1652.Defuse%20the%20Bomb/README.md
namespace method1 {
class Solution {
public:
    vector<int> decrypt(vector<int>& code, int k) {
        int n = code.size();
        vector<int> ans(n);
        if (k == 0) {
            return ans;
        }
        for (int i = 0; i < n; ++i) {
            if (k > 0) {
                // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                for (int j = i + 1; j < i + k + 1; ++j) {
                    ans[i] += code[j % n];
                }
            } else {
                for (int j = i + k; j < i; ++j) {
                    ans[i] += code[(j + n) % n];
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 前缀和
// 方法一对每个 $i$ 重复相加。把数组拼接一份求前缀和后，任意环形区间变成两次前缀相减，总时间 $O(n)$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 code 数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1652.Defuse%20the%20Bomb/README.md
namespace method2 {
class Solution {
public:
    vector<int> decrypt(vector<int>& code, int k) {
        int n = code.size();
        vector<int> ans(n);
        if (k == 0) {
            return ans;
        }
        vector<int> s(n << 1 | 1);
        for (int i = 0; i < n << 1; ++i) {
            s[i + 1] = s[i] + code[i % n];
        }
        for (int i = 0; i < n; ++i) {
            // 边界自测  令 k 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (k > 0) {
                ans[i] = s[i + k + 1] - s[i + 1];
            } else {
                ans[i] = s[i + n] - s[i + k + n];
            }
        }
        return ans;
    }
};
}

// 解法 3 · 前缀和
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/defuse-the-bomb.cpp
namespace method3 {
// Time:  O(n)
// Space: O(1)

class Solution {
public:
    vector<int> decrypt(vector<int>& code, int k) {
        vector<int> result(size(code));
        if (k == 0) {
            return result;
        }
        int left = 1, right = k;
        // 边界自测  令 k 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
        if (k < 0) {
            k = -k;
            left = size(code) - k, right = size(code) - 1;
        }
        int total = accumulate(begin(code) + left, begin(code) + right + 1, 0);
        for (int i = 0; i < size(code); ++i) {
            result[i] = total;
            total -= code[left++ % size(code)];
            total += code[++right % size(code)];
        }
        return result;
    }
};
}

using Solution = method1::Solution;
