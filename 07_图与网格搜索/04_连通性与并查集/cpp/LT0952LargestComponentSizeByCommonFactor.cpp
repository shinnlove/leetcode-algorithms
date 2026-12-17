// LeetCode 952 · 按公因数计算最大组件大小 / Largest Component Size by Common Factor · Hard
// 配套笔记  ../LT_0952_图与网格搜索_按公因数计算最大组件大小.md
// 手算样例 1（参数列表 → 参考结果）  [[4,6,15,35]] → 4
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1885
// https://leetcode.cn/problems/largest-component-size-by-common-factor/
// 数学 + 并查集
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0952.Largest%20Component%20Size%20by%20Common%20Factor/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数学 + 并查集
// 有公因数大于 $1$ 的数相连，求最大连通块。两两求 $\gcd$ 为平方级， $n≤ 2× 10^4$ 不可行。把每个数与其所有因数在并查集中合并，同一因数的数自然连通。最后统计各数根结点的频数最大值。
// n 个数、最大值 M。试除分解的保守上界 O(n√M)，随后并查集合并；索引与并查集按具体实现 O(M+n) 空间上界。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0952.Largest%20Component%20Size%20by%20Common%20Factor/README.md
namespace method1 {
class UnionFind {
public:
    vector<int> p;
    int n;

    UnionFind(int _n)
        : n(_n)
        , p(_n) {
        iota(p.begin(), p.end(), 0);
    }

    void unite(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa != pb) p[pa] = pb;
    }

    int find(int x) {
        // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
        if (p[x] != x) p[x] = find(p[x]);
        return p[x];
    }
};

class Solution {
public:
    int largestComponentSize(vector<int>& nums) {
        int m = *max_element(nums.begin(), nums.end());
        UnionFind* uf = new UnionFind(m + 1);
        for (int v : nums) {
            int i = 2;
            while (i <= v / i) {
                if (v % i == 0) {
                    uf->unite(v, i);
                    uf->unite(v, v / i);
                }
                ++i;
            }
        }
        vector<int> cnt(m + 1);
        int ans = 0;
        for (int v : nums) {
            int t = uf->find(v);
            ++cnt[t];
            // 2. ans 是滚动维护的历史最大值。新候选 cnt[t] 不能改进时保留原值。
            ans = max(ans, cnt[t]);
        }
        return ans;
    }
};
}

// 解法 2 · 并查集、哈希计数
// n 个数、最大值 M。试除分解的保守上界 O(n√M)，随后并查集合并；索引与并查集按具体实现 O(M+n) 空间上界。
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/largest-component-size-by-common-factor.cpp
namespace method2 {
// Time:  O(f * n), f is the max number of unique prime factors
// Soace: O(p + n), p is the total number of unique primes

class Solution {
public:
    int largestComponentSize(vector<int>& A) {
        UnionFind union_find(A.size());
        unordered_map<int, int> nodesWithCommonFactor;
        for (int i = 0; i < A.size(); ++i) {
            for (const auto& factor : primeFactors(A[i])) {
                if (!nodesWithCommonFactor.count(factor)) {
                    nodesWithCommonFactor[factor] = i;
                }
                union_find.union_set(nodesWithCommonFactor[factor], i);
            }
         }
        return union_find.max_size();
    }

private:
    vector<int> primeFactors(int i) const {
        vector<int> result;
        int d = 2;
        if (i % d == 0) {
            while (i % d == 0) {
                i /= d;
            }
            result.emplace_back(d);
        }
        d = 3;
        for (d = 3; d * d <= i; d += 2) {
            if (i % d == 0) {
                while (i % d == 0) {
                    i /= d;
                }
                result.emplace_back(d);
            }
        }
        if (i != 1) {
            result.emplace_back(i);
        }
        return result;
    }

    class UnionFind {
        public:
            UnionFind(const int n) : set_(n), size_(n, 1) {
                iota(set_.begin(), set_.end(), 0);
            }

            int find_set(const int x) {
               if (set_[x] != x) {
                   set_[x] = find_set(set_[x]);  // Path compression.
               }
               return set_[x];
            }

            bool union_set(const int x, const int y) {
                int x_root = find_set(x), y_root = find_set(y);
                if (x_root == y_root) {
                    return false;
                }
                set_[min(x_root, y_root)] = max(x_root, y_root);
                size_[max(x_root, y_root)] += size_[min(x_root, y_root)];
                return true;
            }
        
            int max_size() const {
                return *max_element(size_.cbegin(), size_.cend());
            }

        private:
            vector<int> set_;
            vector<int> size_;
    };
};
}

// 解法 3 · 并查集
// 虽然这个题是hard题目，但是如果想明白了，很简单。任何两个数之间有相同的因子，就连接到一起，换句话说，可以把每个数字和它的所有因子进行链接，最后统计哪个因子上面的数字最多即可。 所以使用的方法是并查集，但是并不是把数组里面的两个元素进行合并，而是把每个数字和它所有的因子进行union。最后统计的数字也是某个因子上面的链接的数字的个数，因为这就是一条链的意思。 ![此处输入图片的描述][4] Python语言的效率比较慢，需要在find()的时候，做一次路径压缩。
// n 个数、最大值 M。试除分解的保守上界 O(n√M)，随后并查集合并；索引与并查集按具体实现 O(M+n) 空间上界。
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/900-999/952.%20Largest%20Component%20Size%20by%20Common%20Factor%20%E6%8C%89%E5%85%AC%E5%9B%A0%E6%95%B0%E8%AE%A1%E7%AE%97%E6%9C%80%E5%A4%A7%E7%BB%84%E4%BB%B6%E5%A4%A7%E5%B0%8F.md
namespace method3 {
class Solution {
public:
    int largestComponentSize(vector<int>& A) {
        int mn = *max_element(A.begin(), A.end());
        m_ = vector<int>(mn + 1, -1);
        for (int i = 0; i < mn; i++) {
            m_[i] = i;
        }
        const int N = A.size();
        for (int a : A) {
            for (int i = 2; i <= sqrt(a); i++){
                if (a % i == 0) {
                    u(a, i);
                    u(a, a / i);
                }
            }
        }
        unordered_map<int, int> count;
        for (int a : A) {
            count[f(a)] ++;
        }
        int res = 0;
        for (auto c : count) {
            // res 是滚动维护的历史最大值。新候选 c.second 不能改进时保留原值。
            res = max(res, c.second);
        }
        return res;
    }
private:
    vector<int> m_;
    vector<int> rank;
    int f(int a) {
        if (m_[a] == a)
            return a;
        m_[a] = f(m_[a]);
        return m_[a];
    }
    void u(int a, int b) {
        int pa = f(a);
        int pb = f(b);
        if (pa != pb) {
            m_[pa] = m_[pb];
        }
    }
};
}

using Solution = method1::Solution;
