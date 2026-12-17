// LeetCode 1850 · 邻位交换的最小次数 / Minimum Adjacent Swaps to Reach the Kth Smallest Number · Medium
// 配套笔记  ../LT_1850_双指针_邻位交换的最小次数.md
// 手算样例 1（参数列表 → 参考结果）  ["5489355142",4] → 2
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #1284
// https://leetcode.cn/problems/minimum-adjacent-swaps-to-reach-the-kth-smallest-number/
// 求下一个排列 + 逆序对、双指针
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1850.Minimum%20Adjacent%20Swaps%20to%20Reach%20the%20Kth%20Smallest%20Number/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1850.%20Minimum%20Adjacent%20Swaps%20to%20Reach%20the%20Kth%20Smallest%20Number
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 求下一个排列 + 逆序对
// 先得到第 $k$ 个下一排列，再问原串用相邻交换变成它的最少次数。数字可重复，不能把位置一一对应成置换后再随意交换。 调用 $k$ 次下一排列得到目标 $s$。把原串每个数字的出现下标按顺序记下来，再按 $s$ 从左到右贪心取同数字的下一个下标，得到一个排列。相邻交换次数等于该排列的逆序对数。
// 时间复杂度 O(n(k + n))，空间复杂度 O(n)。其中 n 是 num 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1850.Minimum%20Adjacent%20Swaps%20to%20Reach%20the%20Kth%20Smallest%20Number/README.md
namespace method1 {
class Solution {
public:
    int getMinSwaps(string num, int k) {
        string s = num;
        for (int i = 0; i < k; ++i) {
            next_permutation(begin(s), end(num));
        }
        vector<int> d[10];
        int n = num.size();
        for (int i = 0; i < n; ++i) {
            d[num[i] - '0'].push_back(i);
        }
        int idx[10]{};
        vector<int> arr(n);
        for (int i = 0; i < n; ++i) {
            arr[i] = d[s[i] - '0'][idx[s[i] - '0']++];
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < i; ++j) {
                if (arr[j] > arr[i]) {
                    ++ans;
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 双指针
// 长 n 的数串重复做 k 次 next_permutation 成本 O(kn)，再用邻接交换追齐时最坏 O(n²)，复制可变数字数组 O(n)。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1850.%20Minimum%20Adjacent%20Swaps%20to%20Reach%20the%20Kth%20Smallest%20Number
namespace method2 {
class Solution {
 public:
  int getMinSwaps(string num, int k) {
    string perm = num;

    while (k-- > 0)
      next_permutation(perm.begin(), perm.end());

    return countSteps(num, perm);
  }

 private:
  int countSteps(const string& A, string& B) {
    int count = 0;

    for (int i = 0, j = 0; i < A.length(); ++i) {
      j = i;
      while (A[i] != B[j])
        ++j;
      // 当 i 和 j 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
      while (i < j) {
        swap(B[j], B[j - 1]);
        --j;
        ++count;
      }
    }

    return count;
  }
};
}

using Solution = method1::Solution;
