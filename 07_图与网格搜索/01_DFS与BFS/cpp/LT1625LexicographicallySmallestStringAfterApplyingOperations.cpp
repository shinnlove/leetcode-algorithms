// LeetCode 1625 · 执行操作后字典序最小的字符串 / Lexicographically Smallest String After Applying Operations · Medium
// 配套笔记  ../LT_1625_图与网格搜索_执行操作后字典序最小的字符串.md
// 手算样例 1（参数列表 → 参考结果）  ["5525",9,2] → "2050"
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #1840
// https://leetcode.cn/problems/lexicographically-smallest-string-after-applying-operations/
// BFS、枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1625.Lexicographically%20Smallest%20String%20After%20Applying%20Operations/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 累加与轮转可反复施加，状态图的每个结点至多两条出边。字符串长度不超过 $100$ 且仅含数字，可达状态远小于 $10^{100}$，可用 BFS 穷尽。 从 $s$ 出发，对奇数位统一加 $a$（模 $10$）以及右旋 $b$ 位，用集合去重，遍历中维护字典序最小串。
// 时间复杂度 O(10^2 n^2)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1625.Lexicographically%20Smallest%20String%20After%20Applying%20Operations/README.md
namespace method1 {
class Solution {
public:
    string findLexSmallestString(string s, int a, int b) {
        queue<string> q{{s}};
        unordered_set<string> vis{{s}};
        string ans = s;
        int n = s.size();
        while (!q.empty()) {
            s = q.front();
            q.pop();
            // ans 是滚动维护的历史最小值。新候选 s 不能改进时保留原值。
            ans = min(ans, s);
            string t1 = s;
            for (int i = 1; i < n; i += 2) {
                t1[i] = (t1[i] - '0' + a) % 10 + '0';
            }
            string t2 = s.substr(n - b) + s.substr(0, n - b);
            for (auto& t : {t1, t2}) {
                if (!vis.count(t)) {
                    vis.insert(t);
                    q.emplace(t);
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 枚举
// 方法一按图搜索，队列与哈希有额外开销。累加周期为 $10$，轮转周期不超过 $n$，且 $b$ 为偶数时累加只影响奇数位。 因此先枚举至多 $n$ 次轮转，再对奇数位枚举 $10$ 次累加；若 $b$ 为奇数，偶数位也可累加，再套一层 $10$ 次枚举，直接取最小串。
// 时间复杂度 O(10^2 n^2)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1625.Lexicographically%20Smallest%20String%20After%20Applying%20Operations/README.md
namespace method2 {
class Solution {
public:
    string findLexSmallestString(string s, int a, int b) {
        int n = s.size();
        string ans = s;
        for (int i = 0; i < n; ++i) {
            s = s.substr(n - b) + s.substr(0, n - b);
            for (int j = 0; j < 10; ++j) {
                for (int k = 1; k < n; k += 2) {
                    s[k] = (s[k] - '0' + a) % 10 + '0';
                }
                if (b & 1) {
                    for (int p = 0; p < 10; ++p) {
                        for (int k = 0; k < n; k += 2) {
                            s[k] = (s[k] - '0' + a) % 10 + '0';
                        }
                        // ans 是滚动维护的历史最小值。新候选 s 不能改进时保留原值。
                        ans = min(ans, s);
                    }
                } else {
                    ans = min(ans, s);
                }
            }
        }
        return ans;
    }
};
}

// 解法 3 · 递归调用实现
// 时间 O(100 * n^2) = O(n^2)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lexicographically-smallest-string-after-applying-operations.cpp
namespace method3 {
// Time:  O(100 * n^2) = O(n^2)
// Space: O(1)

class Solution {
public:
    string findLexSmallestString(string s, int a, int b) {
        string result = s;
        vector<bool> even(10);
        while (!even[s[0] - '0']) {  // at most O(10) times
            even[s[0] - '0'] = true;
            vector<bool> odd(10);
            while (!odd[s[1] - '0']) {  // at most O(10) times
                odd[s[1] - '0'] = true;
                int best_rotate = 0;
                vector<bool> lookup(size(s));
                for (int i = b; !lookup[i]; i = (i + b) % size(s)) {  // find best rotation, at most O(n) times
                    lookup[i] = true;
                    if (less(s, i, best_rotate)) {  // O(n) time
                        best_rotate = i;
                    }
                }
                result = min(result, s.substr(best_rotate) + s.substr(0, best_rotate));                
                for (int k = 1; k < s.size(); k += 2) {  // flip odd index
                    s[k] = '0' + (s[k] - '0' + a) % 10;
                }
            }
            if (b % 2) {  // if rotate length is odd, even index could be also flipped
                for (int k = 0; k < size(s); k += 2) {  // flip even index
                    s[k] = '0' + (s[k] - '0' + a) % 10;
                }
            }
        }
        return result;
    }

private:
    bool less(const string &s, int i, int j) {
        for (int k = 0; k < size(s); ++k) {
            if (s[(k + i) % size(s)] != s[(k + j) % size(s)]) {
                return s[(k + i) % size(s)] < s[(k + j) % size(s)];
            }
        }
        return false;
    }
};
}

using Solution = method1::Solution;
