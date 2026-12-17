// LeetCode 489 · 扫地机器人 / Robot Room Cleaner · Hard
// 配套笔记  ../LT_0489_回溯_扫地机器人.md
// 地图不可见，DFS 返回时要恢复机器人位置与朝向。
// 手算样例 2（参数列表 → 参考结果）  [[[1]],0,0] → {"unparsed":"Robot cleaned all rooms."}
// 自测  沿一个必然失败的分支走到返回处。下一个兄弟分支不应继承上一个分支的临时选择。
// 10_回溯 / 02_约束搜索与剪枝 · 全局 #486
// https://leetcode.cn/problems/robot-room-cleaner/
// DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0489.Robot%20Room%20Cleaner/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 以 dfs(x, y, nd) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 房间地图未知，只能通过机器人接口移动、转向与清扫。不能随机走，否则无法保证覆盖且难以回到起点。 把起点当作 $(0,0)$，DFS 四个方向：未访问且 $move$ 成功则走进去递归；四个方向试完后原地掉头走回父格，再转回原来朝向。 访问集合按相对坐标去重。回溯必须先转 $180^\circ$ 再 $move$，否则朝向与坐标会和递归栈不一致。 我们不妨假设机器人的初始位置为 $(0, 0)$，方向为 $d=0$。我们将初始位置进行打扫，并标记为已访问。然后，我们依次选择上、右、下、左四个方向进行探索，每次探索前都先判断是否已经访问过，如果没有访问过，我们就朝着该方向前进一步，然后递归探索。如果已经访问过，我们就顺时针旋转 $90^\circ$，然后继续探索下一个方向。当我们探索完所有的方向后，我们需要回到上一个位置，这时我们只需要顺时针旋转 $180^\circ$，然后前进一步，再顺时针旋转 $180^\circ$ 即可。
// 时间复杂度 O(4^{n-m})，空间复杂度 O(n-m)。其中 n 和 m 分别是房间的数量以及障碍物的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0489.Robot%20Room%20Cleaner/README.md
namespace method1 {
/**
 * // This is the robot's control interface.
 * // You should not implement it, or speculate about its implementation
 * class Robot {
 *   public:
 *     // Returns true if the cell in front is open and robot moves into the cell.
 *     // Returns false if the cell in front is blocked and robot stays in the current cell.
 *     bool move();
 *
 *     // Robot will stay in the same cell after calling turnLeft/turnRight.
 *     // Each turn will be 90 degrees.
 *     void turnLeft();
 *     void turnRight();
 *
 *     // Clean the current cell.
 *     void clean();
 * };
 */

class Solution {
public:
    void cleanRoom(Robot& robot) {
        // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        int dirs[5] = {-1, 0, 1, 0, -1};
        set<pair<int, int>> vis;
        function<void(int, int, int)> dfs = [&](int i, int j, int d) {
            robot.clean();
            vis.insert({i, j});
            for (int k = 0; k < 4; ++k) {
                int nd = (d + k) % 4;
                int x = i + dirs[nd], y = j + dirs[nd + 1];
                if (!vis.count({x, y}) && robot.move()) {
                    dfs(x, y, nd);
                    robot.turnRight();
                    robot.turnRight();
                    robot.move();
                    robot.turnRight();
                    robot.turnRight();
                }
                robot.turnRight();
            }
        };
        dfs(0, 0, 0);
    }
};
}

// 解法 2 · 深度优先搜索、哈希集合
// 时间 O(n), n is the number of cells，辅助 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/robot-room-cleaner.cpp
namespace method2 {
// Time:  O(n), n is the number of cells
// Space: O(n)

/**
 * // This is the robot's control interface.
 * // You should not implement it, or speculate about its implementation
 * class Robot {
 *   public:
 *     // Returns true if the cell in front is open and robot moves into the cell.
 *     // Returns false if the cell in front is blocked and robot stays in the current cell.
 *     bool move();
 *
 *     // Robot will stay in the same cell after calling turnLeft/turnRight.
 *     // Each turn will be 90 degrees.
 *     void turnLeft();
 *     void turnRight();
 *
 *     // Clean the current cell.
 *     void clean();
 * };
 */
class Solution {
public:
    template <typename T>
    struct PairHash {
        size_t operator()(const pair<T, T>& p) const {
            size_t seed = 0;
            seed ^= std::hash<T>{}(p.first)  + 0x9e3779b9 + (seed<<6) + (seed>>2);
            seed ^= std::hash<T>{}(p.second) + 0x9e3779b9 + (seed<<6) + (seed>>2);
            return seed;
        }
    };

    void cleanRoom(Robot& robot) {
        unordered_set<pair<int, int>, PairHash<int>> lookup;
        dfs({0, 0}, robot, 0, &lookup);
    }
    
private:
    void dfs(const pair<int, int>& pos, Robot& robot, int dir,
             unordered_set<pair<int, int>, PairHash<int>> *lookup) {
        // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        static const vector<pair<int, int>> directions{{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        
        robot.clean();
        for (int i = 0; i < directions.size(); ++i, dir = (dir + 1) % directions.size(), robot.turnRight()) {
            const auto& new_pos = pair(pos.first + directions[dir].first,
                                       pos.second + directions[dir].second);
            if (lookup->count(new_pos)) {
                continue;
            }
            lookup->emplace(new_pos);
            if (!robot.move()) {
                continue;
            }
            dfs(new_pos, robot, dir, lookup);
            goBack(robot);
        }
    }

    void goBack(Robot& robot) {
        robot.turnLeft();
        robot.turnLeft();
        robot.move();
        robot.turnRight();
        robot.turnRight();
    }
};
}

using Solution = method1::Solution;
