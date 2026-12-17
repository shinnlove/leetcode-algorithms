// LeetCode 1072 · 按列翻转得到最大值等行数 / Flip Columns For Maximum Number of Equal Rows · Medium
// 配套笔记  ../LT_1072_数组与哈希_按列翻转得到最大值等行数.md
// 手算样例 1（参数列表 → 参考结果）  [[[0,1],[1,1]]] → 1
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1655
// https://leetcode.cn/problems/flip-columns-for-maximum-number-of-equal-rows/
// 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1072.Flip%20Columns%20For%20Maximum%20Number%20of%20Equal%20Rows/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 翻转若干列后，相同的行会变成全 $0$ 或全 $1$。两行能同时被翻成相等，当且仅当它们相同或互为取反。 $m,n≤ 300$，应按模式计数而不是枚举 $2^n$ 种翻转。 把每行规范化为「首元素为 $0$」的形式：若以 $1$ 开头则整行取反。这样互反的两行落入同一键。 哈希表统计规范化元组的出现次数，最大值即为答案。
// 时间复杂度 O(mn)，空间复杂度 O(m)。其中 m 和 n 分别是矩阵的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1072.Flip%20Columns%20For%20Maximum%20Number%20of%20Equal%20Rows/README.md
namespace method1 {
class Solution {
public:
    int maxEqualRowsAfterFlips(vector<vector<int>>& matrix) {
        unordered_map<string, int> cnt;
        int ans = 0;
        for (auto& row : matrix) {
            string s;
            for (int x : row) {
                s.push_back('0' + (row[0] == 0 ? x : x ^ 1));
            }
            // ans 是滚动维护的历史最大值。新候选 ++cnt[s] 不能改进时保留原值。
            ans = max(ans, ++cnt[s]);
        }
        return ans;
    }
};
}

// 解法 2 · 哈希计数
// 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1072.%20Flip%20Columns%20For%20Maximum%20Number%20of%20Equal%20Rows
namespace method2 {
class Solution {
 public:
  int maxEqualRowsAfterFlips(vector<vector<int>>& matrix) {
    const int m = matrix.size();
    const int n = matrix[0].size();
    int ans = 0;
    vector<int> flip(n);
    unordered_set<int> seen;

    for (int i = 0; i < m; ++i) {
      if (seen.contains(i))
        continue;
      int count = 0;
      for (int j = 0; j < n; ++j)
        flip[j] = 1 ^ matrix[i][j];
      for (int k = 0; k < m; ++k)
        if (matrix[k] == matrix[i] || matrix[k] == flip) {
          seen.insert(k);
          ++count;
        }
      // ans 是滚动维护的历史最大值。新候选 count 不能改进时保留原值。
      ans = max(ans, count);
    }

    return ans;
  }
};
}

// 解法 3 · 递归调用实现
// 时间 O(m * n)，空间 O(m * n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/flip-columns-for-maximum-number-of-equal-rows.cpp
namespace method3 {
// Time:  O(m * n)
// Space: O(m * n)

class Solution {
public:
    int maxEqualRowsAfterFlips(vector<vector<int>>& matrix) {
        unordered_map<string,int> count;
        for (const auto& row : matrix){
            // count 以 encode(row) 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++count[encode(row)]; 
        }
        
        using pair_type = decltype(count)::value_type;
        return max_element(count.cbegin(), count.cend(),
                           [] (const pair_type& a,
                               const pair_type& b) {
                               return a.second < b.second;
                           })->second;
    }

private:
    string encode(const vector<int>& s) {
        string result;
        for (const auto& c : s) {
            result.push_back(c ^ s[0]);
        }
        return result;
    }
};
}

using Solution = method1::Solution;
