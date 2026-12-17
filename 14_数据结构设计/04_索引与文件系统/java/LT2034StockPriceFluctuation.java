package com.shinnlove.springall.algorithm.leetcode.design_14.index;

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
 * LeetCode 2034 · 股票价格波动 / Stock Price Fluctuation  · Medium
 * 配套笔记  ../LT_2034_数据结构设计_股票价格波动.md
 * 自测  先建立一个已有条目，再尝试访问不存在的分支。确认只读操作不会意外创建新条目。
 * 14_数据结构设计 / 04_索引与文件系统 · 全局 #603
 * https://leetcode.cn/problems/stock-price-fluctuation/
 * 哈希表 + 有序集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2034.Stock%20Price%20Fluctuation/README.md
 */
public class LT2034StockPriceFluctuation {
    /**
     * 解法 1 · 哈希表 + 有序集合
     * 需支持更正历史时刻的价格，并查询当前价、最高价、最低价，总操作 $10^5$。仅哈希表无法取最值；仅有序集合无法按时间点覆盖。 哈希表 $d$ 存时刻到价格，有序多重集 $ls$ 存当前所有价格。更新时若时刻已存在，先删旧价再插入新价，并维护最大时刻 $last$。 当前价为 $d[last]$，最值取 $ls$ 两端。 我们定义以下几个数据结构或变量，其中： - `d`：表示一个哈希表，用于存储时间戳和对应的价格； - `ls`：表示一个有序集合，用于存储所有的价格； - $last$：表示最后一次更新的时间戳。 那么，我们可以得到以下几个操作：
     * - `update(timestamp, price)`：更新时间戳 timestamp 对应的价格为 price。如果 timestamp 已经存在，那么我们需要先将其对应的价格从有序集合中删除，再将其更新为 price。否则，我们直接将其更新为 price。然后，我们需要更新 last 为 `max(last, timestamp)`。时间复杂度为 O(log n)。 - `current()`：返回 last 对应的价格。时间复杂度为 O(1)。 - `maximum()`：返回有序集合中的最大值。时间复杂度为 O(log n)。 - `minimum()`：返回有序集合中的最小值。时间复杂度为 O(log n)。 空间复杂度 O(n)。其中 n 为 update 操作的次数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2034.Stock%20Price%20Fluctuation/README.md
     */
    public static class Method1 {
        public static class StockPrice {
            private Map<Integer, Integer> d = new HashMap<>();
            private TreeMap<Integer, Integer> ls = new TreeMap<>();
            private int last;

            public StockPrice() {
            }

            public void update(int timestamp, int price) {
                // 需支持更正历史时刻的价格，并查询当前价、最高价、最低价，总操作 10^5。仅哈希表无法取最值；仅有序集合无法按时间点覆盖。 哈希表 d 存时刻到价格，有序多重集 ls 存当前所有价格。更新时若时刻已存在，先删旧价再插入新价，并维护最大时刻 last。 当前价为 d[last]，最值取 ls 两端。
                if (d.containsKey(timestamp)) {
                    int old = d.get(timestamp);
                    if (ls.merge(old, -1, Integer::sum) == 0) {
                        ls.remove(old);
                    }
                }
                d.put(timestamp, price);
                // ls 用 price 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                ls.merge(price, 1, Integer::sum);
                last = Math.max(last, timestamp);
            }

            public int current() {
                return d.get(last);
            }

            public int maximum() {
                return ls.lastKey();
            }

            public int minimum() {
                return ls.firstKey();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2034, new Class<?>[]{Method1.StockPrice.class}, CASES);
    }

    private static final String CASES = "{\"id\":2034,\"name\":\"StockPrice\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"StockPrice\",\"update\",\"update\",\"current\",\"maximum\",\"update\",\"maximum\",\"update\",\"minimum\"],[[],[1,10],[2,5],[],[],[1,3],[],[4,2],[]]],\"expected\":[null,null,null,5,10,null,5,null,2]}]}";
}
