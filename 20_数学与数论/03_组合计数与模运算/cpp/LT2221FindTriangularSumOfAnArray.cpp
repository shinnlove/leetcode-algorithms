// LeetCode 2221 · 数组的三角和 / Find Triangular Sum of an Array · Medium
// 配套笔记  ../LT_2221_数学与数论_数组的三角和.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5]] → 8
// 自测  若计算中含有除法，先确认是否可以整除。对分子取模后直接做整数除法可能改变结果。
// 20_数学与数论 / 03_组合计数与模运算 · 全局 #1312
// https://leetcode.cn/problems/find-triangular-sum-of-an-array/
// 模拟、组合数学
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2221.Find%20Triangular%20Sum%20of%20an%20Array/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/75/b/2221.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 每一轮把相邻两数之和模 $10$ 写成新数组，直到剩一个数。 $n ≤ 10^3$，模拟 $n$ 轮、第 $k$ 轮做 $k$ 次加法，总时间 $O(n^2)$，可以通过。无需闭式或组合数，按题意原地更新即可。 从长为 $n-1$ 的一轮做到长为 $1$，内层把 $nums[i]$ 写成 $(nums[i]+nums[i+1]) \bmod 10$。最后留下的 $nums[0]$ 即三角和。
// 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2221.Find%20Triangular%20Sum%20of%20an%20Array/README.md
namespace method1 {
class Solution {
public:
    int triangularSum(vector<int>& nums) {
        for (int k = nums.size() - 1; k; --k) {
            for (int i = 0; i < k; ++i) {
                nums[i] = (nums[i] + nums[i + 1]) % 10;
            }
        }
        return nums[0];
    }
};
}

// 解法 2 · 组合数学
// 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/75/b/2221.md
namespace method2 {
const int MOD = 10;
const int MX = 1000;
const int POW2[4] = {2, 4, 8, 6};

// 计算组合数，需要计算阶乘及其逆元
int f[MX + 1]; // f[n] = n!（去掉质因子 2 和 5）
int inv_f[MX + 1]; // invF[n] = n!^-1（去掉质因子 2 和 5）
int p2[MX + 1]; // n! 中的 2 的幂次
int p5[MX + 1]; // n! 中的 5 的幂次

int qpow(int x, int n) {
    int res = 1;
    // 边界自测  令 n 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
    while (n > 0) {
        if (n % 2 > 0) {
            res = res * x % MOD;
        }
        x = x * x % MOD;
        n /= 2;
    }
    return res;
}

auto init = []() {
    f[0] = inv_f[0] = 1;
    for (int i = 1; i <= MX; i++) {
        int x = i;

        // 分离质因子 2，计算 2 的幂次
        int e2 = countr_zero((uint32_t) x);
        x >>= e2;

        // 分离质因子 5，计算 5 的幂次
        int e5 = 0;
        while (x % 5 == 0) {
            e5++;
            x /= 5;
        }

        f[i] = f[i - 1] * x % MOD;
        inv_f[i] = qpow(f[i], 3); // 欧拉定理求逆元
        p2[i] = p2[i - 1] + e2;
        p5[i] = p5[i - 1] + e5;
    }
    return 0;
}();

int comb(int n, int k) {
    int e2 = p2[n] - p2[k] - p2[n - k];
    return f[n] * inv_f[k] * inv_f[n - k] *
           (e2 ? POW2[(e2 - 1) % 4] : 1) *
           (p5[n] - p5[k] - p5[n - k] ? 5 : 1) % MOD;
}

class Solution {
public:
    int triangularSum(vector<int>& nums) {
        int n = nums.size();
        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans += comb(n - 1, i) * nums[i];
        }
        return ans % MOD;
    }
};
}

// 解法 3 · 组合计数, 数论
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-triangular-sum-of-an-array.cpp
namespace method3 {
// Time:  O(n)
// Space: O(1)

// combinatorics, number theory
class Solution {
public:
    int triangularSum(vector<int>& nums) {
        const auto& exp_mod = [](const auto& p, const auto& mod) {
            vector<int> result = {p};
            while (result.back() * p % mod != result[0]) {
                 result.emplace_back(result.back() * p % mod);
            }
            rotate(rbegin(result), rbegin(result) + 1, rend(result));
            return result;
        };
        const auto& inv_mod = [](const auto& x, const auto& mod) {
            int y = x;
            while (y * x % mod != 1) {
                y = y * x % mod;
            }
            return y;
        };
        const auto& factor_p = [](auto x, const auto& p, auto cnt, auto diff) {
            if (x == 0) {
                return make_pair(x, cnt);
            }
            while (x % p == 0) {
                x /= p;
                // 本轮对 cnt 的贡献是 diff。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += diff;
            }
            return make_pair(x, cnt);
        };
    
        const unordered_map<int, vector<int>> EXP = {{2, exp_mod(2, 10)}, {5, exp_mod(5, 10)}};  // {2:[6, 2, 4, 8], 5:[5]}
        const unordered_map<int, int> INV = {{1, inv_mod(1, 10)}, {3, inv_mod(3, 10)}, {7, inv_mod(7, 10)}, {9, inv_mod(9, 10)}};  // {1:1, 3:7, 7:3, 9:9}
        int result = 0;
        int nCr = 1;
        unordered_map<int, int> cnt = {{2, 0}, {5, 0}};
        for (int i = 0; i < size(nums); ++i) {
            if (!cnt[2] && !cnt[5]) {
                result = (result + nCr * nums[i]) % 10;
            } else if (cnt[2] && !cnt[5]) {
                result = (result + nCr * EXP.at(2)[cnt[2] % size(EXP.at(2))] * nums[i]) % 10;
            } else if (!cnt[2] && cnt[5]) {
                result = (result + nCr*EXP.at(5)[cnt[5] % size(EXP.at(5))] * nums[i]) % 10;
            }
            int mul = (size(nums) - 1) - i;
            tie(mul, cnt[2]) = factor_p(mul, 2, cnt[2], 1);
            tie(mul, cnt[5]) = factor_p(mul, 5, cnt[5], 1);
            int div = i + 1;
            tie(div, cnt[2]) = factor_p(div, 2, cnt[2], -1);
            tie(div, cnt[5]) = factor_p(div, 5, cnt[5], -1);
            nCr = nCr * mul % 10;
            nCr = nCr * INV.at(div % 10) % 10;
        }
        return result;
    }
};
}

using Solution = method1::Solution;
