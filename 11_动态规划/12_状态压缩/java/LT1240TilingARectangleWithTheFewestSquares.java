package com.shinnlove.springall.algorithm.leetcode.dp_11.mask;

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
 * LeetCode 1240 · 铺瓷砖 / Tiling a Rectangle with the Fewest Squares · Hard
 * 配套笔记  ../LT_1240_动态规划_铺瓷砖.md
 * 手算样例 1（参数列表 → 参考结果）  [2,3] → 3
 * 自测  为每一位写出对应对象。用只有一个置位的状态检验加入、移出或覆盖操作。
 * 11_动态规划 / 12_状态压缩 · 全局 #1571
 * https://leetcode.cn/problems/tiling-a-rectangle-with-the-fewest-squares/
 * 递归回溯 + 状态压缩、题解实现、记忆化、动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1240.Tiling%20a%20Rectangle%20with%20the%20Fewest%20Squares/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1240.%20Tiling%20a%20Rectangle%20with%20the%20Fewest%20Squares
 */
public class LT1240TilingARectangleWithTheFewestSquares {
    public int tilingRectangle(int n, int m) {
        return new Method1.Solution().tilingRectangle(n, m);
    }

    public int tilingRectangleV2(int n, int m) {
        return new Method2.Solution().tilingRectangle(n, m);
    }

    public int tilingRectangleV3(int n, int m) {
        return new Method3.Solution().tilingRectangle(n, m);
    }

    /**
     * 解法 1 · 递归回溯 + 状态压缩
     * 以 dfs(0, 0, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 用尽量少的正方形铺满 $n× m$ 矩形， $n,m ≤ 13$，状态可用每行一个比特掩码表示占用。朴素切分方案过多，但可用已用块数剪枝。 按行优先扫描第一个空格，枚举从该格能放下的边长，写入 $filled$ 后递归下一空位；回溯时异或清除。若当前块数已不优于已知答案则停止。状态压缩使「是否占用」成为位运算，回溯保证覆盖完整。
     * 令 S 为实际访问的铺砖局面数（受长宽指数影响），每局面检查或试放最多 O(mn·min(m,n))，总上界 O(Smn·min(m,n))。网格与搜索路径 O(mn)，若记忆局面另占 O(S·min(m,n))。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1240.Tiling%20a%20Rectangle%20with%20the%20Fewest%20Squares/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int n;
            private int m;
            private int[] filled;
            private int ans;

            public int tilingRectangle(int n, int m) {
                this.n = n;
                this.m = m;
                ans = n * m;
                filled = new int[n];
                dfs(0, 0, 0);
                return ans;
            }

            private void dfs(int i, int j, int t) {
                if (j == m) {
                    ++i;
                    j = 0;
                }
                if (i == n) {
                    ans = t;
                    return;
                }
                if ((filled[i] >> j & 1) == 1) {
                    dfs(i, j + 1, t);
                } else if (t + 1 < ans) {
                    int r = 0, c = 0;
                    for (int k = i; k < n; ++k) {
                        if ((filled[k] >> j & 1) == 1) {
                            break;
                        }
                        ++r;
                    }
                    for (int k = j; k < m; ++k) {
                        if ((filled[i] >> k & 1) == 1) {
                            break;
                        }
                        ++c;
                    }
                    // 样例 1 中，观察本行执行后 mx 的变化（节选）  2 → 2 → 1 → 1。
                    int mx = Math.min(r, c);
                    for (int w = 1; w <= mx; ++w) {
                        for (int k = 0; k < w; ++k) {
                            filled[i + w - 1] |= 1 << (j + k);
                            filled[i + k] |= 1 << (j + w - 1);
                        }
                        dfs(i, j + w, t + 1);
                    }
                    for (int x = i; x < i + mx; ++x) {
                        for (int y = j; y < j + mx; ++y) {
                            filled[x] ^= 1 << y;
                        }
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · DFS与位运算
     * 以 dfs(0, 0, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 方法一从小到大放置正方形。较大块更能立刻降低剩余空洞，对 $ans$ 的剪枝更早生效。方法二先铺满当前位置能放的最大正方形，再从大到小收缩边框并继续搜索，转移集合相同，只是枚举顺序利于剪枝。
     * 令 S 为实际访问的铺砖局面数（受长宽指数影响），每局面检查或试放最多 O(mn·min(m,n))，总上界 O(Smn·min(m,n))。网格与搜索路径 O(mn)，若记忆局面另占 O(S·min(m,n))。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1240.Tiling%20a%20Rectangle%20with%20the%20Fewest%20Squares/README.md
     */
    public static class Method2 {
        public static class Solution {
            private int n;
            private int m;
            private int[] filled;
            private int ans;

            public int tilingRectangle(int n, int m) {
                this.n = n;
                this.m = m;
                ans = n * m;
                filled = new int[n];
                dfs(0, 0, 0);
                return ans;
            }

            private void dfs(int i, int j, int t) {
                if (j == m) {
                    ++i;
                    j = 0;
                }
                if (i == n) {
                    ans = t;
                    return;
                }
                if ((filled[i] >> j & 1) == 1) {
                    dfs(i, j + 1, t);
                } else if (t + 1 < ans) {
                    int r = 0, c = 0;
                    for (int k = i; k < n; ++k) {
                        if ((filled[k] >> j & 1) == 1) {
                            break;
                        }
                        ++r;
                    }
                    for (int k = j; k < m; ++k) {
                        if ((filled[i] >> k & 1) == 1) {
                            break;
                        }
                        ++c;
                    }
                    // 样例 1 中，观察本行执行后 mx 的变化（节选）  2 → 1 → 1 → 2。
                    int mx = Math.min(r, c);
                    for (int x = i; x < i + mx; ++x) {
                        for (int y = j; y < j + mx; ++y) {
                            filled[x] |= 1 << y;
                        }
                    }
                    for (int w = mx; w > 0; --w) {
                        dfs(i, j + w, t + 1);
                        for (int k = 0; k < w; ++k) {
                            filled[i + w - 1] ^= 1 << (j + k);
                            if (k < w - 1) {
                                filled[i + k] ^= 1 << (j + w - 1);
                            }
                        }
                    }
                }
            }
        }
    }

    /**
     * 解法 3 · 记忆化、动态规划
     * 时间 O(max(n, m) · 2^{max(n, m)})，空间 O(max(n, m) · 2^{max(n, m)})
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1240.%20Tiling%20a%20Rectangle%20with%20the%20Fewest%20Squares
     */
    public static class Method3 {
        public static class Solution {
          public int tilingRectangle(int n, int m) {
            return tilingRectangle(n, m, 0, new int[m]);
          }

          private static final int BASE = 13;
          private Map<Long, Integer> dp = new HashMap<>();

          private int tilingRectangle(int n, int m, long hashedHeights, int[] heights) {
            if (dp.containsKey(hashedHeights))
              return dp.get(hashedHeights);

            final int minHeight = Arrays.stream(heights).min().getAsInt();
            if (minHeight == n) // All filled.
              return 0;

            int ans = m * n;
            int start = -1;

            for (int i = 0; i < m; ++i)
              if (heights[i] == minHeight) {
                // 样例 1 中，观察本行执行后 start 的变化（节选）  0 → 1 → 2 → 0。
                start = i;
                break;
              }

            // Try to put square of different size that doesn't exceed the width/height.
            for (int sz = 1; sz <= Math.min(m - start, n - minHeight); ++sz) {
              // heights[start..start + sz) must has the same height.
              if (heights[start + sz - 1] != minHeight)
                break;
              // Put a square of size `sz` to cover heights[start..start + sz).
              for (int i = start; i < start + sz; ++i)
                heights[i] += sz;
              ans = Math.min(ans, tilingRectangle(n, m, hash(heights), heights));
              for (int i = start; i < start + sz; ++i)
                heights[i] -= sz;
            }

            dp.put(hashedHeights, 1 + ans);
            return 1 + ans;
          }

          private long hash(int[] heights) {
            long hashed = 0;
            for (int i = heights.length - 1; i >= 0; --i)
              hashed = hashed * BASE + heights[i];
            return hashed;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1240, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1240,\"name\":\"tilingRectangle\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,3],\"expected\":3},{\"inputs\":[5,8],\"expected\":5},{\"inputs\":[11,13],\"expected\":6}]}";
}
