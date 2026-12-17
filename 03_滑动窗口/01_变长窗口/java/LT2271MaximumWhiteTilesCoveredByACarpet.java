package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 2271 · 毯子覆盖的最多白色砖块数 / Maximum White Tiles Covered by a Carpet · Medium
 * 配套笔记  ../LT_2271_滑动窗口_毯子覆盖的最多白色砖块数.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,5],[10,11],[12,18],[20,25],[30,32]],10] → 9
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1040
 * https://leetcode.cn/problems/maximum-white-tiles-covered-by-a-carpet/
 * 贪心 + 排序 + 滑动窗口、二分查找、排序、前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2271.Maximum%20White%20Tiles%20Covered%20by%20a%20Carpet/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2271.%20Maximum%20White%20Tiles%20Covered%20by%20a%20Carpet
 */
public class LT2271MaximumWhiteTilesCoveredByACarpet {
    public int maximumWhiteTiles(int[][] tiles, int carpetLen) {
        return new Method1.Solution().maximumWhiteTiles(tiles, carpetLen);
    }

    public int maximumWhiteTilesV2(int[][] tiles, int carpetLen) {
        return new Method2.Solution().maximumWhiteTiles(tiles, carpetLen);
    }

    /**
     * 解法 1 · 贪心 + 排序 + 滑动窗口
     * 地毯长度为 $carpetLen$，砖块是若干互不相交的区间。地毯左端若停在某段中间，覆盖不会优于把它对齐到某一段的左端。因此只需枚举「地毯左端贴在 $tiles[i]$ 的左端」。 砖块先按左端排序。指针 $j$ 维护右端仍被整段盖住的最远砖块，并用 $s$ 记下这些整段的白砖数。若下一段被部分盖住，再补上 $li+carpetLen-tiles[j][0]$。 $j$ 只前进，总时间 $O(n log n)$。 直觉上，毯子的左端点一定与某块瓷砖的左端点重合，这样才能使得毯子覆盖的瓷砖最多。 我们可以来简单证明一下。 如果毯子落在某块瓷砖的中间某个位置，将毯子右移一个，毯子覆盖的瓷砖数量可能减少，也可能不变，但不可能增加；将毯子左移一个，毯子覆盖的瓷砖数量可能不变，也可能增加，但不可能减少。 也就是说，将毯子左移至某块瓷砖的左端点，一定可以使得毯子覆盖的瓷砖数量最多。
     * 时间复杂度 O(n log n)。其中 n 为瓷砖的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2271.Maximum%20White%20Tiles%20Covered%20by%20a%20Carpet/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumWhiteTiles(int[][] tiles, int carpetLen) {
                // 地毯长度为 carpetLen，砖块是若干互不相交的区间。地毯左端若停在某段中间，覆盖不会优于把它对齐到某一段的左端。因此只需枚举「地毯左端贴在 tiles[i] 的左端」。 砖块先按左端排序。指针 j 维护右端仍被整段盖住的最远砖块，并用 s 记下这些整段的白砖数。若下一段被部分盖住，再补上 li+carpetLen-tiles[j][0]。 j 只前进，总时间 O(n \log n)。
                Arrays.sort(tiles, (a, b) -> a[0] - b[0]);
                int n = tiles.length;
                int s = 0, ans = 0;
                for (int i = 0, j = 0; i < n; ++i) {
                    // 1. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
                    while (j < n && tiles[j][1] - tiles[i][0] + 1 <= carpetLen) {
                        s += tiles[j][1] - tiles[j][0] + 1;
                        ++j;
                    }
                    if (j < n && tiles[i][0] + carpetLen > tiles[j][0]) {
                        // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        ans = Math.max(ans, s + tiles[i][0] + carpetLen - tiles[j][0]);
                    } else {
                        ans = Math.max(ans, s);
                    }
                    // 3. 样例 1 中，观察本行执行后 s 的变化（节选）  0 → 7 → 0 → 0。
                    s -= (tiles[i][1] - tiles[i][0] + 1);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 二分查找、排序、前缀和
     * 时间 O(sort)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2271.%20Maximum%20White%20Tiles%20Covered%20by%20a%20Carpet
     */
    public static class Method2 {
        public static class Solution {
          public int maximumWhiteTiles(int[][] tiles, int carpetLen) {
            if (Arrays.stream(tiles).anyMatch(tile -> tile[1] - tile[0] + 1 >= carpetLen))
              return carpetLen;

            int ans = 0;
            List<Integer> starts = new ArrayList<>();
            int[] prefix = new int[tiles.length + 1];

            Arrays.sort(tiles, Comparator.comparingInt(tile -> tile[0]));

            for (int[] tile : tiles)
              starts.add(tile[0]);

            for (int i = 0; i < tiles.length; ++i) {
              final int length = tiles[i][1] - tiles[i][0] + 1;
              prefix[i + 1] = prefix[i] + length;
            }

            for (int i = 0; i < tiles.length; ++i) {
              final int s = tiles[i][0];
              final int carpetEnd = s + carpetLen - 1;
              final int endIndex = firstGreater(starts, carpetEnd) - 1;
              final int notCover = Math.max(0, tiles[endIndex][1] - carpetEnd);
              // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
              ans = Math.max(ans, prefix[endIndex + 1] - prefix[i] - notCover);
            }

            return ans;
          }

          private int firstGreater(List<Integer> arr, int target) {
            final int i = Collections.binarySearch(arr, target + 1);
            return i < 0 ? -i - 1 : i;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2271, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2271,\"name\":\"maximumWhiteTiles\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,5],[10,11],[12,18],[20,25],[30,32]],10],\"expected\":9},{\"inputs\":[[[10,11],[1,1]],2],\"expected\":2}]}";
}
