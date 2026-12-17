package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;
import java.util.Deque;
import java.util.LinkedList;
import java.util.ArrayList;
import java.util.List;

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
 * LeetCode 1823 · 找出游戏的获胜者 / Find the Winner of the Circular Game · Medium
 * 配套笔记  ../LT_1823_栈与队列_找出游戏的获胜者.md
 * 约瑟夫环递推：从n-1人的幸存者编号反推n人的编号，把删除一人后的起点偏移k补回并取模。当前实现使用1基编号，要处理余数0对应n。
 * 手算样例 1（参数列表 → 参考结果）  [5,2] → 3
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #883
 * https://leetcode.cn/problems/find-the-winner-of-the-circular-game/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1823.Find%20the%20Winner%20of%20the%20Circular%20Game/README.md
 */
public class LT1823FindTheWinnerOfTheCircularGame {
    public int findTheWinner(int n, int k) {
        return new Method1.Solution().findTheWinner(n, k);
    }

    /**
     * 解法 1 · 约瑟夫问题递推
     * $n$ 个人围成一圈，每次数 $k$ 个淘汰一人，求最后剩下的编号。 $n≤ 500$，直接模拟链表或队列可以通过，但每次数 $k$ 步的朴素实现偏慢，也未利用递推结构。 第 $n$ 轮的赢家可由 $n-1$ 人时的赢家推出：在剩下 $n-1$ 人的编号上加 $k$ 再对 $n$ 取模（模 $0$ 视为 $n$）。边界 $n=1$ 时答案为 $1$。按此递推或递归即可 $O(n)$ 求得。
     * 约瑟夫递推 n 步，时间 O(n)，循环写法 O(1) 空间，递归写法占 O(n) 栈。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1823.Find%20the%20Winner%20of%20the%20Circular%20Game/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findTheWinner(int n, int k) {
                if (n == 1) {
                    return 1;
                }
                // 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 0 → 1 → 3。
                int ans = (findTheWinner(n - 1, k) + k) % n;
                return ans == 0 ? n : ans;
            }
        }
    }


    /**
     * 解法 2 · 双端队列实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1823.java
     */
    public static class Method2 {
        public static class Solution {
        /*
         * My completely original solution: use a double linked list to keep moving (k - 1) people from
         * the tail of the queue to the head of the queue, and then remove the kth person,
         * until there's only one person in the queue who is the winner.
         */
        public int findTheWinner(int n, int k) {
            Deque<Integer> doublyLinkedList = new LinkedList<>();
            for (int i = 1; i <= n; i++) {
                doublyLinkedList.addFirst(i);
            }
            while (doublyLinkedList.size() > 1) {
                int counter = 1;
                while (counter++ < k) {
                    doublyLinkedList.addFirst(doublyLinkedList.pollLast());
                }
                doublyLinkedList.pollLast();
            }
            return doublyLinkedList.getLast();
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1823, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1823,\"name\":\"findTheWinner\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,2],\"expected\":3},{\"inputs\":[6,5],\"expected\":1},{\"inputs\":[7,12],\"expected\":1},{\"inputs\":[10,12],\"expected\":10},{\"inputs\":[8,7],\"expected\":4},{\"inputs\":[1,6],\"expected\":1},{\"inputs\":[4,4],\"expected\":2},{\"inputs\":[3,8],\"expected\":3},{\"inputs\":[4,7],\"expected\":2},{\"inputs\":[6,7],\"expected\":5},{\"inputs\":[6,11],\"expected\":4},{\"inputs\":[2,2],\"expected\":1},{\"inputs\":[8,9],\"expected\":8},{\"inputs\":[7,11],\"expected\":1},{\"inputs\":[7,4],\"expected\":2},{\"inputs\":[5,11],\"expected\":5},{\"inputs\":[3,12],\"expected\":1},{\"inputs\":[10,6],\"expected\":3},{\"inputs\":[2,7],\"expected\":2},{\"inputs\":[9,2],\"expected\":3},{\"inputs\":[1,8],\"expected\":1},{\"inputs\":[10,7],\"expected\":9},{\"inputs\":[4,10],\"expected\":4},{\"inputs\":[10,5],\"expected\":3},{\"inputs\":[1,2],\"expected\":1},{\"inputs\":[8,3],\"expected\":7},{\"inputs\":[4,11],\"expected\":4},{\"inputs\":[8,9],\"expected\":8},{\"inputs\":[2,12],\"expected\":1},{\"inputs\":[5,10],\"expected\":4},{\"inputs\":[9,5],\"expected\":8},{\"inputs\":[1,3],\"expected\":1}]}";
}
