// LeetCode 1184 · 公交站间的距离 / Distance Between Bus Stops · Easy
// 配套笔记  ../LT_1184_数组与哈希_公交站间的距离.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4],0,1] → 1
// 自测  在第一次覆盖原数组之前，找出尚未读取的区间。检查覆盖后的旧值是否仍有用途。
// 01_数组与哈希 / 02_数组原地处理 · 全局 #1019
// https://leetcode.cn/problems/distance-between-bus-stops/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1184.Distance%20Between%20Bus%20Stops/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 车站成环，两点间只有顺时针与逆时针两条弧。累加总长 $s$，再沿一侧从 $start$ 走到 $destination$ 得 $t$，另一侧为 $s-t$，取较小者。不必建图。 我们可以先统计出公交车的总行驶距离 $s$，然后模拟公交车的行驶过程，从出发点开始，每次向右移动一站，直到到达目的地为止，记录下这个过程中的行驶距离 $t$，最后返回 $t$ 和 $s - t$ 中的最小值即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 distance 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1184.Distance%20Between%20Bus%20Stops/README.md
namespace method1 {
class Solution {
public:
    int distanceBetweenBusStops(vector<int>& distance, int start, int destination) {
        int s = accumulate(distance.begin(), distance.end(), 0);
        int t = 0, n = distance.size();
        while (start != destination) {
            t += distance[start];
            start = (start + 1) % n;
        }
        return min(t, s - t);
    }
};
}

// 解法 2 · 逐项维护状态
// 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1184.%20Distance%20Between%20Bus%20Stops
namespace method2 {
class Solution {
 public:
  int distanceBetweenBusStops(vector<int>& distance, int start,
                              int destination) {
    int clockwise = 0;
    int counterclockwise = 0;

    // 边界自测  令 start 恰好等于 destination，不会进入这一分支。若改变比较符号，最小反例是什么？
    if (start > destination)
      swap(start, destination);

    for (int i = 0; i < distance.size(); ++i) {
      if (i >= start && i < destination)
        clockwise += distance[i];
      else
        counterclockwise += distance[i];
    }

    return min(clockwise, counterclockwise);
  }
};
}

using Solution = method1::Solution;
