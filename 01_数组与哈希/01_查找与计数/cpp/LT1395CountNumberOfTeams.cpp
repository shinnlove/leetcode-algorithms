// LeetCode 1395 · 统计作战单位数 / Count Number of Teams · Medium
// 配套笔记  ../LT_1395_数组与哈希_统计作战单位数.md
// 手算样例 1（参数列表 → 参考结果）  [[2,5,3,4,1]] → 3
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1154
// https://leetcode.cn/problems/count-number-of-teams/
// 枚举中间元素、树状数组
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1395.Count%20Number%20of%20Teams/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举中间元素
// 统计严格递增或递减的三元组。 $n ≤ 1000$，枚举三个下标为立方级。固定中间士兵 $b$，左边更小个数 $l$ 与右边更大个数 $r$ 的乘积是递增队伍，左边更大与右边更小的乘积是递减队伍。对每个中间位置各扫两侧即可。
// 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 为数组 rating 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1395.Count%20Number%20of%20Teams/README.md
namespace method1 {
class Solution {
public:
    int numTeams(vector<int>& rating) {
        int n = rating.size();
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            int l = 0, r = 0;
            for (int j = 0; j < i; ++j) {
                if (rating[j] < rating[i]) {
                    ++l;
                }
            }
            // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for (int j = i + 1; j < n; ++j) {
                if (rating[j] > rating[i]) {
                    ++r;
                }
            }
            ans += l * r;
            ans += (i - l) * (n - i - 1 - r);
        }
        return ans;
    }
};
}

// 解法 2 · 树状数组
// 方法一对每个中点扫描两侧，总时间 $O(n^2)$。值域离散化后，树状数组可以 $O(log n)$ 查询左侧更小、右侧更大的个数：先把全体插入右侧树，扫到 $i$ 时移到左侧树，再查前缀。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 rating 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1395.Count%20Number%20of%20Teams/README.md
namespace method2 {
class BinaryIndexedTree {
public:
    BinaryIndexedTree(int _n)
        : n(_n)
        , c(_n + 1) {}

    void update(int x, int delta) {
        while (x <= n) {
            c[x] += delta;
            x += x & -x;
        }
    }

    int query(int x) {
        int s = 0;
        while (x) {
            // 1. 本轮对 s 的贡献是 c[x]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += c[x];
            x -= x & -x;
        }
        return s;
    }

private:
    int n;
    vector<int> c;
};

class Solution {
public:
    int numTeams(vector<int>& rating) {
        vector<int> nums = rating;
        // 2. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(nums.begin(), nums.end());
        nums.erase(unique(nums.begin(), nums.end()), nums.end());
        int m = nums.size();
        BinaryIndexedTree tree1(m);
        BinaryIndexedTree tree2(m);
        for (int& v : rating) {
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            int x = lower_bound(nums.begin(), nums.end(), v) - nums.begin() + 1;
            tree2.update(x, 1);
        }
        int ans = 0;
        int n = rating.size();
        for (int i = 0; i < n; ++i) {
            // 3. 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
            int x = lower_bound(nums.begin(), nums.end(), rating[i]) - nums.begin() + 1;
            tree1.update(x, 1);
            tree2.update(x, -1);
            int l = tree1.query(x - 1);
            int r = n - i - 1 - tree2.query(x);
            ans += l * r;
            ans += (i - l) * (n - i - 1 - r);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
