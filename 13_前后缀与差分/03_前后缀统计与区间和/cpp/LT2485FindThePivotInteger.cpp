// LeetCode 2485 · 找出中枢整数 / Find the Pivot Integer · Easy
// 配套笔记  ../LT_2485_前后缀与差分_找出中枢整数.md
// 手算样例 1（参数列表 → 参考结果）  [8] → 6
// 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #767
// https://leetcode.cn/problems/find-the-pivot-integer/
// 枚举、数学
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2485.Find%20the%20Pivot%20Integer/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// $n ≤ 1000$，中枢 $x$ 满足 $1+…+x=x+…+n$。枚举 $x$ 比较两边乘积形式 $(1+x)x$ 与 $(x+n)(n-x+1)$ 即可。 我们可以直接在 $[1,..n]$ 的范围内枚举 $x$，判断以下等式是否成立。若成立，则 $x$ 为中枢整数，直接返回 $x$ 即可。 $$ (1 + x) × x = (x + n) × (n - x + 1) $$
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为给定的正整数 n。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2485.Find%20the%20Pivot%20Integer/README.md
namespace method1 {
class Solution {
public:
    int pivotInteger(int n) {
        for (int x = 1; x <= n; ++x) {
            if ((1 + x) * x == (x + n) * (n - x + 1)) {
                return x;
            }
        }
        return -1;
    }
};
}

// 解法 2 · 数学
// 方法一已线性枚举。等式化简为 $x^2=n(n+1)/2$，故检查该三角形数是否完全平方： $x=⌊\sqrt{y}⌋$ 且 $x^2=y$。常数时间。 我们可以将上述等式进行变形，得到： $$ n × (n + 1) = 2 × x^2 $$ 即： $$ x = \sqrt{\frac{n × (n + 1)}{2}} $$ 如果 $x$ 为整数，则 $x$ 为中枢整数，否则不存在中枢整数。
// 时间复杂度 O(1)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2485.Find%20the%20Pivot%20Integer/README.md
namespace method2 {
class Solution {
public:
    int pivotInteger(int n) {
        int y = n * (n + 1) / 2;
        int x = sqrt(y);
        return x * x == y ? x : -1;
    }
};
}

// 解法 3 · 散列表实现
// - 时间复杂度：$O(1)$。计算平方根有专门的 CPU 指令，可以视作是 $O(1)$ 时间。Python 的 `math.isqrt` 用的牛顿迭代法，这里也视作 $O(1)$。 - 空间复杂度：$O(1)$。 注意到 $\dfrac{n(n+1)}{2}$ 同时也是完全平方数的情况应该是比较少的（见 OEIS A001108）。在本题数据范围下，$n$ 只有 $$ 1,8,49,288 $$ 这四个，对应的答案（见 OEIS A001109）为 $$ 1,6,35,204 $$
// 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/321/a/README.md
namespace method3 {
class Solution {
    const unordered_map<int, int> m{{1, 1}, {8, 6}, {49, 35}, {288, 204}};
public:
    int pivotInteger(int n) {
        auto it = m.find(n);
        return it != m.end() ? it->second : -1;
    }
};
}

using Solution = method1::Solution;
