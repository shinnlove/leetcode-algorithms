package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;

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
 * LeetCode 341 · 扁平化嵌套列表迭代器 / Flatten Nested List Iterator · Medium
 * 配套笔记  ../LT_0341_栈与队列_扁平化嵌套列表迭代器.md
 * 惰性展开嵌套列表，hasNext 不得消费元素。
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1],2,[1,1]]] → [1,1,2,1,1]
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #416
 * https://leetcode.cn/problems/flatten-nested-list-iterator/
 * 递归、栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0341.Flatten%20Nested%20List%20Iterator/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/flatten-nested-list-iterator.md
 */
public class LT0341FlattenNestedListIterator {
    /**
     * 解法 1 · 递归
     * 以 dfs(nestedList) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 把嵌套整数摊平成迭代器。每次 `next` 再搜索下一叶子会把查找摊到调用上，且实现更绕。嵌套深度有限，可在构造时一次展开。 DFS 遇整数则写入数组，遇列表则递归。`next`/`hasNext` 只移动下标。空间换取每次调用 $O(1)$。 根据题意要求可以将 NestedInteger 数据结构视作一个 N 叉树，当元素为一个整数时，该节点是 N 叉树的叶子节点，当元素为一个整数数组时，该节点是 N 叉树的非叶子节点，数组中的每一个元素包含子树的所有节点。故直接递归遍历 N 叉树并记录所有的叶子节点即可。
     * 构造 O(N)，next/hasNext O(1)，缓存 O(M)，递归栈 O(D)；N 为含列表在内总元素数，M 为整数数，D 为嵌套深度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0341.Flatten%20Nested%20List%20Iterator/README.md
     */
    public static class Method1 {
        /**
         * // This is the interface that allows for creating nested lists.
         * // You should not implement it, or speculate about its implementation
         * public interface NestedInteger {
         *
         *     // @return true if this NestedInteger holds a single integer, rather than a nested list.
         *     public boolean isInteger();
         *
         *     // @return the single integer that this NestedInteger holds, if it holds a single integer
         *     // Return null if this NestedInteger holds a nested list
         *     public Integer getInteger();
         *
         *     // @return the nested list that this NestedInteger holds, if it holds a nested list
         *     // Return empty list if this NestedInteger holds a single integer
         *     public List<NestedInteger> getList();
         * }
         */
        public static class NestedIterator implements Iterator<Integer> {
            private List<Integer> nums = new ArrayList<>();
            private int i = -1;

            public NestedIterator(List<NestedInteger> nestedList) {
                dfs(nestedList);
            }

            @Override
            public Integer next() {
                // 把嵌套整数摊平成迭代器。每次 next 再搜索下一叶子会把查找摊到调用上，且实现更绕。嵌套深度有限，可在构造时一次展开。 DFS 遇整数则写入数组，遇列表则递归。next/hasNext 只移动下标。空间换取每次调用 O(1)。
                return nums.get(++i);
            }

            @Override
            public boolean hasNext() {
                return i + 1 < nums.size();
            }

            private void dfs(List<NestedInteger> ls) {
                for (NestedInteger x : ls) {
                    if (x.isInteger()) {
                        // 样例 1 中，观察本行执行后 nums 的变化（节选）  [1] → [1,1] → [1,1,2] → [1,1,2,1]。
                        nums.add(x.getInteger());
                    } else {
                        dfs(x.getList());
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 栈
     * Instead of flattening everything upfront, we can flatten lazily using a stack. We push the `NestedInteger` objects themselves onto the stack (in reverse order). When checking `hasNext()`, we unpack nested lists on demand until we find an integer at the top. This approach is more memory-efficient when we don't need to iterate through all elements.
     * 时间: O(n + d) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/flatten-nested-list-iterator.md
     */
    public static class Method2 {
        public static class NestedIterator implements Iterator<Integer> {
            private List<NestedInteger> stack;

            public NestedIterator(List<NestedInteger> nestedList) {
                stack = new ArrayList<>(nestedList);
                Collections.reverse(stack);
            }

            @Override
            public Integer next() {
                return stack.remove(stack.size() - 1).getInteger();
            }

            @Override
            public boolean hasNext() {
                while (!stack.isEmpty()) {
                    NestedInteger top = stack.get(stack.size() - 1);
                    if (top.isInteger()) {
                        return true;
                    }
                    stack.remove(stack.size() - 1);
                    List<NestedInteger> nestedList = top.getList();
                    Collections.reverse(nestedList);
                    stack.addAll(nestedList);
                }
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(341, new Class<?>[]{Method1.NestedIterator.class, Method2.NestedIterator.class}, CASES);
    }

    private static final String CASES = "{\"id\":341,\"name\":\"isInteger\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[[1,1],2,[1,1]]],\"expected\":[1,1,2,1,1]},{\"inputs\":[[1,[4,[6]]]],\"expected\":[1,4,6]}]}";
}
