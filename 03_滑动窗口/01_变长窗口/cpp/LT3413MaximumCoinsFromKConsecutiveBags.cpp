// LeetCode 3413 · 收集连续 K 个袋子可以获得的最多硬币数量 / Maximum Coins From K Consecutive Bags · Medium
// 配套笔记  ../LT_3413_滑动窗口_收集连续_K_个袋子可以获得的最多硬币数量.md
// 手算样例 1（参数列表 → 参考结果）  [[[8,10,1],[1,3,2],[5,6,4]],4] → 10
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #958
// https://leetcode.cn/problems/maximum-coins-from-k-consecutive-bags/
// 排序
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3413.%20Maximum%20Coins%20From%20K%20Consecutive%20Bags
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 时间 O(sort)，空间 O(sort)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3413.%20Maximum%20Coins%20From%20K%20Consecutive%20Bags
namespace method1 {
class Solution {
 public:
  long long maximumCoins(vector<vector<int>>& coins, int k) {
    vector<vector<int>> negatedCoins = negateLeftRight(coins);
    return max(slide(coins, k), slide(negatedCoins, k));
  }

 private:
  vector<vector<int>> negateLeftRight(const vector<vector<int>> coins) {
    vector<vector<int>> res;
    for (const vector<int>& coin : coins) {
      const int l = coin[0];
      const int r = coin[1];
      const int c = coin[2];
      res.push_back({-r, -l, c});
    }
    return res;
  }

  long slide(vector<vector<int>>& coins, int k) {
    long res = 0;
    long windowSum = 0;
    int j = 0;

    // 1. 直接重排 coins 会改变下标对应的元素。后面若需要原下标，必须另行保留。
    ranges::sort(coins);

    for (const vector<int>& coin : coins) {
      const int li = coin[0];
      const int ri = coin[1];
      const int ci = coin[2];
      const int rightBoundary = li + k;

      // [lj, rj] is fully in [li..li + k)
      while (j + 1 < coins.size() && coins[j + 1][0] < rightBoundary) {
        const int lj = coins[j][0];
        const int rj = coins[j][1];
        const int cj = coins[j][2];
        windowSum += static_cast<long>(rj - lj + 1) * cj;
        ++j;
      }

      // [lj, rj] may be partially in [l..l + k)
      long last = 0;
      if (j < coins.size() && coins[j][0] < rightBoundary) {
        const int lj = coins[j][0];
        const int rj = coins[j][1];
        const int cj = coins[j][2];
        last = static_cast<long>(min(rightBoundary - 1, rj) - lj + 1) * cj;
      }

      // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
      res = max(res, windowSum + last);
      windowSum -= static_cast<long>(ri - li + 1) * ci;
    }

    return res;
  }
};
}

// 解法 2 · 排序, 双指针, 滑动窗口
// 与首解相比，省去二维状态表、递归调用。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
// 时间 O(nlogn)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-coins-from-k-consecutive-bags.cpp
namespace method2 {
// Time:  O(nlogn)
// Space: O(1)

// sort, two pointers, sliding window
class Solution {
public:
    long long maximumCoins(vector<vector<int>>& coins, int k) {
        const auto& max_amount = [&]() {
            int64_t result = 0, curr = 0;
            sort(begin(coins), end(coins));
            for (int right = 0, left = 0; right < size(coins); ++right) {
                curr += static_cast<int64_t>(coins[right][1] - coins[right][0] + 1) * coins[right][2];
                for (; coins[right][1] - coins[left][1] + 1 > k; ++left) {
                    curr -= static_cast<int64_t>(coins[left][1] - coins[left][0] + 1) * coins[left][2];
                }
                result = max(result, curr - static_cast<int64_t>(max((coins[right][1] - coins[left][0] + 1) - k, 0)) * coins[left][2]);
            }
            return result;
        };

        int64_t result = max_amount();
        for (int i = 0; i < size(coins); ++i) {
            tie(coins[i][0], coins[i][1]) = pair(-coins[i][1], -coins[i][0]);
        }
        // result 是滚动维护的历史最大值。新候选 max_amount() 不能改进时保留原值。
        result = max(result, max_amount());
        return result;
    }
};
}

using Solution = method1::Solution;
