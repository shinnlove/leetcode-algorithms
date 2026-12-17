// LeetCode 1207 · 独一无二的出现次数 / Unique Number of Occurrences · Easy
// 配套笔记  ../LT_1207_数组与哈希_独一无二的出现次数.md
// 再对出现次数做一次去重。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,2,1,1,3]] → true
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #181
// https://leetcode.cn/problems/unique-number-of-occurrences/
// 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1207.Unique%20Number%20of%20Occurrences/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// $n ≤ 1000$，统计每个值的出现次数后检查这些次数是否互不相同即可。哈希表一次遍历得到频次，再将频次放入集合：集合大小等于不同数值的个数，当且仅当每个频次只出现一次。 我们用哈希表 $cnt$ 统计数组 $arr$ 中每个数的出现次数，然后用哈希表 $vis$ 统计出现次数的种类，最后判断 $cnt$ 和 $vis$ 的大小是否相等即可。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1207.Unique%20Number%20of%20Occurrences/README.md
namespace method1 {
class Solution {
public:
    bool uniqueOccurrences(vector<int>& arr) {
        unordered_map<int, int> cnt;
        for (int& x : arr) {
            // cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[x];
        }
        unordered_set<int> vis;
        for (auto& [_, v] : cnt) {
            if (vis.count(v)) {
                return false;
            }
            vis.insert(v);
        }
        return true;
    }
};
}

using Solution = method1::Solution;
