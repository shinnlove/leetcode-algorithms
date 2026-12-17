// LeetCode 1387 · 将整数按权重排序 / Sort Integers by The Power Value · Medium
// 11_动态规划 / 01_线性递推 · 全局 #1947
// https://leetcode.cn/problems/sort-integers-by-the-power-value/
// 自定义排序、动态规划、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1387.Sort%20Integers%20by%20The%20Power%20Value/README.md
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sort-integers-by-the-power-value.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 自定义排序
// 区间 $[lo,hi]$ 按「变成 $1$ 的步数」排序，步数相同按数值，取第 $k$ 个。区间长度不超过 $1000$，直接对每个数模拟 Collatz 步数即可；记忆化避免重复计算。自定义键 $f$ 后取下标 $k-1$。
// 时间复杂度 O(n × M log n)，空间复杂度 O(n)。其中 n 是区间 [lo, hi] 内的数字个数，而 M 是 f(x) 的最大值，本题中 M 最大为 178。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1387.Sort%20Integers%20by%20The%20Power%20Value/README.md
namespace method1 {
class Solution {
public:
    int getKth(int lo, int hi, int k) {
        auto f = [](int x) {
            int ans = 0;
            for (; x != 1; ++ans) {
                if (x % 2 == 0) {
                    x /= 2;
                } else {
                    x = 3 * x + 1;
                }
            }
            return ans;
        };
        vector<int> nums;
        for (int i = lo; i <= hi; ++i) {
            nums.push_back(i);
        }
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(nums.begin(), nums.end(), [&](int x, int y) {
            int fx = f(x), fy = f(y);
            if (fx != fy) {
                return fx < fy;
            } else {
                return x < y;
            }
        });
        return nums[k - 1];
    }
};
}

// 解法 2 · 动态规划、排序
// 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sort-integers-by-the-power-value.cpp
namespace method2 {
class Solution {
public:
    int getKth(int lo, int hi, int k) {
        vector<pair<int, int>> arr;
        for (int i = lo; i <= hi; ++i) {
            arr.emplace_back(power_value(i), i);
        }
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(begin(arr), end(arr));
        return arr[k - 1].second;
    }

private:
    int power_value(int x) {
        int y = x, result = 0;
        while (x > 1 && !Solution::dp_.count(x)) {
            ++result;
            if (x & 1) {
                x = 3 * x + 1;
            } else {
                x >>= 1;
            }
        }
        Solution::dp_[y] = result + Solution::dp_[x];
        return Solution::dp_[y];
    }
    
    inline static unordered_map<int, int> dp_{{1,0}};
};
}

// 解法 3 · 排序
// 完整实现位于本题的 C++ 文件。返回处 `return 1 + (n % 2 == 0 ? getPow(n / 2) : getPow(n * 3 + 1))` 给出了这一版最终取值的位置。
// 时间 O(nlog n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1387.%20Sort%20Integers%20by%20The%20Power%20Value
namespace method3 {
class Solution {
 public:
  int getKth(int lo, int hi, int k) {
    vector<pair<int, int>> powAndVals;  // (pow, val)

    for (int i = lo; i <= hi; ++i)
      powAndVals.emplace_back(getPow(i), i);

    nth_element(powAndVals.begin(), powAndVals.begin() + k - 1,
                powAndVals.end());
    return powAndVals[k - 1].second;
  }

 private:
  int getPow(int n) {
    if (n == 1)
      return 0;
    return 1 + (n % 2 == 0 ? getPow(n / 2) : getPow(n * 3 + 1));
  }
};
}

using Solution = method1::Solution;
