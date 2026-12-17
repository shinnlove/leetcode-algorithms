// LeetCode 514 · 自由之路 / Freedom Trail · Hard
// 11_动态规划 / 03_子序列与字符串 · 全局 #1909
// https://leetcode.cn/problems/freedom-trail/
// 动态规划、递归、动态规划 (自顶向下)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0514.Freedom%20Trail/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/freedom-trail.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 转盘每次转到 $key$ 的下一个字符，可顺时可逆时，还要按确认键。若对每个字符枚举所有环上位置，朴素搜索分支随 `|key|` 增长。 设 $f[i][j]$ 为拼出 $key$ 前 $i+1$ 个字符且指针停在 $j$ 的最少步数。同一字符的候选位置可预处理。从上一字符的位置转移到当前位置，代价是环上较短弧长再加一次确认。最后在 $key$ 末字符的所有位置上取最小即可。
// 时间复杂度 O(mn^2)，空间复杂度 O(mn)。其中 m 和 n 分别是字符串 key 和 ring 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0514.Freedom%20Trail/README.md
namespace method1 {
class Solution {
public:
    int findRotateSteps(string ring, string key) {
        int m = key.size(), n = ring.size();
        vector<int> pos[26];
        for (int j = 0; j < n; ++j) {
            pos[ring[j] - 'a'].push_back(j);
        }
        int f[m][n];
        memset(f, 0x3f, sizeof(f));
        for (int j : pos[key[0] - 'a']) {
            f[0][j] = min(j, n - j) + 1;
        }
        for (int i = 1; i < m; ++i) {
            for (int j : pos[key[i] - 'a']) {
                for (int k : pos[key[i - 1] - 'a']) {
                    f[i][j] = min(f[i][j], f[i - 1][k] + min(abs(j - k), n - abs(j - k)) + 1);
                }
            }
        }
        int ans = 1 << 30;
        for (int j : pos[key[m - 1] - 'a']) {
            ans = min(ans, f[m - 1][j]);
        }
        return ans;
    }
};
}

// 解法 2 · 递归
// Imagine a circular dial with letters. To spell a word, we rotate the dial to align each required letter with the top position, then press a button. The challenge is finding the minimum total rotations. For each character in the key, we might have multiple positions on the ring that match. From our current position, we can rotate clockwise or counterclockwise to reach any matching position. We try all possibilities recursive…
// 时间: O(n ^ m) 空间: O(m) for recursion stack.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/freedom-trail.md
namespace method2 {
class Solution {
public:
    int findRotateSteps(string ring, string key) {
        return dfs(0, 0, ring, key);
    }

private:
    int dfs(int r, int k, const string& ring, const string& key) {
        if (k == key.size()) return 0;

        int res = INT_MAX;
        for (int i = 0; i < ring.size(); i++) {
            if (ring[i] == key[k]) {
                int minDist = min(abs(r - i), int(ring.size()) - abs(r - i));
                res = min(res, minDist + 1 + dfs(i, k + 1, ring, key));
            }
        }
        return res;
    }
};
}

// 解法 3 · 动态规划 (自顶向下)
// The plain recursion has overlapping subproblems. From the same ring position trying to match the same key index, we always get the same answer. Adding memoization avoids recomputing these states. The state is defined by two parameters: current ring position and current key index. There are at most `n * m` unique states, where `n` is the `ring` length and `m` is the `key` length.
// 时间: O(n ^ 2 * m) 空间: O(n * m)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/freedom-trail.md
namespace method3 {
class Solution {
    vector<vector<int>> dp;

public:
    int findRotateSteps(string ring, string key) {
        int n = ring.size();
        int m = key.size();
        dp.assign(n, vector<int>(m, -1));
        return dfs(0, 0, ring, key);
    }

private:
    int dfs(int r, int k, string& ring, string& key) {
        if (k == key.size()) return 0;
        if (dp[r][k] != -1) return dp[r][k];

        int res = INT_MAX;
        for (int i = 0; i < ring.size(); i++) {
            if (ring[i] == key[k]) {
                int minDist = min(abs(r - i), int(ring.size()) - abs(r - i));
                res = min(res, minDist + 1 + dfs(i, k + 1, ring, key));
            }
        }

        // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
        dp[r][k] = res;
        return res;
    }
};
}

using Solution = method1::Solution;
