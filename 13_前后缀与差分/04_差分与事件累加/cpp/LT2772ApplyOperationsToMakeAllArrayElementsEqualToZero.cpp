// LeetCode 2772 · 使数组中的所有元素都等于零 / Apply Operations to Make All Array Elements Equal to Zero · Medium
// 13_前后缀与差分 / 04_差分与事件累加 · 全局 #1621
// https://leetcode.cn/problems/apply-operations-to-make-all-array-elements-equal-to-zero/
// 差分数组 + 前缀和、BFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2772.Apply%20Operations%20to%20Make%20All%20Array%20Elements%20Equal%20to%20Zero/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2772.%20Apply%20Operations%20to%20Make%20All%20Array%20Elements%20Equal%20to%20Zero
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 差分数组 + 前缀和
// 每次把长度为 $k$ 的窗口同时减 $1$，问能否把数组减成全零。模拟每次减一会超时，且必须从左到右确定每个位置被减的次数。 最左的非零位置 $i$ 只能靠覆盖 $i$ 的窗口来消掉，次数即为当前值。差分数组记录这段区间减操作，扫描时用前缀和还原实际值；若变负或窗口越界则失败。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2772.Apply%20Operations%20to%20Make%20All%20Array%20Elements%20Equal%20to%20Zero/README.md
namespace method1 {
class Solution {
public:
    bool checkArray(vector<int>& nums, int k) {
        int n = nums.size();
        vector<int> d(n + 1);
        int s = 0;
        for (int i = 0; i < n; ++i) {
            s += d[i];
            nums[i] += s;
            if (nums[i] == 0) {
                continue;
            }
            if (nums[i] < 0 || i + k > n) {
                return false;
            }
            s -= nums[i];
            d[i + k] += nums[i];
        }
        return true;
    }
};
}

// 解法 2 · BFS
// 完整实现位于本题的 C++ 文件。返回处 `return dq.back() == 0` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(k)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2772.%20Apply%20Operations%20to%20Make%20All%20Array%20Elements%20Equal%20to%20Zero
namespace method2 {
class Solution {
 public:
  bool checkArray(vector<int>& nums, int k) {
    if (k == 1)
      return true;

    int needDecrease = 0;
    // Store nums[i - k + 1..i] with decreasing nums[i - k + 1].
    deque<int> dq;

    for (int i = 0; i < nums.size(); ++i) {
      if (i >= k) {
        needDecrease -= dq.front();
        dq.pop_front();
      }
      if (nums[i] < needDecrease)
        return false;
      const int decreasedNum = nums[i] - needDecrease;
      dq.push_back(decreasedNum);
      needDecrease += decreasedNum;
    }

    return dq.back() == 0;
  }
};
}

using Solution = method1::Solution;
