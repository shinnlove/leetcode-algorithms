// LeetCode 2055 · 蜡烛之间的盘子 / Plates Between Candles · Medium
// 配套笔记  ../LT_2055_二分查找_蜡烛之间的盘子.md
// 手算样例 1（参数列表 → 参考结果）  ["**|**|***|",[[2,5],[5,9]]] → [2,3]
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #1443
// https://leetcode.cn/problems/plates-between-candles/
// 题解实现、二分查找、Linear
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2055.Plates%20Between%20Candles/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2055.%20Plates%20Between%20Candles
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和与位运算
// 询问次数与串长均为 $10^5$，不能对每个区间再扫盘子。一段盘子被计入当且仅当左右都有蜡烛夹住。 盘子前缀和给出任意开区间内的 `*` 个数；再预处理每个位置左侧最近与右侧最近的 `|`。询问 $[l,r]$ 取右侧第一根蜡烛 $i$ 与左侧最后一根 $j$，若 $i<j$ 则答案为 $presum[j]-presum[i+1]$。
// 数组长度 n，询问 q。前后向预处理 O(n)，查询或区间更新 O(q)，总 O(n+q)，辅助 O(n)。没有询问时取 q=0。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2055.Plates%20Between%20Candles/README.md
namespace method1 {
class Solution {
public:
    vector<int> platesBetweenCandles(string s, vector<vector<int>>& queries) {
        int n = s.size();
        vector<int> presum(n + 1);
        for (int i = 0; i < n; ++i) presum[i + 1] = presum[i] + (s[i] == '*');
        vector<int> left(n);
        vector<int> right(n);
        for (int i = 0, l = -1; i < n; ++i) {
            if (s[i] == '|') l = i;
            left[i] = l;
        }
        for (int i = n - 1, r = -1; i >= 0; --i) {
            if (s[i] == '|') r = i;
            right[i] = r;
        }
        vector<int> ans(queries.size());
        for (int k = 0; k < queries.size(); ++k) {
            int i = right[queries[k][0]];
            int j = left[queries[k][1]];
            if (i >= 0 && j >= 0 && i < j) ans[k] = presum[j] - presum[i + 1];
        }
        return ans;
    }
};
}

// 解法 2 · 二分查找
// 时间 O(n + qlog n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2055.%20Plates%20Between%20Candles
namespace method2 {
class Solution {
 public:
  vector<int> platesBetweenCandles(string s, vector<vector<int>>& queries) {
    const int n = s.length();
    vector<int> ans;
    vector<int> closestLeftCandle(n);
    vector<int> closestRightCandle(n);
    vector<int> candleCount(
        n);  // candleCount[i] := the number of candles in s[0..i]
    int candle = -1;
    int count = 0;

    for (int i = 0; i < n; ++i) {
      if (s[i] == '|') {
        candle = i;
        ++count;
      }
      closestLeftCandle[i] = candle;
      candleCount[i] = count;
    }

    candle = -1;
    for (int i = n - 1; i >= 0; --i) {
      if (s[i] == '|')
        candle = i;
      closestRightCandle[i] = candle;
    }

    for (const vector<int>& query : queries) {
      const int left = query[0];
      const int right = query[1];
      const int l = closestRightCandle[left];
      const int r = closestLeftCandle[right];
      if (l == -1 || r == -1 || l > r) {
        ans.push_back(0);
      } else {
        const int lengthBetweenCandles = r - l + 1;
        const int numCandles = candleCount[r] - candleCount[l] + 1;
        ans.push_back(lengthBetweenCandles - numCandles);
      }
    }

    return ans;
  }
};
}

// 解法 3 · Linear
// 时间 O(n + q)，空间 O(n + q)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2055.%20Plates%20Between%20Candles
namespace method3 {
class Solution {
 public:
  vector<int> platesBetweenCandles(string s, vector<vector<int>>& queries) {
    vector<int> ans;
    vector<int> indices;  // indices of '|'

    for (int i = 0; i < s.length(); ++i)
      if (s[i] == '|')
        indices.push_back(i);

    for (const vector<int>& query : queries) {
      const int left = query[0];
      const int right = query[1];
      // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
      const int l = ranges::lower_bound(indices, left) - indices.begin();
      // 相等项也划归左侧。这个插入位置和左边界之差就是相等项的数量。
      const int r = ranges::upper_bound(indices, right) - indices.begin() - 1;
      if (l < r) {
        const int lengthBetweenCandles = indices[r] - indices[l] + 1;
        const int numCandles = r - l + 1;
        ans.push_back(lengthBetweenCandles - numCandles);
      } else {
        ans.push_back(0);
      }
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
