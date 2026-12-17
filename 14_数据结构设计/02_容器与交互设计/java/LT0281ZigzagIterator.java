package com.shinnlove.springall.algorithm.leetcode.design_14.containers;
import java.util.Queue;
import java.util.List;
import java.util.LinkedList;
import java.util.Iterator;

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
 * LeetCode 281 · 锯齿迭代器 / Zigzag Iterator · Medium
 * 配套笔记  ../LT_0281_数据结构设计_锯齿迭代器.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2],[3,4,5,6]] → [1,3,2,4,5,6]
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1490
 * https://leetcode.cn/problems/zigzag-iterator/
 * Two-Pointers、Queue of Pointers
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/zigzag-iterator.md
 */
public class LT0281ZigzagIterator {
    /**
     * 解法 1 · 双指针
     * To iterate through multiple vectors in zigzag order, we need to alternate between vectors while tracking our position in each. The key insight is to maintain two pointers: one for the current vector and one for the current element index. We cycle through vectors in round-robin fashion, and when we complete a full round across all vectors, we advance the element `index`. This ensures we visit elements in the correct zigzag o…
     * 两个向量共 n 个元素。按指针轮流读，next/hasNext 对两路均为 O(1)，指针 O(1)。若构造时复制输入，则另占 O(n)。
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/zigzag-iterator.md
     */
    public static class Method1 {
        public static class ZigzagIterator {

            private List<List<Integer>> vectors = new ArrayList<>();

            // pointer to vector, and pointer to element
            private Integer pVec = 0, pElem = 0;
            private Integer totalNum = 0, outputCount = 0;

            public ZigzagIterator(List<Integer> v1, List<Integer> v2) {
                this.vectors.add(v1);
                this.vectors.add(v2);
                for (List<Integer> vec : this.vectors) {
                    this.totalNum += vec.size();
                }
            }

            public int next() {
                Integer iterNum = 0, ret = null;
                while (iterNum < this.vectors.size()) {
                    List<Integer> currVec = this.vectors.get(this.pVec);
                    if (this.pElem < currVec.size()) {
                        // 样例 1 中，观察本行执行后 ret 的变化（节选）  1 → 3 → 2 → 4。
                        ret = currVec.get(this.pElem);
                        this.outputCount += 1;
                    }

                    iterNum += 1;
                    this.pVec = (this.pVec + 1) % this.vectors.size();
                    // increment the element pointer once iterating all vectors
                    if (this.pVec == 0)
                        this.pElem += 1;

                    if (ret != null)
                        return ret;
                }
                // one should raise an exception here.
                return 0;
            }

            public boolean hasNext() {
                return this.outputCount < this.totalNum;
            }
        }
    }

    /**
     * 解法 2 · Queue of Pointers
     * Using a queue to manage pointers provides a cleaner and more efficient approach. Instead of scanning through all vectors on each call, we maintain a queue of (vector `index`, element `index`) pairs representing which elements are ready to be returned. After returning an element, we add the pointer for the next element in that vector (if any) to the back of the queue. This naturally handles vectors of different lengths and e…
     * 时间: O(1) 空间: O(K)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/zigzag-iterator.md
     */
    public static class Method2 {
        public static class ZigzagIterator {

            private List<List<Integer>> vectors = new ArrayList<>();
            private LinkedList<Pair<Integer, Integer>> queue = new LinkedList<>();

            public ZigzagIterator(List<Integer> v1, List<Integer> v2) {
                this.vectors.add(v1);
                this.vectors.add(v2);
                int index = 0;
                for (List<Integer> vec : this.vectors) {
                    if (vec.size() > 0)
                        // <index_to_vec, index_to_element_within_vec>
                        this.queue.add(new Pair<Integer, Integer>(index, 0));
                    // 样例 1 中，观察本行执行后 index 的变化（节选）  1 → 2。
                    index++;
                }
            }

            public int next() {
                // <index_to_vec, index_to_element_within_vec>
                Pair<Integer, Integer> pointer = this.queue.removeFirst();
                Integer vecIndex = pointer.getKey();
                Integer elemIndex = pointer.getValue();
                Integer nextElemIndex = elemIndex + 1;
                // append the pointer for the next round
                // if there are some elements left.
                if (nextElemIndex < this.vectors.get(vecIndex).size())
                    this.queue.addLast(new Pair<>(vecIndex, nextElemIndex));

                return this.vectors.get(vecIndex).get(elemIndex);
            }

            public boolean hasNext() {
                return this.queue.size() > 0;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(281, new Class<?>[]{Method1.ZigzagIterator.class, Method2.ZigzagIterator.class}, CASES);
    }

    private static final String CASES = "{\"id\":281,\"name\":\"ZigzagIterator\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2],[3,4,5,6]],\"expected\":[1,3,2,4,5,6]},{\"inputs\":[[1],[]],\"expected\":[1]},{\"inputs\":[[],[1]],\"expected\":[1]}]}";
}
