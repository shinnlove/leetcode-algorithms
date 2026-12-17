// LeetCode 1186 · 删除一次得到子数组最大和 / Maximum Subarray Sum with One Deletion · Medium
// 配套笔记  ../LT_1186_动态规划_删除一次得到子数组最大和.md
// 手算样例 1（参数列表 → 参考结果）  [[1,-2,0,3]] → 4
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #810
// https://leetcode.cn/problems/maximum-subarray-sum-with-one-deletion/
// 预处理 + 枚举、$O(1)$ 动态规划、三、递归 + 记录返回值 = 记忆化搜索
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1186.Maximum%20Subarray%20Sum%20with%20One%20Deletion/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1186.%20Maximum%20Subarray%20Sum%20with%20One%20Deletion
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/153/c/1186.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 预处理 + 枚举
// 子数组至多删一个元素。Kadane 给出以某端为界的最大子段和；不删时答案即这些值的最大。删 $arr[i]$ 时，左侧以 $i-1$ 结尾的最大段与右侧以 $i+1$ 开头的最大段相加。两端预处理 $left$、 $right$ 后枚举删除点即可，两端元素无法作为「中间删除」。 我们可以先预处理出数组 $arr$ 以每个元素结尾和开头的最大子数组和，分别存入数组 $left$ 和 $right$ 中。 如果我们不删除任何元素，那么最大子数组和就是 $left[i]$ 或 $right[i]$ 中的最大值；如果我们删除一个元素，我们可以枚举 $[1..n-2]$ 中的每个位置 $i$，计算 $left[i-1] + right[i+1]$ 的值，取最大值即可。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1186.Maximum%20Subarray%20Sum%20with%20One%20Deletion/README.md
namespace method1 {
class Solution {
public:
    int maximumSum(vector<int>& arr) {
        int n = arr.size();
        int left[n];
        int right[n];
        for (int i = 0, s = 0; i < n; ++i) {
            s = max(s, 0) + arr[i];
            left[i] = s;
        }
        for (int i = n - 1, s = 0; ~i; --i) {
            s = max(s, 0) + arr[i];
            right[i] = s;
        }
        int ans = *max_element(left, left + n);
        for (int i = 1; i < n - 1; ++i) {
            // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, left[i - 1] + right[i + 1]);
        }
        return ans;
    }
};
}

// 解法 2 · $O(1)$ 动态规划
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1186.%20Maximum%20Subarray%20Sum%20with%20One%20Deletion
namespace method2 {
class Solution {
 public:
  // Similar to 53. Maximum Subarray
  int maximumSum(vector<int>& arr) {
    // dp[0][i] := the maximum sum subarray ending in i (no deletion)
    // dp[1][i] := the maximum sum subarray ending in i (at most 1 deletion)
    vector<vector<int>> dp(2, vector<int>(arr.size()));

    dp[0][0] = arr[0];
    dp[1][0] = arr[0];
    for (int i = 1; i < arr.size(); ++i) {
      // 写入 dp[0][i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
      dp[0][i] = max(arr[i], dp[0][i - 1] + arr[i]);
      dp[1][i] =
          max({arr[i], dp[1][i - 1] + arr[i], dp[0][i - 1] /*delete arr[i]*/});
    }

    return ranges::max(dp[1]);
  }
};
}

// 解法 3 · 三、递归 + 记录返回值 = 记忆化搜索
// 详见 动态规划入门：从记忆化搜索到递推【基础算法精讲 17】 最暴力的做法是枚举子数组的左右端点，以及要删除的元素。这种做法显然会超时。 保留「枚举子数组的右端点」这一想法，看看有没有可以优化的地方。 对于示例 1 中的数组 $[1,-2,0,3]$，假设元素和最大的连续子数组的右端点下标是 $3$。那么原问题为：「子数组的右端点下标是 $3$，且至多删除一个数，子数组元素和的最大值是多少？」 这个原问题可以拆分成两个问题： 1. 子数组的右端点下标是 $3$，且不能删除数字，子数组元素和的最大值是多少？ - 如果子数组长度为 $1$，那么子数组就是 $[3]$。
// 每个下标对应两种删除状态，记忆化时间 O(n)，存储和递归栈 O(n)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/153/c/1186.md
namespace method3 {
class Solution {
public:
    int maximumSum(vector<int>& arr) {
        int n = arr.size();
        vector<array<int, 2>> memo(n + 1, {INT_MIN, INT_MIN});

        auto dfs = [&](this auto&& dfs, int i, int j) -> int {
            if (i < 0) {
                return INT_MIN / 2; // 除 2 防止负数相加溢出
            }
            int& res = memo[i][j]; // 注意这里是引用
            if (res != INT_MIN) {
                return res; // 之前计算过
            }
            if (j == 0) {
                return res = max(dfs(i - 1, 0), 0) + arr[i];
            }
            return res = max(dfs(i - 1, 1) + arr[i], dfs(i - 1, 0));
        };

        // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int ans = INT_MIN;
        for (int i = 0; i < n; i++) {
            // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, max(dfs(i, 0), dfs(i, 1)));
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
