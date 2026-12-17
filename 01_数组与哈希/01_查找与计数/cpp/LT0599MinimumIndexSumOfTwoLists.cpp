// LeetCode 599 · 两个列表的最小索引总和 / Minimum Index Sum of Two Lists · Easy
// 配套笔记  ../LT_0599_数组与哈希_两个列表的最小索引总和.md
// 手算样例 2（参数列表 → 参考结果）  [["Shogun","Tapioca Express","Burger King","KFC"],["KFC","Shogun","Burger King"]] → ["Shogun"]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1651
// https://leetcode.cn/problems/minimum-index-sum-of-two-lists/
// 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0599.Minimum%20Index%20Sum%20of%20Two%20Lists/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 两列表的共同字符串中，下标和最小的全部留下。对每个共同串扫描另一表求下标是 $O(nm)$。 把 $list2$ 做成「字符串 → 下标」哈希表，扫 $list1$ 时查表得到下标和。维护当前最小和，相等则追加，更小则重置答案。一次哈希后线性扫描。
// 两组字符串数量 n,m。计入散列字符串长度时，期望时间 O(字符串总长度)，索引 O(n+m)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0599.Minimum%20Index%20Sum%20of%20Two%20Lists/README.md
namespace method1 {
class Solution {
public:
    vector<string> findRestaurant(vector<string>& list1, vector<string>& list2) {
        unordered_map<string, int> d;
        for (int i = 0; i < list2.size(); ++i) {
            d[list2[i]] = i;
        }
        vector<string> ans;
        // 给 mi 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int mi = INT_MAX;
        for (int i = 0; i < list1.size(); ++i) {
            if (d.contains(list1[i])) {
                int j = d[list1[i]];
                if (i + j < mi) {
                    mi = i + j;
                    ans.clear();
                    ans.push_back(list1[i]);
                } else if (i + j == mi) {
                    ans.push_back(list1[i]);
                }
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
