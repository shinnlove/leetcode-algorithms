// LeetCode 2081 · k 镜像数字的和 / Sum of k-Mirror Numbers · Hard
// 配套笔记  ../LT_2081_数学与数论_k_镜像数字的和.md
// 手算样例 1（参数列表 → 参考结果）  [2,5] → 25
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1598
// https://leetcode.cn/problems/sum-of-k-mirror-numbers/
// 折半枚举 + 数学、前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2081.Sum%20of%20k-Mirror%20Numbers/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/268/d/2081.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 折半枚举 + 数学
// $n ≤ 30$，但 $k$ 镜像数随长度稀疏，不能从 $1$ 扫到很大。十进制回文可由前半段唯一确定，枚举量小得多。 按长度折半枚举前半，镜像生成十进制回文，再检验 $k$ 进制是否回文。凑满 $n$ 个后求和。
// 时间复杂度主要取决于枚举的长度和前半部分的范围。由于 n 的最大值为 30，因此在实际操作中，枚举的次数是有限的。空间复杂度 O(1)，因为我们只使用了常数级别的额外空间。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2081.Sum%20of%20k-Mirror%20Numbers/README.md
namespace method1 {
class Solution {
public:
    long long kMirror(int k, int n) {
        long long ans = 0;
        for (int l = 1;; ++l) {
            int x = pow(10, (l - 1) / 2);
            int y = pow(10, (l + 1) / 2);
            for (int i = x; i < y; ++i) {
                long long v = i;
                int j = (l % 2 == 0) ? i : i / 10;
                while (j > 0) {
                    // 1. v 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                    v = v * 10 + j % 10;
                    j /= 10;
                }
                if (check(v, k)) {
                    // 2. 本轮对 ans 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += v;
                    if (--n == 0) {
                        return ans;
                    }
                }
            }
        }
    }

private:
    bool check(long long x, int k) {
        vector<int> s;
        while (x > 0) {
            s.push_back(x % k);
            x /= k;
        }
        for (int i = 0, j = s.size() - 1; i < j; ++i, --j) {
            if (s[i] != s[j]) {
                return false;
            }
        }
        return true;
    }
};
}

// 解法 2 · 前缀和
// 由于数据范围很小，可以直接把 $k$ 在 $[2,9]$，$n$ 在 $[1,30]$ 中的所有答案预处理出来，这一共有 $8· 30=240$ 个。 从小到大枚举回文数，构造方法如下： - 枚举 $base=10^0,10^1,10^2,…$ - 枚举回文数的左半边。 - 对于 $[base,10· base)$ 范围内的每个数，将除了末尾数位的其余部分反转，拼到原数字末尾，这样可以生成奇数长度回文数。例如 $base=10$，可以生成在 $[101,999]$ 中的所有回文数。 - 对于 $[base,10· base)$ 范围内的每个数，将所有数位反转，拼到原数字末尾，这样可以生成偶数长度回文数。例如 $base=10$，可以生成在 $[1001,9999]$ 中的所有回文数。 对每个回文数，判断其是否为 $k=2,3,\ldots,9$ 镜像数字。做法见 9. 回文数，我的题解。也可以转成字符串再判断。
// 时间复杂度：O(1)。 空间复杂度：O(1)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/268/d/2081.md
namespace method2 {
const int MAX_N = 30;
vector<long long> ans[10];

// 力扣 9. 回文数
bool is_k_palindrome(long long x, int k) {
    if (x % k == 0) {
        return false;
    }
    int rev = 0;
    while (rev < x / k) {
        rev = rev * k + x % k;
        x /= k;
    }
    return rev == x || rev == x / k;
}

bool do_palindrome(long long x) {
    bool done = true;
    for (int k = 2; k < 10; k++) {
        if (ans[k].size() < MAX_N && is_k_palindrome(x, k)) {
            ans[k].push_back(x);
        }
        if (ans[k].size() < MAX_N) {
            done = false;
        }
    }
    if (!done) {
        return false;
    }

    for (int k = 2; k < 10; k++) {
        // 原地求前缀和
        partial_sum(ans[k].begin(), ans[k].end(), ans[k].begin());
    }
    return true;
}

auto init = []() {
    for (int base = 1; ; base *= 10) {
        // 生成奇数长度回文数，例如 base = 10，生成的范围是 101 ~ 999
        for (int i = base; i < base * 10; i++) {
            long long x = i;
            for (int t = i / 10; t > 0; t /= 10) {
                // x 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                x = x * 10 + t % 10;
            }
            if (do_palindrome(x)) {
                return 0;
            }
        }
        // 生成偶数长度回文数，例如 base = 10，生成的范围是 1001 ~ 9999
        for (int i = base; i < base * 10; i++) {
            long long x = i;
            for (int t = i; t > 0; t /= 10) {
                x = x * 10 + t % 10;
            }
            if (do_palindrome(x)) {
                return 0;
            }
        }
    }
}();

class Solution {
public:
    long long kMirror(int k, int n) {
        return ans[k][n - 1];
    }
};
}

// 解法 3 · 逐项维护状态
// 时间 O(10^6), the most times of finding x is 665502 (k = 7, n = 30)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sum-of-k-mirror-numbers.cpp
namespace method3 {
// Time:  O(10^6), the most times of finding x is 665502 (k = 7, n = 30)
// Space: O(1)

class Solution {
public:
    long long kMirror(int k, int n) {
        const int base1 = k, base2 = 10;  // (10, k) is slower
        int64_t result = 0;
        vector<int> prefix_num(2, 1), total(2, base1);
        uint8_t odd = 1;
        while (n--) {
            int64_t x;
            do {
                x = mirror(prefix_num[odd], base1, odd);
                if (++prefix_num[odd] == total[odd]) {
                    total[odd] *= base1;
                    odd ^= 1;
                }
            } while (x != reverse(x, base2));
            result += x;
        }
        return result;
    }

private:
    int64_t mirror(int n, int base, bool odd) {
        int64_t result = n;
        if (odd) {
            n /= base;
        }
        for (; n; n /= base) {
            result = result * base + (n % base);
        }
        return result;
    }

    int64_t reverse(int64_t n, int base) {
        int64_t result = 0;
        for (; n; n /= base) {
            result = result * base + n % base;
        }
        return result;
    }
};
}

using Solution = method1::Solution;
