// LeetCode 528 · 按权重随机选择 / Random Pick with Weight · Medium
// 配套笔记  ../LT_0528_前后缀与差分_按权重随机选择.md
// 权重前缀和映射随机区间，二分找所属项。
// 手算样例 1（参数列表 → 参考结果）  [["Solution","pickIndex"],[[[1]],[]]] → [null,0]
// 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #219
// https://leetcode.cn/problems/random-pick-with-weight/
// 题解实现、前缀和 + Linear Search、Built-in
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0528.Random%20Pick%20with%20Weight/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/random-pick-with-weight.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/528.%20Random%20Pick%20with%20Weight
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀权重与随机抽样
// 按权重 $w[i]$ 做离散抽样，调用次数很多，不能每次线性扫描累加。 前缀和把权重变成数轴上的区间，均匀随机一个 $[1, S]$ 中的整数后再二分定位所属区间。构造 $O(n)$，单次抽取 $O(log n)$。下标要减一，因为前缀和数组在开头垫了 $0$。
// 前缀权重初始化 O(n)，二分抽样每次 O(log n)，索引占 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0528.Random%20Pick%20with%20Weight/README.md
namespace method1 {
class Solution {
public:
    vector<int> s;

    Solution(vector<int>& w) {
        int n = w.size();
        s.resize(n + 1);
        for (int i = 0; i < n; ++i) s[i + 1] = s[i] + w[i];
    }

    int pickIndex() {
        int n = s.size();
        int x = 1 + rand() % s[n - 1];
        int left = 1, right = n - 1;
        // 当 left 和 right 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
        while (left < right) {
            int mid = left + right >> 1;
            if (s[mid] >= x)
                right = mid;
            else
                left = mid + 1;
        }
        return left - 1;
    }
};

/**
 * Your Solution object will be instantiated and called as such:
 * Solution* obj = new Solution(w);
 * int param_1 = obj->pickIndex();
 */
}

// 解法 2 · 前缀和 + 线性扫描
// To pick an index with probability proportional to its weight, imagine laying all weights on a number line. A weight of `3` takes up `3` units, a weight of `1` takes up `1` unit, and so on. We pick a random point on this line, then find which weight's segment contains that point. The larger the weight, the more likely its segment gets hit.
// 时间: O(n) for initializing and O(n) for each pickIndex() function call. 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/random-pick-with-weight.md
namespace method2 {
class Solution {
public:
    vector<int> w;
    int total = 0;

    Solution(vector<int>& w) {
        this->w = w;
        for (int weight : w) {
            // 本轮对 total 的贡献是 weight。手推时保留累加前后的两个值，检查是否多算了一次。
            total += weight;
        }
    }

    int pickIndex() {
        double target = total * ((double) rand() / RAND_MAX);
        int curSum = 0;
        for (int i = 0; i < w.size(); i++) {
            curSum += w[i];
            if (curSum > target) {
                return i;
            }
        }
        return -1;
    }
};
}

// 解法 3 · Built-in
// 时间 Constructor: O(n) pickIndex(): O(log n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/528.%20Random%20Pick%20with%20Weight
namespace method3 {
class Solution {
 public:
  Solution(vector<int>& w) : prefix(w.size()) {
    partial_sum(w.begin(), w.end(), prefix.begin());
  }

  int pickIndex() {
    const int target = rand() % prefix.back();
    int l = 0;
    int r = prefix.size();

    // 当 l 和 r 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
    while (l < r) {
      const int m = (l + r) / 2;
      if (prefix[m] > target)
        r = m;
      else
        l = m + 1;
    }

    return l;
  }

 private:
  vector<int> prefix;
};
}

using Solution = method1::Solution;
