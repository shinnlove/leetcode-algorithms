package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.ArrayDeque;
import java.util.Map;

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
 * LeetCode 2471 · 逐层排序二叉树所需的最少操作数目 / Minimum Number of Operations to Sort a Binary Tree by Level · Medium
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1157
 * https://leetcode.cn/problems/minimum-number-of-operations-to-sort-a-binary-tree-by-level/
 * BFS + 离散化 + 元素交换
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2471.Minimum%20Number%20of%20Operations%20to%20Sort%20a%20Binary%20Tree%20by%20Level/README.md
 */
public class LT2471MinimumNumberOfOperationsToSortABinaryTreeByLevel {
    /**
     * 解法 1 · BFS + 离散化 + 元素交换
     * 每层独立排序，操作是交换任意两值。最少交换次数等于置换中「不在循环里的错位」所形成的循环长度之和减循环个数，即把排列还原为恒等的交换次数。 BFS 取层；层内离散化到 $0..len-1$ 后，对每个位置沿 $t[i]$ 交换直到归位并计数。
     * 时间复杂度 O(n log n)。其中 n 为二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2471.Minimum%20Number%20of%20Operations%20to%20Sort%20a%20Binary%20Tree%20by%20Level/README.md
     */
    public static class Method1 {
        /**
         * Definition for a binary tree node.
         * public class TreeNode {
         *     int val;
         *     TreeNode left;
         *     TreeNode right;
         *     TreeNode() {}
         *     TreeNode(int val) { this.val = val; }
         *     TreeNode(int val, TreeNode left, TreeNode right) {
         *         this.val = val;
         *         this.left = left;
         *         this.right = right;
         *     }
         * }
         */
        public static class Solution {
            public int minimumOperations(TreeNode root) {
                Deque<TreeNode> q = new ArrayDeque<>();
                q.offer(root);
                int ans = 0;
                while (!q.isEmpty()) {
                    List<Integer> t = new ArrayList<>();
                    for (int n = q.size(); n > 0; --n) {
                        // 从队首取出待扩展状态；新发现的状态从队尾加入。
                        TreeNode node = q.poll();
                        t.add(node.val);
                        if (node.left != null) {
                            q.offer(node.left);
                        }
                        if (node.right != null) {
                            q.offer(node.right);
                        }
                    }
                    ans += f(t);
                }
                return ans;
            }

            private int f(List<Integer> t) {
                int n = t.size();
                List<Integer> alls = new ArrayList<>(t);
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                alls.sort((a, b) -> a - b);
                Map<Integer, Integer> m = new HashMap<>();
                for (int i = 0; i < n; ++i) {
                    m.put(alls.get(i), i);
                }
                int[] arr = new int[n];
                for (int i = 0; i < n; ++i) {
                    arr[i] = m.get(t.get(i));
                }
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    while (arr[i] != i) {
                        swap(arr, i, arr[i]);
                        ++ans;
                    }
                }
                return ans;
            }

            private void swap(int[] arr, int i, int j) {
                int t = arr[i];
                arr[i] = arr[j];
                arr[j] = t;
            }
        }
    }


    /**
     * 解法 2 · 广度优先搜索、排序
     * 用队列保存当前待处理的节点或状态，出队后再扩展下一批。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+K)。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2471.%20Minimum%20Number%20of%20Operations%20to%20Sort%20a%20Binary%20Tree%20by%20Level
     */
    public static class Method2 {
        public static class Solution {
          public int minimumOperations(TreeNode root) {
            int ans = 0;
            Queue<TreeNode> q = new LinkedList<>(Arrays.asList(root));

            // e.g. vals = [7, 6, 8, 5]
            // [2, 1, 3, 0]: Initialize the ids based on the order of vals.
            // [3, 1, 2, 0]: Swap 2 with 3, so 2 is in the right place (i == ids[i]).
            // [0, 1, 2, 3]: Swap 3 with 0, so 3 is in the right place.
            while (!q.isEmpty()) {
              List<Integer> vals = new ArrayList<>();
              List<Integer> ids = new ArrayList<>();
              for (int sz = q.size(); sz > 0; --sz) {
                // 从队首取出待扩展状态；新发现的状态从队尾加入。
                TreeNode node = q.poll();
                vals.add(node.val);
                if (node.left != null)
                  q.offer(node.left);
                if (node.right != null)
                  q.offer(node.right);
              }
              for (int i = 0; i < vals.size(); ++i)
                ids.add(i);
              // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
              Collections.sort(ids, (i, j) -> vals.get(i) - vals.get(j));
              for (int i = 0; i < ids.size(); ++i)
                for (; ids.get(i) != i; ++ans)
                  swap(ids, i, ids.get(i));
            }

            return ans;
          }

          private void swap(List<Integer> ids, int i, int j) {
            final int temp = ids.get(i);
            ids.set(i, ids.get(j));
            ids.set(j, temp);
          }
        }
    }


    /**
     * 解法 3 · 哈希表、哈希集合、排序、队列
     * 代码使用哈希集合。 用队列保存当前待处理的节点或状态，出队后再扩展下一批。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+K)。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2401_2500/s2471_minimum_number_of_operations_to_sort_a_binary_tree_by_level/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int minimumOperations(TreeNode root) {
                ArrayDeque<TreeNode> q = new ArrayDeque<>();
                int count = 0;
                if ((root.left != null && root.right != null) && (root.left.val > root.right.val)) {
                    count++;
                }
                if (root.left != null) {
                    q.add(root.left);
                }
                if (root.right != null) {
                    q.add(root.right);
                }
                while (!q.isEmpty()) {
                    int size = q.size();
                    List<Integer> al = new ArrayList<>();
                    while (size-- > 0) {
                        // 从队首取出待扩展状态；新发现的状态从队尾加入。
                        TreeNode node = q.poll();
                        assert node != null;
                        if (node.left != null) {
                            al.add(node.left.val);
                            q.add(node.left);
                        }
                        if (node.right != null) {
                            al.add(node.right.val);
                            q.add(node.right);
                        }
                    }
                    count += helper(al);
                }
                return count;
            }

            private int helper(List<Integer> list) {
                int swaps = 0;
                int[] sorted = new int[list.size()];
                for (int i = 0; i < sorted.length; i++) {
                    sorted[i] = list.get(i);
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(sorted);
                Map<Integer, Integer> ind = new HashMap<>();
                for (int i = 0; i < list.size(); i++) {
                    ind.put(list.get(i), i);
                }

                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i) != sorted[i]) {
                        swaps++;
                        ind.put(list.get(i), ind.get(sorted[i]));
                        list.set(ind.get(sorted[i]), list.get(i));
                    }
                }
                return swaps;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2471, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2471,\"name\":\"minimumOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,4,3,7,6,8,5,null,null,null,null,9,null,10]],\"expected\":3},{\"inputs\":[[1,3,2,7,6,5,4]],\"expected\":3},{\"inputs\":[[1,2,3,4,5,6]],\"expected\":0}]}";
}
