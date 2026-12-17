package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
import java.util.Arrays;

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
 * LeetCode 945 · 使数组唯一的最小增量 / Minimum Increment to Make Array Unique · Medium
 * 配套笔记  ../LT_0945_贪心_使数组唯一的最小增量.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,2]] → 1
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1693
 * https://leetcode.cn/problems/minimum-increment-to-make-array-unique/
 * 排序 + 贪心、计数 + 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0945.Minimum%20Increment%20to%20Make%20Array%20Unique/README.md
 */
public class LT0945MinimumIncrementToMakeArrayUnique {
    public int minIncrementForUnique(int[] nums) {
        return new Method1.Solution().minIncrementForUnique(nums);
    }

    public int minIncrementForUniqueV2(int[] nums) {
        return new Method2.Solution().minIncrementForUnique(nums);
    }

    /**
     * 解法 1 · 排序 + 贪心
     * 每次只能把某个数加一，使最终互不相同，求最少次数。排序后应让每个数不小于“当前已占用的下一个空位” $y$。令 $y≤ftarrowmax(y+1,x)$，增量 $y-x$ 累加即为代价。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0945.Minimum%20Increment%20to%20Make%20Array%20Unique/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minIncrementForUnique(int[] nums) {
                // 1. 先确定 nums 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
                Arrays.sort(nums);
                int ans = 0, y = -1;
                for (int x : nums) {
                    y = Math.max(y + 1, x);
                    // 2. 本轮对 ans 的贡献是 y - x。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += y - x;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 计数 + 贪心
     * 排序需要 $O(n log n)$。值域加上长度后上界为 $m$，可用计数：从低到高，多余的 $cnt[i]-1$ 个 $i$ 全部挪到 $i+1$，线性扫完值域。
     * 时间复杂度 O(m)，空间复杂度 O(m)。其中 m 是数组 nums 的长度加上数组的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0945.Minimum%20Increment%20to%20Make%20Array%20Unique/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minIncrementForUnique(int[] nums) {
                int m = Arrays.stream(nums).max().getAsInt() + nums.length;
                int[] cnt = new int[m];
                for (int x : nums) {
                    // 1. cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[x];
                }
                int ans = 0;
                for (int i = 0; i < m - 1; ++i) {
                    // 2. 样例 1 中，观察本行执行后 diff 的变化（节选）  -1 → 0 → 1 → 0。
                    int diff = cnt[i] - 1;
                    if (diff > 0) {
                        cnt[i + 1] += diff;
                        // 3. 本轮对 ans 的贡献是 diff。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += diff;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 并查集
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/10-Union-Find/2-Advance/0945-minimum-increment-to-make-array-unique/src/Solution3.java
     */
    public static class Method3 {
        public static class Solution {

            public int minIncrementForUnique(int[] A) {
                int len = A.length;
                if (len == 0) {
                    return 0;
                }

                UnionFind unionFind = new UnionFind();
                int res = 0;
                for (int num : A) {
                    if (unionFind.contains(num)) {
                        int root = unionFind.find(num);
                        int add = root + 1;
                        // 1. 本轮对 res 的贡献是 (add - num)。手推时保留累加前后的两个值，检查是否多算了一次。
                        res += (add - num);
                        unionFind.init(add);
                    } else {
                        unionFind.init(num);
                    }
                }
                return res;
            }

            private class UnionFind {
                /**
                 * 代表元法，元素指向父亲结点
                 */
                private int[] parent;

                public void init(int x) {
                    // 初始化的时候，就得左边看一眼，右边看一眼
                    parent[x] = x;
                    if (x > 0 && parent[x - 1] != -1) {
                        union(x, x - 1);
                    }

                    if (parent[x + 1] != -1) {
                        union(x, x + 1);
                    }
                }

                public boolean contains(int x) {
                    return parent[x] != -1;
                }

                public UnionFind() {
                    // 最坏情况下，题目给出的数值都是 40000，
                    // 依次排下去，排到 79999
                    this.parent = new int[79999];
                    // 应初始化成为 -1，表示这个元素还没放进并查集
                    Arrays.fill(parent, -1);
                }

                /**
                 * 返回代表元结点
                 *
                 * @param x
                 * @return 针对这道题，代表元选所有元素中最大的那个
                 */
                public int find(int x) {
                    while (x != parent[x]) {
                        // 只要自己的父亲结点不是自己，就说明不是根结点，继续往上找 x = parent[x];
                        // 这句是路径压缩，并查集的优化，不加也行
                        // parent[x] = parent[parent[x]]; 把 x 的父结点指向父亲结点的父亲结点
                        parent[x] = parent[parent[x]];
                        x = parent[x];
                    }
                    return x;
                }

                public void union(int x, int y) {

                    // 2. 样例 1 中，观察本行执行后 rootX 的变化（节选）  2 → 3。
                    int rootX = find(x);
                    int rootY = find(y);

                    // 注意：根据这个问题的特点
                    // 只能把小的结点指向大的结点
                    if (rootX < rootY) {
                        parent[rootX] = rootY;
                    }

                    if (rootY < rootX) {
                        parent[rootY] = rootX;
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(945, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":945,\"name\":\"minIncrementForUnique\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,2]],\"expected\":1},{\"inputs\":[[3,2,1,2,1,7]],\"expected\":6}]}";
}
