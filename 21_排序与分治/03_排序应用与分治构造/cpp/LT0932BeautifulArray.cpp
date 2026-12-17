// LeetCode 932 · 漂亮数组 / Beautiful Array · Medium
// 配套笔记  ../LT_0932_排序与分治_漂亮数组.md
// 手算样例 1（参数列表 → 参考结果）  [4] → [2,1,4,3]
// 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
// 21_排序与分治 / 03_排序应用与分治构造 · 全局 #896
// https://leetcode.cn/problems/beautiful-array/
// 分治
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0932.Beautiful%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 分治
// 漂亮数组禁止 $2A_k=A_i+A_j$。左侧为偶数，故只要 $A_i$ 与 $A_j$ 奇偶不同，中间任意 $k$ 都安全。把较小规模的漂亮数组仿射成全奇、全偶两段再拼接，仿射保持漂亮性，分治即可构造 $1..n$。 根据题意，漂亮数组 $A$ 需要满足对于任意 $i<k<j$, $A_k*2 \neq A_i+A_j$。 我们可以发现，不等式左侧一定是偶数，那么我们只要保证不等式右侧 $A_i$ 和 $A_j$ 分别是一奇一偶，那么不等式就恒成立。 利用分治，我们将 $n$ 缩小规模为原来的一半，递归调用，可以得到两个漂亮数组 $left$, $right$。我们将 $left$ 中每个元素 $x_i$ 变为 $x_i*2-1$ 可以得到一个奇数数组；将 $right$ 中每个元素 $x_i$ 变为 $x_i*2$，可以得到一个偶数数组。这两个数组仍然是漂亮数组。
// 时间复杂度 O(n log n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0932.Beautiful%20Array/README.md
namespace method1 {
class Solution {
public:
    vector<int> beautifulArray(int n) {
        if (n == 1) return {1};
        vector<int> left = beautifulArray((n + 1) >> 1);
        vector<int> right = beautifulArray(n >> 1);
        vector<int> ans(n);
        int i = 0;
        for (int& x : left) ans[i++] = x * 2 - 1;
        for (int& x : right) ans[i++] = x * 2;
        return ans;
    }
};
}

// 解法 2 · 位运算
// 时间 O(nlog n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/932.%20Beautiful%20Array
namespace method2 {
class Solution {
 public:
  vector<int> beautifulArray(int n) {
    vector<int> arr(n);
    iota(arr.begin(), arr.end(), 1);
    divide(arr, 0, n - 1, 1);
    return arr;
  }

 private:
  void divide(vector<int>& arr, int l, int r, int mask) {
    // 边界自测  令 l 恰好等于 r，仍会进入这一分支。若改变比较符号，最小反例是什么？
    if (l >= r)
      return;
    const int m = partition(arr, l, r, mask);
    divide(arr, l, m, mask << 1);
    divide(arr, m + 1, r, mask << 1);
  }

  int partition(vector<int>& arr, int l, int r, int mask) {
    int nextSwapped = l;
    for (int i = l; i <= r; ++i)
      if (arr[i] & mask)
        swap(arr[i], arr[nextSwapped++]);
    return nextSwapped - 1;
  }
};
}

using Solution = method1::Solution;
