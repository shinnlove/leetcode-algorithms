package com.shinnlove.springall.algorithm.leetcode.design_14.containers;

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
 * LeetCode 2043 · 简易银行系统 / Simple Bank System · Medium
 * 配套笔记  ../LT_2043_数据结构设计_简易银行系统.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #803
 * https://leetcode.cn/problems/simple-bank-system/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2043.Simple%20Bank%20System/README.md
 */
public class LT2043SimpleBankSystem {
    /**
     * 解法 1 · 模拟
     * 账户数与单次金额范围大，但每笔操作只改一两个余额。用数组按下标存余额，编号从 $1$ 起故访问 $account-1$。 转账、取款先判编号合法且余额足够；存款只判编号。各操作 $O(1)$。 我们可以使用一个数组 $balance$ 来存储每个账户的余额。对于每个操作，我们只需要根据题目要求进行相应的判断和更新即可。 对于 $transfer$ 操作，我们需要检查账户编号是否合法以及账户余额是否足够，如果满足条件则进行转账操作。 对于 $deposit$ 操作，我们只需要检查账户编号是否合法，然后进行存款操作。 对于 $withdraw$ 操作，我们需要检查账户编号是否合法以及账户余额是否足够，如果满足条件则进行取款操作。
     * 以上每个操作的时间复杂度均为 O(1)，因此整体时间复杂度为 O(q)，其中 q 是操作次数。空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2043.Simple%20Bank%20System/README.md
     */
    public static class Method1 {
        public static class Bank {
            private long[] balance;
            private int n;

            public Bank(long[] balance) {
                this.balance = balance;
                this.n = balance.length;
            }

            public boolean transfer(int account1, int account2, long money) {
                // 账户数与单次金额范围大，但每笔操作只改一两个余额。用数组按下标存余额，编号从 1 起故访问 account-1。 转账、取款先判编号合法且余额足够；存款只判编号。各操作 O(1)。
                if (account1 > n || account2 > n || balance[account1 - 1] < money) {
                    return false;
                }
                balance[account1 - 1] -= money;
                balance[account2 - 1] += money;
                return true;
            }

            public boolean deposit(int account, long money) {
                // 边界自测  令 account 恰好等于 n，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (account > n) {
                    return false;
                }
                balance[account - 1] += money;
                return true;
            }

            public boolean withdraw(int account, long money) {
                if (account > n || balance[account - 1] < money) {
                    return false;
                }
                balance[account - 1] -= money;
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2043, new Class<?>[]{Method1.Bank.class}, CASES);
    }

    private static final String CASES = "{\"id\":2043,\"name\":\"Bank\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"Bank\",\"withdraw\",\"transfer\",\"deposit\",\"transfer\",\"withdraw\"],[[[10,100,20,50,30]],[3,10],[5,1,20],[5,20],[3,4,15],[10,50]]],\"expected\":[null,true,true,true,false,false]}]}";
}
