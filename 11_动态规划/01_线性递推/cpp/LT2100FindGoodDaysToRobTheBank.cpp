// LeetCode 2100 · 适合野炊的日子 / Find Good Days to Rob the Bank · Medium
// 配套笔记  ../LT_2100_动态规划_适合野炊的日子.md
// 手算样例 1（参数列表 → 参考结果）  [[5,3,3,3,5,6,2],2] → [2,3]
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #1217
// https://leetcode.cn/problems/find-good-days-to-rob-the-bank/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2100.Find%20Good%20Days%20to%20Rob%20the%20Bank/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 状态递推
// 若对每个候选日 $i$ 再向左右各扫描 $time$ 天以验证单调性，则单次检查为 $O(time)$，总时间可达 $O(n time)$。 $n$ 与 $time$ 均可到 $10^5$，该做法无法通过。 注意到「连续非递增 / 非递减」可以沿数组递推：若 $security[i]≤ security[i-1]$，则自 $i$ 向左的非递增长度比 $i-1$ 多 $1$，否则清零。向右的非递减长度同理。因此每个位置的左右合法天数均可在一次线性扫描中求出。 为此我们分别维护数组 $left$、 $right$，再筛选 $min(left[i],right[i])≥ time$ 的下标；若 $n≤ 2·time$ 则不可能同时具备左右各 $time$ 天，直接返回空数组。
// 数组长度 n，询问 q。前后向预处理 O(n)，查询或区间更新 O(q)，总 O(n+q)，辅助 O(n)。没有询问时取 q=0。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2100.Find%20Good%20Days%20to%20Rob%20the%20Bank/README.md
namespace method1 {
class Solution {
public:
    vector<int> goodDaysToRobBank(vector<int>& security, int time) {
        int n = security.size();
        if (n <= time * 2) return {};
        vector<int> left(n);
        vector<int> right(n);
        for (int i = 1; i < n; ++i)
            if (security[i] <= security[i - 1])
                left[i] = left[i - 1] + 1;
        for (int i = n - 2; i >= 0; --i)
            if (security[i] <= security[i + 1])
                right[i] = right[i + 1] + 1;
        vector<int> ans;
        for (int i = time; i < n - time; ++i)
            if (time <= min(left[i], right[i]))
                ans.push_back(i);
        return ans;
    }
};
}

using Solution = method1::Solution;
