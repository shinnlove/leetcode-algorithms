// LeetCode 3348 · 最小可整除数位乘积 II / Smallest Divisible Digit Product II · Hard
// 配套笔记  ../LT_3348_回溯_最小可整除数位乘积_II.md
// 手算样例 1（参数列表 → 参考结果）  ["1234",256] → "1488"
// 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
// 10_回溯 / 03_构造枚举与剪枝 · 全局 #1090
// https://leetcode.cn/problems/smallest-divisible-digit-product-ii/
// 题解实现、哈希计数、前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3348.Smallest%20Divisible%20Digit%20Product%20II/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3348.%20Smallest%20Divisible%20Digit%20Product%20II
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和
// 求不小于 $num$ 的最小无零整数，使其数位积被 $t$ 整除。 $|num| ≤ 2 × 10^5$，不能从 $n$ 起逐个尝试。 $t$ 若含 $2,3,5,7$ 以外的质因子则无解。否则把剩余质因子尽量打成 $8,9,6,4$ 等较大数位，使位数最少。 自右向左尝试把某一位抬高，并用剩余空位填充 $1$ 与必要因子；若长度不够则在更高位补 $1$ 后构造。这样得到字典序最小的合法数。
// n 为原数位数，a 为满足因子需求所需的附加位数。对每个候选字符试常数个质因子，若重复构造后缀，保守 O((n+a)²) 时间，O(n+a) 空间。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3348.Smallest%20Divisible%20Digit%20Product%20II/README.md
namespace method1 {
class Solution {
public:
    string smallestNumber(string num, long long t) {
        int required[4]{};
        if (!factorize(t, required)) {
            return "-1";
        }
        int need[10]{};
        toDigits(required, need);
        if (sum(need, 10) > (int) num.size()) {
            return construct(need);
        }

        int prefix[4]{};
        for (char ch : num) {
            add(prefix, DIGIT_PRIMES[ch - '0']);
        }
        int firstZero = num.find('0');
        if (firstZero == (int) string::npos) {
            firstZero = num.size();
            if (isSubset(required, prefix)) {
                return num;
            }
        }

        int n = num.size();
        for (int i = n - 1; i >= 0; --i) {
            subtractInPlace(prefix, DIGIT_PRIMES[num[i] - '0']);
            int space = n - 1 - i;
            // 边界自测  令 i 恰好等于 firstZero，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (i > firstZero) {
                continue;
            }
            for (int bigger = num[i] - '0' + 1; bigger < 10; ++bigger) {
                int tmp[4]{}, suffix[10]{};
                subtract(required, prefix, tmp);
                subtractInPlace(tmp, DIGIT_PRIMES[bigger]);
                toDigits(tmp, suffix);
                if (sum(suffix, 10) <= space) {
                    return num.substr(0, i) + char('0' + bigger) + string(space - sum(suffix, 10), '1') + construct(suffix);
                }
            }
        }
        int ext[10]{};
        toDigits(required, ext);
        return string(n + 1 - sum(ext, 10), '1') + construct(ext);
    }

private:
    static constexpr int DIGIT_PRIMES[10][4] = {
        {0, 0, 0, 0},
        {0, 0, 0, 0},
        {1, 0, 0, 0},
        {0, 1, 0, 0},
        {2, 0, 0, 0},
        {0, 0, 1, 0},
        {1, 1, 0, 0},
        {0, 0, 0, 1},
        {3, 0, 0, 0},
        {0, 2, 0, 0},
    };

    bool factorize(long long t, int counts[4]) {
        int primes[4] = {2, 3, 5, 7};
        for (int i = 0; i < 4; ++i) {
            while (t % primes[i] == 0) {
                t /= primes[i];
                ++counts[i];
            }
        }
        return t == 1;
    }

    void toDigits(const int primes[4], int digits[10]) {
        int count8 = primes[0] / 3;
        int remaining2 = primes[0] % 3;
        int count9 = primes[1] / 2;
        int count3 = primes[1] % 2;
        int count4 = remaining2 / 2;
        int count2 = remaining2 % 2;
        int count6 = 0;
        if (count2 == 1 && count3 == 1) {
            count2 = 0;
            count3 = 0;
            count6 = 1;
        }
        if (count3 == 1 && count4 == 1) {
            count2 = 1;
            count6 = 1;
            count3 = 0;
            count4 = 0;
        }
        int vals[10] = {0, 0, count2, count3, count4, primes[2], count6, primes[3], count8, count9};
        for (int i = 0; i < 10; ++i) {
            digits[i] = vals[i];
        }
    }

    string construct(const int digits[10]) {
        string res;
        for (int d = 2; d < 10; ++d) {
            res.append(digits[d], char('0' + d));
        }
        return res;
    }

    bool isSubset(const int a[4], const int b[4]) {
        for (int i = 0; i < 4; ++i) {
            if (b[i] < a[i]) {
                return false;
            }
        }
        return true;
    }

    void subtract(const int a[4], const int b[4], int res[4]) {
        for (int i = 0; i < 4; ++i) {
            res[i] = max(0, a[i] - b[i]);
        }
    }

    void subtractInPlace(int a[4], const int b[4]) {
        for (int i = 0; i < 4; ++i) {
            a[i] = max(0, a[i] - b[i]);
        }
    }

    void add(int a[4], const int b[4]) {
        for (int i = 0; i < 4; ++i) {
            a[i] += b[i];
        }
    }

    int sum(const int* a, int n) {
        int s = 0;
        for (int i = 0; i < n; ++i) {
            s += a[i];
        }
        return s;
    }
};
}

// 解法 2 · 哈希计数、前缀和
// 时间 O(num + log t)，空间 O(num)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3348.%20Smallest%20Divisible%20Digit%20Product%20II
namespace method2 {
class Solution {
 public:
  string smallestNumber(string num, long long t) {
    const auto [primeCount, isDivisible] = getPrimeCount(t);
    if (!isDivisible)
      return "-1";

    const unordered_map<int, int> factorCount = getFactorCount(primeCount);
    if (sumValues(factorCount) > num.length())
      return consturct(factorCount);

    unordered_map<int, int> primeCountPrefix = getPrimeCount(num);
    int firstZeroIndex = num.find('0');
    if (firstZeroIndex == string::npos) {
      firstZeroIndex = num.length();
      if (isSubset(primeCount, primeCountPrefix))
        return num;
    }

    for (int i = num.length() - 1; i >= 0; --i) {
      const int d = num[i] - '0';
      // Remove the current digit's factors from primeCountPrefix.
      primeCountPrefix = substract(primeCountPrefix, kFactorCounts.at(d));
      const int spaceAfterThisDigit = num.length() - 1 - i;
      // 边界自测  令 i 恰好等于 firstZeroIndex，不会进入这一分支。若改变比较符号，最小反例是什么？
      if (i > firstZeroIndex)
        continue;
      for (int biggerDigit = d + 1; biggerDigit < 10; ++biggerDigit) {
        // Compute the required factors after replacing with a larger digit.
        const unordered_map<int, int> factorsAfterReplacement =
            getFactorCount(substract(substract(primeCount, primeCountPrefix),
                                     kFactorCounts.at(biggerDigit)));
        // Check if the replacement is possible within the available space.
        if (sumValues(factorsAfterReplacement) <= spaceAfterThisDigit) {
          // Fill extra space with '1', if any, and construct the result.
          const int fillOnes =
              spaceAfterThisDigit - sumValues(factorsAfterReplacement);
          return num.substr(0, i) +        // Keep the prefix unchanged.
                 to_string(biggerDigit) +  // Replace the current digit.
                 string(fillOnes, '1') +   // Fill remaining space with '1'.
                 consturct(factorsAfterReplacement);
        }
      }
    }

    // No solution of the same length exists, so we need to extend the number
    // by prepending '1's and adding the required factors.
    const unordered_map<int, int> factorsAfterExtension =
        getFactorCount(primeCount);
    return string(num.length() + 1 - sumValues(factorsAfterExtension), '1') +
           consturct(factorsAfterExtension);
  }

 private:
  inline static const unordered_map<int, unordered_map<int, int>> kFactorCounts = {
      {0, {}},       {1, {}},       {2, {{2, 1}}},         {3, {{3, 1}}},
      {4, {{2, 2}}}, {5, {{5, 1}}}, {6, {{2, 1}, {3, 1}}}, {7, {{7, 1}}},
      {8, {{2, 3}}}, {9, {{3, 2}}}};

  // Returns the prime count of t and if t is divisible by 2, 3, 5, 7.
  pair<unordered_map<int, int>, bool> getPrimeCount(long t) {
    unordered_map<int, int> count{{2, 0}, {3, 0}, {5, 0}, {7, 0}};
    for (const int prime : {2, 3, 5, 7}) {
      while (t % prime == 0) {
        t /= prime;
        ++count[prime];
      }
    }
    return {count, t == 1};
  }

  // Returns the prime count of `num`.
  unordered_map<int, int> getPrimeCount(const string& num) {
    unordered_map<int, int> count{{2, 0}, {3, 0}, {5, 0}, {7, 0}};
    for (const char d : num)
      for (const auto& [prime, freq] : kFactorCounts.at(d - '0'))
        count[prime] += freq;
    return count;
  }

  unordered_map<int, int> getFactorCount(const unordered_map<int, int>& count) {
    unordered_map<int, int> res;
    // 2^3 = 8
    const int count8 = count.at(2) / 3;
    const int remaining2 = count.at(2) % 3;
    // 3^2 = 9
    const int count9 = count.at(3) / 2;
    int count3 = count.at(3) % 2;
    // 2^2 = 4
    int count4 = remaining2 / 2;
    int count2 = remaining2 % 2;
    // Combine 2 and 3 to 6 if both are present.
    int count6 = 0;
    if (count2 == 1 && count3 == 1) {
      count2 = 0;
      count3 = 0;
      count6 = 1;
    }
    // Combine 3 and 4 to 2 and 6 if both are present.
    if (count3 == 1 && count4 == 1) {
      count2 = 1;
      count6 = 1;
      count3 = 0;
      count4 = 0;
    }
    return unordered_map<int, int>{
        {2, count2}, {3, count3},      {4, count4}, {5, count.at(5)},
        {6, count6}, {7, count.at(7)}, {8, count8}, {9, count9}};
  }

  string consturct(const unordered_map<int, int>& factors) {
    string res;
    for (int digit = 2; digit < 10; ++digit)
      res += string(factors.at(digit), '0' + digit);
    return res;
  }

  // Returns true if a is a subset of b.
  bool isSubset(const unordered_map<int, int>& a,
                const unordered_map<int, int>& b) {
    for (const auto& [key, value] : a)
      if (b.at(key) < value)
        return false;
    return true;
  }

  // Returns a - b.
  unordered_map<int, int> substract(unordered_map<int, int> a,
                                    const unordered_map<int, int>& b) {
    for (const auto& [key, value] : b)
      a[key] = max(0, a[key] - value);
    return a;
  }

  // Returns the sum of the values in `count`.
  int sumValues(const unordered_map<int, int>& count) {
    return accumulate(
        count.begin(), count.end(), 0,
        [](int acc, const pair<int, int>& p) { return acc + p.second; });
  }
};
}

// 解法 3 · 频数表, 贪心, 前缀和, 数论
// 时间 O(nlogt)，空间 O(logt)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/smallest-divisible-digit-product-ii.cpp
namespace method3 {
class Solution {
public:
    string smallestNumber(string num, long long t) {
        const auto& find_candidates = [](int64_t t, int l) {  // Time: O(logt)
            vector<int> candidates;
            for (int x = 9; x >= 2; --x) {
                while (t % x == 0) {
                    t /= x;
                    candidates.emplace_back(x);
                    if (size(candidates) > l) {
                        return vector<int>();
                    }
                }
                if (t == 1) {
                    reverse(begin(candidates), end(candidates));
                    return candidates;
                }
            }
            return vector<int>();
        };

        const auto& format = [](const auto& candidates, int l) {
            string result(l, '1');
            int i = size(result) - size(candidates);
            for (const auto& x: candidates) {
                result[i++] = '0' + x;
            }
            return result;
        };
    
        const auto& candidates = find_candidates(t, numeric_limits<int>::max());
        if (t != 1 && empty(candidates)) {
            return "-1";
        }
        int i = 0;
        for (; i < size(num); ++i) {
            if (num[i] == '0') {
                break;
            }
        }
        for (; i < size(num); ++i) {
            num[i] = '1';
        }
        vector<int64_t> prefix(size(num) + 1, 1);
        for (int i = 0; i + 1 < size(prefix); ++i) {
            prefix[i + 1] = (prefix[i] * (num[i] - '0')) % t;
        }
        if (prefix.back() == 0) {
            return num;
        }
        for (int i = size(num) - 1; i >= 0; --i) {
            const int64_t target = t / gcd(t, prefix[i]);
            for (int x = (num[i] - '0') + 1; x <= 9; ++x) {
                const int64_t new_target = target / gcd(target, x);
                const int l = size(num) - 1 - i;
                const auto& tmp = find_candidates(new_target, l);
                if (new_target != 1 && empty(tmp)) {
                    continue;
                }
                num[i] = '0' + x;
                return num.substr(0, i + 1) + format(tmp, l);
            }
        }
        return format(candidates, max(size(num) + 1, size(candidates)));
    }
};
}

using Solution = method1::Solution;
