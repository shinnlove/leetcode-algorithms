// LeetCode 2442 · 反转之后不同整数的数目 / Count Number of Distinct Integers After Reverse Operations · Medium
// 配套笔记  ../LT_2442_数组与哈希_反转之后不同整数的数目.md
// 手算样例 1（参数列表 → 参考结果）  [[1,13,10,12,31]] → 6
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1481
// https://leetcode.cn/problems/count-number-of-distinct-integers-after-reverse-operations/
// 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2442.Count%20Number%20of%20Distinct%20Integers%20After%20Reverse%20Operations/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 每个原数及其数位反转都要计入集合。 $n ≤ 10^5$、数值 $≤ 10^6$，反转可按字符串倒置。先把原数组放入集合，再逐个插入反转结果，大小即为答案。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2442.Count%20Number%20of%20Distinct%20Integers%20After%20Reverse%20Operations/README.md
namespace method1 {
class Solution {
public:
    int countDistinctIntegers(vector<int>& nums) {
        unordered_set<int> s(nums.begin(), nums.end());
        for (int x : nums) {
            int y = 0;
            while (x) {
                y = y * 10 + x % 10;
                x /= 10;
            }
            s.insert(y);
        }
        return s.size();
    }
};
}

using Solution = method1::Solution;
