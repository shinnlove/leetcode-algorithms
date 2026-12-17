package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;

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
 * LeetCode 1791 · 找出星型图的中心节点 / Find Center of Star Graph · Easy
 * 配套笔记  ../LT_1791_图与网格搜索_找出星型图的中心节点.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,3],[4,2]]] → 2
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #824
 * https://leetcode.cn/problems/find-center-of-star-graph/
 * 直接比较前两条边的点
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1791.Find%20Center%20of%20Star%20Graph/README.md
 */
public class LT1791FindCenterOfStarGraph {
    public int findCenter(int[][] edges) {
        return new Method1.Solution().findCenter(edges);
    }

    /**
     * 解法 1 · 直接比较前两条边的点
     * 星图中心与其余所有点相连，因此任意两条边都经过中心。不必建图。 看第一条边的两个端点，哪个出现在第二条边里，那个就是中心。 中心点的特点是，它与其他所有点都相连，因此只要比较前两条边的点，如果有相同的点，那么这个点就是中心点。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1791.Find%20Center%20of%20Star%20Graph/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findCenter(int[][] edges) {
                int a = edges[0][0], b = edges[0][1];
                int c = edges[1][0], d = edges[1][1];
                return a == c || a == d ? a : b;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1791, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1791,\"name\":\"findCenter\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2],[2,3],[4,2]]],\"expected\":2},{\"inputs\":[[[1,2],[5,1],[1,3],[1,4]]],\"expected\":1}]}";
}
