// LeetCode 753 · 破解保险箱 / Cracking the Safe · Hard
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #1867
// https://leetcode.cn/problems/cracking-the-safe/
// 欧拉回路
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0753.Cracking%20the%20Safe/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 欧拉回路
// 要构造最短字符串，使每个长度为 $n$ 的 $k$ 进制串都作为子串出现。总长下界为 $k^n+n-1$，对应德布鲁因序列。 把长 $n-1$ 的串看作点，再接一个字符就是一条边，边即一个密码。每个点出入度均为 $k$，存在欧拉回路，回路上的边序便是最短覆盖。 Hierholzer：从 $0$ 出发，边用整数 $u· 10+x$ 去重，递归走完再把字符追加（后序），最后补上起点的 $n-1$ 个零。
// 时间复杂度 O(k^n)，空间复杂度 O(k^n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0753.Cracking%20the%20Safe/README.md
namespace method1 {
class Solution {
public:
    string crackSafe(int n, int k) {
        unordered_set<int> vis;
        int mod = pow(10, n - 1);
        string ans;
        function<void(int)> dfs = [&](int u) {
            for (int x = 0; x < k; ++x) {
                int e = u * 10 + x;
                if (!vis.count(e)) {
                    vis.insert(e);
                    dfs(e % mod);
                    ans += (x + '0');
                }
            }
        };
        dfs(0);
        ans += string(n - 1, '0');
        return ans;
    }
};
}

// 解法 2 · 逐项维护状态
// 完整实现位于本题的 C++ 文件。返回处 `return result` 给出了这一版最终取值的位置。
// 时间 O(k^n)，空间 O(k^n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/cracking-the-safe.cpp
namespace method2 {
// Time:  O(k^n)
// Space: O(k^n)

// https://en.wikipedia.org/wiki/De_Bruijn_sequence
// https://en.wikipedia.org/wiki/Lyndon_word
class Solution {
public:
    string crackSafe(int n, int k) {
        const int M = pow(k, n - 1);
        vector<int> P;
        for (int i = 0; i < k; ++i) {
            for (int q = 0; q < M; ++q) {
                P.emplace_back(q * k + i);  // rotate: i*k^(n-1) + q => q*k + i
            }
        }
        const int total = pow(k, n);
        string result(n - 1, '0' + k - 1);
        for (int i = 0; i < total; ++i) {
            int j = i;
            // concatenation in lexicographic order of Lyndon words
            while (P[j] >= 0) {
                result.push_back('0' + j / M);
                auto Pj = P[j];
                P[j] = -1;
                j = Pj;
            }
        }
        return result;
    }
};
}

// 解法 3 · 哈希集合
// 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(k^n)，空间 O(k^n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/cracking-the-safe.cpp
namespace method3 {
class Solution {
public:
    string crackSafe(int n, int k) {
        const int M = pow(k, n - 1);
        int unique_rolling_hash = 0;
        string result(n - 1, '0');
        unordered_set<int> lookup;
        const int total = pow(k, n);
        while (lookup.size() < total) {
            for (int i = k - 1; i >= 0; --i) {  // preorder like traversal relative to initial result to avoid getting stuck, i.e. don't use 0 until there is no other choice
                const auto& new_unique_rolling_hash = unique_rolling_hash * k + i;
                if (!lookup.count(new_unique_rolling_hash)) {
                    lookup.emplace(new_unique_rolling_hash);
                    result.push_back('0' + i);
                    unique_rolling_hash = new_unique_rolling_hash % M;
                    break;
                }
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
