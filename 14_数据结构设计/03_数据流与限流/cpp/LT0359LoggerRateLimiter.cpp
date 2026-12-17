// LeetCode 359 · 日志速率限制器 / Logger Rate Limiter · Easy
// 配套笔记  ../LT_0359_数据结构设计_日志速率限制器.md
// 每条日志保存下一次可打印时间。
// 自测  让两个操作紧邻边界发生，检查旧记录何时失效，以及重复调用会不会累计两次。
// 14_数据结构设计 / 03_数据流与限流 · 全局 #344
// https://leetcode.cn/problems/logger-rate-limiter/
// 哈希表、Map (unrealistic)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0359.Logger%20Rate%20Limiter/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/359.%20Logger%20Rate%20Limiter
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 同一消息 $10$ 秒内只打印一次，时间戳单调不减。每次扫描历史记录过慢。 哈希表记下该消息下次可打印的时间。当前时间尚未到达则拒绝；否则把下次时间设为 $t+10$ 并允许打印。 我们用一个哈希表 $ts$ 来存储每个消息的下一个可打印时间戳。在调用 `shouldPrintMessage` 方法时，我们检查当前时间戳是否大于等于消息的下一个可打印时间戳，若是则更新该消息的下一个可打印时间戳为当前时间戳加 10，并返回 `true`，否则返回 `false`。
// 时间复杂度 O(1)，空间复杂度 O(m)。其中 m 是不同消息的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0359.Logger%20Rate%20Limiter/README.md
namespace method1 {
class Logger {
public:
    Logger() {
    }

    bool shouldPrintMessage(int timestamp, string message) {
        if (ts.contains(message) && ts[message] > timestamp) {
            return false;
        }
        ts[message] = timestamp + 10;
        return true;
    }

private:
    unordered_map<string, int> ts;
};

/**
 * Your Logger object will be instantiated and called as such:
 * Logger* obj = new Logger();
 * bool param_1 = obj->shouldPrintMessage(timestamp,message);
 */
}

// 解法 2 · Map (unrealistic)
// 时间 Constructor: O(1) shouldPrintMessage(timestamp: int, message: str): O(1)，空间 O(／shouldPrintMessage()／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/359.%20Logger%20Rate%20Limiter
namespace method2 {
class Logger {
 public:
  bool shouldPrintMessage(int timestamp, string message) {
    // Remove the messages that are 10 seconds from the current timestamp.
    while (!messageQueue.empty()) {
      const auto [headTimestamp, headMessage] = messageQueue.front();
      if (timestamp < headTimestamp + 10)
        break;
      messageQueue.pop_front();
      messageSet.erase(headMessage);
    }

    if (messageSet.contains(message))
      return false;

    messageQueue.emplace_back(timestamp, message);
    messageSet.insert(message);
    return true;
  }

 private:
  // [(timestamp, message)]
  deque<pair<int, string>> messageQueue;
  unordered_set<string> messageSet;
};
}

using Logger = method1::Logger;
