// LeetCode 1534 · 统计好三元组 / Count Good Triplets · Easy
// 01_数组与哈希 / 01_查找与计数 · 全局 #977
// https://leetcode.cn/problems/count-good-triplets/
// 枚举、回溯
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1534.Count%20Good%20Triplets/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1534.%20Count%20Good%20Triplets
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// 统计满足三组绝对值约束的下标三元组。 $n≤ 100$，三重循环约 $10^6$ 次比较，足以通过。 按 $i<j<k$ 枚举即可直接套用三个不等式，不必预处理。约束彼此独立，没有值得再换数据结构的单调性。
// 时间复杂度 O(n^3)，空间复杂度 O(1)。其中 n 为数组 arr 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1534.Count%20Good%20Triplets/README.md
namespace method1 {
class Solution {
public:
    int countGoodTriplets(vector<int>& arr, int a, int b, int c) {
        int n = arr.size();
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            for (int j = i + 1; j < n; ++j) {
                for (int k = j + 1; k < n; ++k) {
                    ans += abs(arr[i] - arr[j]) <= a && abs(arr[j] - arr[k]) <= b && abs(arr[i] - arr[k]) <= c;
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 回溯
// 完整实现位于本题的 C++ 文件。返回处 `return ans` 给出了这一版最终取值的位置。
// 时间 O(n^3)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1534.%20Count%20Good%20Triplets
namespace method2 {
class Solution {
 public:
  int countGoodTriplets(vector<int>& arr, int a, int b, int c) {
    int ans = 0;
    for (int i = 0; i < arr.size(); ++i)
      for (int j = i + 1; j < arr.size(); ++j)
        for (int k = j + 1; k < arr.size(); ++k)
          if (abs(arr[i] - arr[j]) <= a &&  //
              abs(arr[j] - arr[k]) <= b &&  //
              abs(arr[i] - arr[k]) <= c)
            ++ans;
    return ans;
  }
};
}

using Solution = method1::Solution;
