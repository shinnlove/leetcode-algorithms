// LeetCode 3806 · 增加操作后最大按位与的结果 / Maximum Bitwise AND After Increment Operations · Hard
// 配套笔记  ../LT_3806_贪心_增加操作后最大按位与的结果.md
// 手算样例 1（参数列表 → 参考结果）  [[3,1,2],8,2] → 6
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1893
// https://leetcode.cn/problems/maximum-bitwise-and-after-increment-operations/
// 试填法 + 位运算
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3806.Maximum%20Bitwise%20AND%20After%20Increment%20Operations/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 试填法 + 位运算
// 至多 $k$ 次加一后，任选 $m$ 个数使其按位与最大。 $n ≤ 5 × 10^4$，不能枚举子集。 按位与越大，通常要求更高位为 $1$。从高位到低位试填：假设答案已含更高位，再问当前位能否也取 $1$。 将一个数抬到不低于目标值 $target$，只需修到 $target$ 中第一个冲突位及以下，代价由低位掩码差给出。 对每个试填目标算出全体代价，取最小的 $m$ 个之和与 $k$ 比较，能放下则保留该位。试填法保证高位优先。
// 时间复杂度 O(n log n log M)，空间复杂度 O(n)。其中 n 是数组 nums 的长度，而 M 是数组 nums 中的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3806.Maximum%20Bitwise%20AND%20After%20Increment%20Operations/README.md
namespace method1 {
class Solution {
public:
    int maximumAND(const vector<int>& nums, int k, int m) {
        int max_val = ranges::max(nums) + k;
        int mx = max_val > 0 ? 32 - __builtin_clz(max_val) : 0;

        int ans = 0;
        vector<int> cost(nums.size());

        for (int bit = mx - 1; bit >= 0; bit--) {
            int target = ans | (1 << bit);
            for (size_t i = 0; i < nums.size(); i++) {
                int x = nums[i];
                int diff = target & ~x;
                int j = diff == 0 ? 0 : 32 - __builtin_clz(diff);
                long long mask = (1L << j) - 1;
                cost[i] = (target & mask) - (x & mask);
            }

            // 直接重排 cost 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            ranges::sort(cost);
            long long sum = accumulate(cost.begin(), cost.begin() + m, 0LL);
            if (sum <= k) {
                ans = target;
            }
        }

        return ans;
    }
};
}

// 解法 2 · 排序、位运算
// 1. 从高到低构建答案的每一位是 $1$ 还是 $0$。 2. 遍历 $nums$，计算把 $nums[i]$ 的某些比特位都变成 $1$ 的最小操作次数。 3. 计算前 $m$ 小的操作次数之和 $s$。如果 $s≤ k$，那么答案这一位是 $1$，否则是 $0$。 从高到低构建答案的每一位是 $1$ 还是 $0$。 设现在要判断 AND 结果是否包含 $target$。如果 $target = 0100$（二进制数），那么 $x=nums[i]$ 的从低到高第三位必须是 $1$，才能保证 AND 结果从低到高第三位是 $1$。 举几个例子： - $target = 0100$，$x = 0001$，那么 $x$ 要增大到 $0100$。 - $target = 0100$，$x = 1010$，那么 $x$ 要增大到 $1100$。 - $target = 10110$，$x = 11010$，那么 $x$ 要增大到 $11110$。
// 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/484/d/README.md
namespace method2 {
class Solution {
public:
    int maximumAND(vector<int>& nums, int k, int m) {
        int n = nums.size();
        vector<int> ops(n); // 每个数的操作次数
        int ans = 0;

        int max_width = bit_width((uint32_t) ranges::max(nums) + k / m);
        for (int bit = max_width - 1; bit >= 0; bit--) {
            int target = ans | (1 << bit); // 注意 target 要带着 ans 已经填好的 1
            for (int i = 0; i < n; i++) {
                int x = nums[i];
                int j = bit_width((uint32_t) target & ~x);
                // j-1 是从高到低第一个 target 是 1 且 x 是 0 的比特位
                // target = 10110
                //      x = 11010
                //            ^
                //           j-1
                // x 二进制中的高于 j-1 的位不变，其余位增大到和 target 一样
                // 上面的例子要把 010 变成 110
                int mask = (1u << j) - 1;
                ops[i] = (target & mask) - (x & mask);
            }

            // 贪心，取前 m 小的操作次数
            // ranges::sort(ops);
            ranges::nth_element(ops, ops.begin() + m);
            if (reduce(ops.begin(), ops.begin() + m, 0LL) <= k) {
                ans = target; // 答案的 bit 位可以填 1
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
