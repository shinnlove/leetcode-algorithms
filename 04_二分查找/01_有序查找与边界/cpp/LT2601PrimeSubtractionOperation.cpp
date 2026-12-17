// LeetCode 2601 · 质数减法运算 / Prime Subtraction Operation · Medium
// 配套笔记  ../LT_2601_二分查找_质数减法运算.md
// 手算样例 1（参数列表 → 参考结果）  [[4,9,6,10]] → true
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #1003
// https://leetcode.cn/problems/prime-subtraction-operation/
// 预处理质数 + 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2601.Prime%20Subtraction%20Operation/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 预处理质数 + 二分查找
// 每个位置至多减一次质数，且须使整个数组严格递增。从左向右处理时，只要当前值仍比前项大，保留越小的值就给后续留出越多选择。若对每个位置枚举全部质数， $n ≤ 1000$ 且值域不超过 $1000$，时间尚可，但需要确定扫描方向。 注意到右端 $nums[n-1]$ 越大越宽松，因此从右往左处理：当 $nums[i] ≥ nums[i+1]$ 时，必须减去一个严格大于 $nums[i]-nums[i+1]$ 且小于 $nums[i]$ 的质数，并取其中最小者，以免过度压缩左侧空间。 为此先筛出 $1000$ 以内质数表 $p$，再在 $p$ 上二分定位满足下界的最小质数。若无此类质数则不可行。 我们先预处理得到 $1000$ 以内的所有质数，记录在数组 $p$ 中。 对于数组 $nums$ 中的每个元素 $nums[i]$，我们需要找到一个质数 $p[j]$，使得 p[j] \gt nums[i] - nums[i + 1]，并且 $p[j]$ 尽可能小。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2601.Prime%20Subtraction%20Operation/README.md
namespace method1 {
class Solution {
public:
    bool primeSubOperation(vector<int>& nums) {
        vector<int> p;
        for (int i = 2; i <= 1000; ++i) {
            bool ok = true;
            for (int j : p) {
                if (i % j == 0) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                p.push_back(i);
            }
        }
        int n = nums.size();
        for (int i = n - 2; i >= 0; --i) {
            if (nums[i] < nums[i + 1]) {
                continue;
            }
            // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
            int j = upper_bound(p.begin(), p.end(), nums[i] - nums[i + 1]) - p.begin();
            if (j == p.size() || p[j] >= nums[i]) {
                return false;
            }
            nums[i] -= p[j];
        }
        return true;
    }
};
}

using Solution = method1::Solution;
