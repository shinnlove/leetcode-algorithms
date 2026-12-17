package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 2250 · 统计包含每个点的矩形数目 / Count Number of Rectangles Containing Each Point · Medium
 * 配套笔记  ../LT_2250_二分查找_统计包含每个点的矩形数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,3],[2,5]],[[2,1],[1,4]]] → [2,1]
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #930
 * https://leetcode.cn/problems/count-number-of-rectangles-containing-each-point/
 * 排序 + 二分、按纵坐标排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2250.Count%20Number%20of%20Rectangles%20Containing%20Each%20Point/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/290/c/c.md
 */
public class LT2250CountNumberOfRectanglesContainingEachPoint {
    public int[] countRectangles(int[][] rectangles, int[][] points) {
        return new Method1.Solution().countRectangles(rectangles, points);
    }

    public int[] countRectanglesV2(int[][] rectangles, int[][] points) {
        return new Method2.Solution().countRectangles(rectangles, points);
    }

    /**
     * 解法 1 · 排序 + 二分
     * 矩形从原点出发，问每个点被多少矩形包含。矩形与询问均达 $5× 10^4$，高只有 $100$，宽可达 $10^9$。对每个点扫描全部矩形不可行。高度很小，可按高度分组。 把矩形宽度按高度放入列表并排序。询问点 $(x,y)$ 能被高度 $h ≥ y$ 且宽度 $≥ x$ 的矩形盖住，于是对 $h$ 从 $y$ 到 $100$ 做一次下界查找。单点 $O(H log n)$。
     * R 个矩形，P 个点，高度最多 H=100。分高度排序 O(R log R)，每次查询最多 H 次二分 O(H log(R+1))，辅助 O(R+P)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2250.Count%20Number%20of%20Rectangles%20Containing%20Each%20Point/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] countRectangles(int[][] rectangles, int[][] points) {
                int n = 101;
                List<Integer>[] d = new List[n];
                Arrays.setAll(d, k -> new ArrayList<>());
                for (int[] r : rectangles) {
                    d[r[1]].add(r[0]);
                }
                for (List<Integer> v : d) {
                    Collections.sort(v);
                }
                int m = points.length;
                int[] ans = new int[m];
                for (int i = 0; i < m; ++i) {
                    int x = points[i][0], y = points[i][1];
                    int cnt = 0;
                    for (int h = y; h < n; ++h) {
                        List<Integer> xs = d[h];
                        int left = 0, right = xs.size();
                        while (left < right) {
                            // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                            int mid = (left + right) >> 1;
                            if (xs.get(mid) >= x) {
                                // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                                right = mid;
                            } else {
                                // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                                left = mid + 1;
                            }
                        }
                        // 4. 样例 1 中，观察本行执行后 cnt 的变化（节选）  0 → 0 → 1 → 1。
                        cnt += xs.size() - left;
                    }
                    ans[i] = cnt;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 按纵坐标排序
     * 注：如果这题纵坐标的范围也是 $10^9$，我们还可以用名次树来做出此题（如 Python 的 `SortedList`）。 - 时间复杂度：$O(nlog n + mlog m+mlog n)$。这种做法就与 $H$ 无关了。 - 空间复杂度：$O(n+m)$。
     * 时间复杂度：O(Hm + nlog n + mlog m)。 空间复杂度：O(H+m)。 时间复杂度：O((n+Hm)log n)。 空间复杂度：O(n+H)。不计返回值的空间。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/290/c/c.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] countRectangles(int[][] rectangles, int[][] points) {
                Arrays.sort(rectangles, (a, b) -> b[0] - a[0]);

                var n = points.length;
                var ids = IntStream.range(0, n).boxed().toArray(Integer[]::new);
                Arrays.sort(ids, (i, j) -> points[j][0] - points[i][0]);

                var ans = new int[n];
                var cnt = new int[101];
                var i = 0;
                for (var id : ids) {
                    while (i < rectangles.length && rectangles[i][0] >= points[id][0])
                        ++cnt[rectangles[i++][1]];
                    for (var j = points[id][1]; j < cnt.length; ++j)
                        ans[id] += cnt[j];
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 二分查找、排序
     * 时间 O(100sort) = O(sort)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2250.%20Count%20Number%20of%20Rectangles%20Containing%20Each%20Point
     */
    public static class Method3 {
        public static class Solution {
          public int[] countRectangles(int[][] rectangles, int[][] points) {
            int[] ans = new int[points.length];
            List<Integer>[] yToXs = new List[101];

            for (int i = 0; i < 101; ++i)
              yToXs[i] = new ArrayList<>();

            for (int[] r : rectangles)
              yToXs[r[1]].add(r[0]);

            for (List<Integer> xs : yToXs)
              Collections.sort(xs);

            for (int i = 0; i < points.length; ++i) {
              int count = 0;
              for (int y = points[i][1]; y < 101; ++y) {
                List<Integer> xs = yToXs[y];
                // 样例 1 中，观察本行执行后 count 的变化（节选）  0 → 0 → 1 → 1。
                count += xs.size() - firstGreaterEqual(xs, points[i][0]);
              }
              ans[i] = count;
            }

            return ans;
          }

          private int firstGreaterEqual(List<Integer> indices, int target) {
            final int i = Collections.binarySearch(indices, target);
            return i < 0 ? -i - 1 : i;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2250, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2250,\"name\":\"countRectangles\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2],[2,3],[2,5]],[[2,1],[1,4]]],\"expected\":[2,1]},{\"inputs\":[[[1,1],[2,2],[3,3]],[[1,3],[1,1]]],\"expected\":[1,3]}]}";
}
