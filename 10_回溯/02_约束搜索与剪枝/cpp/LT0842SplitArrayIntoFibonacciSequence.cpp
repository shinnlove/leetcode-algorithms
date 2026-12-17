// LeetCode 842 · 将数组拆分成斐波那契序列 / Split Array into Fibonacci Sequence · Medium
// 配套笔记  ../LT_0842_回溯_将数组拆分成斐波那契序列.md
// 手算样例 1（参数列表 → 参考结果）  ["1101111"] → [11,0,11,11]
// 自测  沿一个必然失败的分支走到返回处。下一个兄弟分支不应继承上一个分支的临时选择。
// 10_回溯 / 02_约束搜索与剪枝 · 全局 #1509
// https://leetcode.cn/problems/split-array-into-fibonacci-sequence/
// 回溯 + 剪枝
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0842.Split%20Array%20into%20Fibonacci%20Sequence/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 回溯 + 剪枝
// 以 dfs(j + 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 把数字串拆成至少三项的斐波那契序列，且每项为 $32$ 位整数。串长 $≤ 200$，前两项确定后其余被完全决定，适合回溯。 枚举下一项的结束位置，禁止前导零，超上界或已大于前两项之和则剪枝。已有两项时必须恰好等于其和。搜到末尾且长度大于 $2$ 即成功。
// 时间复杂度 O(n log^2 M)，空间复杂度 O(n)。其中 n 和 M 分别是字符串 num 的长度和整型数的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0842.Split%20Array%20into%20Fibonacci%20Sequence/README.md
namespace method1 {
class Solution {
public:
    vector<int> splitIntoFibonacci(string num) {
        int n = num.size();
        vector<int> ans;
        function<bool(int)> dfs = [&](int i) -> bool {
            if (i == n) {
                return ans.size() > 2;
            }
            long long x = 0;
            for (int j = i; j < n; ++j) {
                if (j > i && num[i] == '0') {
                    break;
                }
                x = x * 10 + num[j] - '0';
                if (x > INT_MAX || (ans.size() > 1 && x > (long long) ans[ans.size() - 1] + ans[ans.size() - 2])) {
                    break;
                }
                if (ans.size() < 2 || x == (long long) ans[ans.size() - 1] + ans[ans.size() - 2]) {
                    ans.push_back(x);
                    if (dfs(j + 1)) {
                        return true;
                    }
                    // 撤回刚才的选择，使兄弟分支从相同的前缀继续搜索。
                    ans.pop_back();
                }
            }
            return false;
        };
        dfs(0);
        return ans;
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(n^3)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/split-array-into-fibonacci-sequence.cpp
namespace method2 {
// Time:  O(n^3)
// Space: O(n)

class Solution {
public:
    vector<int> splitIntoFibonacci(string S) {
        for (int i = 0, a = 0; i + 2 < S.length(); ++i) {
            a = 10 * a + S[i] - '0';
            for (int j = i + 1, b = 0; j + 1 < S.length(); ++j) {
                b = 10 * b + S[j] - '0';
                vector<int> fib = {a, b};
                int k = j + 1;
                // 边界自测  令 k 恰好等于 S.length()，不会进入循环体。若改变比较符号，最小反例是什么？
                while (k < S.length()) {
                    if (fib[fib.size() - 2] > numeric_limits<int>::max() - fib[fib.size() - 1]) {
                        break;
                    }
                    auto c = fib[fib.size() - 2] + fib[fib.size() - 1];
                    auto l = startswith(S, k, c);
                    if (l == 0) {
                        break;
                    }
                    fib.emplace_back(c);
                    k += l;
                }
                if (k == S.length()) {
                    return fib;
                }
                if (b == 0) {
                    break;
                }
            }
            if (a == 0) {
                break;
            }
        }
        return {};
    }

private:
    int startswith(const string& S, int k, int x) {
        int y = 0;
        for (int i = k; i < S.length(); ++i) {
            y = 10 * y + S[i] - '0';
            if (y == x) {
                return i - k + 1;
            } else if (y > x) {
                break;
            }
        }
        return 0;
    }
};
}

using Solution = method1::Solution;
