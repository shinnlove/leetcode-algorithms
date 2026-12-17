// LeetCode 2446 · 判断两个事件是否存在冲突 / Determine if Two Events Have Conflict · Easy
// 配套笔记  ../LT_2446_字符串专项_判断两个事件是否存在冲突.md
// 手算样例 1（参数列表 → 参考结果）  [["01:15","02:00"],["02:00","03:00"]] → true
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1920
// https://leetcode.cn/problems/determine-if-two-events-have-conflict/
// 字符串比较
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2446.Determine%20if%20Two%20Events%20Have%20Conflict/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 字符串比较
// 时间格式 $HH:MM$ 可直接按字符串比较。两区间无交当且仅当其一完全在另一之左，即 $event1[0]>event2[1]$ 或 $event1[1]<event2[0]$。取反即为冲突。
// 时间复杂度 O(1)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2446.Determine%20if%20Two%20Events%20Have%20Conflict/README.md
namespace method1 {
class Solution {
public:
    bool haveConflict(vector<string>& event1, vector<string>& event2) {
        return !(event1[0] > event2[1] || event1[1] < event2[0]);
    }
};
}

using Solution = method1::Solution;
