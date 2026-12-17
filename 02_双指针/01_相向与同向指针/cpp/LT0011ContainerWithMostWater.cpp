// LeetCode 11 · 盛最多水的容器 / Container With Most Water · Medium
// 配套笔记  ../LT_0011_双指针_盛最多水的容器.md
// 手算样例 1（参数列表 → 参考结果）  [[1,8,6,2,5,4,8,3,7]] → 49
// 自测  固定较短边时，向内移动较长边只能减小宽度，水高也不可能超过原来的短边。
// 02_双指针 / 01_相向与同向指针 · 全局 #18
// https://leetcode.cn/problems/container-with-most-water/
// 双指针、枚举所有候选、按高度降序激活两端
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0011.Container%20With%20Most%20Water/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-water-container.md
// 本版依据题面条件独立编写
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针
// 若枚举所有下标对 $(i, j)$，面积为 $min(height[i], height[j]) × (j - i)$，时间复杂度为 $O(n^2)$。 $n ≤ 10^5$，无法通过。 容器的高度由较短的那根线决定。从最宽的区间 $[0, n-1]$ 出发：若向内移动较高的一端，宽度减小，高度仍受较短边限制，面积不会变大。因此每次应当舍弃较短的那根，尝试碰到更高的边。用左右指针向中间收缩，每次移动较矮的一侧，每个下标至多访问一次。 我们使用两个指针 $l$ 和 $r$ 分别指向数组的左右两端，即 $l = 0$，而 $r = n - 1$，其中 $n$ 是数组的长度。 接下来，我们使用变量 $ans$ 记录容器的最大容量，初始化为 $0$。 然后，我们开始进行循环，每次循环中，我们计算当前容器的容量，即 $min(height[l], height[r]) × (r - l)$，并将其与 $ans$ 进行比较，将较大值赋给 $ans$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 height 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0011.Container%20With%20Most%20Water/README.md
namespace method1 {
class Solution {
public:
    int maxArea(vector<int>& height) {
        int l = 0, r = height.size() - 1;
        int ans = 0;
        while (l < r) {
            // 1. 间距是下标差，不含额外的一格。可盛水高度只能取两端较低值。
            int t = min(height[l], height[r]) * (r - l);
            ans = max(ans, t);
            // 2. 淘汰短边，因为固定它并将另一端内移只会缩小宽度，水高还受它限制。
            if (height[l] < height[r]) {
                ++l;
            } else {
                --r;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 枚举所有候选
// We try every possible pair of lines and compute the area they form. For each pair `(i, j)`, the height of the container is the shorter of the two lines, and the width is the distance between them. By checking all pairs, we are guaranteed to find the maximum area.
// 时间: O(n ^ 2) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-water-container.md
namespace method2 {
class Solution {
public:
    int maxArea(vector<int>& heights) {
        int res = 0;
        for (int i = 0; i < heights.size(); i++) {
            // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for (int j = i + 1; j < heights.size(); j++) {
                res = max(res, min(heights[i], heights[j]) * (j - i));
            }
        }
        return res;
    }
};
}

// 解法 3 · 按高度降序激活两端
// 从高到低激活下标。当前高度是已激活端点的最低高度，只需比较最左、最右下标的距离。最优对的较矮端被激活时，其宽度已包含在这个区间内。
// 时间 O(n log n)，辅助 O(n)。
// 本版依据题面条件独立编写
namespace method3 {
class Solution {
public:
    int maxArea(vector<int>& height) {
        vector<int> order(height.size()); iota(order.begin(),order.end(),0);
        sort(order.begin(),order.end(),[&](int a,int b){return height[a]>height[b];});
        int lo=order[0],hi=lo,best=0;
        for(int i:order){lo=min(lo,i);hi=max(hi,i);best=max(best,height[i]*(hi-lo));}
        return best;
    }
};
}

using Solution = method1::Solution;
