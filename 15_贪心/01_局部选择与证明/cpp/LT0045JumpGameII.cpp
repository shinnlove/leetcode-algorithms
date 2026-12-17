// LeetCode 45 · 跳跃游戏 II / Jump Game II · Medium
// 配套笔记  ../LT_0045_贪心_跳跃游戏_II.md
// 手算样例 1（参数列表 → 参考结果）  [[2,3,1,1,4]] → 2
// 自测  走到最后一个位置就完成了。长度为 1 时不需要跳跃，扩展最远覆盖点也不等同于立刻跳一次。
// 15_贪心 / 01_局部选择与证明 · 全局 #41
// https://leetcode.cn/problems/jump-game-ii/
// 贪心、递归、动态规划 (自顶向下)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0045.Jump%20Game%20II/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/jump-game-ii.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 若令 $f[i]$ 为到达下标 $i$ 的最少跳跃次数，再从每个 $i$ 去更新其一步可达的区间，最坏时间 $O(n^2)$。 $n ≤ 10^4$，且题目保证可达终点，我们只需终点的最少次数，不必为每个下标都算出精确步数。 第 $k$ 步能覆盖的位置构成一段连续区间，该段内能探到的最远位置，就是第 $k+1$ 步的覆盖右端。维护「当前这一跳的边界」即可按层扩展。 因此线性扫描时记录下一跳能到的最远位置；走到当前边界就不得不跳一次，并把边界更新为该最远位置。按层贪心等价于 BFS，却不必使用队列。 我们可以用变量 $mx$ 记录当前位置能够到达的最远位置，用变量 $last$ 记录上一次跳跃到的位置，用变量 $ans$ 记录跳跃的次数。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0045.Jump%20Game%20II/README.md
namespace method1 {
class Solution {
public:
    int jump(vector<int>& nums) {
        int ans = 0, mx = 0, last = 0;
        for (int i = 0; i < nums.size() - 1; ++i) {
            // mx 是滚动维护的历史最大值。新候选 i + nums[i] 不能改进时保留原值。
            mx = max(mx, i + nums[i]);
            if (last == i) {
                ++ans;
                last = mx;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 递归
// 以 dfs(nums, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// This problem asks for the minimum number of jumps needed to reach the last index of the array. From any index `i`, the value `nums[i]` tells us how far we can jump. So at index `i`, we can choose to jump to any index between `i + 1` and `i + nums[i]`. Using recursion, we try all possible jumps from the current index and choose the one that leads to the end using the fewest total jumps. The recursive function represents: "Wh…
// 时间: O(n!) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/jump-game-ii.md
namespace method2 {
class Solution {
public:
    int jump(vector<int>& nums) {
        return dfs(nums, 0);
    }

private:
    int dfs(vector<int>& nums, int i) {
        if (i == nums.size() - 1) {
            return 0;
        }
        if (nums[i] == 0) {
            return 1000000;
        }

        int res = 1000000;
        int end = min((int)nums.size() - 1, i + nums[i]);
        // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
        for (int j = i + 1; j <= end; ++j) {
            res = min(res, 1 + dfs(nums, j));
        }

        return res;
    }
};
}

// 解法 3 · 动态规划 (自顶向下)
// 以 dfs(nums, 0, memo) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// This problem asks for the minimum number of jumps required to reach the last index. At any index `i`, the value `nums[i]` tells us the maximum jump length from that position. So from index `i`, we can try jumping to any index in the range `(i + 1)` to `(i + nums[i])`. The pure recursive solution tries all possibilities, but it recomputes the same results for the same indices many times. To avoid this repetition, we use top-…
// 时间: O(n ^ 2) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/jump-game-ii.md
namespace method3 {
class Solution {
public:
    int jump(vector<int>& nums) {
        unordered_map<int, int> memo;
        return dfs(nums, 0, memo);
    }

private:
    int dfs(vector<int>& nums, int i, unordered_map<int, int>& memo) {
        if (memo.count(i)) {
            return memo[i];
        }
        if (i == nums.size() - 1) {
            return 0;
        }
        if (nums[i] == 0) {
            return 1000000;
        }

        int res = 1000000;
        int end = min((int)nums.size(), i + nums[i] + 1);
        // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
        for (int j = i + 1; j < end; j++) {
            res = min(res, 1 + dfs(nums, j, memo));
        }
        memo[i] = res;
        return res;
    }
};
}

using Solution = method1::Solution;
