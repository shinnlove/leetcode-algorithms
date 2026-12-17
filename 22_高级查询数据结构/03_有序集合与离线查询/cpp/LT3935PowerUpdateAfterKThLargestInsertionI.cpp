// LeetCode 3935 · 插入后第 K 大更新的幂 I / Power Update After K-th Largest Insertion I · Medium
// 配套笔记  ../LT_3935_高级查询数据结构_插入后第_K_大更新的幂_I.md
// 手算样例 1（参数列表 → 参考结果）  [[2],4,[[3,1],[1,2]]] → [64,4096]
// 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
// 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1805
// https://leetcode.cn/problems/power-update-after-k-th-largest-insertion-i/
// 两个有序集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3935.Power%20Update%20After%20K-th%20Largest%20Insertion%20I/README.md
#include <bits/stdc++.h>
#include <ext/pb_ds/assoc_container.hpp>
#include <ext/pb_ds/tree_policy.hpp>
#include <vector>
using namespace std;

// 解法 1 · 两个有序集合
// 询问中 $k$ 在相邻两次之间变化不超过 $10$，适合把「当前第 $k$ 大所在的一侧」做成滑动窗口。用两个有序集合 $l$、 $r$ 分割数组： $r$ 始终保存最大的 $k$ 个元素。 插入新值后先放进 $r$，再按 $|r|$ 与 $k$ 的关系在两侧之间搬运最小/最大元素，使 $r[0]$ 恰为第 $k$ 大，再快速幂更新 $p$。 相邻 $k$ 变化很小，摊还搬运次数有限。
// 时间复杂度 O((n + m) log (n + m))，空间复杂度 O(n + m)。其中 n 和 m 分别是 nums 和 queries 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3935.Power%20Update%20After%20K-th%20Largest%20Insertion%20I/README.md
namespace method1 {
class Solution {
public:
    using ll = long long;

    void add(map<int, int>& mp, int x) {
        ++mp[x];
    }

    void remove(map<int, int>& mp, int x) {
        if (--mp[x] == 0) {
            mp.erase(x);
        }
    }

    ll qpow(ll a, int b, int mod) {
        ll ans = 1;

        while (b) {
            if (b & 1) {
                ans = ans * a % mod;
            }

            a = a * a % mod;
            b >>= 1;
        }

        return ans;
    }

    vector<int> powerUpdate(vector<int>& nums, int p, vector<vector<int>>& queries) {
        map<int, int> l, r;

        int sz1 = 0, sz2 = nums.size();

        for (int x : nums) {
            add(r, x);
        }

        const int mod = 1e9 + 7;

        vector<int> ans;

        for (auto& q : queries) {
            int val = q[0];
            int k = q[1];

            add(r, val);
            ++sz2;

            int v = r.begin()->first;

            remove(r, v);
            --sz2;

            add(l, v);
            ++sz1;

            // 边界自测  令 sz2 恰好等于 k，不会进入循环体。若改变比较符号，最小反例是什么？
            while (sz2 < k) {
                v = l.rbegin()->first;

                remove(l, v);
                --sz1;

                add(r, v);
                ++sz2;
            }

            while (sz2 > k) {
                v = r.begin()->first;

                remove(r, v);
                --sz2;

                add(l, v);
                ++sz1;
            }

            int x = r.begin()->first;

            p = qpow(p, x, mod);

            ans.push_back(p);
        }

        return ans;
    }
};
}

// 解法 2 · 有序列表
// 方法一要维护两个有序集合并按 $k$ 搬运。本题数据范围同样允许一份有序列表：插入后直接取 $sl[-k]$ 作为第 $k$ 大。 实现更短，不再依赖「 $k$ 变化幅度小」这一条件，常数与代码量都更低。
// 时间复杂度 O((n + m) log (n + m))，空间复杂度 O(n + m)。其中 n 和 m 分别是 nums 和 queries 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3935.Power%20Update%20After%20K-th%20Largest%20Insertion%20I/README.md
namespace method2 {

using namespace std;
using namespace __gnu_pbds;

template <typename T>
using ordered_multiset = tree<pair<T, int>, null_type, less<pair<T, int>>,
    rb_tree_tag, tree_order_statistics_node_update>;

class Solution {
public:
    vector<int> powerUpdate(vector<int>& nums, int p, vector<vector<int>>& queries) {
        vector<int> ans;
        ordered_multiset<int> sl;
        const int mod = 1e9 + 7;

        for (int i = 0; i < nums.size(); i++) {
            sl.insert({nums[i], i});
        }

        int next_id = nums.size();

        auto mod_pow = [&](long long base, long long exp) -> long long {
            long long result = 1;
            base %= mod;
            // 边界自测  令 exp 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
            while (exp > 0) {
                if (exp & 1) result = (result * base) % mod;
                base = (base * base) % mod;
                exp >>= 1;
            }
            return result;
        };

        for (const auto& query : queries) {
            int val = query[0];
            int k = query[1];

            sl.insert({val, next_id++});

            auto it = sl.find_by_order(sl.size() - k);
            int kth_largest = it->first;

            p = mod_pow(p, kth_largest);
            ans.push_back(p);
        }

        return ans;
    }
};
}

// 解法 3 · 排序, coordinate compression, fenwick 树, fast exponentiation
// 时间 O((n + q) * log(n * q) + q * logr)，空间 O(n + q)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/power-update-after-k-th-largest-insertion-i.cpp
namespace method3 {
class Solution {
public:
    vector<int> powerUpdate(vector<int>& nums, int p, vector<vector<int>>& queries) {
        static const uint32_t MOD = 1e9 + 7;

        const auto& powmod = [&](uint32_t a, uint32_t b, uint32_t mod) {
            a %= mod;
            uint32_t result = 1;
            while (b) {
                if (b & 1) {
                    result = (static_cast<uint64_t>(result) * a) % mod;
                }
                a = (static_cast<uint64_t>(a) * a) % mod;
                b >>= 1;
            }
            return result;
        };

        vector<int> sorted_vals(nums);
        for (const auto& q : queries) {
            sorted_vals.emplace_back(q[0]);
        }
        // 1. 直接重排 sorted_vals 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        ranges::sort(sorted_vals);
        sorted_vals.erase(unique(begin(sorted_vals), end(sorted_vals)), end(sorted_vals));
        unordered_map<int, int> val_to_idx;
        for (int i = 0; i < size(sorted_vals); ++i) {
            val_to_idx[sorted_vals[i]] = i;
        }
        BIT bit(size(val_to_idx));
        for (const auto& x : nums) {
            bit.add(val_to_idx[x], +1);
        }
        vector<int> result;
        result.reserve(size(queries));
        int total = size(nums);
        for (const auto& q : queries) {
            bit.add(val_to_idx[q[0]], +1);
            const auto& i = bit.kth_element(++total - q[1] + 1);
            p = powmod(p, sorted_vals[i], MOD);
            result.emplace_back(p);
        }
        return result;
    }

private:
    class BIT {
    public:
        BIT(int n) : bit_(n + 1) {  // 0-indexed
        }
        
        void add(int i, int val) {
            ++i;
            for (; i < size(bit_); i += lower_bit(i)) {
                bit_[i] += val;
            }
        }

        int query(int i) const {
            ++i;
            int total = 0;
            for (; i > 0; i -= lower_bit(i)) {
                // 2. 本轮对 total 的贡献是 bit_[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                total += bit_[i];
            }
            return total;
        }
        
        int kth_element(int k) const {
            int total = 0;
            int pos = 0;
            for (int i = floor_log2_x(size(bit_) - 1); i >= 0; --i) {
                if (pos + (1 << i) < size(bit_) && !(total + bit_[pos + (1 << i)] >= k)) {
                    total += bit_[pos + (1 << i)];
                    pos += (1 << i);
                }
            }
            return (pos + 1) - 1;
        }
    
    private:
        int lower_bit(int i) const {
            // 3. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
            return i & -i;
        }
        
        int floor_log2_x(int x) const {
            return bit_width(static_cast<uint32_t>(x)) - 1;
        };
        
        vector<int> bit_;
    };
};
}

using Solution = method1::Solution;
