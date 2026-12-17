// LeetCode 691 · 贴纸拼词 / Stickers to Spell Word · Hard
// 配套笔记  ../LT_0691_动态规划_贴纸拼词.md
// 手算样例 1（参数列表 → 参考结果）  [["with","example","science"],"thehat"] → 3
// 自测  为每一位写出对应对象。用只有一个置位的状态检验加入、移出或覆盖操作。
// 11_动态规划 / 12_状态压缩 · 全局 #1424
// https://leetcode.cn/problems/stickers-to-spell-word/
// BFS + 状态压缩、动态规划 (自顶向下) - I、动态规划 (自顶向下) - II
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0691.Stickers%20to%20Spell%20Word/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/stickers-to-spell-word.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS + 状态压缩
// $target$ 长度 $≤ 15$，每张贴纸可重复使用。对贴纸次数做搜索会重复同一「已拼出集合」。 用二进制表示 $target$ 各位是否已覆盖。从 $0$ 做 BFS，每层尝试每张贴纸把未覆盖字母尽量填上。到达全集的层数即最少贴纸数。
// 时间复杂度 O(2^n m(l + n))，空间复杂度 O(2^n)。其中 n 是字符串 target 的长度，而 m 和 l 分别是贴纸的数量和贴纸的平均长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0691.Stickers%20to%20Spell%20Word/README.md
namespace method1 {
class Solution {
public:
    int minStickers(vector<string>& stickers, string target) {
        int n = target.size();
        queue<int> q{{0}};
        vector<bool> vis(1 << n);
        vis[0] = true;
        for (int ans = 0; q.size(); ++ans) {
            for (int m = q.size(); m; --m) {
                int cur = q.front();
                q.pop();
                if (cur == (1 << n) - 1) {
                    return ans;
                }
                for (auto& s : stickers) {
                    int cnt[26]{};
                    int nxt = cur;
                    for (char& c : s) {
                        ++cnt[c - 'a'];
                    }
                    for (int i = 0; i < n; ++i) {
                        int j = target[i] - 'a';
                        if ((cur >> i & 1) == 0 && cnt[j] > 0) {
                            // 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                            nxt |= 1 << i;
                            --cnt[j];
                        }
                    }
                    if (!vis[nxt]) {
                        vis[nxt] = true;
                        q.push(nxt);
                    }
                }
            }
        }
        return -1;
    }
};
}

// 解法 2 · 动态规划 (自顶向下) - I
// We need to find the minimum number of stickers to spell the target string, where each sticker can be used multiple times. This is a classic memoization problem where we track which characters from the target still need to be covered. At each step, we pick a sticker that can help (contains the first remaining character) and recursively solve for the remaining characters.
// 时间: O(m * k *2 ^ n) 空间: O(m * k + 2 ^ n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/stickers-to-spell-word.md
namespace method2 {
class Solution {
    vector<unordered_map<char, int>> stickCount;
    unordered_map<string, int> dp;

public:
    int minStickers(vector<string>& stickers, string target) {
        stickCount.clear();
        dp.clear();

        for (const string& s : stickers) {
            unordered_map<char, int> countMap;
            for (char c : s) {
                countMap[c]++;
            }
            stickCount.push_back(countMap);
        }

        int res = dfs(target, unordered_map<char, int>());
        return res == INT_MAX ? -1 : res;
    }

private:
    int dfs(const string& t, unordered_map<char, int> stick) {
        if (t.empty()) return 0;
        if (dp.count(t)) return dp[t];

        int res = stick.empty() ? 0 : 1;
        string remainT;

        for (char c : t) {
            if (stick.count(c) && stick[c] > 0) {
                stick[c]--;
            } else {
                remainT += c;
            }
        }

        if (!remainT.empty()) {
            // 1. 给 used 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int used = INT_MAX;
            for (const auto& s : stickCount) {
                if (!s.count(remainT[0])) continue;
                int curr = dfs(remainT, unordered_map<char, int>(s));
                if (curr != INT_MAX) {
                    // 2. used 是滚动维护的历史最小值。新候选 curr 不能改进时保留原值。
                    used = min(used, curr);
                }
            }
            dp[remainT] = used;
            if (used != INT_MAX && res != INT_MAX) {
                // 3. 本轮对 res 的贡献是 used。手推时保留累加前后的两个值，检查是否多算了一次。
                res += used;
            } else {
                res = INT_MAX;
            }
        }

        return res;
    }
};
}

// 解法 3 · 动态规划 (自顶向下) - II
// This approach improves on the previous one by sorting the target string. When we sort the target, strings with the same character composition map to the same state, reducing the number of unique states. Instead of tracking the exact order of remaining characters, we only care about which characters and how many of each are needed.
// 时间: O(m * k *2 ^ n) 空间: O(m * k + 2 ^ n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/stickers-to-spell-word.md
namespace method3 {
class Solution {
private:
    unordered_map<string, int> dp;
    vector<unordered_map<char, int>> stickCount;

public:
    int minStickers(vector<string>& stickers, string target) {
        dp[""] = 0;
        for (const string& s : stickers) {
            unordered_map<char, int> counter;
            for (char c : s) {
                counter[c]++;
            }
            stickCount.push_back(counter);
        }

        // 1. 直接重排 target 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(target.begin(), target.end());
        int ans = dfs(target);
        return ans == INT_MAX ? -1 : ans;
    }

    int dfs(const string& t) {
        if (dp.find(t) != dp.end()) {
            // 2. 需要交出的状态是 dp[t]。从这一格反推，检查最小输入时是否已经填入了正确初值。
            return dp[t];
        }

        unordered_map<char, int> tarMp;
        for (char c : t) {
            tarMp[c]++;
        }

        // 3. 给 res 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int res = INT_MAX;
        for (auto& s : stickCount) {
            if (s.find(t[0]) == s.end()) {
                continue;
            }

            string remainT;
            for (const auto& [c, count] : tarMp) {
                int need = count - (s.count(c) ? s.at(c) : 0);
                remainT.append(max(0, need), c);
            }

            sort(remainT.begin(), remainT.end());
            int cur = dfs(remainT);
            if (cur == INT_MAX) cur--;
            res = min(res, 1 + cur);
        }

        dp[t] = res;
        return res;
    }
};
}

using Solution = method1::Solution;
