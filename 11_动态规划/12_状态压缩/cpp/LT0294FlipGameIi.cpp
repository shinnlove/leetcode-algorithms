// LeetCode 294 · 翻转游戏 II / Flip Game II · Medium
// 配套笔记  ../LT_0294_动态规划_翻转游戏_II.md
// 手算样例 1（参数列表 → 参考结果）  ["++++"] → true
// 自测  为每一位写出对应对象。用只有一个置位的状态检验加入、移出或覆盖操作。
// 11_动态规划 / 12_状态压缩 · 全局 #1780
// https://leetcode.cn/problems/flip-game-ii/
// 状态压缩 + 记忆化搜索、Sprague-Grundy 定理、记忆化
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0294.Flip%20Game%20II/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/294.%20Flip%20Game%20II
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 状态压缩 + 记忆化搜索
// 以 dfs(mask) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 双方轮流翻 $++$，无法行动者负。状态可用长度为 $n$ 的位掩码表示 $+$ 的位置，枚举合法翻转后看对手是否必败。 同一掩码会反复出现，记忆化 $dfs(mask)$：存在一步使对手返回假则先手胜。
// 时间复杂度 O(n^2)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0294.Flip%20Game%20II/README.md
namespace method1 {
using ll = long long;

class Solution {
public:
    int n;
    unordered_map<ll, bool> memo;

    bool canWin(string currentState) {
        n = currentState.size();
        ll mask = 0;
        for (int i = 0; i < n; ++i)
            if (currentState[i] == '+') mask |= 1ll << i;
        return dfs(mask);
    }

    bool dfs(ll mask) {
        if (memo.count(mask)) return memo[mask];
        for (int i = 0; i < n - 1; ++i) {
            if ((mask & (1ll << i)) == 0 || (mask & (1ll << (i + 1))) == 0) continue;
            if (dfs(mask ^ (1ll << i) ^ (1ll << (i + 1)))) continue;
            memo[mask] = true;
            return true;
        }
        memo[mask] = false;
        return false;
    }
};
}

// 解法 2 · Sprague-Grundy 定理
// 记忆化搜索状态数为 $2^n$。连续的 $+$ 段彼此独立，可用 SG 函数：整局 SG 为各段异或，非零则先手胜。
// 时间复杂度 O(n^2)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0294.Flip%20Game%20II/README.md
namespace method2 {
class Solution {
public:
    bool canWin(string currentState) {
        int n = currentState.size();
        vector<int> sg(n + 1, -1);
        sg[0] = 0, sg[1] = 0;

        function<int(int)> win = [&](int i) {
            if (sg[i] != -1) return sg[i];
            vector<bool> vis(n);
            for (int j = 0; j < i - 1; ++j) vis[win(j) ^ win(i - j - 2)] = true;
            for (int j = 0; j < n; ++j)
                if (!vis[j]) return sg[i] = j;
            return 0;
        };

        int ans = 0, i = 0;
        // 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while (i < n) {
            int j = i;
            while (j < n && currentState[j] == '+') ++j;
            ans ^= win(j - i);
            i = j + 1;
        }
        return ans > 0;
    }
};
}


using Solution = method1::Solution;
