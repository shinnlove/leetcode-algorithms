// LeetCode 1061 · 按字典序排列最小的等效字符串 / Lexicographically Smallest Equivalent String · Medium
// 配套笔记  ../LT_1061_图与网格搜索_按字典序排列最小的等效字符串.md
// 手算样例 1（参数列表 → 参考结果）  ["parker","morris","parser"] → "makkek"
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #939
// https://leetcode.cn/problems/lexicographically-smallest-equivalent-string/
// 并查集
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1061.Lexicographically%20Smallest%20Equivalent%20String/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 并查集
// 等价关系可传递，要把 $baseStr$ 每个字符换成其所在等价类的最小字母。 $26$ 个字母用并查集维护连通分量即可。 合并 $s1[i]$ 与 $s2[i]$ 时，总是把较大的根挂到较小的根上，使代表元即字典序最小字符。 最后对 $baseStr$ 每个字符输出其根对应的字母。 我们可以使用并查集来处理等价字符的关系。每个字符可以看作一个节点，等价关系可以看作是连接这些节点的边。通过并查集，我们可以将所有等价的字符归为一类，并且在查询时能够快速找到每个字符的代表元素。我们在进行合并操作时，始终将代表元素设置为字典序最小的字符，这样可以确保最终得到的字符串是按字典序排列的最小等价字符串。
// 时间复杂度 O((n + m) log ／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 s1 和 s2 的长度，而 m 是字符串 baseStr 的长度，而 ／\Sigma／ 是字符集的大小，本题中 ／\Sigma／ = 26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1061.Lexicographically%20Smallest%20Equivalent%20String/README.md
namespace method1 {
class Solution {
public:
    string smallestEquivalentString(string s1, string s2, string baseStr) {
        vector<int> p(26);
        iota(p.begin(), p.end(), 0);
        auto find = [&](this auto&& find, int x) -> int {
            if (p[x] != x) {
                // 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x]);
            }
            return p[x];
        };
        for (int i = 0; i < s1.length(); ++i) {
            int x = s1[i] - 'a';
            int y = s2[i] - 'a';
            int px = find(x), py = find(y);
            if (px < py) {
                p[py] = px;
            } else {
                p[px] = py;
            }
        }
        string s;
        for (char c : baseStr) {
            s.push_back('a' + find(c - 'a'));
        }
        return s;
    }
};
}

// 解法 2 · 不相交集、递归调用实现
// 时间 O(nlog*n) ~= O(n), n is the length of S，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lexicographically-smallest-equivalent-string.cpp
namespace method2 {
// Time:  O(nlog*n) ~= O(n), n is the length of S
// Space: O(n)

class Solution {
public:
    string smallestEquivalentString(string A, string B, string S) {
        UnionFind union_find(26);
        for (int i = 0; i < A.length(); ++i) {
            union_find.union_set(A[i] - 'a', B[i] - 'a');
        }
        string result;
        for (int i = 0; i < S.length(); ++i) {
            const auto& parent = union_find.find_set(S[i] - 'a');
            result.push_back(parent + 'a');
        }
        return result;
    }
    
private:
    class UnionFind {
    public:
        UnionFind(const int n) : set_(n) {
            iota(set_.begin(), set_.end(), 0);
        }
        
        int find_set(const int x) {
           if (set_[x] != x) {
               set_[x] = find_set(set_[x]);  // Path compression.
           }
           return set_[x];
        }

        void union_set(const int x, const int y) {
            int x_root = find_set(x), y_root = find_set(y);
            if (x_root != y_root) {
                set_[max(x_root, y_root)] = min(x_root, y_root);
            }
        }

    private:
        vector<int> set_;
    };
};
}

using Solution = method1::Solution;
