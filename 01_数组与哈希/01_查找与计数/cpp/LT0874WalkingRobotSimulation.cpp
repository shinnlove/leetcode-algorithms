// LeetCode 874 · 模拟行走机器人 / Walking Robot Simulation · Medium
// 配套笔记  ../LT_0874_数组与哈希_模拟行走机器人.md
// 手算样例 1（参数列表 → 参考结果）  [[4,-1,3],[]] → 25
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1591
// https://leetcode.cn/problems/walking-robot-simulation/
// 哈希表 + 模拟、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0874.Walking%20Robot%20Simulation/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/94/b/874.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 模拟
// 机器人按指令转向或前进，障碍物挡住一步则停在原地。指令与障碍均 $≤ 10^4$，逐步模拟即可，但障碍查询必须 $O(1)$。 障碍放入集合，方向用循环数组。前进时每一步先看下一格是否在集合中，更新最远欧氏距离平方。
// 时间复杂度 O(C × n + m)，空间复杂度 O(m)。其中 C 表示每次可以移动的最大步数，而 n 和 m 分别表示数组 commands 和数组 obstacles 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0874.Walking%20Robot%20Simulation/README.md
namespace method1 {
class Solution {
public:
    int robotSim(vector<int>& commands, vector<vector<int>>& obstacles) {
        int dirs[5] = {0, 1, 0, -1, 0};
        auto f = [](int x, int y) {
            return 1LL * x * 200001 + y;
        };
        unordered_set<long long> s;
        for (auto& e : obstacles) {
            s.insert(f(e[0], e[1]));
        }
        int ans = 0, k = 0;
        int x = 0, y = 0;
        for (int c : commands) {
            if (c == -2) {
                k = (k + 3) % 4;
            } else if (c == -1) {
                k = (k + 1) % 4;
            } else {
                while (c--) {
                    int nx = x + dirs[k], ny = y + dirs[k + 1];
                    if (s.count(f(nx, ny))) {
                        break;
                    }
                    x = nx;
                    y = ny;
                    // ans 是滚动维护的历史最大值。新候选 x * x + y * y 不能改进时保留原值。
                    ans = max(ans, x * x + y * y);
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希集合
// 总体思路：模拟机器人行走的过程。一步一步走，如果下一步是障碍物，则停止移动，继续执行下一个命令。 怎么表示机器人移动的方向？ 我们可以用一个向量数组 $$ dirs = [(0, 1), (1, 0), (0, -1), (-1, 0)] $$ 分别表示顺时针的上右下左（北东南西）四个方向。 用一个下标 $k$ 表示当前机器人的方向为 $dirs[k]$，初始 $k=0$，表示初始方向为上。 - 右转：也就是顺时针转 $90^\circ$，把 $k$ 增加一。如果 $k=4$，则绕回到 $dirs$ 数组的最左边，即 $k$ 更新为 $0$。我们可以把 $k$ 统一更新为 $(k+1)\bmod 4$，这样可以兼容 $k=3$ 加一后变成 $0$ 的情况。 - 左转：也就是逆时针转 $90^\circ$，把 $k$ 减少一。如果 $k=0$，则绕回到 $dirs$ 数组的最右边，即 $k$ 更新为 $3$。
// 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/94/b/874.md
namespace method2 {
class Solution {
    static constexpr int DIRS[4][2] = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}}; // 上右下左（顺时针）

public:
    int robotSim(vector<int>& commands, vector<vector<int>>& obstacles) {
        unordered_set<int> obstacle_set;
        obstacle_set.reserve(obstacles.size()); // 预分配空间
        constexpr int OFFSET = 3e4;
        for (auto& p : obstacles) {
            // p 是两个 16 位整数，合并成一个 32 位整数
            obstacle_set.insert((p[0] + OFFSET) << 16 | (p[1] + OFFSET));
        }

        int ans = 0, x = 0, y = 0, k = 0;
        for (int c : commands) {
            if (c == -1) { // 右转
                k = (k + 1) % 4;
            } else if (c == -2) { // 左转
                k = (k + 3) % 4;
            } else { // 直行
                while (c--) {
                    int nx = x + DIRS[k][0];
                    int ny = y + DIRS[k][1];
                    if (obstacle_set.contains((nx + OFFSET) << 16 | (ny + OFFSET))) {
                        break;
                    }
                    x = nx;
                    y = ny;
                }
                // ans 是滚动维护的历史最大值。新候选 x * x + y * y 不能改进时保留原值。
                ans = max(ans, x * x + y * y);
            }
        }
        return ans;
    }
};
}

// 解法 3 · 模拟
// 按照这个操作如实的过一遍就行了，这里边难点是怎么判断障碍物，其实最直接的方法就是一步一步的移动，然后判断是否有障碍物，同时在每个位置都去计算距离的最大值。判断障碍物使用set可以做到线性时间复杂度。 整个算法的时间复杂度是O(MN)，其中M是命令数，N是障碍物数。在题目中估算大概是1亿的样子，没想到这样也能过。 代码如下：
// 整个算法的时间复杂度是O(MN)，其中M是命令数，N是障碍物数。在题目中估算大概是1亿的样子，没想到这样也能过。
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/800-899/874.%20Walking%20Robot%20Simulation%20%E6%A8%A1%E6%8B%9F%E8%A1%8C%E8%B5%B0%E6%9C%BA%E5%99%A8%E4%BA%BA.md
namespace method3 {
class Solution {
public:
    int robotSim(vector<int>& commands, vector<vector<int>>& obstacles) {
        int res = 0;
        int dx[4] = {0, 1, 0, -1};
        int dy[4] = {1, 0, -1, 0};
        set<pair<int, int>> obs;
        for (auto ob : obstacles) {
            obs.insert(make_pair(ob[0], ob[1]));
        }
        int x = 0, y = 0;
        int d = 0;
        for (int command : commands) {
            if (command == -1) {
                d = (d + 1) % 4;
            } else if (command == -2) {
                d = (d + 3) % 4;
            } else {
                while (command--){
                    int nx = x + dx[d];
                    int ny = y + dy[d];
                    if (obs.find(make_pair(nx, ny)) != obs.end()){
                        break;
                    }
                    x = nx;
                    y = ny;
                    // res 是滚动维护的历史最大值。新候选 x * x + y * y 不能改进时保留原值。
                    res = max(res, x * x + y * y);
                }
            }
        }
        return res;
    }
};
}

using Solution = method1::Solution;
