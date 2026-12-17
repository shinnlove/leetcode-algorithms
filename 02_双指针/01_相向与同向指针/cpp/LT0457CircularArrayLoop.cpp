// LeetCode 457 · 环形数组是否存在循环 / Circular Array Loop · Medium
// 配套笔记  ../LT_0457_双指针_环形数组是否存在循环.md
// 手算样例 1（参数列表 → 参考结果）  [[2,-1,1,2,2]] → true
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #1184
// https://leetcode.cn/problems/circular-array-loop/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0457.Circular%20Array%20Loop/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 逐项维护状态
// 在环形数组上按步长跳，求是否存在长度大于 $1$ 的同向环。记录整条路径集合需要额外空间，且 $n$ 不大但要排除自环与变向。 对每个起点快慢指针同向追逐：符号乘积为正保证同向。相遇后若下一步不是自身则找到环。沿途走过的位置置 $0$，之后不再作为起点。 置 $0$ 相当于染色，避免在无环链上反复出发；自环用 $slow\ne next(slow)$ 排除。
// 快慢指针沿同向边判环。标记已结算路径总 O(n)，辅助 O(1)；若不作消除标记，不同起点重走可达 O(n²)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0457.Circular%20Array%20Loop/README.md
namespace method1 {
class Solution {
public:
    bool circularArrayLoop(vector<int>& nums) {
        int n = nums.size();
        for (int i = 0; i < n; ++i) {
            if (!nums[i]) continue;
            int slow = i, fast = next(nums, i);
            while (nums[slow] * nums[fast] > 0 && nums[slow] * nums[next(nums, fast)] > 0) {
                if (slow == fast) {
                    if (slow != next(nums, slow)) return true;
                    break;
                }
                slow = next(nums, slow);
                fast = next(nums, next(nums, fast));
            }
            int j = i;
            while (nums[j] * nums[next(nums, j)] > 0) {
                nums[j] = 0;
                j = next(nums, j);
            }
        }
        return false;
    }

    int next(vector<int>& nums, int i) {
        int n = nums.size();
        return (i + nums[i] % n + n) % n;
    }
};
}

using Solution = method1::Solution;
