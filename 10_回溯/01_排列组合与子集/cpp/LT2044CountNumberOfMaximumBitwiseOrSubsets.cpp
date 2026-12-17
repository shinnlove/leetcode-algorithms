// LeetCode 2044 · 统计按位或能得到最大值的子集数目 / Count Number of Maximum Bitwise-OR Subsets · Medium
// 配套笔记  ../LT_2044_回溯_统计按位或能得到最大值的子集数目.md
// 手算样例 1（参数列表 → 参考结果）  [[3,1]] → 2
// 自测  区分按下标选择与按值去重。画出前两层，确认同一路径是否允许再次选择当前元素。
// 10_回溯 / 01_排列组合与子集 · 全局 #1526
// https://leetcode.cn/problems/count-number-of-maximum-bitwise-or-subsets/
// DFS、二进制枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2044.Count%20Number%20of%20Maximum%20Bitwise-OR%20Subsets/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 以 dfs(i + 1, t) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// $n ≤ 16$，子集至多 $2^{16}$。全体或即为最大或值 $mx$，只需统计或等于 $mx$ 的非空子集（空集或为 $0$，一般不是最大）。 DFS 对每个下标选或不选，到达末尾时比较当前或值。递归深度 $n$，无需额外存储全部掩码。
// 时间复杂度 O(2^n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2044.Count%20Number%20of%20Maximum%20Bitwise-OR%20Subsets/README.md
namespace method1 {
class Solution {
public:
    int countMaxOrSubsets(vector<int>& nums) {
        int ans = 0;
        int mx = accumulate(nums.begin(), nums.end(), 0, bit_or<int>());
        auto dfs = [&](this auto&& dfs, int i, int t) {
            if (i == nums.size()) {
                if (t == mx) {
                    ans++;
                }
                return;
            }
            dfs(i + 1, t);
            dfs(i + 1, t | nums[i]);
        };
        dfs(0, 0);
        return ans;
    }
};
}

// 解法 2 · 二进制枚举
// 方法一依赖递归。二进制枚举每个掩码，按位累或，同时维护当前最大与计数，可在一层循环内完成，且不必预先知道 $mx$。 代价是多一个 $n$ 的内层扫描，空间降为常数。
// 时间复杂度 O(2^n n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2044.Count%20Number%20of%20Maximum%20Bitwise-OR%20Subsets/README.md
namespace method2 {
class Solution {
public:
    int countMaxOrSubsets(vector<int>& nums) {
        int n = nums.size();
        int ans = 0;
        int mx = 0;
        for (int mask = 1; mask < 1 << n; ++mask) {
            int t = 0;
            for (int i = 0; i < n; ++i) {
                if ((mask >> i) & 1) {
                    t |= nums[i];
                }
            }
            // 边界自测  令 mx 恰好等于 t，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (mx < t) {
                mx = t;
                ans = 1;
            } else if (mx == t)
                ++ans;
        }
        return ans;
    }
};
}

// 解法 3 · 优化前
// 以 dfs(i + 1, subset_or) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 首先计算出 OR 运算结果的最大值。由于 OR 的性质是，参与 OR 的元素越多，结果越大，所以最大是 $nums$ 所有元素的 OR，记作 $totalOr$。 然后枚举 $nums$ 的所有 78. 子集，在枚举子集的过程中，用一个参数 $subsetOr$ 表示子集的 OR 值。递归到终点时，如果 $subsetOr=totalOr$，那么答案加一。 问：为什么不需要写恢复现场？ 答：$subsetOr$ 是 $int$ 类型，每次往下递归都会复制一份，每个 DFS 各自持有一份独立的 $subsetOr$。在当前 DFS 中修改 $subsetOr$ 并不会影响上层 DFS 中的 $subsetOr$ 值。但是，如果把 $subsetOr$ 写在 DFS 外面（而不是作为参数），就需要写恢复现场了。
// 时间复杂度：O(2^n)，其中 n 是 nums 的长度。搜索树是一棵高为 O(n) 的满二叉树，有 O(2^n) 个节点，遍历这棵搜索树需要 O(2^n) 的时间。 空间复杂度：O(n)。递归需要 O(n) 的栈空间。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/263/c/2044.md
namespace method3 {
class Solution {
public:
    int countMaxOrSubsets(vector<int>& nums) {
        int total_or = reduce(nums.begin(), nums.end(), 0, bit_or());
        int ans = 0;

        auto dfs = [&](this auto&& dfs, int i, int subset_or) -> void {
            if (i == nums.size()) {
                if (subset_or == total_or) {
                    ans++;
                }
                return;
            }
            dfs(i + 1, subset_or); // 不选 nums[i]
            dfs(i + 1, subset_or | nums[i]); // 选 nums[i]
        };

        dfs(0, 0);
        return ans;
    }
};
}

using Solution = method1::Solution;
