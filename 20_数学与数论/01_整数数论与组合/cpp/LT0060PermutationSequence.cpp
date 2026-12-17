// LeetCode 60 · 排列序列 / Permutation Sequence · Hard
// 配套笔记  ../LT_0060_数学与数论_排列序列.md
// 阶乘数表示定位字典序第 K 个排列。
// 手算样例 1（参数列表 → 参考结果）  [3,3] → "213"
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #430
// https://leetcode.cn/problems/permutation-sequence/
// 枚举、枚举所有候选 (回溯)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0060.Permutation%20Sequence/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/permutation-sequence.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// 第 $k$ 个排列不必先列出前面的 $k-1$ 个。若生成全部 $n!$ 种排列再按下标取值， $n ≤ 9$ 时可以枚举完，但其余排列都用不上。 确定某一位后，剩余数字的排列恰好占 $(n-i-1)!$ 种。用 $k$ 与这个块大小比较，即可知道当前位应取第几个尚未使用的数字，并一次性跳过整块。 为此从左到右填每一位，用阶乘定位、用 $vis$ 记录已用数字，时间 $O(n^2)$。 我们知道，集合 $[1,2,..n]$ 一共有 $n!$ 种排列，如果我们确定首位，那剩余位能组成的排列数量为 $(n-1)!$。 因此，我们枚举每一位 $i$，如果此时 $k$ 大于当前位置确定后的排列数量，那么我们可以直接减去这个数量；否则，说明我们找到了当前位置的数。 对于每一位 $i$，其中 $0 ≤ i \lt n$，剩余位能组成的排列数量为 $(n-i-1)!$，我们记为 $fact$。过程中已使用的数记录在 $vis$ 中。
// 时间复杂度 O(n^2)，空间复杂度 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0060.Permutation%20Sequence/README.md
namespace method1 {
class Solution {
public:
    string getPermutation(int n, int k) {
        string ans;
        bitset<10> vis;
        for (int i = 0; i < n; ++i) {
            int fact = 1;
            for (int j = 1; j < n - i; ++j) fact *= j;
            for (int j = 1; j <= n; ++j) {
                if (vis[j]) continue;
                if (k > fact)
                    k -= fact;
                else {
                    // 本轮对 ans 的贡献是 to_string(j)。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += to_string(j);
                    vis[j] = 1;
                    break;
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 枚举所有候选 (回溯)
// 以 dfs(n, k, used, path) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 时间: O(n! * n) in the worst case (k = n!). 空间: O(n) for the recursion stack, the `used` array and the current path.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/permutation-sequence.md
namespace method2 {
class Solution {
public:
    string getPermutation(int n, int k) {
        vector<bool> used(n + 1, false);
        string path;
        dfs(n, k, used, path);
        return path;
    }

private:
    bool dfs(int n, int& k, vector<bool>& used, string& path) {
        if ((int)path.size() == n) {
            return --k == 0;
        }
        for (int d = 1; d <= n; d++) {
            if (used[d]) continue;
            used[d] = true;
            path.push_back('0' + d);
            if (dfs(n, k, used, path)) return true;
            path.pop_back();
            used[d] = false;
        }
        return false;
    }
};
}

// 解法 3 · Next Permutation
// 时间: O(k * n), which is O(n! * n) in the worst case. 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/permutation-sequence.md
namespace method3 {
class Solution {
public:
    string getPermutation(int n, int k) {
        string perm;
        for (int i = 1; i <= n; i++) {
            perm += char('0' + i);
        }
        for (int step = 1; step < k; step++) {
            int i = n - 2;
            while (perm[i] >= perm[i + 1]) i--;
            int j = n - 1;
            while (perm[j] <= perm[i]) j--;
            swap(perm[i], perm[j]);
            reverse(perm.begin() + i + 1, perm.end());
        }
        return perm;
    }
};
}

using Solution = method1::Solution;
