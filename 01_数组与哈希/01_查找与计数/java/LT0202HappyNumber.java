package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 202 · 快乐数 / Happy Number · Easy
 * 配套笔记  ../LT_0202_数组与哈希_快乐数.md
 * 状态是各位平方和，快慢指针判断最终到一还是进入其他环。
 * 手算样例 1（参数列表 → 参考结果）  [19] → true
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #98
 * https://leetcode.cn/problems/happy-number/
 * 哈希表 + 模拟、快慢指针、十进制非幸福环的已知入口 4
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0202.Happy%20Number/README.md
 * 本版依据题面独立实现
 */
public class LT0202HappyNumber {
    public boolean isHappy(int n) {
        return new Method1.Solution().isHappy(n);
    }

    public boolean isHappyV2(int n) {
        return new Method2.Solution().isHappy(n);
    }

    public boolean isHappyV3(int n) {
        return new Method3.Solution().isHappy(n);
    }

    /**
     * 解法 1 · 哈希表 + 模拟
     * 按定义反复取各位平方和即可判定，但序列既可能到达 $1$，也可能陷入循环。平方和会迅速落入有限范围，因此可用哈希表记录出现过的数。 若再现则存在环、不是快乐数；若变为 $1$ 则是。模拟与判重同步进行，空间与值域规模相当。 将每次转换后的数字存入哈希表，如果出现重复数字，说明进入了循环，不是快乐数。否则，如果转换后的数字为 $1$，说明是快乐数。
     * 时间复杂度 O(log n)，空间复杂度 O(log n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0202.Happy%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isHappy(int n) {
                Set<Integer> vis = new HashSet<>();
                while (n != 1 && !vis.contains(n)) {
                    // 样例 1 中，观察本行执行后 vis 的变化（节选）  [19] → [82,19] → [82,19,68] → [82,19,68,100]。
                    vis.add(n);
                    int x = 0;
                    while (n != 0) {
                        x += (n % 10) * (n % 10);
                        n /= 10;
                    }
                    n = x;
                }
                return n == 1;
            }
        }
    }

    /**
     * 解法 2 · 快慢指针
     * 方法一已能正确判定，但哈希表占用额外空间。平方和变换是确定的函数迭代，环检测不必存全部历史。 为此用快慢指针：慢指针走一步、快指针走两步，相遇时若值为 $1$ 则是快乐数，从而将空间降为常数。 与判断链表是否存在环原理一致。如果 $n$ 是快乐数，那么快指针最终会与慢指针相遇，且相遇时的数字为 $1$；否则，快指针最终会与慢指针相遇，且相遇时的数字不为 $1$。 因此，最后判断快慢指针相遇时的数字是否为 $1$ 即可。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0202.Happy%20Number/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean isHappy(int n) {
                int slow = n, fast = next(n);
                while (slow != fast) {
                    // 样例 1 中，观察本行执行后 slow 的变化（节选）  82 → 68 → 100 → 1。
                    slow = next(slow);
                    fast = next(next(fast));
                }
                return slow == 1;
            }

            private int next(int x) {
                int y = 0;
                for (; x > 0; x /= 10) {
                    y += (x % 10) * (x % 10);
                }
                return y;
            }
        }
    }

    /**
     * 解法 3 · 十进制非幸福环的已知入口 4
     * 32 位正数第一次变换后最多为 810。逐个验证 1…810 的转移图可知唯一的非幸福环经过 4，因此遇到 1 或 4 就能判定；这个常数只适用于十进制平方和。
     * 时间 O(log n) 加有界状态上的运行时间，辅助 O(1)。
     * 本版依据题面独立实现
     */
    public static class Method3 {
        public static class Solution {
            public boolean isHappy(int n){
                while(n!=1 && n!=4){int total=0;while(n>0){int d=n%10;total+=d*d;n/=10;}n=total;}
                return n==1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(202, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":202,\"name\":\"isHappy\",\"systemdesign\":false,\"examples\":[{\"inputs\":[19],\"expected\":true},{\"inputs\":[2],\"expected\":false}]}";
}
