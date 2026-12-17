// LeetCode 1296 · 划分数组为连续数字的集合 / Divide Array in Sets of K Consecutive Numbers · Medium
// 配套笔记  ../LT_1296_数组与哈希_划分数组为连续数字的集合.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,3,4,4,5,6],4] → true
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1442
// https://leetcode.cn/problems/divide-array-in-sets-of-k-consecutive-numbers/
// 哈希表 + 排序、有序集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1296.Divide%20Array%20in%20Sets%20of%20K%20Consecutive%20Numbers/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 排序
// 要把数组分成若干长度为 $k$ 的连续段。长度不能被 $k$ 整除则无解。 $n ≤ 10^5$，从最小剩余值开始贪心取 $k$ 个连续数：若某值次数不够则失败。 计数后按值排序扫描，遇到仍有剩余的 $x$ 就对 $[x,x+k)$ 各减一。排序保证每次从当前最小缺口开始，避免打乱后续段。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1296.Divide%20Array%20in%20Sets%20of%20K%20Consecutive%20Numbers/README.md
namespace method1 {
class Solution {
public:
    bool isPossibleDivide(vector<int>& nums, int k) {
        if (nums.size() % k) {
            return false;
        }
        // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        ranges::sort(nums);
        unordered_map<int, int> cnt;
        for (int x : nums) {
            // 2. cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[x];
        }
        for (int x : nums) {
            if (cnt.contains(x)) {
                for (int y = x; y < x + k; ++y) {
                    if (!cnt.contains(y)) {
                        return false;
                    }
                    if (--cnt[y] == 0) {
                        cnt.erase(y);
                    }
                }
            }
        }
        return true;
    }
};
}

// 解法 2 · 有序集合
// 方法一排序整阵并反复查哈希。有序字典按键维护剩余次数，每次取最小键开新段，次数降到零则删除。不必对重复元素排序，取最小是 $O(log n)$。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1296.Divide%20Array%20in%20Sets%20of%20K%20Consecutive%20Numbers/README.md
namespace method2 {
class Solution {
public:
    bool isPossibleDivide(vector<int>& nums, int k) {
        if (nums.size() % k) {
            return false;
        }
        map<int, int> mp;
        for (int x : nums) {
            // mp 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++mp[x];
        }
        while (!mp.empty()) {
            int x = mp.begin()->first;
            for (int y = x; y < x + k; ++y) {
                if (!mp.contains(y)) {
                    return false;
                }
                if (--mp[y] == 0) {
                    mp.erase(y);
                }
            }
        }
        return true;
    }
};
}

using Solution = method1::Solution;
