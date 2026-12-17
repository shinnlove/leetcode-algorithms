// LeetCode 362 · 敲击计数器 / Design Hit Counter · Medium
// 配套笔记  ../LT_0362_数据结构设计_敲击计数器.md
// 统计最近固定时间段内访问次数。
// 自测  让两个操作紧邻边界发生，检查旧记录何时失效，以及重复调用会不会累计两次。
// 14_数据结构设计 / 03_数据流与限流 · 全局 #404
// https://leetcode.cn/problems/design-hit-counter/
// 二分查找、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0362.Design%20Hit%20Counter/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/362.%20Design%20Hit%20Counter
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找
// 统计最近 $300$ 秒的点击。时间戳递增。队列弹出过期击亦可，数组加二分更短。 `hit` 追加时间戳；`getHits` 二分第一个 $≥ timestamp-299$ 的位置，长度为右段元素个数。 由于 $timestamp$ 是单调递增的，我们可以使用一个数组 `ts` 来存储所有的 $timestamp$，然后在 `getHits` 方法中使用二分查找找到第一个大于等于 `timestamp - 300 + 1` 的位置，然后返回 `ts` 的长度减去这个位置即可。
// 时间复杂度方面， hit 方法的时间复杂度为 O(1)， getHits 方法的时间复杂度为 O(log n)。其中 n 为 ts 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0362.Design%20Hit%20Counter/README.md
namespace method1 {
class HitCounter {
public:
    HitCounter() {
    }

    void hit(int timestamp) {
        ts.push_back(timestamp);
    }

    int getHits(int timestamp) {
        // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return ts.end() - lower_bound(ts.begin(), ts.end(), timestamp - 300 + 1);
    }

private:
    vector<int> ts;
};

/**
 * Your HitCounter object will be instantiated and called as such:
 * HitCounter* obj = new HitCounter();
 * obj->hit(timestamp);
 * int param_2 = obj->getHits(timestamp);
 */
}

// 解法 2 · 逐项维护状态
// 时间 Constructor: O(1) hit(timestamp: int): O(1) getHits(timestamp: int): O(1)，空间 O(300) = O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/362.%20Design%20Hit%20Counter
namespace method2 {
class HitCounter {
 public:
  void hit(int timestamp) {
    const int i = timestamp % 300;
    if (timestamps[i] == timestamp) {
      ++hits[i];
    } else {
      timestamps[i] = timestamp;
      hits[i] = 1;  // Reset the hit count to 1.
    }
  }

  int getHits(int timestamp) {
    int countHits = 0;
    for (int i = 0; i < 300; ++i)
      if (timestamp - timestamps[i] < 300)
        countHits += hits[i];
    return countHits;
  }

 private:
  vector<int> timestamps = vector<int>(300);
  vector<int> hits = vector<int>(300);
};
}

using HitCounter = method1::HitCounter;
