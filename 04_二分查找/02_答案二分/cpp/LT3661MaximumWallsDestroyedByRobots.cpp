// LeetCode 3661 · 可以被机器人摧毁的最大墙壁数目 / Maximum Walls Destroyed by Robots · Hard
// 配套笔记  ../LT_3661_二分查找_可以被机器人摧毁的最大墙壁数目.md
// 手算样例 1（参数列表 → 参考结果）  [[4],[3],[1,10]] → 1
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #1735
// https://leetcode.cn/problems/maximum-walls-destroyed-by-robots/
// 记忆化搜索、动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3661.Maximum%20Walls%20Destroyed%20by%20Robots/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 记忆化搜索
// 每个机器人射向左或向右，射程受自身 $distance$ 与相邻机器人阻挡。枚举方向为 $2^n$，不可行。 按位置排序后，第 $i$ 个的选择只与第 $i+1$ 个的方向有关。令 $dfs(i,j)$ 为考虑完 $i$ 且下一个方向为 $j$ 时的最大摧毁数。 向左时左端被上一机器人挡住；向右时右端被下一机器人（及其若向左射出的射程）挡住。墙上二分统计区间内的墙数，记忆化避免重复状态。
// 时间复杂度 O(n log n + m log m)，空间复杂度 O(n)。其中 n 和 m 分别是机器人和墙壁的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3661.Maximum%20Walls%20Destroyed%20by%20Robots/README.md
namespace method1 {
class Solution {
public:
    int maxWalls(vector<int>& robots, vector<int>& distance, vector<int>& walls) {
        int n = robots.size();
        vector<pair<int, int>> arr(n);
        for (int i = 0; i < n; i++) {
            arr[i] = {robots[i], distance[i]};
        }
        // 1. 先使 arr 有序，后面的二分才能根据中点判断整侧元素。
        ranges::sort(arr, {}, &pair<int, int>::first);
        ranges::sort(walls);

        vector f(n, vector<int>(2, -1));

        auto dfs = [&](this auto&& dfs, int i, int j) -> int {
            if (i < 0) {
                return 0;
            }
            if (f[i][j] != -1) {
                return f[i][j];
            }

            int left = arr[i].first - arr[i].second;
            if (i > 0) {
                // 2. left 是滚动维护的历史最大值。新候选 arr[i - 1].first + 1 不能改进时保留原值。
                left = max(left, arr[i - 1].first + 1);
            }
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            int l = ranges::lower_bound(walls, left) - walls.begin();
            // 3. 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
            int r = ranges::lower_bound(walls, arr[i].first + 1) - walls.begin();
            int ans = dfs(i - 1, 0) + (r - l);

            int right = arr[i].first + arr[i].second;
            if (i + 1 < n) {
                if (j == 0) {
                    right = min(right, arr[i + 1].first - arr[i + 1].second - 1);
                } else {
                    right = min(right, arr[i + 1].first - 1);
                }
            }
            l = ranges::lower_bound(walls, arr[i].first) - walls.begin();
            r = ranges::lower_bound(walls, right + 1) - walls.begin();
            ans = max(ans, dfs(i - 1, 1) + (r - l));

            return f[i][j] = ans;
        };

        return dfs(n - 1, 1);
    }
};
}

// 解法 2 · 动态规划
// 每个机器人射向左或向右，射程受自身 $distance$ 与相邻机器人阻挡。枚举方向为 $2^n$，在 $n≤ 10^5$ 时不可行。 按位置排序后，第 $i$ 个机器人的可达区间只与第 $i+1$ 个的方向有关。 $f[i][j]$ 表示处理到第 $i$ 个、且下一个方向为 $j$ 时的最大摧毁数，它取向左一枪加上 $f[i-1][0]$ 与向右一枪加上 $f[i-1][1]$ 中的较大值。 按这个递推做深度优先搜索仍会连成 $n$ 层调用，栈放不下。我们从 $i=0$ 起依次填这两列状态，并用二分统计被截断区间里的墙数。
// 时间复杂度 O(n log n + m log m + n log m)，空间复杂度 O(n)。其中 n 和 m 分别是机器人和墙壁的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3661.Maximum%20Walls%20Destroyed%20by%20Robots/README.md
namespace method2 {
class Solution {
public:
    int maxWalls(vector<int>& robots, vector<int>& distance, vector<int>& walls) {
        int n = robots.size();
        vector<pair<int, int>> arr(n);
        for (int i = 0; i < n; i++) {
            arr[i] = {robots[i], distance[i]};
        }
        // 1. 先使 arr 有序，后面的二分才能根据中点判断整侧元素。
        ranges::sort(arr, {}, &pair<int, int>::first);
        ranges::sort(walls);

        vector<vector<int>> f(n, vector<int>(2));
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < 2; ++j) {
                int left = arr[i].first - arr[i].second;
                if (i > 0) {
                    // 2. left 是滚动维护的历史最大值。新候选 arr[i - 1].first + 1 不能改进时保留原值。
                    left = max(left, arr[i - 1].first + 1);
                }
                // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                int l = ranges::lower_bound(walls, left) - walls.begin();
                // 3. 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
                int r = ranges::lower_bound(walls, arr[i].first + 1) - walls.begin();
                int ans = (i ? f[i - 1][0] : 0) + (r - l);

                int right = arr[i].first + arr[i].second;
                if (i + 1 < n) {
                    if (j == 0) {
                        right = min(right, arr[i + 1].first - arr[i + 1].second - 1);
                    } else {
                        right = min(right, arr[i + 1].first - 1);
                    }
                }
                l = ranges::lower_bound(walls, arr[i].first) - walls.begin();
                r = ranges::lower_bound(walls, right + 1) - walls.begin();
                ans = max(ans, (i ? f[i - 1][1] : 0) + (r - l));
                f[i][j] = ans;
            }
        }
        return f[n - 1][1];
    }
};
}

// 解法 3 · 四、1:1 翻译成递推
// - 时间复杂度：$O(nlog n + mlog m + nlog m)$，其中 $n$ 是 $robots$ 的长度，$m$ 是 $walls$ 的长度。 - 空间复杂度：$O(n)$。忽略排序的栈开销。 由于随着 $i$ 变大，二分查找中的 $left,cur,right$ 也随之变大，我们可以用双指针（多指针）优化。这样算法瓶颈就在排序上了。
// 时间复杂度：O(nlog n + mlog m)，其中 n 是 robots 的长度，m 是 walls 的长度。瓶颈在排序上。 空间复杂度：O(n)。忽略排序的栈开销。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/464/d/README.md
namespace method3 {
class Solution {
public:
    int maxWalls(vector<int>& robots, vector<int>& distance, vector<int>& walls) {
        int n = robots.size(), m = walls.size();
        struct Pair { int x, d; };
        vector<Pair> a(n + 2);
        for (int i = 0; i < n; i++) {
            a[i] = {robots[i], distance[i]};
        }
        a[n + 1].x = INT_MAX;
        // 先使 a 有序，后面的二分才能根据中点判断整侧元素。
        ranges::sort(a, {}, &Pair::x);
        ranges::sort(walls);

        int f0 = 0, f1 = 0, left = 0, cur = 0, right0 = 0, right1 = 0;
        for (int i = 1; i <= n; i++) {
            auto [x, d] = a[i];

            // 往左射，墙的坐标范围为 [left_x, x]
            int left_x = max(x - d, a[i - 1].x + 1); // +1 表示不能射到左边那个机器人
            while (left < m && walls[left] < left_x) {
                left++;
            }
            while (cur < m && walls[cur] < x) {
                cur++;
            }
            int cur1 = cur;
            if (cur < m && walls[cur] == x) {
                cur++;
            }
            int left_res = f0 + cur - left; // 下标在 [left, cur-1] 中的墙都能摧毁

            // 往右射，右边那个机器人往左射，墙的坐标范围为 [x, right_x]
            auto [x2, d2] = a[i + 1];
            int right_x = min(x + d, x2 - d2 - 1); // -1 表示不能射到右边那个机器人
            while (right0 < m && walls[right0] <= right_x) {
                right0++;
            }
            f0 = max(left_res, f1 + right0 - cur1); // 下标在 [cur1, right0-1] 中的墙都能摧毁

            // 往右射，右边那个机器人往右射，墙的坐标范围为 [x, right_x]
            right_x = min(x + d, x2 - 1); // -1 表示不能射到右边那个机器人
            while (right1 < m && walls[right1] <= right_x) {
                right1++;
            }
            f1 = max(left_res, f1 + right1 - cur1); // 下标在 [cur1, right1-1] 中的墙都能摧毁
        }
        return f1;
    }
};
}

using Solution = method1::Solution;
