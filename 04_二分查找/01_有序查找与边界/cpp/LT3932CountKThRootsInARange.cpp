// LeetCode 3932 · 统计区间内的完全 K 次幂数量 / Count K-th Roots in a Range · Medium
// 配套笔记  ../LT_3932_二分查找_统计区间内的完全_K_次幂数量.md
// 手算样例 1（参数列表 → 参考结果）  [1,9,3] → 2
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #1879
// https://leetcode.cn/problems/count-k-th-roots-in-a-range/
// 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3932.Count%20K-th%20Roots%20in%20a%20Range/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// $r≤ 10^9$，不能枚举区间内每个整数。完全 $k$ 次幂的个数等于满足 $l≤ x^k≤ r$ 的非负整数 $x$ 的个数。 $k=1$ 时答案为区间长度。否则 $x$ 至多约 $r^{1/k}$，对 $x=0,1,2,\ldots$ 计算 $y=x^k$，越上界即停，落在 $[l,r]$ 则计数。 枚举量随 $k$ 增大迅速变小，足以覆盖 $k≤ 30$。
// 时间复杂度 O(kr^{1/k})，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3932.Count%20K-th%20Roots%20in%20a%20Range/README.md
namespace method1 {
class Solution {
public:
    int countKthRoots(int l, int r, int k) {
        if (k == 1) {
            return r - l + 1;
        }
        int ans = 0;
        for (int x = 0;; x++) {
            long long y = 1;
            for (int i = 0; i < k; i++) {
                y *= x;
                // 边界自测  令 y 恰好等于 r，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (y > r) {
                    break;
                }
            }
            if (y > r) {
                break;
            }
            if (l <= y && y <= r) {
                ans++;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 二分查找, fast exponentiation
// 时间 O(logr * logk)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-k-th-roots-in-a-range.cpp
namespace method2 {
// Time:  O(logr * logk)
// Space: O(1)

// binary search, fast exponentiation
class Solution {
public:
    int countKthRoots(int l, int r, int k) {
        const auto& binary_search_right = [](int left, int right, const auto& check) {
            while (left <= right) {
                // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                const auto& mid = left + (right - left) / 2;
                if (!check(mid)) {
                    right = mid - 1;
                } else {
                    // 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                    left = mid + 1;
                }
            }
            return right;
        };

        const auto& count = [&](int right) {
            return binary_search_right(0, right, [&](int x) {
                return pow(x, k) <= right;
            }) - 0 + 1;
        };

        return count(r) - count(l - 1);
    }
};
}

// 解法 3 · 递归调用实现
// 定义 $f(n,k)$ 表示 $[0,n]$ 中的完全 $k$ 次幂的个数，那么答案为 $$ f(r,k)-f(\ell-1,k) $$ $x^k≤ n$ 即 $x≤ n^{1/k}$，所以 $x$ 的范围为 $[0,⌊ n^{1/k} ⌋]$，这有 $⌊ n^{1/k} ⌋ + 1$ 个。 ⚠注意：由于浮点运算有误差，可能 $n^{1/k} = 6$，但计算机算出来的是 $5.99999…$，下取整后是 $5$。 设 $u = ⌊ n^{1/k} ⌋$，我们可以额外验证 $(u+1)^k≤ n$ 是否成立，如果成立则把 $u$ 加一。保险起见，计算 $(u+1)^k$ 可以用快速幂，原理见 50. Pow(x, n)，【图解】一张图秒懂快速幂！
// 时间复杂度：O(log k)。瓶颈在计算快速幂上。 空间复杂度：O(1)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/502/b/README.md
namespace method3 {
class Solution {
    // 50. Pow(x, n)
    long long qpow(long long x, int k) {
        long long res = 1;
        for (; k > 0; k /= 2) {
            if (k % 2 > 0) {
                res *= x;
            }
            x *= x;
        }
        return res;
    }

    int f(int n, int k) {
        // 边界自测  令 n 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
        if (n < 0) {
            return 0;
        }
        int x = pow(n, 1.0 / k);
        // 可能 x 的正确值是 6，但算出来的 x = int(5.99999...) = 5
        if (qpow(x + 1, k) <= n) { // 为避免浮点误差，这里用整数计算 pow
            x++;
        }
        return x + 1;
    }

public:
    int countKthRoots(int l, int r, int k) {
        return f(r, k) - f(l - 1, k);
    }
};
}

using Solution = method1::Solution;
