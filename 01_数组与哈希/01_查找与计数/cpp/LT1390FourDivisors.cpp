// LeetCode 1390 · 四因数 / Four Divisors · Medium
// 配套笔记  ../LT_1390_数组与哈希_四因数.md
// 手算样例 1（参数列表 → 参考结果）  [[21,4,7]] → 32
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1144
// https://leetcode.cn/problems/four-divisors/
// 因数分解
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1390.Four%20Divisors/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 因数分解
// 因数恰好四个的数，把其因数和加入答案。 $nums[i] ≤ 10^5$，对每个数试到 $\sqrt{x}$ 即可枚尽因数。计数与求和同步进行，个数恰为 $4$ 时返回该和，否则贡献 $0$。
// 时间复杂度 O(n √{n})，空间复杂度 O(1)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1390.Four%20Divisors/README.md
namespace method1 {
class Solution {
public:
    int sumFourDivisors(vector<int>& nums) {
        int ans = 0;
        for (int x : nums) {
            // 1. 本轮对 ans 的贡献是 f(x)。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += f(x);
        }
        return ans;
    }

    int f(int x) {
        int cnt = 2, s = x + 1;
        for (int i = 2; i <= x / i; ++i) {
            if (x % i == 0) {
                ++cnt;
                // 2. 本轮对 s 的贡献是 i。手推时保留累加前后的两个值，检查是否多算了一次。
                s += i;
                if (i * i != x) {
                    ++cnt;
                    s += x / i;
                }
            }
        }
        return cnt == 4 ? s : 0;
    }
};
}

// 解法 2 · 前缀和
// 时间 O(n * sqrt(n))，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/four-divisors.cpp
namespace method2 {
// Time:  O(n * sqrt(n))
// Space: O(1)

class Solution {
public:
    int sumFourDivisors(vector<int>& nums) {
        int result = 0;
        for (const auto& num : nums) {
            vector<int> facs;
            for (int i = 1; i * i <= num; ++i) {
                if (num % i) {
                    continue;
                }
                facs.emplace_back(i);
                if (i != num / i) {
                    facs.emplace_back(num / i);
                    if (facs.size() > 4) {
                        break;
                    }
                }
            }
            if (facs.size() == 4) {
                result += accumulate(cbegin(facs), cend(facs), 0);
            } 
        }
        return result;
    }
};
}

using Solution = method1::Solution;
