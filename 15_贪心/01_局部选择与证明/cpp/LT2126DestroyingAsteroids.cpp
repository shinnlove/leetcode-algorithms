// LeetCode 2126 · 摧毁小行星 / Destroying Asteroids · Medium
// 配套笔记  ../LT_2126_贪心_摧毁小行星.md
// 手算样例 1（参数列表 → 参考结果）  [10,[3,9,19,5,21]] → true
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1945
// https://leetcode.cn/problems/destroying-asteroids/
// 排序 + 贪心、优化前
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2126.Destroying%20Asteroids/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/274/c/2126.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 贪心
// 行星可吸收质量不超过自身的小行星并增加质量。若先打大的，可能因当前质量不足而失败，即使较小的本可先被吸收。质量总和与顺序都影响可行性。 先吸收较小者只会让质量单调变大，不会阻碍之后对更大者的比较，因而按质量升序贪心是安全的。 $n≤ 10^5$，排序后一次扫描即可。 将 $asteroids$ 排序，若途中出现 $mass<x$ 则失败，否则把 $x$ 加入 $mass$。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是小行星的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2126.Destroying%20Asteroids/README.md
namespace method1 {
class Solution {
public:
    bool asteroidsDestroyed(int mass, vector<int>& asteroids) {
        // 先确定 asteroids 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        ranges::sort(asteroids);
        long long m = mass;
        for (int x : asteroids) {
            if (m < x) {
                return false;
            }
            m += x;
        }
        return true;
    }
};
}

// 解法 2 · 优化前
// 排序主导 O(n log n) 时间，计数、结果缓冲与排序工作空间保守上界 O(n)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/274/c/2126.md
namespace method2 {
class Solution {
public:
    bool asteroidsDestroyed(int mass, vector<int>& asteroids) {
        int max_width = bit_width(1u * ranges::max(asteroids));
        vector<int> mn(max_width, INT_MAX);
        vector<long long> sum(max_width);

        for (int x : asteroids) {
            int i = bit_width(1u * x) - 1;
            mn[i] = min(mn[i], x);
            sum[i] += x;
        }

        long long m = mass;
        for (int i = 0; i < max_width; i++) {
            if (mn[i] == INT_MAX) {
                continue;
            }
            if (m < mn[i]) { // 无法摧毁这组的任意小行星
                return false;
            }
            m += sum[i]; // 获得这组小行星的质量
        }
        return true;
    }
};
}

using Solution = method1::Solution;
