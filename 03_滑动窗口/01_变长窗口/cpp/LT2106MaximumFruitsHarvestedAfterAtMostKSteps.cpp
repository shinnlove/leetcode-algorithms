// LeetCode 2106 · 摘水果 / Maximum Fruits Harvested After at Most K Steps · Hard
// 配套笔记  ../LT_2106_滑动窗口_摘水果.md
// 手算样例 1（参数列表 → 参考结果）  [[[2,8],[6,3],[8,6]],5,4] → 9
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #1487
// https://leetcode.cn/problems/maximum-fruits-harvested-after-at-most-k-steps/
// 双指针、前缀和、二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2106.Maximum%20Fruits%20Harvested%20After%20at%20Most%20K%20Steps/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2106.%20Maximum%20Fruits%20Harvested%20After%20at%20Most%20K%20Steps
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/271/d/2106.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针
// 水果位置有序，最优路线必是某一闭区间 $[l,r]$：先走到较近端再折返覆盖另一端，步数为 $r-l+min(|startPos-l|,|r-startPos|)$。若枚举全部端点再求和，区间数为 $O(n^2)$，在 $n≤ 10^5$ 时不可行。 固定右端 $r$ 并将左端右移时，该步数单调不增，因此可用双指针找到所有步数不超过 $k$ 的最大窗口，窗口内水果量和随指针增减维护。 为此用 $i$、 $j$ 扫描 $fruits$，累加 $s$，当区间步数超过 $k$ 时右移 $i$ 并减去左侧水果，同时记录 $s$ 的最大值。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2106.Maximum%20Fruits%20Harvested%20After%20at%20Most%20K%20Steps/README.md
namespace method1 {
class Solution {
public:
    int maxTotalFruits(vector<vector<int>>& fruits, int startPos, int k) {
        int ans = 0, s = 0;
        for (int i = 0, j = 0; j < fruits.size(); ++j) {
            int pj = fruits[j][0], fj = fruits[j][1];
            // 1. 本轮对 s 的贡献是 fj。手推时保留累加前后的两个值，检查是否多算了一次。
            s += fj;
            while (i <= j && pj - fruits[i][0] + min(abs(startPos - fruits[i][0]), abs(startPos - pj)) > k) {
                s -= fruits[i++][1];
            }
            // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, s);
        }
        return ans;
    }
};
}

// 解法 2 · 前缀和
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2106.%20Maximum%20Fruits%20Harvested%20After%20at%20Most%20K%20Steps
namespace method2 {
class Solution {
 public:
  int maxTotalFruits(vector<vector<int>>& fruits, int startPos, int k) {
    const int maxRight = max(startPos, fruits.back()[0]);
    int ans = 0;
    vector<int> amounts(1 + maxRight);
    vector<int> prefix(2 + maxRight);

    for (const vector<int>& f : fruits)
      amounts[f[0]] = f[1];

    partial_sum(amounts.begin(), amounts.end(), prefix.begin() + 1);

    auto getFruits = [&](int leftSteps, int rightSteps) {
      const int l = max(0, startPos - leftSteps);
      const int r = min(maxRight, startPos + rightSteps);
      return prefix[r + 1] - prefix[l];
    };

    // Go right first.
    const int maxRightSteps = min(maxRight - startPos, k);
    for (int rightSteps = 0; rightSteps <= maxRightSteps; ++rightSteps) {
      const int leftSteps = max(0, k - 2 * rightSteps);  // Turn left
      // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
      ans = max(ans, getFruits(leftSteps, rightSteps));
    }

    // Go left first.
    const int maxLeftSteps = min(startPos, k);
    for (int leftSteps = 0; leftSteps <= maxLeftSteps; ++leftSteps) {
      const int rightSteps = max(0, k - 2 * leftSteps);  // Turn right
      ans = max(ans, getFruits(leftSteps, rightSteps));
    }

    return ans;
  }
};
}

// 解法 3 · 二分查找
// 由于只能一步步地走，我们移动的范围必然是一段连续的区间。我们可以枚举区间的右端点，也就是往右最远摘的水果。 如果反复左右移动，会白白浪费移动次数，所以最优方案要么先向右再向左，要么先向左再向右（或者向一个方向走到底）。 设向左走最远可以到达 $fruits[left][0]$，其中 $left$ 是最小的满足 $$ fruits[left][0]≥ startPos-k $$ 的下标。 枚举区间的右端点 $right$，也就是往右最远摘的水果为 $fruits[right]$。当 $right$ 增大时，$left$ 要么不变，要么增大，因此可以用 滑动窗口【基础算法精讲 03】解决。
// n 个已排序水果位置。枚举端点并二分另一端，加前缀和，总 O(n log n) 时间、O(n) 空间。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/271/d/2106.md
namespace method3 {
class Solution {
public:
    int maxTotalFruits(vector<vector<int>>& fruits, int startPos, int k) {
        // 向左最远能到 fruits[left][0]
        // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        int left = ranges::lower_bound(fruits, startPos - k, {}, [](auto& f) { return f[0]; }) - fruits.begin();

        int right = left, s = 0, n = fruits.size();
        // 从 fruits[left][0] 到 startPos 的水果数
        for (; right < n && fruits[right][0] <= startPos; right++) {
            // 1. 本轮对 s 的贡献是 fruits[right][1]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += fruits[right][1];
        }

        int ans = s;
        // 枚举最右走到 fruits[right][0]
        for (; right < n && fruits[right][0] <= startPos + k; right++) {
            s += fruits[right][1];
            while (fruits[right][0] * 2 - fruits[left][0] - startPos > k &&
                   fruits[right][0] - fruits[left][0] * 2 + startPos > k) {
                s -= fruits[left][1]; // fruits[left][0] 太远了
                left++;
            }
            // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, s); // 更新答案最大值
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
