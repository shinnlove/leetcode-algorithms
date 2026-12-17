// LeetCode 2271 · 毯子覆盖的最多白色砖块数 / Maximum White Tiles Covered by a Carpet · Medium
// 配套笔记  ../LT_2271_滑动窗口_毯子覆盖的最多白色砖块数.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,5],[10,11],[12,18],[20,25],[30,32]],10] → 9
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #1040
// https://leetcode.cn/problems/maximum-white-tiles-covered-by-a-carpet/
// 贪心 + 排序 + 滑动窗口、二分查找、排序、前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2271.Maximum%20White%20Tiles%20Covered%20by%20a%20Carpet/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2271.%20Maximum%20White%20Tiles%20Covered%20by%20a%20Carpet
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 排序 + 滑动窗口
// 地毯长度为 $carpetLen$，砖块是若干互不相交的区间。地毯左端若停在某段中间，覆盖不会优于把它对齐到某一段的左端。因此只需枚举「地毯左端贴在 $tiles[i]$ 的左端」。 砖块先按左端排序。指针 $j$ 维护右端仍被整段盖住的最远砖块，并用 $s$ 记下这些整段的白砖数。若下一段被部分盖住，再补上 $li+carpetLen-tiles[j][0]$。 $j$ 只前进，总时间 $O(n log n)$。 直觉上，毯子的左端点一定与某块瓷砖的左端点重合，这样才能使得毯子覆盖的瓷砖最多。 我们可以来简单证明一下。 如果毯子落在某块瓷砖的中间某个位置，将毯子右移一个，毯子覆盖的瓷砖数量可能减少，也可能不变，但不可能增加；将毯子左移一个，毯子覆盖的瓷砖数量可能不变，也可能增加，但不可能减少。 也就是说，将毯子左移至某块瓷砖的左端点，一定可以使得毯子覆盖的瓷砖数量最多。
// 时间复杂度 O(n log n)。其中 n 为瓷砖的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2271.Maximum%20White%20Tiles%20Covered%20by%20a%20Carpet/README.md
namespace method1 {
class Solution {
public:
    int maximumWhiteTiles(vector<vector<int>>& tiles, int carpetLen) {
        // 1. 先确定 tiles 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        sort(tiles.begin(), tiles.end());
        int s = 0, ans = 0, n = tiles.size();
        for (int i = 0, j = 0; i < n; ++i) {
            // 2. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
            while (j < n && tiles[j][1] - tiles[i][0] + 1 <= carpetLen) {
                s += tiles[j][1] - tiles[j][0] + 1;
                ++j;
            }
            if (j < n && tiles[i][0] + carpetLen > tiles[j][0]) {
                // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, s + tiles[i][0] + carpetLen - tiles[j][0]);
            } else {
                ans = max(ans, s);
            }
            s -= (tiles[i][1] - tiles[i][0] + 1);
        }
        return ans;
    }
};
}

// 解法 2 · 二分查找、排序、前缀和
// 时间 O(sort)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2271.%20Maximum%20White%20Tiles%20Covered%20by%20a%20Carpet
namespace method2 {
class Solution {
 public:
  int maximumWhiteTiles(vector<vector<int>>& tiles, int carpetLen) {
    if (ranges::any_of(tiles, [&](const auto& tile) {
      return tile[1] - tile[0] + 1 >= carpetLen;
    }))
      return carpetLen;

    int ans = 0;
    vector<int> starts;
    vector<int> prefix(tiles.size() + 1);

    // 1. 先使 tiles 有序，后面的二分才能根据中点判断整侧元素。
    ranges::sort(tiles);

    for (const vector<int>& tile : tiles)
      starts.push_back(tile[0]);

    for (int i = 0; i < tiles.size(); ++i) {
      const int length = tiles[i][1] - tiles[i][0] + 1;
      prefix[i + 1] = prefix[i] + length;
    }

    for (int i = 0; i < tiles.size(); ++i) {
      const int s = tiles[i][0];
      const int carpetEnd = s + carpetLen - 1;
      const int endIndex =
          // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
          ranges::upper_bound(starts, carpetEnd) - starts.begin() - 1;
      const int notCover = max(0, tiles[endIndex][1] - carpetEnd);
      // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
      ans = max(ans, prefix[endIndex + 1] - prefix[i] - notCover);
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
