// LeetCode 698 · 划分为k个相等的子集 / Partition to K Equal Sum Subsets · Medium
// 配套笔记  ../LT_0698_回溯_划分为k个相等的子集.md
// 推广为 K 个等和桶，排序加对称剪枝。
// 手算样例 1（参数列表 → 参考结果）  [[4,3,2,3,5,2,1],4] → true
// 自测  沿一个必然失败的分支走到返回处。下一个兄弟分支不应继承上一个分支的临时选择。
// 10_回溯 / 02_约束搜索与剪枝 · 全局 #398
// https://leetcode.cn/problems/partition-to-k-equal-sum-subsets/
// DFS + 剪枝、状态压缩 + 记忆化搜索、动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0698.Partition%20to%20K%20Equal%20Sum%20Subsets/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS + 剪枝
// 以 dfs(i + 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 划分成 $k$ 个等和子集。总和不能被 $k$ 整除则无解。 $n≤ 16$ 时回溯可行，但子集装填顺序会重复。 目标和为 $s$，数组 $cur[0..k)$ 记各桶当前和。数降序放入：超 $s$ 则跳过，相邻桶和相同则跳过以免对称搜索。放完所有数即成功。 根据题意，我们需要将数组 $nums$ 划分为 $k$ 个子集，且每个子集的和相等。因此，先累加 $nums$ 中所有元素的和，如果不能被 $k$ 整除，说明无法划分为 $k$ 个子集，提前返回 $false$。 如果能被 $k$ 整除，不妨将每个子集期望的和记为 $s$，然后创建一个长度为 $k$ 的数组 $cur$，表示当前每个子集的和。 对数组 $nums$ 进行降序排序（减少搜索次数），然后从第一个元素开始，依次尝试将其加入到 $cur$ 的每个子集中。
// 时间复杂度 O(n 2^n)，空间复杂度 O(2^n)。其中 n 表示数组 nums 的长度。对于每个状态，我们需要遍历数组 nums，时间复杂度为 O(n)；状态总数为 2^n，因此总的时间复杂度为 O(n 2^n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0698.Partition%20to%20K%20Equal%20Sum%20Subsets/README.md
namespace method1 {
class Solution {
public:
    bool canPartitionKSubsets(vector<int>& nums, int k) {
        int s = accumulate(nums.begin(), nums.end(), 0);
        if (s % k) {
            return false;
        }
        s /= k;
        int n = nums.size();
        vector<int> cur(k);
        function<bool(int)> dfs = [&](int i) {
            if (i == n) {
                return true;
            }
            for (int j = 0; j < k; ++j) {
                if (j && cur[j] == cur[j - 1]) {
                    continue;
                }
                cur[j] += nums[i];
                if (cur[j] <= s && dfs(i + 1)) {
                    return true;
                }
                cur[j] -= nums[i];
            }
            return false;
        };
        sort(nums.begin(), nums.end(), greater<int>());
        return dfs(0);
    }
};
}

// 解法 2 · 状态压缩 + 记忆化搜索
// 以 dfs(0, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 按桶放数仍可能重复同一已选集合。改用二进制 $state$ 表示已用元素，当前桶余量 $t$。记忆化 $dfs(state, t)$，数升序以便 $t+v>s$ 时整段剪枝。 与方法一相同，我们依然先判断数组 $nums$ 是否有可能被划分为 $k$ 个子集。如果不能被 $k$ 整除，直接返回 $false$。 我们记 $s$ 为每个子集期望的和，当前元素被划分的情况为 $state$。对于第 $i$ 个数，若 $state$ 的第 $i$ 位为 $0$，说明第 $i$ 个元素未被划分。 我们的目标是从全部元素中凑出 $k$ 个和为 $s$ 的子集。记当前子集的和为 $t$。在未划分第 $i$ 个元素时： - 若 $t + nums[i] \gt s$，说明第 $i$ 个元素不能被添加到当前子集中，由于我们对 $nums$ 数组进行升序排列，因此数组 $nums$ 从位置 $i$ 开始的所有元素都不能被添加到当前子集，直接返回 $false$。
// 时间复杂度 O(n 2^n)，空间复杂度 O(2^n)。其中 n 表示数组 nums 的长度。对于每个状态，我们需要遍历数组 nums，时间复杂度为 O(n)；状态总数为 2^n，因此总的时间复杂度为 O(n 2^n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0698.Partition%20to%20K%20Equal%20Sum%20Subsets/README.md
namespace method2 {
class Solution {
public:
    bool canPartitionKSubsets(vector<int>& nums, int k) {
        int s = accumulate(nums.begin(), nums.end(), 0);
        if (s % k) {
            return false;
        }
        s /= k;
        // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(nums.begin(), nums.end());
        int n = nums.size();
        int mask = (1 << n) - 1;
        vector<int> f(1 << n);
        function<bool(int, int)> dfs = [&](int state, int t) {
            if (state == mask) {
                return true;
            }
            if (f[state]) {
                return f[state] == 1;
            }
            for (int i = 0; i < n; ++i) {
                if (state >> i & 1) {
                    continue;
                }
                if (t + nums[i] > s) {
                    break;
                }
                if (dfs(state | 1 << i, (t + nums[i]) % s)) {
                    f[state] = 1;
                    return true;
                }
            }
            f[state] = -1;
            return false;
        };
        return dfs(0, 0);
    }
};
}

// 解法 3 · 动态规划
// 记忆化是自顶向下。自底向上 $f[i]$ 表示掩码 $i$ 能否合法填完若干桶， $cur[i]$ 为当前桶已装量。枚举未选 $j$ 转移，避免递归栈。 我们可以使用动态规划的方法求解本题。 我们定义 $f[i]$ 表示当前选取的数字的状态为 $i$ 时，是否存在 $k$ 个子集满足题目要求。初始时 $f[0]= true$，答案为 $f[2^n-1]$。其中 $n$ 表示数组 $nums$ 的长度。另外，我们定义 $cur[i]$ 表示当前选取的数字的状态为 $i$ 时，最后一个子集的和。 我们在 $[0, 2^n]$ 的范围内枚举状态 $i$，对于每个状态 $i$，如果 $f[i]$ 为 $false$，我们直接跳过即可。
// 时间复杂度 O(n 2^n)，空间复杂度 O(2^n)。其中 n 表示数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0698.Partition%20to%20K%20Equal%20Sum%20Subsets/README.md
namespace method3 {
class Solution {
public:
    bool canPartitionKSubsets(vector<int>& nums, int k) {
        int s = accumulate(nums.begin(), nums.end(), 0);
        if (s % k) {
            return false;
        }
        s /= k;
        // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(nums.begin(), nums.end());
        int n = nums.size();
        bool f[1 << n];
        int cur[1 << n];
        memset(f, false, sizeof(f));
        memset(cur, 0, sizeof(cur));
        f[0] = 1;
        for (int i = 0; i < 1 << n; ++i) {
            if (!f[i]) {
                continue;
            }
            for (int j = 0; j < n; ++j) {
                if (cur[i] + nums[j] > s) {
                    break;
                }
                if ((i >> j & 1) == 0) {
                    f[i | 1 << j] = true;
                    cur[i | 1 << j] = (cur[i] + nums[j]) % s;
                }
            }
        }
        return f[(1 << n) - 1];
    }
};
}

using Solution = method1::Solution;
