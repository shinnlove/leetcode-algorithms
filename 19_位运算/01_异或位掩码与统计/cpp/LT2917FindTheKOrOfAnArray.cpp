// LeetCode 2917 · 找出数组中的 K-or 值 / Find the K-or of an Array · Easy
// 配套笔记  ../LT_2917_位运算_找出数组中的_K-or_值.md
// 手算样例 1（参数列表 → 参考结果）  [[7,12,9,8,9,15],4] → 9
// 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
// 19_位运算 / 01_异或位掩码与统计 · 全局 #1905
// https://leetcode.cn/problems/find-the-k-or-of-an-array/
// 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2917.Find%20the%20K-or%20of%20an%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// K-or 在第 $i$ 位为 $1$ 当且仅当至少 $k$ 个数该位为 $1$，各位独立。 $nums[i] < 2^{31}$，枚举 $32$ 位即可。 对每一位统计 $1$ 的个数，达到 $k$ 则把该位置入答案。 $n ≤ 50$，无需位运算加速以外的结构。
// 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别是数组 nums 的长度以及 nums 的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2917.Find%20the%20K-or%20of%20an%20Array/README.md
namespace method1 {
class Solution {
public:
    int findKOr(vector<int>& nums, int k) {
        int ans = 0;
        for (int i = 0; i < 32; ++i) {
            int cnt = 0;
            for (int x : nums) {
                // 1. 把目标位移到最低位，再用掩码 1 去掉更高位，所得结果只能是 0 或 1。
                cnt += (x >> i & 1);
            }
            if (cnt >= k) {
                // 2. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                ans |= 1 << i;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 按置位稀疏累加频次
// 适合二进制表示较稀疏的输入。
// 时间 O(n+Σ popcount(x))，辅助 O(32)。
// 本版依据题面独立实现
namespace method2 {
class Solution {
public:
    int findKOr(vector<int>& nums, int k) {
        // 只访问数字中为 1 的位，最低位 x & -x 决定对应桶。
        int count[32]{}; int answer=0;
        for (unsigned value : nums) {
            while (value) {
                int bit=std::countr_zero(value);
                if (++count[bit]==k) answer |= 1 << bit;
                // 减一会翻转最低的 1 及它右边的所有位，再做按位与就只清除了这个 1。
                value &= value-1;
            }
        }
        return answer;
    }
};
}

using Solution = method1::Solution;
