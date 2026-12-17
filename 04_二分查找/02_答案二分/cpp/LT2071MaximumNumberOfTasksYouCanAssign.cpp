// LeetCode 2071 · 你可以安排的最多任务数目 / Maximum Number of Tasks You Can Assign · Hard
// 配套笔记  ../LT_2071_二分查找_你可以安排的最多任务数目.md
// 手算样例 1（参数列表 → 参考结果）  [[3,2,1],[0,3,3],1,1] → 3
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #1120
// https://leetcode.cn/problems/maximum-number-of-tasks-you-can-assign/
// 贪心 + 二分查找、二分查找、排序、有序集合、BFS、二分查找、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2071.Maximum%20Number%20of%20Tasks%20You%20Can%20Assign/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2071.%20Maximum%20Number%20of%20Tasks%20You%20Can%20Assign
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/65/d/2071.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 二分查找
// 完成任务数 $x$ 具有单调性： $x$ 能完成则更少也能。 $n,m ≤ 5 × 10^4$，检验须近似线性。应把最难的 $x$ 个任务交给最强的 $x$ 个工人。 工人从弱到强（在这 $x$ 人内部）尝试：能不吃药则吃掉最易任务；否则对当前最难任务用药。用双端队列维护当前力所能及的任务。 二分最大可行 $x$。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为任务数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2071.Maximum%20Number%20of%20Tasks%20You%20Can%20Assign/README.md
namespace method1 {
class Solution {
public:
    int maxTaskAssign(vector<int>& tasks, vector<int>& workers, int pills, int strength) {
        // 1. 先使 tasks 有序，后面的二分才能根据中点判断整侧元素。
        sort(tasks.begin(), tasks.end());
        sort(workers.begin(), workers.end());
        int n = tasks.size(), m = workers.size();
        int left = 0, right = min(m, n);
        auto check = [&](int x) {
            int p = pills;
            deque<int> q;
            int i = 0;
            for (int j = m - x; j < m; ++j) {
                while (i < x && tasks[i] <= workers[j] + strength) {
                    q.push_back(tasks[i++]);
                }
                if (q.empty()) {
                    return false;
                }
                if (q.front() <= workers[j]) {
                    q.pop_front();
                } else if (p == 0) {
                    return false;
                } else {
                    --p;
                    q.pop_back();
                }
            }
            return true;
        };
        while (left < right) {
            // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            int mid = (left + right + 1) >> 1;
            if (check(mid)) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }
};
}

// 解法 2 · 二分查找、排序、有序集合
// n 个任务、m 名工人。排序 O((n+m)log(n+m))，二分分配数并在线性或对数时间维护候选，保守 O((n+m)log²(n+m)) 时间，辅助 O(n+m)。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2071.%20Maximum%20Number%20of%20Tasks%20You%20Can%20Assign
namespace method2 {
class Solution {
 public:
  int maxTaskAssign(vector<int>& tasks, vector<int>& workers, int pills,
                    int strength) {
    int ans = 0;
    int l = 0;
    int r = min(tasks.size(), workers.size());

    // 1. 先使 tasks 有序，后面的二分才能根据中点判断整侧元素。
    ranges::sort(tasks);
    ranges::sort(workers);

    // Returns true if we can finish k tasks.
    auto canComplete = [&](int k, int pillsLeft) {
      // k strongest workers
      map<int, int> sortedWorkers;
      for (int i = workers.size() - k; i < workers.size(); ++i)
        ++sortedWorkers[workers[i]];

      // Out of the k smallest tasks, start from the biggest one.
      for (int i = k - 1; i >= 0; --i) {
        // Find the first worker that has strength >= tasks[i].
        // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        auto it = sortedWorkers.lower_bound(tasks[i]);
        if (it != sortedWorkers.end()) {
          if (--(it->second) == 0)
            sortedWorkers.erase(it);
        } else if (pillsLeft > 0) {
          // Find the first worker that has strength >= tasks[i] - strength.
          it = sortedWorkers.lower_bound(tasks[i] - strength);
          if (it != sortedWorkers.end()) {
            if (--(it->second) == 0)
              sortedWorkers.erase(it);
            --pillsLeft;
          } else {
            return false;
          }
        } else {
          return false;
        }
      }

      return true;
    };

    while (l <= r) {
      const int m = (l + r) / 2;
      if (canComplete(m, pills)) {
        ans = m;
        // 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
        l = m + 1;
      } else {
        r = m - 1;
      }
    }

    return ans;
  }
};
}

// 解法 3 · BFS、二分查找、排序
// n 个任务、m 名工人。排序 O((n+m)log(n+m))，二分分配数并在线性或对数时间维护候选，保守 O((n+m)log²(n+m)) 时间，辅助 O(n+m)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/65/d/2071.md
namespace method3 {
class Solution {
public:
    int maxTaskAssign(vector<int>& tasks, vector<int>& workers, int pills, int strength) {
        // 1. 先使 tasks 有序，后面的二分才能根据中点判断整侧元素。
        ranges::sort(tasks);
        ranges::sort(workers);
        int m = workers.size();

        auto check = [&](int k) -> bool {
            // 贪心：用最强的 k 名工人，完成最简单的 k 个任务
            int i = 0, p = pills;
            deque<int> valid_tasks;
            for (int j = m - k; j < m; j++) { // 枚举工人
                int w = workers[j];
                // 在吃药的情况下，把能完成的任务记录到 valid_tasks 中
                while (i < k && tasks[i] <= w + strength) {
                    valid_tasks.push_back(tasks[i]);
                    i++;
                }
                // 即使吃药也无法完成任务
                if (valid_tasks.empty()) {
                    return false;
                }
                // 无需吃药就能完成（最简单的）任务
                if (w >= valid_tasks.front()) {
                    valid_tasks.pop_front();
                    continue;
                }
                // 必须吃药
                if (p == 0) { // 没药了
                    return false;
                }
                p--;
                // 完成（能完成的）最难的任务
                valid_tasks.pop_back();
            }
            return true;
        };

        int left = 0, right = min((int) tasks.size(), m) + 1;
        while (left + 1 < right) {
            // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            int mid = left + (right - left) / 2;
            (check(mid) ? left : right) = mid;
        }
        return left;
    }
};
}

using Solution = method1::Solution;
