// LeetCode 2178 · 拆分成最多数目的正偶数之和 / Maximum Split of Positive Even Integers · Medium
// 配套笔记  ../LT_2178_回溯_拆分成最多数目的正偶数之和.md
// 手算样例 1（参数列表 → 参考结果）  [12] → [2,4,6]
// 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
// 10_回溯 / 03_构造枚举与剪枝 · 全局 #1533
// https://leetcode.cn/problems/maximum-split-of-positive-even-integers/
// 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2178.Maximum%20Split%20of%20Positive%20Even%20Integers/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 把偶数和拆成尽可能多的互异正偶数。奇数和无法拆。若预留较大的数，会减少个数。 从 $2,4,6,\ldots$ 依次取出，直到剩余不足下一个偶数，把余数加到最后一项。最后一项因此可能变大，但仍与前面互异，因为余数小于下一个未取偶数。 奇数直接返回空列表。
// 时间复杂度 O(√{finalSum})，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2178.Maximum%20Split%20of%20Positive%20Even%20Integers/README.md
namespace method1 {
class Solution {
public:
    vector<long long> maximumEvenSplit(long long finalSum) {
        vector<long long> ans;
        if (finalSum % 2) {
            return ans;
        }
        for (long long i = 2; i <= finalSum; i += 2) {
            ans.push_back(i);
            finalSum -= i;
        }
        ans.back() += finalSum;
        return ans;
    }
};
}

using Solution = method1::Solution;
