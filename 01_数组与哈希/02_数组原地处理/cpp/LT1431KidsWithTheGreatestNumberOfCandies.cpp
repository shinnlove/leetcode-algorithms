// LeetCode 1431 · 拥有最多糖果的孩子 / Kids With the Greatest Number of Candies · Easy
// 配套笔记  ../LT_1431_数组与哈希_拥有最多糖果的孩子.md
// 预先取全局最大值再逐项比较。
// 手算样例 1（参数列表 → 参考结果）  [[2,3,5,1,3],3] → [true,true,true,false,true]
// 自测  在第一次覆盖原数组之前，找出尚未读取的区间。检查覆盖后的旧值是否仍有用途。
// 01_数组与哈希 / 02_数组原地处理 · 全局 #162
// https://leetcode.cn/problems/kids-with-the-greatest-number-of-candies/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1431.Kids%20With%20the%20Greatest%20Number%20of%20Candies/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 与全局最大值比较
// $n≤ 100$，先求出当前最大值 $mx$，再判断每个孩子加上额外糖果后是否不小于 $mx$。不必模拟真正分配。
// 时间 O(n)，辅助 O(1)，返回的 n 个布尔值占 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1431.Kids%20With%20the%20Greatest%20Number%20of%20Candies/README.md
namespace method1 {
class Solution {
public:
    vector<bool> kidsWithCandies(vector<int>& candies, int extraCandies) {
        int mx = *max_element(candies.begin(), candies.end());
        vector<bool> res;
        for (int candy : candies) {
            res.push_back(candy + extraCandies >= mx);
        }
        return res;
    }
};
}

using Solution = method1::Solution;
