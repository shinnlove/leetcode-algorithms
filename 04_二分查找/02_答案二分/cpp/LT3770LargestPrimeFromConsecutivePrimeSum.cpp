// LeetCode 3770 · 可表示为连续质数和的最大质数 / Largest Prime from Consecutive Prime Sum · Medium
// 配套笔记  ../LT_3770_二分查找_可表示为连续质数和的最大质数.md
// 手算样例 1（参数列表 → 参考结果）  [20] → 17
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #1519
// https://leetcode.cn/problems/largest-prime-from-consecutive-prime-sum/
// 预处理 + 二分查找、状态遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3770.Largest%20Prime%20from%20Consecutive%20Prime%20Sum/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/479/b/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 预处理 + 二分查找
// $n≤ 5× 10^5$，且必须从 $2$ 开始的连续质数之和。筛出上限内全部质数后，累加前缀和并保留其中仍为质数的值；询问时在该递增序列上二分不超过 $n$ 的最大值。
// 时间复杂度方面，预处理质数的时间复杂度为 O(M log log M)，每次查询的时间复杂度为 O(log k)，其中 M 是预处理的上限，而 k 是数组 s 的长度，本题中 k ≤ 40。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3770.Largest%20Prime%20from%20Consecutive%20Prime%20Sum/README.md
namespace method1 {
static const int MX = 500000;
static vector<bool> IS_PRIME(MX + 1, true);
static vector<int> PRIMES;
static vector<int> S;

auto init = [] {
    IS_PRIME[0] = false;
    IS_PRIME[1] = false;

    for (int i = 2; i <= MX; i++) {
        if (IS_PRIME[i]) {
            PRIMES.push_back(i);
            if (1LL * i * i <= MX) {
                for (int j = i * i; j <= MX; j += i) {
                    IS_PRIME[j] = false;
                }
            }
        }
    }

    S.push_back(0);
    int t = 0;
    for (int x : PRIMES) {
        t += x;
        if (t > MX) break;
        if (IS_PRIME[t]) {
            S.push_back(t);
        }
    }

    return 0;
}();

class Solution {
public:
    int largestPrime(int n) {
        // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        auto it = upper_bound(S.begin(), S.end(), n);
        return *(it - 1);
    }
};
}

// 解法 2 · 逐项维护状态
// - 时间复杂度：$O(log K)$，其中 $K=40$。在本题数据范围下，有 $40$ 个特殊质数。 - 空间复杂度：$O(1)$。 也可以用双指针直接预处理所有答案。
// 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/479/b/README.md
namespace method2 {
const int MX = 500'000;
bool is_prime[MX + 1];
vector<int> primes;
int ans[MX + 1];

auto init = [] {
    ranges::fill(is_prime, true);
    is_prime[0] = is_prime[1] = false; // 0 和 1 不是质数
    for (int i = 2; i <= MX; i++) {
        if (is_prime[i]) {
            primes.push_back(i);
            for (long long j = 1LL * i * i; j <= MX; j += i) {
                is_prime[j] = false; // j 是质数 i 的倍数
            }
        }
    }

    int sum = 0, last = 0, j = 0;
    for (int i = 2; i <= MX; i++) {
        if (sum + primes[j] <= i) {
            // 本轮对 sum 的贡献是 primes[j]。手推时保留累加前后的两个值，检查是否多算了一次。
            sum += primes[j];
            j++;
            if (is_prime[sum]) {
                last = sum;
            }
        }
        ans[i] = last;
    }
    return 0;
}();

class Solution {
public:
    int largestPrime(int n) {
        return ans[n];
    }
};
}

using Solution = method1::Solution;
