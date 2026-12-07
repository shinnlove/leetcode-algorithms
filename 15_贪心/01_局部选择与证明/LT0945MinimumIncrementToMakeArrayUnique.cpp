// LeetCode 945 · 使数组唯一的最小增量 / Minimum Increment to Make Array Unique · Medium
// 15_贪心 / 01_局部选择与证明 · 全局 #1693
// https://leetcode.cn/problems/minimum-increment-to-make-array-unique/
// 排序 + 贪心、计数 + 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0945.Minimum%20Increment%20to%20Make%20Array%20Unique/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 贪心
// 每次只能把某个数加一，使最终互不相同，求最少次数。排序后应让每个数不小于“当前已占用的下一个空位” $y$。令 $y≤ftarrowmax(y+1,x)$，增量 $y-x$ 累加即为代价。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0945.Minimum%20Increment%20to%20Make%20Array%20Unique/README.md
namespace method1 {
class Solution {
public:
    int minIncrementForUnique(vector<int>& nums) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(nums.begin(), nums.end());
        int ans = 0, y = -1;
        for (int x : nums) {
            y = max(y + 1, x);
            ans += y - x;
        }
        return ans;
    }
};
}

// 解法 2 · 计数 + 贪心
// 排序需要 $O(n log n)$。值域加上长度后上界为 $m$，可用计数：从低到高，多余的 $cnt[i]-1$ 个 $i$ 全部挪到 $i+1$，线性扫完值域。
// 时间复杂度 O(m)，空间复杂度 O(m)。其中 m 是数组 nums 的长度加上数组的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0945.Minimum%20Increment%20to%20Make%20Array%20Unique/README.md
namespace method2 {
class Solution {
public:
    int minIncrementForUnique(vector<int>& nums) {
        int m = *max_element(nums.begin(), nums.end()) + nums.size();
        int cnt[m];
        memset(cnt, 0, sizeof(cnt));
        for (int x : nums) {
            ++cnt[x];
        }
        int ans = 0;
        for (int i = 0; i < m - 1; ++i) {
            int diff = cnt[i] - 1;
            if (diff > 0) {
                cnt[i + 1] += diff;
                ans += diff;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
