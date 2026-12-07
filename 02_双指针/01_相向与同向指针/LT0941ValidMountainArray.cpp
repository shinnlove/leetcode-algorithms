// LeetCode 941 · 有效的山脉数组 / Valid Mountain Array · Easy
// 02_双指针 / 01_相向与同向指针 · 全局 #546
// https://leetcode.cn/problems/valid-mountain-array/
// 双指针、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0941.Valid%20Mountain%20Array/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/941.%20Valid%20Mountain%20Array
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针
// 山脉须严格升再严格降，长度至少 $3$。从两端分别走到第一个不升/不降的位置，峰应重合且不能落在端点。左右指针各自只走一趟。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0941.Valid%20Mountain%20Array/README.md
namespace method1 {
class Solution {
public:
    bool validMountainArray(vector<int>& arr) {
        int n = arr.size();
        if (n < 3) {
            return false;
        }
        int i = 0, j = n - 1;
        while (i + 1 < n - 1 && arr[i] < arr[i + 1]) {
            ++i;
        }
        while (j - 1 > 0 && arr[j - 1] > arr[j]) {
            --j;
        }
        return i == j;
    }
};
}

// 解法 2 · 逐项维护状态
// 完整实现位于本题的 C++ 文件。返回处 `return l > 0 && r < arr.size() - 1 && l == r` 给出了这一版最终取值的位置。
// 指针或累积值顺序推进，共 O(n) 时间、O(1) 辅助；若有两条输入则 n 取两者长度之和。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/941.%20Valid%20Mountain%20Array
namespace method2 {
class Solution {
 public:
  bool validMountainArray(vector<int>& arr) {
    if (arr.size() < 3)
      return false;

    int l = 0;
    int r = arr.size() - 1;

    while (l + 1 < arr.size() && arr[l] < arr[l + 1])
      ++l;
    while (r > 0 && arr[r] < arr[r - 1])
      --r;

    return l > 0 && r < arr.size() - 1 && l == r;
  }
};
}

using Solution = method1::Solution;
