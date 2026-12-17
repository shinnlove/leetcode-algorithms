// LeetCode 2426 · 满足不等式的数对数目 / Number of Pairs Satisfying Inequality · Hard
// 配套笔记  ../LT_2426_高级查询数据结构_满足不等式的数对数目.md
// 手算样例 1（参数列表 → 参考结果）  [[3,2,5],[2,2,1],1] → 3
// 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
// 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #1153
// https://leetcode.cn/problems/number-of-pairs-satisfying-inequality/
// 树状数组
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2426.Number%20of%20Pairs%20Satisfying%20Inequality/README.md
#include <bits/stdc++.h>
#include <ext/pb_ds/assoc_container.hpp>
#include <ext/pb_ds/tree_policy.hpp>
using namespace std;

// 解法 1 · 树状数组
// 不等式 $nums1[i]-nums2[i] ≤ nums1[j]-nums2[j]+diff$（ $i<j$）在 $n ≤ 10^5$ 下不能双重循环。令 $v=a-b$，即统计左侧有多少 $v_i ≤ v_j+diff$。 值域经平移后可用树状数组维护已出现的 $v$。按 $j$ 从左到右：先查询不超过 $v_j+diff$ 的个数，再把 $v_j$ 插入。
// 时间复杂度 O(n log n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2426.Number%20of%20Pairs%20Satisfying%20Inequality/README.md
namespace method1 {
class BinaryIndexedTree {
public:
    int n;
    vector<int> c;

    BinaryIndexedTree(int _n)
        : n(_n)
        , c(_n + 1) {}

    void update(int x, int delta) {
        while (x <= n) {
            c[x] += delta;
            x += lowbit(x);
        }
    }

    int query(int x) {
        int s = 0;
        while (x > 0) {
            // 1. 本轮对 s 的贡献是 c[x]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += c[x];
            x -= lowbit(x);
        }
        return s;
    }

    int lowbit(int x) {
        // 2. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
        return x & -x;
    }
};

class Solution {
public:
    long long numberOfPairs(vector<int>& nums1, vector<int>& nums2, int diff) {
        BinaryIndexedTree* tree = new BinaryIndexedTree(1e5);
        long long ans = 0;
        for (int i = 0; i < nums1.size(); ++i) {
            int v = nums1[i] - nums2[i];
            ans += tree->query(v + diff + 40000);
            tree->update(v + 40000, 1);
        }
        return ans;
    }
};
}

// 解法 2 · 有序集合, 二分查找
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-pairs-satisfying-inequality.cpp
namespace method2 {
// Time:  O(nlogn)
// Space: O(n)
using namespace __gnu_pbds;

// ordered set, binary search
class Solution {
public:
    long long numberOfPairs(vector<int>& nums1, vector<int>& nums2, int diff) {
        using ordered_set = tree<pair<int, int>, null_type, less<pair<int, int>>, rb_tree_tag, tree_order_statistics_node_update>;
        ordered_set os;
        int64_t result = 0;
        for (int i = 0; i < size(nums1); ++i) {
            result += os.order_of_key({(nums1[i] - nums2[i]) + diff + 1, 0});
            os.insert({nums1[i] - nums2[i], i});
        }
        return result;
    }
};
}

// 解法 3 · bit, fenwick 树, coordinate compression
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-pairs-satisfying-inequality.cpp
namespace method3 {
class Solution {
public:
    long long numberOfPairs(vector<int>& nums1, vector<int>& nums2, int diff) {
        unordered_set<int> nums_set;
        for (int i = 0; i < size(nums1); ++i) {
            nums_set.emplace(nums1[i] - nums2[i]);
        }
        vector<int> sorted_nums(cbegin(nums_set), cend(nums_set));
        sort(begin(sorted_nums), end(sorted_nums));
        unordered_map<int, int> num_to_idx;
        for (int i = 0; i < size(sorted_nums); ++i) {
            num_to_idx[sorted_nums[i]] = i;
        }
        int64_t result = 0;
        BIT bit(size(num_to_idx));
        for (int i = 0; i < size(nums1); ++i) {
            // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
            result += bit.query(distance(cbegin(sorted_nums), upper_bound(cbegin(sorted_nums), cend(sorted_nums), (nums1[i] - nums2[i]) + diff)) - 1);
            bit.add(num_to_idx[nums1[i] - nums2[i]], 1);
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
                // 1. 本轮对 total 的贡献是 bit_[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                total += bit_[i];
            }
            return total;
        }
    
    private:
        int lower_bit(int i) const {
            // 2. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
            return i & -i;
        }
        
        vector<int> bit_;
    };
};
}

using Solution = method1::Solution;
