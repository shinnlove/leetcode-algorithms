// LeetCode 487 · 最大连续1的个数 II / Max Consecutive Ones II · Medium
// 配套笔记  ../LT_0487_滑动窗口_最大连续1的个数_II.md
// 手算样例 1（参数列表 → 参考结果）  [[1,0,1,1,0]] → 4
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #1177
// https://leetcode.cn/problems/max-consecutive-ones-ii/
// 滑动窗口、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0487.Max%20Consecutive%20Ones%20II/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-consecutive-ones-ii.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 滑动窗口
// 最多把一个 $0$ 当成 $1$，求最长连续 $1$。这是「窗口内 $0$ 的个数不超过 $1$」的最长窗口。 右端扩张，用 $x\oplus 1$ 统计窗口内的 $0$；超过一个则左端右移一格。只需最大长度，左端每次只移一步，答案为 $n-l$。 与「最多替换 $k$ 次」同类：窗口单调变长，不必把左端一次移到底。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0487.Max%20Consecutive%20Ones%20II/README.md
namespace method1 {
class Solution {
public:
    int findMaxConsecutiveOnes(vector<int>& nums) {
        int l = 0, cnt = 0;
        for (int x : nums) {
            cnt += x ^ 1;
            // 边界自测  令 cnt 恰好等于 1，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (cnt > 1) {
                cnt -= nums[l++] ^ 1;
            }
        }
        return nums.size() - l;
    }
};
}

// 解法 2 · 枚举所有候选
// The simplest approach is to try every possible starting position and extend the window as far as we can while allowing at most one zero to be flipped. For each starting index, we scan forward and count zeros. As long as we have seen at most one zero, the current window is valid. Once we encounter a second zero, we stop extending and record the maximum length found so far. This guarantees we consider all possible substrings …
// 时间: O(n^2) 空间: O(1) constant space used
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-consecutive-ones-ii.md
namespace method2 {
class Solution {
public:
    int findMaxConsecutiveOnes(vector<int>& nums) {
        int longestSequence = 0;

        for (int left = 0; left < nums.size(); left++) {
            int numZeroes = 0;

            //Check every consecutive sequence
            for (int right = left; right < nums.size(); right++) {

                // Count how many 0's
                if (nums[right] == 0) {
                    numZeroes += 1;
                }

                // Update answer if it's valid
                if (numZeroes <= 1) {
                    // 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                    longestSequence = max(longestSequence, right - left + 1);
                }
            }
        }

        return longestSequence;
    }
};
}

// 解法 3 · 双端队列实现
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/487.%20Max%20Consecutive%20Ones%20II
namespace method3 {
class Solution {
 public:
  int findMaxConsecutiveOnes(vector<int>& nums) {
    constexpr int maxZeros = 1;
    int ans = 0;
    queue<int> q;  // Store indices of zero.

    for (int l = 0, r = 0; r < nums.size(); ++r) {
      if (nums[r] == 0)
        q.push(r);
      if (q.size() > maxZeros)
        l = q.front() + 1, q.pop();
      // 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
      ans = max(ans, r - l + 1);
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
