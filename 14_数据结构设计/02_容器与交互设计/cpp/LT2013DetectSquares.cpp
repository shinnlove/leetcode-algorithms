// LeetCode 2013 · 检测正方形 / Detect Squares · Medium
// 配套笔记  ../LT_2013_数据结构设计_检测正方形.md
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #712
// https://leetcode.cn/problems/detect-squares/
// 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2013.Detect%20Squares/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 总调用 $≤ 5000$，坐标在 $[0,1000]$。每次 $count$ 若枚举全部三点组合，最坏偏慢且实现繁琐。轴对齐正方形由一条水平边唯一确定另外两点。 用 $cnt[x][y]$ 记录重点。对查询 $(x_1,y_1)$，枚举已有横坐标 $x_2 \ne x_1$，边长 $d=x_2-x_1$，则上下两个正方形的另外两点坐标随之确定。 方案数为对应三个位置计数的乘积。 $add$ 为 $O(1)$， $count$ 对横坐标线性。 我们可以用一个哈希表 $cnt$ 维护所有点的信息，其中 $cnt[x][y]$ 表示点 $(x, y)$ 的个数。 当调用 $add(x, y)$ 方法时，我们将 $cnt[x][y]$ 的值加 $1$。 当调用 $count(x_1, y_1)$ 方法时，我们需要获取另外的三个点，构成一个轴对齐正方形。
// 时间复杂度方面，调用 add(x, y) 方法的时间复杂度为 O(1)，调用 count(x_1, y_1) 方法的时间复杂度为 O(n)；空间复杂度为 O(n)。其中 n 为数据流中的点的个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2013.Detect%20Squares/README.md
namespace method1 {
class DetectSquares {
public:
    DetectSquares() {
    }

    void add(vector<int> point) {
        int x = point[0], y = point[1];
        ++cnt[x][y];
    }

    int count(vector<int> point) {
        int x1 = point[0], y1 = point[1];
        if (!cnt.count(x1)) {
            return 0;
        }
        int ans = 0;
        for (auto& [x2, cnt2] : cnt) {
            if (x2 != x1) {
                int d = x2 - x1;
                auto& cnt1 = cnt[x1];
                ans += cnt2[y1] * cnt1[y1 + d] * cnt2[y1 + d];
                ans += cnt2[y1] * cnt1[y1 - d] * cnt2[y1 - d];
            }
        }
        return ans;
    }

private:
    unordered_map<int, unordered_map<int, int>> cnt;
};

/**
 * Your DetectSquares object will be instantiated and called as such:
 * DetectSquares* obj = new DetectSquares();
 * obj->add(point);
 * int param_2 = obj->count(point);
 */
}

using DetectSquares = method1::DetectSquares;
