// LeetCode 681 · 最近时刻 / Next Closest Time · Medium
// 配套笔记  ../LT_0681_回溯_最近时刻.md
// 手算样例 1（参数列表 → 参考结果）  ["19:34"] → "19:39"
// 自测  从 23:59 出发，为什么可以返回 22:22？如果输入 11:11，下一次合法时刻相隔多久？
// 10_回溯 / 03_构造枚举与剪枝 · 全局 #1684
// https://leetcode.cn/problems/next-closest-time/
// 按位进位与有序查找、逐分钟枚举并检查可用数字
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/681.%20Next%20Closest%20Time
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/next-closest-time.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 按位进位与有序查找
// 从分钟个位开始向左尝试进位。在当前位找出严格更大且不超过上限的最小可用数字，一旦找到即可返回。
// 如果找不到，就把该位重置为最小可用数字，继续尝试高一位。保留的高位越多，时间增量就越小。四位都无法增大时，结果落在次日。
// upper_bound 返回首个严格更大的数字所在的位置。分钟十位最多为 5，小时十位为 2 时，小时个位最多为 3。
// 时间 O(1)，辅助空间 O(1)。最多处理四个数位。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/681.%20Next%20Closest%20Time
namespace method1 {
class Solution {
 public:
  string nextClosestTime(string time) {
    const set<char> digitsSet{time[0], time[1], time[3], time[4]};
    string ans = time;

    ans[4] = nextClosest(digitsSet, ans[4], '9');
    if (time[4] < ans[4])
      return ans;

    ans[3] = nextClosest(digitsSet, ans[3], '5');
    if (time[3] < ans[3])
      return ans;

    // 小时十位为 2 时，小时个位最多取 3，避免构造出 24 点。
    ans[1] = nextClosest(digitsSet, ans[1], ans[0] == '2' ? '3' : '9');
    if (time[1] < ans[1])
      return ans;

    ans[0] = nextClosest(digitsSet, ans[0], '2');
    return ans;
  }

 private:
  char nextClosest(const set<char>& digitsSet, char digit, char limit) {
    // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
    auto it = digitsSet.upper_bound(digit);
    return it == digitsSet.end() || *it > limit ? *digitsSet.begin() : *it;
  }
};
}

// 解法 2 · 逐分钟枚举并检查可用数字
// 从下一分钟开始检查，每次对 1440 取模以处理跨天。第一个四位数字都可用的时刻就是答案。即使只有一个数字可用，次日同一时刻也必定满足条件。
// 按 600、60、10、1 分钟依次拆出四位，用 time.find 逐一检查数字是否出现过。
// 时间 O(1)，辅助空间 O(1)。最多检查 1440 个时刻。
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/next-closest-time.cpp
namespace method2 {
// Time:  O(1)
// Space: O(1)

class Solution {
public:
    string nextClosestTime(string time) {
        static const vector<int> mins = { 600, 60, 10, 1 };
        auto npos = time.find(':');
        auto curr = stoi(time.substr(0, npos)) * 60 +
                    stoi(time.substr(npos + 1));
        string result = "0000";
        for (int i = 1, d = 0; i <= 1440 && d < 4; ++i) {
            int m = (curr + i) % 1440;
            for (d = 0; d < 4; ++d) {
                result[d] = '0' + m / mins[d]; m %= mins[d];
                if (time.find(result[d]) == string::npos) {
                    break;
                }
            }
        }
        return result.substr(0, 2) + ':' + result.substr(2, 2);
    }
};
}

using Solution = method1::Solution;
