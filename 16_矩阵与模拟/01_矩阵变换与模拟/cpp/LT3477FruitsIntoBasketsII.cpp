// LeetCode 3477 · 水果成篮 II / Fruits Into Baskets II · Easy
// 配套笔记  ../LT_3477_矩阵与模拟_水果成篮_II.md
// 手算样例 1（参数列表 → 参考结果）  [[4,2,5],[3,5,4]] → 1
// 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
// 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #507
// https://leetcode.cn/problems/fruits-into-baskets-ii/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3477.Fruits%20Into%20Baskets%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 每个水果放进最左侧容量足够且尚未使用的篮子。数据规模允许对每个水果扫描全部篮子。 需要标记已用篮子，否则同一篮子会被重复占用。 布尔数组 $vis$ 记录占用。水果从左到右，篮子同样从左到右找第一只合格者；找不到则计入未放置数。 我们用一个长度为 $n$ 的布尔数组 $vis$ 记录已经被使用的篮子，用一个答案变量 $ans$ 记录所有未被放置的水果，初始时 $ans = n$。 接下来，我们遍历每一种水果 $x$，对于当前水果，我们遍历所有的篮子，找出第一个未被使用，且容量大于等于 $x$ 的篮子 $i$。如果找到了，那么答案 $ans$ 减 $1$。 遍历结束后，返回答案即可。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 fruits 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3477.Fruits%20Into%20Baskets%20II/README.md
namespace method1 {
class Solution {
public:
    int numOfUnplacedFruits(vector<int>& fruits, vector<int>& baskets) {
        int n = fruits.size();
        vector<bool> vis(n);
        int ans = n;
        for (int x : fruits) {
            for (int i = 0; i < n; ++i) {
                if (baskets[i] >= x && !vis[i]) {
                    // 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[i] = true;
                    --ans;
                    break;
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 线段树, 二分查找
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/fruits-into-baskets-ii.cpp
namespace method2 {
// Time:  O(nlogn)
// Space: O(n)

// segment tree, binary search
class Solution {
public:
    int numOfUnplacedFruits(vector<int>& fruits, vector<int>& baskets) {
        int result = 0;
        SegmentTree st(baskets);
        for (const auto& x : fruits) {
            const int i = st.binary_search(x);
            if (i == -1) {
                ++result;
            } else {
                st.update(i, 0);
            }
        }
        return result;
    }

private:
    class SegmentTree {
     public:
        explicit SegmentTree(const vector<int>& nums)
          : tree(size(nums) > 1 ? 1 << (__lg(size(nums) - 1) + 2) : 2),
            base(size(nums) > 1 ? 1 << (__lg(size(nums) - 1) + 1) : 1) {
            for (int i = base; i < size(tree); ++i) {
                tree[i] = nums[i - base];
            }
            for (int i = base - 1; i >= 1; --i) {
                tree[i] = max(tree[2 * i], tree[2 * i + 1]);
            }
        }

        void update(int i, int h) {
            int x = base + i;
            tree[x] = h;
            // 边界自测  令 x 恰好等于 1，不会进入循环体。若改变比较符号，最小反例是什么？
            while (x > 1) {
                x /= 2;
                tree[x] = max(tree[x * 2], tree[x * 2 + 1]);
            }
        }

        int binary_search(int x) {
            if (tree[1] < x) {
                return -1;
            }
            int i = 1;
            while (!(i >= base)) {
                if (tree[2 * i] >= x) {
                    i = 2 * i;
                } else {
                    i = 2 * i + 1;
                }
            }
            return i - base;
        }

        vector<int> tree;
        int base;
    };
};
}

using Solution = method1::Solution;
