// LeetCode 554 · 砖墙 / Brick Wall · Medium
// 01_数组与哈希 / 01_查找与计数 · 全局 #800
// https://leetcode.cn/problems/brick-wall/
// 哈希表 + 前缀和、枚举所有候选、哈希计数、前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0554.Brick%20Wall/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/brick-wall.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/554.%20Brick%20Wall
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 前缀和
// 穿过整面墙，不穿过砖的内部时，穿过的砖数 = 行数 $-$ 该缝对齐的行数。枚举每条竖直缝再数行，会重复计算。 对各行（不含最后一块砖）做前缀和，哈希统计每个缝位置出现的次数。出现最多的缝穿过的砖最少，答案为行数减该次数。墙边缘不计入，否则穿过 $0$ 块砖，题目不允许。缝的位置是若干砖宽之和，宽度可达 $2^{31}-1$，前缀和会超过 $2^{31}-1$。Java 与 C++ 用 64 位整数累加；32 位求和会把相差 $2^{32}$ 的两条缝记成同一个键。 我们可以用一个哈希表 $cnt$ 记录每一行除了最后一个砖块以外的前缀和，其中键为前缀和的值，值为该前缀和出现的次数。 遍历每一行，对于当前行的每一个砖块，我们将其加到当前的前缀和上，然后更新 $cnt$。 最后我们遍历 $cnt$，找出出现次数最多的前缀和，这就是穿过的砖块数量最少的情况。最后答案即为砖墙的行数减去穿过的砖块数量。
// 时间复杂度 O(mn)，空间复杂度 O(n)。其中 m 和 n 分别是砖墙的行数和砖墙的砖块数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0554.Brick%20Wall/README.md
namespace method1 {
class Solution {
public:
    int leastBricks(vector<vector<int>>& wall) {
        unordered_map<long long, int> cnt;
        for (const auto& row : wall) {
            long long s = 0;
            for (int i = 0; i + 1 < row.size(); ++i) {
                s += row[i];
                cnt[s]++;
            }
        }
        int mx = 0;
        for (const auto& [_, x] : cnt) {
            mx = max(mx, x);
        }
        return wall.size() - mx;
    }
};
}

// 解法 2 · 枚举所有候选
// The goal is to draw a vertical line through the wall that crosses the fewest bricks. A line crosses a brick only if it doesn't pass through a gap between bricks. So we need to find the vertical position where the most gaps align across all rows. The brute force approach is straightforward: for every possible vertical position (from 1 to wall width minus 1), count how many rows do NOT have a gap at that position. The positio…
// 时间: O(m * n * g) 空间: O(n * g)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/brick-wall.md
namespace method2 {
class Solution {
public:
    int leastBricks(vector<vector<int>>& wall) {
        int n = wall.size();
        int m = 0;
        for (int brick : wall[0]) {
            m += brick;
        }

        vector<vector<int>> gaps(n);
        for (int i = 0; i < n; i++) {
            int gap = 0;
            for (int brick : wall[i]) {
                gap += brick;
                gaps[i].push_back(gap);
            }
        }

        int res = n;
        for (int line = 1; line < m; line++) {
            int cuts = 0;
            for (int i = 0; i < n; i++) {
                if (find(gaps[i].begin(), gaps[i].end(), line) == gaps[i].end()) {
                    cuts++;
                }
            }
            res = min(res, cuts);
        }

        return res;
    }
};
}

// 解法 3 · 哈希计数、前缀和
// 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n), 其中 n = ／\text{bricks}／，空间
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/554.%20Brick%20Wall
namespace method3 {
class Solution {
 public:
  int leastBricks(vector<vector<int>>& wall) {
    int maxCount = 0;
    unordered_map<int, int> count;

    for (const vector<int>& row : wall) {
      int prefix = 0;
      for (int i = 0; i < row.size() - 1; ++i) {
        prefix += row[i];
        maxCount = max(maxCount, ++count[prefix]);
      }
    }

    return wall.size() - maxCount;
  }
};
}

using Solution = method1::Solution;
