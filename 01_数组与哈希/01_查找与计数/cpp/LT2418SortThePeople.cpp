// LeetCode 2418 · 按身高排序 / Sort the People · Easy
// 配套笔记  ../LT_2418_数组与哈希_按身高排序.md
// 手算样例 1（参数列表 → 参考结果）  [["Mary","John","Emma"],[180,165,170]] → ["Mary","Emma","John"]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #927
// https://leetcode.cn/problems/sort-the-people/
// 排序、题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2418.Sort%20the%20People/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// $n ≤ 10^3$，按身高降序排列姓名即可。身高互不相同，排序关键字唯一。为保持姓名与身高对应，对下标按 $heights$ 降序排序，再按下标取姓名。 根据题目描述，我们可以创建一个长度为 $n$ 的下标数组 $idx$，其中 $idx[i]=i$。然后我们对 $idx$ 中的每个下标按照 $heights$ 中对应的身高降序排序，最后遍历排序后的 $idx$ 中的每个下标 $i$，将 $names[i]$ 加入答案数组即可。 我们也可以创建一个长度为 $n$ 的数组 $arr$，数组中每个元素是一个二元组 $(heights[i], i)$，然后我们对 $arr$ 按照身高降序排序。最后遍历排序后的 $arr$ 中的每个元素 $(heights[i], i)$，将 $names[i]$ 加入答案数组即可。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 names 和 heights 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2418.Sort%20the%20People/README.md
namespace method1 {
class Solution {
public:
    vector<string> sortPeople(vector<string>& names, vector<int>& heights) {
        int n = names.size();
        vector<int> idx(n);
        iota(idx.begin(), idx.end(), 0);
        sort(idx.begin(), idx.end(), [&](int i, int j) { return heights[j] < heights[i]; });
        vector<string> ans;
        for (int i : idx) {
            ans.push_back(names[i]);
        }
        return ans;
    }
};
}

// 解法 2 · 排序与位运算
// 方法一已用下标数组完成排序。也可以把身高与姓名绑成二元组后按身高降序排序，省去显式下标数组，语义相同。
// 排序主导 O(n log n) 时间，计数、结果缓冲与排序工作空间保守上界 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2418.Sort%20the%20People/README.md
namespace method2 {
class Solution {
public:
    vector<string> sortPeople(vector<string>& names, vector<int>& heights) {
        int n = names.size();
        vector<pair<int, int>> arr;
        for (int i = 0; i < n; ++i) {
            arr.emplace_back(-heights[i], i);
        }
        // 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(arr.begin(), arr.end());
        vector<string> ans;
        for (int i = 0; i < n; ++i) {
            ans.emplace_back(names[arr[i].second]);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
