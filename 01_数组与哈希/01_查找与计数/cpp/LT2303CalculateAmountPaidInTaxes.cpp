// LeetCode 2303 · 计算应缴税款总额 / Calculate Amount Paid in Taxes · Easy
// 配套笔记  ../LT_2303_数组与哈希_计算应缴税款总额.md
// 手算样例 1（参数列表 → 参考结果）  [[[3,50],[7,10],[12,25]],10] → 2.65
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1847
// https://leetcode.cn/problems/calculate-amount-paid-in-taxes/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2303.Calculate%20Amount%20Paid%20in%20Taxes/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 税级按上限递增且最后一级覆盖全部收入，因此税额由各档实际落入的金额唯一确定。 $brackets$ 至多 $100$ 档，按序扫描即可。 第 $i$ 档的应纳税基数是 $min(income, upper_i)$ 与上一档上限之差（若为负则该档未触及）。乘以税率并累加，最后除以 $100$ 得到实缴税款。无需回溯或预计算。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为 brackets 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2303.Calculate%20Amount%20Paid%20in%20Taxes/README.md
namespace method1 {
class Solution {
public:
    double calculateTax(vector<vector<int>>& brackets, int income) {
        int ans = 0, prev = 0;
        for (auto& e : brackets) {
            int upper = e[0], percent = e[1];
            ans += max(0, min(income, upper) - prev) * percent;
            prev = upper;
        }
        return ans / 100.0;
    }
};
}

using Solution = method1::Solution;
