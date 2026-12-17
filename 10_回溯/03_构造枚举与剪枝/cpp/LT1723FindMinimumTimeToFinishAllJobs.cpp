// LeetCode 1723 · 完成所有工作的最短时间 / Find Minimum Time to Finish All Jobs · Hard
// 配套笔记  ../LT_1723_回溯_完成所有工作的最短时间.md
// 手算样例 1（参数列表 → 参考结果）  [[3,2,3],3] → 3
// 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
// 10_回溯 / 03_构造枚举与剪枝 · 全局 #935
// https://leetcode.cn/problems/find-minimum-time-to-finish-all-jobs/
// DFS + 剪枝
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1723.Find%20Minimum%20Time%20to%20Finish%20All%20Jobs/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS + 剪枝
// 以 dfs(0, k, jobs, cnt) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 长任务优先安排。递归把当前任务尝试分配给每名工人，用当前最好上限剪枝；工人负载相同的对称状态、空工人重复分配没有必要反复搜索。 本题与 2305. 公平分发饼干 基本一致，不同的地方仅在于 $k$ 值的大小。 剪枝优化：优化分配花费时间较大的工作，因此可以先对 $jobs$ 按照降序排列。
// n个任务k名工人，最坏O(k^n+n log n)时间；任务排序栈O(log n)，递归和工人负载O(n+k)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1723.Find%20Minimum%20Time%20to%20Finish%20All%20Jobs/README.md
namespace method1 {
class Solution {
public:
    int ans;

    int minimumTimeRequired(vector<int>& jobs, int k) {
        vector<int> cnt(k);
        ans = 0x3f3f3f3f;
        sort(jobs.begin(), jobs.end(), greater<int>());
        dfs(0, k, jobs, cnt);
        return ans;
    }

    void dfs(int i, int k, vector<int>& jobs, vector<int>& cnt) {
        if (i == jobs.size()) {
            ans = min(ans, *max_element(cnt.begin(), cnt.end()));
            return;
        }
        for (int j = 0; j < k; ++j) {
            if (cnt[j] + jobs[i] >= ans) continue;
            cnt[j] += jobs[i];
            dfs(i + 1, k, jobs, cnt);
            cnt[j] -= jobs[i];
            if (cnt[j] == 0) break;
        }
    }
};
}

// 解法 2 · 深度优先搜索、排序
// 以 dfs(jobs, 0, times, ans) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 时间 O(k^{／jobs／})，空间 O(k)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1723.%20Find%20Minimum%20Time%20to%20Finish%20All%20Jobs
namespace method2 {
class Solution {
 public:
  int minimumTimeRequired(std::vector<int>& jobs, int k) {
    int ans = accumulate(jobs.begin(), jobs.end(), 0);
    vector<int> times(k);

    ranges::sort(jobs, greater<>());
    dfs(jobs, 0, times, ans);
    return ans;
  }

 private:
  void dfs(const vector<int>& jobs, int s, vector<int>& times, int& ans) {
    if (s == jobs.size()) {
      // ans 是滚动维护的历史最小值。新候选 ranges::max(times) 不能改进时保留原值。
      ans = min(ans, ranges::max(times));
      return;
    }
    for (int i = 0; i < times.size(); ++i) {
      if (times[i] + jobs[s] >= ans)
        continue;
      times[i] += jobs[s];
      dfs(jobs, s + 1, times, ans);
      times[i] -= jobs[s];
      if (times[i] == 0)
        return;
    }
  };
};
}

// 解法 3 · 二分查找、排序、回溯
// 时间 O(k^n * logr), the real complexity should be much less, but hard to analyze，空间 O(n + k)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-minimum-time-to-finish-all-jobs.cpp
namespace method3 {
// Time:  O(k^n * logr), the real complexity should be much less, but hard to analyze
// Space: O(n + k)

class Solution {
public:
    int minimumTimeRequired(vector<int>& jobs, int k) {
        sort(begin(jobs), end(jobs), greater<int>());
        int left = *max_element(cbegin(jobs), cend(jobs));
        int right = accumulate(cbegin(jobs), cend(jobs), 0);
        // 当 left 和 right 指向同一位置，仍要处理这个位置。
        while (left <= right) {
            const auto& mid = left + (right - left) / 2;
            vector<int> counts(k);
            if (backtracking(jobs, 0, mid, &counts)) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

private:
    bool backtracking(const vector<int>& jobs,
                      int i, int cap,
                      vector<int> *counts) {
        if (i == size(jobs)) {
            return true;
        }
        for (int j = 0; j < size(*counts); ++j) {
            if ((*counts)[j] + jobs[i] <= cap) {
                (*counts)[j] += jobs[i];
                if (backtracking(jobs, i + 1, cap, counts)) {
                    return true;
                }
                (*counts)[j] -= jobs[i];
            }
            if ((*counts)[j] == 0) {
                break;
            }
        }
        return false;
    }
};
}

using Solution = method1::Solution;
