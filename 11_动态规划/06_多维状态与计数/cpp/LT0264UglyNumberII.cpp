// LeetCode 264 · 丑数 II / Ugly Number II · Medium
// 配套笔记  ../LT_0264_动态规划_丑数_II.md
// 手算样例 1（参数列表 → 参考结果）  [10] → 12
// 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
// 11_动态规划 / 06_多维状态与计数 · 全局 #662
// https://leetcode.cn/problems/ugly-number-ii/
// 优先队列（最小堆）、动态规划、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0264.Ugly%20Number%20II/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/264.%20Ugly%20Number%20II
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 优先队列（最小堆）
// 从小到大枚举并试除判定丑数，在第 $n$ 项较大时浪费大量非丑数。丑数只由已有丑数乘 $2,3,5$ 得到。 最小堆弹出当前最小丑数，再把其乘积入堆，哈希去重，弹出 $n$ 次即第 $n$ 个。 初始时，将第一个丑数 $1$ 加入堆。每次取出堆顶元素 $x$，由于 $2x$, $3x$, $5x$ 也是丑数，因此将它们加入堆中。为了避免重复元素，可以用哈希表 $vis$ 去重。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0264.Ugly%20Number%20II/README.md
namespace method1 {
class Solution {
public:
    int nthUglyNumber(int n) {
        // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<long, vector<long>, greater<long>> q;
        q.push(1l);
        unordered_set<long> vis{{1l}};
        long ans = 1;
        vector<int> f = {2, 3, 5};
        while (n--) {
            ans = q.top();
            q.pop();
            for (int& v : f) {
                long nxt = ans * v;
                if (!vis.count(nxt)) {
                    vis.insert(nxt);
                    q.push(nxt);
                }
            }
        }
        return (int) ans;
    }
};
}

// 解法 2 · 动态规划
// 堆与去重集合占用额外空间且带对数。用三个指针指向下一个应乘 $2,3,5$ 的丑数，每次取三者最小写入 $dp$，相等的指针一并前进以免重复。 定义数组 $dp$，其中 $dp[i-1]$ 表示第 $i$ 个丑数，那么第 $n$ 个丑数就是 $dp[n - 1]$。最小的丑数是 $1$，所以 $dp[0]=1$。 定义 $3$ 个指针 $p_2$, $p_3$ 和 $p_5$，表示下一个丑数是当前指针指向的丑数乘以对应的质因数。初始时，三个指针的值都指向 $0$。 当 $i$ 在 $[1,2..n-1]$ 范围内，我们更新 $dp[i]=min(dp[p_2] × 2, dp[p_3] × 3, dp[p_5] × 5)$，然后分别比较 $dp[i]$ 与 $dp[p_2] × 2$, $dp[p_3] × 3$, $dp[p_5] × 5$ 是否相等，若是，则对应的指针加 $1$。 最后返回 $dp[n - 1]$ 即可。
// 时间复杂度 O(n)，空间复杂度 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0264.Ugly%20Number%20II/README.md
namespace method2 {
class Solution {
public:
    int nthUglyNumber(int n) {
        // 1. 分开记录 dp 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<int> dp(n);
        dp[0] = 1;
        int p2 = 0, p3 = 0, p5 = 0;
        for (int i = 1; i < n; ++i) {
            int next2 = dp[p2] * 2, next3 = dp[p3] * 3, next5 = dp[p5] * 5;
            // 2. 写入 dp[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            dp[i] = min(next2, min(next3, next5));
            if (dp[i] == next2) ++p2;
            if (dp[i] == next3) ++p3;
            if (dp[i] == next5) ++p5;
        }
        // 3. 需要交出的状态是 dp[n - 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return dp[n - 1];
    }
};
}

// 解法 3 · 状态递推
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/264.%20Ugly%20Number%20II
namespace method3 {
class Solution {
 public:
  int nthUglyNumber(int n) {
    vector<int> uglyNums{1};
    int i2 = 0;
    int i3 = 0;
    int i5 = 0;

    // 边界自测  令 uglyNums.size() 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
    while (uglyNums.size() < n) {
      const int next2 = uglyNums[i2] * 2;
      const int next3 = uglyNums[i3] * 3;
      const int next5 = uglyNums[i5] * 5;
      const int next = min({next2, next3, next5});
      if (next == next2)
        ++i2;
      if (next == next3)
        ++i3;
      if (next == next5)
        ++i5;
      uglyNums.push_back(next);
    }

    return uglyNums.back();
  }
};
}

using Solution = method1::Solution;
