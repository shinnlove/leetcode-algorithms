// LeetCode 853 · 车队 / Car Fleet · Medium
// 06_栈与队列 / 02_单调栈与队列 · 全局 #495
// https://leetcode.cn/problems/car-fleet/
// 排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0853.Car%20Fleet/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 靠近终点的车不能被后方超越，后方若更早到达则会追上并成同一车队。 $n≤ 10^5$，模拟超车过程过慢。 按位置从近到远看到达时间：若当前车用时大于前方车队用时，则自成一队并更新车队时间；否则并入前方。车队数即答案。 我们将车辆按照位置降序排序，这样我们只需要比较相邻两辆车的到达时间即可。 我们初始化一个变量 $pre$ 表示上一辆车到达终点的时间，如果当前车辆到达终点的时间大于 $pre$，说明当前车辆无法追上前面的车辆，因此需要另外开一个车队，否则当前车辆会与前面的车辆组成一个车队。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是车辆的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0853.Car%20Fleet/README.md
namespace method1 {
class Solution {
public:
    int carFleet(int target, vector<int>& position, vector<int>& speed) {
        int n = position.size();
        vector<int> idx(n);
        iota(idx.begin(), idx.end(), 0);
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(idx.begin(), idx.end(), [&](int i, int j) {
            return position[i] > position[j];
        });
        int ans = 0;
        double pre = 0;
        for (int i : idx) {
            double t = 1.0 * (target - position[i]) / speed[i];
            if (t > pre) {
                ++ans;
                pre = t;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 栈
// Cars that start closer to the target are processed first. For each car, we compute the time it will take to reach the target. If a car behind reaches the target no faster than the car in front, it will eventually catch up and join the same fleet. So we only keep the car’s time if it forms a new fleet; otherwise, it merges with the previous one. Using a stack helps us easily compare each car’s time with the fleet ahead of it.
// 时间: O(n log n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/car-fleet.md
namespace method2 {
class Solution {
public:
    int carFleet(int target, vector<int>& position, vector<int>& speed) {
        vector<pair<int, int>> pair;
        for (int i = 0; i < position.size(); i++) {
            pair.push_back({position[i], speed[i]});
        }
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(pair.rbegin(), pair.rend());
        vector<double> stack;
        for (auto& p : pair) {
            stack.push_back((double)(target - p.first) / p.second);
            if (stack.size() >= 2 &&
                stack.back() <= stack[stack.size() - 2])
            {
                stack.pop_back();
            }
        }
        return stack.size();
    }
};
}

using Solution = method1::Solution;
