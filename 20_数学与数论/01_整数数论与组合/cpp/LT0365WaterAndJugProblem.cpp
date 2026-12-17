// LeetCode 365 · 水壶问题 / Water and Jug Problem · Medium
// 20_数学与数论 / 01_整数数论与组合 · 全局 #710
// https://leetcode.cn/problems/water-and-jug-problem/
// DFS、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0365.Water%20and%20Jug%20Problem/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/365.%20Water%20and%20Jug%20Problem
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 两壶容量 $x,y$，问能否得到总量 $z$。贝祖定理给出 $z$ 为 $\gcd$ 的倍数即可，也可用状态搜索验证。状态数为 $O(xy)$，容量不大时可行。 $dfs(i,j)$ 表示两壶当前水量。已访问则失败；某一壶或总和为 $z$ 则成功。否则尝试加满、倒空、相互倾倒。从 $(0,0)$ 出发。 我们不妨记 $jug1Capacity$ 为 $x$, $jug2Capacity$ 为 $y$, $targetCapacity$ 为 $z$。 接下来，我们设计一个函数 $dfs(i, j)$，表示当前 $jug1$ 中有 $i$ 升水， $jug2$ 中有 $j$ 升水，是否可以得到 $z$ 升水。 函数 $dfs(i, j)$ 的执行过程如下： - 如果 $(i, j)$ 已经被访问过，返回 $false$。 - 如果 $i = z$ 或者 $j = z$ 或者 $i + j = z$，返回 $true$。
// 时间复杂度 O(x + y)，空间复杂度 O(x + y)。其中 x 和 y 分别为 jug1Capacity 和 jug2Capacity。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0365.Water%20and%20Jug%20Problem/README.md
namespace method1 {
class Solution {
public:
    bool canMeasureWater(int x, int y, int z) {
        using pii = pair<int, int>;
        stack<pii> stk;
        stk.emplace(0, 0);
        auto hash_function = [](const pii& o) { return hash<int>()(o.first) ^ hash<int>()(o.second); };
        unordered_set<pii, decltype(hash_function)> vis(0, hash_function);
        while (stk.size()) {
            auto st = stk.top();
            stk.pop();
            if (vis.count(st)) {
                continue;
            }
            vis.emplace(st);
            auto [i, j] = st;
            if (i == z || j == z || i + j == z) {
                return true;
            }
            stk.emplace(x, j);
            stk.emplace(i, y);
            stk.emplace(0, j);
            stk.emplace(i, 0);
            int a = min(i, y - j);
            int b = min(j, x - i);
            stk.emplace(i - a, j + a);
            stk.emplace(i + b, j - b);
        }
        return false;
    }
};
}

// 解法 2 · 逐项维护状态
// 完整实现位于本题的 C++ 文件。返回处 `return targetCapacity == 0 ||` 给出了这一版最终取值的位置。
// 时间 O(1)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/365.%20Water%20and%20Jug%20Problem
namespace method2 {
class Solution {
 public:
  bool canMeasureWater(int jug1Capacity, int jug2Capacity, int targetCapacity) {
    return targetCapacity == 0 ||
           jug1Capacity + jug2Capacity >= targetCapacity &&
               targetCapacity % __gcd(jug1Capacity, jug2Capacity) == 0;
  }
};
}

// 解法 3 · 递归调用实现
// 代码使用递归调用。与首解相比，省去哈希集合、数位或集合异或、显式栈。 完整实现位于本题的 C++ 文件。返回处 `return a` 给出了这一版最终取值的位置。
// 时间 O(logn), n is the max of (x, y)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/water-and-jug-problem.cpp
namespace method3 {
// Time:  O(logn), n is the max of (x, y)
// Space: O(1)

// Bézout's identity (also called Bézout's lemma) 
class Solution {
public:
    bool canMeasureWater(int x, int y, int z) {
        return z == 0 || (z <= x + y && z % gcd(x, y) == 0);
    }
    
private:
    int gcd(int a, int b) {
        while (b != 0) {
            int tmp = b;
            b = a % b;
            a = tmp;
        }
        return a;
    }
};
}

using Solution = method1::Solution;
