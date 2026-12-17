package com.shinnlove.springall.algorithm.leetcode.matrix_16.simulation;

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
 * LeetCode 3477 · 水果成篮 II / Fruits Into Baskets II · Easy
 * 配套笔记  ../LT_3477_矩阵与模拟_水果成篮_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,2,5],[3,5,4]] → 1
 * 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #507
 * https://leetcode.cn/problems/fruits-into-baskets-ii/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3477.Fruits%20Into%20Baskets%20II/README.md
 */
public class LT3477FruitsIntoBasketsII {
    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
        return new Method1.Solution().numOfUnplacedFruits(fruits, baskets);
    }

    /**
     * 解法 1 · 模拟
     * 每个水果放进最左侧容量足够且尚未使用的篮子。数据规模允许对每个水果扫描全部篮子。 需要标记已用篮子，否则同一篮子会被重复占用。 布尔数组 $vis$ 记录占用。水果从左到右，篮子同样从左到右找第一只合格者；找不到则计入未放置数。 我们用一个长度为 $n$ 的布尔数组 $vis$ 记录已经被使用的篮子，用一个答案变量 $ans$ 记录所有未被放置的水果，初始时 $ans = n$。 接下来，我们遍历每一种水果 $x$，对于当前水果，我们遍历所有的篮子，找出第一个未被使用，且容量大于等于 $x$ 的篮子 $i$。如果找到了，那么答案 $ans$ 减 $1$。 遍历结束后，返回答案即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 fruits 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3477.Fruits%20Into%20Baskets%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
                int n = fruits.length;
                boolean[] vis = new boolean[n];
                int ans = n;
                for (int x : fruits) {
                    for (int i = 0; i < n; ++i) {
                        if (baskets[i] >= x && !vis[i]) {
                            // 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
                            vis[i] = true;
                            --ans;
                            break;
                        }
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3477, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3477,\"name\":\"numOfUnplacedFruits\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,2,5],[3,5,4]],\"expected\":1},{\"inputs\":[[3,6,1],[6,4,7]],\"expected\":0}]}";
}
