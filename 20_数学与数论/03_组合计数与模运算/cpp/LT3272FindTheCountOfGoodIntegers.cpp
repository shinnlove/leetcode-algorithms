// LeetCode 3272 · 统计好整数的数目 / Find the Count of Good Integers · Hard
// 20_数学与数论 / 03_组合计数与模运算 · 全局 #1854
// https://leetcode.cn/problems/find-the-count-of-good-integers/
// 枚举 + 组合数学
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3272.Find%20the%20Count%20of%20Good%20Integers/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举 + 组合数学
// 好整数是「存在某个 $k$ 回文数与它数字相同」的 $n$ 位数。 $n≤ 10$，枚举全部 $n$ 位数不可行，但回文由前半唯一决定，前半约 $10^{⌈ n/2⌉}$ 个。 枚举前半拼出回文，能被 $k$ 整除则按其数位多重集合计一次排列（最高位非零），用排序串去重以免同一多重集合重复加。阶乘表计算 $\frac{(n-x_0)(n-1)!}{\prod x_i!}$。
// 时间复杂度 O({10}^m n log n)，空间复杂度 O({10}^m n)。其中 m = ⌊ \frac{n - 1}{2} ⌋。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3272.Find%20the%20Count%20of%20Good%20Integers/README.md
namespace method1 {
class Solution {
public:
    long long countGoodIntegers(int n, int k) {
        vector<long long> fac(n + 1, 1);
        for (int i = 1; i <= n; ++i) {
            fac[i] = fac[i - 1] * i;
        }

        long long ans = 0;
        unordered_set<string> vis;
        int base = pow(10, (n - 1) / 2);

        for (int i = base; i < base * 10; ++i) {
            string s = to_string(i);
            string rev = s;
            reverse(rev.begin(), rev.end());
            s += rev.substr(n % 2);
            if (stoll(s) % k) {
                continue;
            }
            string t = s;
            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            sort(t.begin(), t.end());
            if (vis.count(t)) {
                continue;
            }
            vis.insert(t);
            vector<int> cnt(10);
            for (char c : t) {
                cnt[c - '0']++;
            }
            long long res = (n - cnt[0]) * fac[n - 1];
            for (int x : cnt) {
                res /= fac[x];
            }
            ans += res;
        }
        return ans;
    }
};
}

// 解法 2 · 组合计数, 频数表
// 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n + 10 * 10^((n + 1)/2))，空间 O(n + 10 * (10 * nHr(10, n/2)))
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-count-of-good-integers.cpp
namespace method2 {
// Time:  O(n + 10 * 10^((n + 1)/2))
// Space: O(n + 10 * (10 * nHr(10, n/2)))

// combinatorics, freq table
class Solution {
private:
    template<typename T>
    struct VectorHash {
        size_t operator()(const std::vector<T>& v) const {
            size_t seed = 0;
            for (const auto& i : v) {
                seed ^= std::hash<T>{}(i) + 0x9e3779b9 + (seed<<6) + (seed>>2);
            }
            return seed;
        }
    };

public:
    long long countGoodIntegers(int n, int k) {
        const auto& reverse = [](int x, int n) {
            if (n % 2) {
                x /= 10;
            }
            int result = 0;
            for (; x; x /= 10) {
                result = result * 10 + x % 10;
            }
            return result;
        };

        const auto& palindrome = [&](int64_t x, int n) {
            return x * pow(10, n / 2) + reverse(x, n);
        };

        const auto& count = [](auto x) {
            vector<int> cnt(10);
            for (; x; x /= 10) {
                ++cnt[x % 10];
            }
            return cnt;
        };

        vector<int> fact(n + 1, 1);
        for (int i = 0; i + 1 < size(fact); ++i) {
            fact[i + 1] = fact[i] * (i + 1);
        }
        const int l = (n + 1) / 2;
        int64_t result = 0;
        unordered_set<vector<int>, VectorHash<int>> lookup;
        // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        const int upper_bound = pow(10, l);
        for (int d = pow(10, l - 1); d < upper_bound; ++d) {
            const int64_t x = palindrome(d, n);
            if (x % k) {
                continue;
            }
            const auto& cnt = count(x);
            if (lookup.count(cnt)) {
                continue;
            }
            lookup.emplace(cnt);
            int64_t total = (n - cnt[0]) * fact[n - 1];
            for (const auto& c : cnt) {
                total /= fact[c];
            }
            result += total;
        }
        return result;
    }
};
}

// 解法 3 · 排序、哈希计数、哈希集合
// 代码使用有穷排列枚举、递归调用。与首解相比，省去反转顺序、字符排序键。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n · 10^{n / 2})，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3272.%20Find%20the%20Count%20of%20Good%20Integers
namespace method3 {
class Solution {
 public:
  long long countGoodIntegers(int n, int k) {
    const int halfLength = (n + 1) / 2;
    const int minHalf = pow(10, halfLength - 1);
    const int maxHalf = pow(10, halfLength);
    long ans = 0;
    unordered_set<string> seen;

    for (int num = minHalf; num < maxHalf; ++num) {
      const string firstHalf = to_string(num);
      const string secondHalf = {firstHalf.rbegin(), firstHalf.rend()};
      const string palindrome = firstHalf + secondHalf.substr(n % 2);
      if (stol(palindrome) % k != 0)
        continue;
      string sortedDigits = palindrome;
      // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
      ranges::sort(sortedDigits);
      if (seen.contains(sortedDigits))
        continue;
      seen.insert(sortedDigits);
      vector<int> digitCount(10);
      for (const char c : palindrome)
        ++digitCount[c - '0'];
      // Leading zeros are not allowed, so the first digit is special.
      const int firstDigitChoices = n - digitCount[0];
      long permutations = firstDigitChoices * factorial(n - 1);
      // For each repeated digit, divide by the factorial of the frequency since
      // permutations that swap identical digits don't create a new number.
      for (const int freq : digitCount)
        if (freq > 1)
          permutations /= factorial(freq);
      ans += permutations;
    }

    return ans;
  }

 private:
  long factorial(int n) {
    long res = 1;
    for (int i = 2; i <= n; ++i)
      res *= i;
    return res;
  }
};
}

using Solution = method1::Solution;
