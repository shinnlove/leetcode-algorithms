package com.shinnlove.springall.algorithm.leetcode.design_14.stream;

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
 * LeetCode 359 · 日志速率限制器 / Logger Rate Limiter · Easy
 * 14_数据结构设计 / 03_数据流与限流 · 全局 #344
 * https://leetcode.cn/problems/logger-rate-limiter/
 * 哈希表、Map (unrealistic)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0359.Logger%20Rate%20Limiter/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/359.%20Logger%20Rate%20Limiter
 */
public class LT0359LoggerRateLimiter {
    /**
     * 解法 1 · 哈希表
     * 同一消息 $10$ 秒内只打印一次，时间戳单调不减。每次扫描历史记录过慢。 哈希表记下该消息下次可打印的时间。当前时间尚未到达则拒绝；否则把下次时间设为 $t+10$ 并允许打印。 我们用一个哈希表 $ts$ 来存储每个消息的下一个可打印时间戳。在调用 `shouldPrintMessage` 方法时，我们检查当前时间戳是否大于等于消息的下一个可打印时间戳，若是则更新该消息的下一个可打印时间戳为当前时间戳加 10，并返回 `true`，否则返回 `false`。
     * 时间复杂度 O(1)，空间复杂度 O(m)。其中 m 是不同消息的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0359.Logger%20Rate%20Limiter/README.md
     */
    public static class Method1 {
        public static class Logger {
            private Map<String, Integer> ts = new HashMap<>();

            public Logger() {
            }

            public boolean shouldPrintMessage(int timestamp, String message) {
                int t = ts.getOrDefault(message, 0);
                if (timestamp < t) {
                    return false;
                }
                ts.put(message, timestamp + 10);
                return true;
            }
        }
    }

    /**
     * 解法 2 · Map (unrealistic)
     * 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 时间 Constructor: O(1) shouldPrintMessage(timestamp: int, message: str): O(1)，空间 O(／shouldPrintMessage()／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/359.%20Logger%20Rate%20Limiter
     */
    public static class Method2 {
        public static class Logger {
          public boolean shouldPrintMessage(int timestamp, String message) {
            // Remove the messages that are 10 seconds from the current timestamp.
            while (!messageQueue.isEmpty()) {
              Pair<Integer, String> head = messageQueue.peekFirst();
              if (timestamp - head.getKey() < 10)
                break;
              messageQueue.pollFirst();
              messageSet.remove(head.getValue());
            }

            if (messageSet.contains(message))
              return false;

            messageQueue.offerLast(new Pair<>(timestamp, message));
            messageSet.add(message);
            return true;
          }

          // [(timestamp, message)]
          private Deque<Pair<Integer, String>> messageQueue = new ArrayDeque<>();
          private Set<String> messageSet = new HashSet<>();
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(359, new Class<?>[]{Method1.Logger.class, Method2.Logger.class}, CASES);
    }

    private static final String CASES = "{\"id\":359,\"name\":\"Logger\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"Logger\",\"shouldPrintMessage\",\"shouldPrintMessage\",\"shouldPrintMessage\",\"shouldPrintMessage\",\"shouldPrintMessage\",\"shouldPrintMessage\"],[[],[1,\"foo\"],[2,\"bar\"],[3,\"foo\"],[8,\"bar\"],[10,\"foo\"],[11,\"foo\"]]],\"expected\":[null,true,true,false,false,false,true]}]}";
}
