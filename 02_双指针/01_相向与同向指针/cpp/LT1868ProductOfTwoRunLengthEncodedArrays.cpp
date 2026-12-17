// LeetCode 1868 · 两个行程编码数组的积 / Product of Two Run-Length Encoded Arrays · Medium
// 配套笔记  ../LT_1868_双指针_两个行程编码数组的积.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,3],[2,3]],[[6,3],[3,3]]] → [[6,6]]
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #1823
// https://leetcode.cn/problems/product-of-two-run-length-encoded-arrays/
// 双指针、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1868.Product%20of%20Two%20Run-Length%20Encoded%20Arrays/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1868.%20Product%20of%20Two%20Run-Length%20Encoded%20Arrays
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针
// 两段行程编码表示等长数组，求对应位置乘积后再压缩。若先展开再相乘，长度可达 $10^9$，无法物化。 双指针对齐两段：每次取剩余频次的较小值 $f$，产生一段乘积 $v$，能与答案末段合并则合并。同时扣减两侧频次，耗尽则推进指针。全程只扫描编码本身。
// 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别是两个数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1868.Product%20of%20Two%20Run-Length%20Encoded%20Arrays/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> findRLEArray(vector<vector<int>>& encoded1, vector<vector<int>>& encoded2) {
        vector<vector<int>> ans;
        int j = 0;
        for (auto& e : encoded1) {
            int vi = e[0], fi = e[1];
            while (fi) {
                int f = min(fi, encoded2[j][1]);
                int v = vi * encoded2[j][0];
                if (!ans.empty() && ans.back()[0] == v) {
                    ans.back()[1] += f;
                } else {
                    ans.push_back({v, f});
                }
                fi -= f;
                encoded2[j][1] -= f;
                if (encoded2[j][1] == 0) {
                    ++j;
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 位运算
// 时间 O(／encoded1／ + ／encoded2／)，空间 O(／encoded1／ + ／encoded2／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1868.%20Product%20of%20Two%20Run-Length%20Encoded%20Arrays
namespace method2 {
class Solution {
 public:
  vector<vector<int>> findRLEArray(vector<vector<int>>& encoded1,
                                   vector<vector<int>>& encoded2) {
    vector<vector<int>> ans;
    int i = 0;  // encoded1's index
    int j = 0;  // encodes2's index

    while (i < encoded1.size() && j < encoded2.size()) {
      const int mult = encoded1[i][0] * encoded2[j][0];
      const int minFreq = min(encoded1[i][1], encoded2[j][1]);
      if (!ans.empty() && mult == ans.back()[0])
        ans.back()[1] += minFreq;
      else
        ans.push_back({mult, minFreq});
      encoded1[i][1] -= minFreq;
      encoded2[j][1] -= minFreq;
      if (encoded1[i][1] == 0)
        ++i;
      if (encoded2[j][1] == 0)
        ++j;
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
