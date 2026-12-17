// LeetCode 406 · 根据身高重建队列 / Queue Reconstruction by Height · Medium
// 配套笔记  ../LT_0406_贪心_根据身高重建队列.md
// 手算样例 1（参数列表 → 参考结果）  [[[7,0],[4,4],[7,1],[5,0],[6,1],[5,2]]] → [[5,0],[7,0],[5,2],[6,1],[4,4],[7,1]]
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #609
// https://leetcode.cn/problems/queue-reconstruction-by-height/
// 题解实现、二分查找 + 线段树、二分查找 + Binary Indexed Tree (Fenwick Tree)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0406.Queue%20Reconstruction%20by%20Height/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/queue-reconstruction-by-height.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序后按前方人数插入
// $people[i]=[h,k]$ 表示前面恰有 $k$ 个身高不小于 $h$ 的人。若先排矮的，后插入的高的人会改变已在队列中的人的 $k$。 按身高降序、 $k$ 升序插入：队列里已有的人都更高或等高，把新人插到下标 $k$，恰好满足「前面有 $k$ 个更高或等身高的人」，且不会破坏已放置者的相对计数。 高的人先就位，矮的人插入时对更高者不可见，这是操作顺序成立的原因。
// 排序 O(n log n)，数组内按位置插入累计 O(n²)，存储 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0406.Queue%20Reconstruction%20by%20Height/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> reconstructQueue(vector<vector<int>>& people) {
        sort(people.begin(), people.end(), [](const vector<int>& a, const vector<int>& b) {
            return a[0] > b[0] || (a[0] == b[0] && a[1] < b[1]);
        });
        vector<vector<int>> ans;
        for (const vector<int>& p : people)
            ans.insert(ans.begin() + p[1], p);
        return ans;
    }
};
}

// 解法 2 · 二分查找 + 线段树
// The ascending-order approach requires finding the `(k + 1)`th empty slot, which takes `O(n)` time per person. We can speed this up using a segment tree that tracks the count of empty slots in ranges. Binary search combined with range queries lets us find the target slot in `O(log n)` time.
// 时间: O(nlog ^ 2 n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/queue-reconstruction-by-height.md
namespace method2 {
class SegmentTree {
public:
    int n;
    vector<int> tree;

    SegmentTree(int N) {
        this->n = N;
        while (__builtin_popcount(n) != 1) {
            n++;
        }
        build(N);
    }

    void build(int N) {
        tree.resize(2 * n);
        for (int i = 0; i < N; i++) {
            tree[n + i] = 1;
        }
        for (int i = n - 1; i > 0; --i) {
            tree[i] = tree[i << 1] + tree[i << 1 | 1];
        }
    }

    void update(int i, int val) {
        tree[n + i] = val;
        for (int j = (n + i) >> 1; j >= 1; j >>= 1) {
            tree[j] = tree[j << 1] + tree[j << 1 | 1];
        }
    }

    int query(int l, int r) {
        int res = 0;
        for (l += n, r += n + 1; l < r; l >>= 1, r >>= 1) {
            if (l & 1) res += tree[l++];
            if (r & 1) res += tree[--r];
        }
        return res;
    }
};

class Solution {
public:
    vector<vector<int>> reconstructQueue(vector<vector<int>>& people) {
        int n = people.size();
        sort(people.begin(), people.end(), [](auto& a, auto& b) {
            return a[0] == b[0] ? a[1] > b[1] : a[0] < b[0];
        });
        vector<vector<int>> res(n, vector<int>());

        SegmentTree segTree(n);
        for (const auto& p : people) {
            int l = 0, r = n - 1, idx = 0;
            // 当 l 和 r 指向同一位置，仍要处理这个位置。
            while (l <= r) {
                int mid = (l + r) >> 1;
                int cnt = segTree.query(0, mid);
                if (cnt > p[1]) {
                    idx = mid;
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            }

            res[idx] = p;
            segTree.update(idx, 0);
        }

        return res;
    }
};
}

// 解法 3 · 二分查找 + Binary Indexed Tree (Fenwick Tree)
// Similar to the segment tree approach, but using a Binary Indexed Tree (Fenwick Tree) for prefix sum queries. The BIT supports efficient point updates and prefix queries, making it well-suited for tracking empty slot counts. We still use binary search to find the target position.
// 时间: O(nlog ^ 2 n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/queue-reconstruction-by-height.md
namespace method3 {
class BIT {
    vector<int> tree;
    int n;

public:
    BIT(int N) {
        n = N + 1;
        tree.resize(n, 0);
        for (int i = 0; i < n - 1; i++) {
            update(i, 1);
        }
    }

    void update(int index, int val) {
        index++;
        // 边界自测  令 index 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while (index < n) {
            tree[index] += val;
            index += index & -index;
        }
    }

    int prefixSum(int index) {
        int totalSum = 0;
        while (index > 0) {
            totalSum += tree[index];
            index -= index & -index;
        }
        return totalSum;
    }

    int query(int left, int right) {
        return prefixSum(right + 1) - prefixSum(left);
    }
};

class Solution {
public:
    vector<vector<int>> reconstructQueue(vector<vector<int>>& people) {
        int n = people.size();
        sort(people.begin(), people.end(), [](auto& a, auto& b) {
            return a[0] == b[0] ? a[1] > b[1] : a[0] < b[0];
        });
        vector<vector<int>> res(n, vector<int>());

        BIT bit(n);
        for (const auto& p : people) {
            int l = 0, r = n - 1, idx = 0;
            while (l <= r) {
                int mid = (l + r) >> 1;
                int cnt = bit.query(0, mid);
                if (cnt > p[1]) {
                    idx = mid;
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            }

            res[idx] = p;
            bit.update(idx, -1);
        }

        return res;
    }
};
}

using Solution = method1::Solution;
