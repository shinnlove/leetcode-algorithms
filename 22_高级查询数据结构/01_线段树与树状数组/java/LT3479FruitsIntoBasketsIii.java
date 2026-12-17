package com.shinnlove.springall.algorithm.leetcode.advanced_22.segment;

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
 * LeetCode 3479 · 水果成篮 III / Fruits Into Baskets III · Medium
 * 配套笔记  ../LT_3479_高级查询数据结构_水果成篮_III.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,2,5],[3,5,4]] → 1
 * 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
 * 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #1402
 * https://leetcode.cn/problems/fruits-into-baskets-iii/
 * 线段树二分
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3479.Fruits%20Into%20Baskets%20III/README.md
 */
public class LT3479FruitsIntoBasketsIii {
    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
        return new Method1.Solution().numOfUnplacedFruits(fruits, baskets);
    }

    /**
     * 解法 1 · 线段树二分
     * 规则与 II 相同，但 $n$ 更大，双重循环不再可行。每次仍要「最左的容量 $≥ x$ 的篮子」。 线段树维护区间最大容量，便可在树上向左优先下降，一次查出最左合法下标。 找到后把该叶改成 $0$ 表示占用；整棵树最大值仍小于 $x$ 则该水果无法放置。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为 baskets 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3479.Fruits%20Into%20Baskets%20III/README.md
     */
    public static class Method1 {
        public static class SegmentTree {
            int[] nums;
            int[] tr;

            public SegmentTree(int[] nums) {
                this.nums = nums;
                int n = nums.length;
                this.tr = new int[n << 2];
                build(1, 1, n);
            }

            public void build(int u, int l, int r) {
                if (l == r) {
                    tr[u] = nums[l - 1];
                    return;
                }
                // 1. 样例 1 中，观察本行执行后 mid 的变化（节选）  2 → 1。
                int mid = (l + r) >> 1;
                build(u << 1, l, mid);
                build(u << 1 | 1, mid + 1, r);
                pushup(u);
            }

            public void modify(int u, int l, int r, int i, int v) {
                if (l == r) {
                    tr[u] = v;
                    return;
                }
                int mid = (l + r) >> 1;
                // 2. 边界自测  令 i 恰好等于 mid，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if (i <= mid) {
                    modify(u << 1, l, mid, i, v);
                } else {
                    modify(u << 1 | 1, mid + 1, r, i, v);
                }
                pushup(u);
            }

            public int query(int u, int l, int r, int v) {
                if (tr[u] < v) {
                    return -1;
                }
                if (l == r) {
                    return l;
                }
                int mid = (l + r) >> 1;
                if (tr[u << 1] >= v) {
                    return query(u << 1, l, mid, v);
                }
                return query(u << 1 | 1, mid + 1, r, v);
            }

            public void pushup(int u) {
                tr[u] = Math.max(tr[u << 1], tr[u << 1 | 1]);
            }
        }

        public static class Solution {
            public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
                SegmentTree tree = new SegmentTree(baskets);
                int n = baskets.length;
                int ans = 0;
                for (int x : fruits) {
                    int i = tree.query(1, 1, n, x);
                    if (i < 0) {
                        ans++;
                    } else {
                        tree.modify(1, 1, n, i, 0);
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 省去二分定位、线段树的实现
     * 与首解相比，省去二分定位、线段树。 完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3401_3500/s3479_fruits_into_baskets_iii/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
                int n = baskets.length;
                int size = 1;
                // 1. 边界自测  令 size 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
                while (size < n) {
                    size <<= 1;
                }
                int[] seg = new int[2 * size];
                for (int i = 0; i < n; i++) {
                    seg[size + i] = baskets[i];
                }
                for (int i = n; i < size; i++) {
                    seg[size + i] = 0;
                }
                for (int i = size - 1; i > 0; i--) {
                    seg[i] = Math.max(seg[i << 1], seg[i << 1 | 1]);
                }
                int ans = 0;
                for (int f : fruits) {
                    if (seg[1] < f) {
                        ans++;
                        continue;
                    }
                    int idx = 1;
                    while (idx < size) {
                        if (seg[idx << 1] >= f) {
                            // 2. 样例 1 中，观察本行执行后 idx 的变化（节选）  2 → 2 → 4。
                            idx = idx << 1;
                        } else {
                            idx = idx << 1 | 1;
                        }
                    }
                    update(seg, idx - size, 0, size);
                }
                return ans;
            }

            private void update(int[] seg, int pos, int val, int size) {
                int i = pos + size;
                seg[i] = val;
                for (i /= 2; i > 0; i /= 2) {
                    seg[i] = Math.max(seg[i << 1], seg[i << 1 | 1]);
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3479, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3479,\"name\":\"numOfUnplacedFruits\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,2,5],[3,5,4]],\"expected\":1},{\"inputs\":[[3,6,1],[6,4,7]],\"expected\":0}]}";
}
