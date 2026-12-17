package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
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
 * LeetCode 1169 · 查询无效交易 / Invalid Transactions · Medium
 * 配套笔记  ../LT_1169_数组与哈希_查询无效交易.md
 * 手算样例 1（参数列表 → 参考结果）  [["alice,20,800,mtv","alice,50,100,beijing"]] → ["alice,20,800,mtv","alice,50,100,beijing"]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1451
 * https://leetcode.cn/problems/invalid-transactions/
 * 哈希表 + 模拟、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1169.Invalid%20Transactions/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1169.%20Invalid%20Transactions
 */
public class LT1169InvalidTransactions {
    public List<String> invalidTransactions(String[] transactions) {
        return new Method1.Solution().invalidTransactions(transactions);
    }

    public List<String> invalidTransactionsV2(String[] transactions) {
        return new Method2.Solution().invalidTransactions(transactions);
    }

    /**
     * 解法 1 · 哈希表 + 模拟
     * 一笔交易无效当且仅当金额超过 $1000$，或同名不同城且时间差不超过 $60$。按姓名分组记录 $(time,city,index)$，新交易与同组已有记录比较即可标出双方。金额条件单独判定。 $n$ 不大，组内两两检查可接受。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为交易列表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1169.Invalid%20Transactions/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<String> invalidTransactions(String[] transactions) {
                Map<String, List<Item>> d = new HashMap<>();
                Set<Integer> idx = new HashSet<>();
                for (int i = 0; i < transactions.length; ++i) {
                    // 1. 样例 1 中，观察本行执行后 e 的变化（节选）  ["alice","20","800","mtv"] → ["alice","50","100","beijing"]。
                    var e = transactions[i].split(",");
                    String name = e[0];
                    int time = Integer.parseInt(e[1]);
                    int amount = Integer.parseInt(e[2]);
                    String city = e[3];
                    // 2. 只有第一次遇到键 name 才创建并写入 d，后续操作都复用同一份值。
                    d.computeIfAbsent(name, k -> new ArrayList<>()).add(new Item(time, city, i));
                    if (amount > 1000) {
                        idx.add(i);
                    }
                    for (Item item : d.get(name)) {
                        if (!city.equals(item.city) && Math.abs(time - item.t) <= 60) {
                            idx.add(i);
                            idx.add(item.i);
                        }
                    }
                }
                List<String> ans = new ArrayList<>();
                for (int i : idx) {
                    ans.add(transactions[i]);
                }
                return ans;
            }
        }

        public static class Item {
            int t;
            String city;
            int i;

            Item(int t, String city, int i) {
                this.t = t;
                this.city = city;
                this.i = i;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 时间 O(n^2)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1169.%20Invalid%20Transactions
     */
    public static class Method2 {
        public static class Solution {
          public List<String> invalidTransactions(String[] transactions) {
            List<String> ans = new ArrayList<>();
            Map<String, List<Trans>> nameToTrans = new HashMap<>();

            for (final String t : transactions) {
              Trans trans = getTrans(t);
              nameToTrans.putIfAbsent(trans.name, new ArrayList<>());
              nameToTrans.get(trans.name).add(trans);
            }

            for (final String t : transactions) {
              Trans currTrans = getTrans(t);
              if (currTrans.amount > 1000) {
                ans.add(t);
              } else if (nameToTrans.containsKey(currTrans.name)) {
                // Iterate through all the transactions with the same name, check if
                // they're within 60 minutes in a different city.
                for (Trans trans : nameToTrans.get(currTrans.name))
                  if (Math.abs(trans.time - currTrans.time) <= 60 && !trans.city.equals(currTrans.city)) {
                    ans.add(t);
                    break;
                  }
              }
            }

            return ans;
          }

          private record Trans(String name, int time, int amount, String city) {}

          private Trans getTrans(final String t) {
            String[] s = t.split(","); // [name, time, amount, city]
            return new Trans(s[0], Integer.parseInt(s[1]), Integer.parseInt(s[2]), s[3]);
          }
        }
    }


    /**
     * 解法 3 · 哈希表
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1101_1200/s1169_invalid_transactions/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private static class Transaction {
                String name;
                int time;
                int amount;
                String city;

                Transaction(String trans) {
                    String[] s = trans.split(",");
                    name = s[0];
                    // 样例 1 中，观察本行执行后 time 的变化（节选）  20 → 50 → 20 → 50。
                    time = Integer.parseInt(s[1]);
                    amount = Integer.parseInt(s[2]);
                    city = s[3];
                }
            }

            public List<String> invalidTransactions(String[] input) {
                List<String> res = new ArrayList<>();
                if (input == null || input.length == 0) {
                    return res;
                }
                Map<String, List<Transaction>> map = new HashMap<>();
                for (String s : input) {
                    Transaction trans = new Transaction(s);
                    if (!map.containsKey(trans.name)) {
                        map.put(trans.name, new ArrayList<>());
                    }
                    map.get(trans.name).add(trans);
                }
                for (String s : input) {
                    Transaction trans = new Transaction(s);
                    if (!isValid(trans, map)) {
                        res.add(s);
                    }
                }
                return res;
            }

            private boolean isValid(Transaction transaction, Map<String, List<Transaction>> map) {
                if (transaction.amount > 1000) {
                    return false;
                }
                for (Transaction s : map.get(transaction.name)) {
                    if (Math.abs(s.time - transaction.time) <= 60 && !s.city.equals(transaction.city)) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1169, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1169,\"name\":\"invalidTransactions\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"alice,20,800,mtv\",\"alice,50,100,beijing\"]],\"expected\":[\"alice,20,800,mtv\",\"alice,50,100,beijing\"]},{\"inputs\":[[\"alice,20,800,mtv\",\"alice,50,1200,mtv\"]],\"expected\":[\"alice,50,1200,mtv\"]},{\"inputs\":[[\"alice,20,800,mtv\",\"bob,50,1200,mtv\"]],\"expected\":[\"bob,50,1200,mtv\"]}]}";
}
