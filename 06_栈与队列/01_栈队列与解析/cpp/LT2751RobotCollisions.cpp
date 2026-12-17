// LeetCode 2751 · 机器人碰撞 / Robot Collisions · Hard
// 配套笔记  ../LT_2751_栈与队列_机器人碰撞.md
// 手算样例 1（参数列表 → 参考结果）  [[5,4,3,2,1],[2,17,9,15,10],"RRRRR"] → [2,17,9,15,10]
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #1480
// https://leetcode.cn/problems/robot-collisions/
// 栈模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2751.Robot%20Collisions/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 栈模拟
// 同一直线上的机器人相向碰撞，健康度较小者消失、较大者减一，相同则同归于尽，求按原顺序剩下的健康度。按时间模拟碰撞需要处理多对相遇，坐标范围大。 按位置排序后，向右者入栈，向左者与栈顶连续对撞，直到自身消失或栈中不再有向右者。存活者按原下标筛出健康度仍为正的项。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是机器人的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2751.Robot%20Collisions/README.md
namespace method1 {
class Solution {
public:
    vector<int> survivedRobotsHealths(vector<int>& positions, vector<int>& healths, string directions) {
        int n = positions.size();
        vector<int> idx(n);
        iota(idx.begin(), idx.end(), 0);

        sort(idx.begin(), idx.end(), [&](int a, int b) {
            return positions[a] < positions[b];
        });

        vector<int> stk;

        for (int i : idx) {
            if (directions[i] == 'R') {
                stk.push_back(i);
                continue;
            }

            while (!stk.empty() && healths[i] > 0) {
                int j = stk.back();

                if (healths[j] > healths[i]) {
                    healths[j]--;
                    healths[i] = 0;
                } else if (healths[j] < healths[i]) {
                    healths[i]--;
                    healths[j] = 0;
                    stk.pop_back();
                } else {
                    healths[i] = healths[j] = 0;
                    stk.pop_back();
                    break;
                }
            }
        }

        vector<int> ans;
        for (int h : healths) {
            // 边界自测  令 h 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (h > 0) {
                ans.push_back(h);
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
