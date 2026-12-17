// LeetCode 506 · 相对名次 / Relative Ranks · Easy
// 配套笔记  ../LT_0506_排序与分治_相对名次.md
// 手算样例 1（参数列表 → 参考结果）  [[5,4,3,2,1]] → ["Gold Medal","Silver Medal","Bronze Medal","4","5"]
// 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
// 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1192
// https://leetcode.cn/problems/relative-ranks/
// 排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0506.Relative%20Ranks/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 名次由分数从高到低决定，前三名要换成奖牌字符串。直接对分数排序会丢失下标，无法写回原顺序。 为此对下标按分数降序排序，再按排名填入对应位置：前三名用固定奖牌，其余写成名次数字。一次排序即可同时得到名次与原下标。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 score 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0506.Relative%20Ranks/README.md
namespace method1 {
class Solution {
public:
    vector<string> findRelativeRanks(vector<int>& score) {
        int n = score.size();
        vector<int> idx(n);
        iota(idx.begin(), idx.end(), 0);
        sort(idx.begin(), idx.end(), [&score](int a, int b) {
            return score[a] > score[b];
        });
        vector<string> ans(n);
        vector<string> top3 = {"Gold Medal", "Silver Medal", "Bronze Medal"};
        for (int i = 0; i < n; ++i) {
            ans[idx[i]] = i < 3 ? top3[i] : to_string(i + 1);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
