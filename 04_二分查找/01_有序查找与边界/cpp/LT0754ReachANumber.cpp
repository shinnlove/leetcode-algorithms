// LeetCode 754 · 到达终点数字 / Reach a Number · Medium
// 04_二分查找 / 01_有序查找与边界 · 全局 #1401
// https://leetcode.cn/problems/reach-a-number/
// 数学分析
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0754.Reach%20a%20Number/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数学分析
// 第 $i$ 步必须走 $i$，方向自选，求到达 $target$ 的最少步数。目标可达 $10^9$，搜索步数序列不可行。 方向关于原点对称，可先取绝对值。连续向右走 $k$ 步到达三角数 $s$；若 $s-target$ 为偶数，把其中 $\frac{s-target}{2}$ 这一步反向即可，步数不变。 增大 $k$ 直到 $s≥ target$ 且差为偶数。 $k$ 为 $O(\sqrt{|target|})$。
// 时间复杂度 O(√{ ／ target ／ })，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0754.Reach%20a%20Number/README.md
namespace method1 {
class Solution {
public:
    int reachNumber(int target) {
        target = abs(target);
        int s = 0, k = 0;
        while (1) {
            if (s >= target && (s - target) % 2 == 0) return k;
            ++k;
            s += k;
        }
    }
};
}

using Solution = method1::Solution;
