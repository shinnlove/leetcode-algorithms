// LeetCode 506 · 相对名次 / Relative Ranks · Easy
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
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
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
