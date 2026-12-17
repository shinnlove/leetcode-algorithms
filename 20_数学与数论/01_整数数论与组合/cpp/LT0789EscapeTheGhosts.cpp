// LeetCode 789 · 逃脱阻碍者 / Escape The Ghosts · Medium
// 配套笔记  ../LT_0789_数学与数论_逃脱阻碍者.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,0],[0,3]],[0,1]] → true
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #2000
// https://leetcode.cn/problems/escape-the-ghosts/
// 曼哈顿距离
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0789.Escape%20The%20Ghosts/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 曼哈顿距离
// 你与鬼魂同时移动，问能否先到终点且不被抓。若某鬼到终点的曼哈顿距离不大于你的，它可以在终点或途中拦截。 因此只需你到终点的距离严格小于每一个鬼到终点的距离。你从原点出发。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为阻碍者的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0789.Escape%20The%20Ghosts/README.md
namespace method1 {
class Solution {
public:
    bool escapeGhosts(vector<vector<int>>& ghosts, vector<int>& target) {
        int tx = target[0], ty = target[1];
        for (auto& g : ghosts) {
            int x = g[0], y = g[1];
            if (abs(tx - x) + abs(ty - y) <= abs(tx) + abs(ty)) {
                return false;
            }
        }
        return true;
    }
};
}

// 解法 2 · 位运算
// 我看到这个题考的是math就不想做了。。参考了[书影博客][2]的做法。直接考虑曼哈顿距离即可。 可以这么考虑，在地图上有很多鬼魂都往target上走，只要有鬼魂提前到了target，然后它就在那里等着你就好了！ 所以，解题方法是你到target的距离比任何鬼魂到target的距离都小～～
// 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/700-799/789.%20Escape%20The%20Ghosts%20%E9%80%83%E8%84%B1%E9%98%BB%E7%A2%8D%E8%80%85.md
namespace method2 {
class Solution {
public:
    bool escapeGhosts(vector<vector<int>>& ghosts, vector<int>& target) {
        int time = distance({0, 0}, target);
        for (auto g : ghosts) {
            if (distance(g, target) <= time)
                return false;
        }
        return true;
    }
private:
    int distance(vector<int> source, vector<int>& target) {
        return abs(target[0] - source[0]) + abs(target[1] - source[1]);
    }
};
}

using Solution = method1::Solution;
