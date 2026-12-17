// LeetCode 1642 · 可以到达的最远建筑 / Furthest Building You Can Reach · Medium
// 09_堆与TopK / 04_堆辅助贪心 · 全局 #387
// https://leetcode.cn/problems/furthest-building-you-can-reach/
// 贪心 + 优先队列（小根堆）、二分查找 On Buildings、二分查找 On Buildings (优化)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1642.Furthest%20Building%20You%20Can%20Reach/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/furthest-building-you-can-reach.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 优先队列（小根堆）
// 只有上坡消耗砖或梯，梯子应留给最大的若干次爬升。 $n$ 与资源均可达较大规模，需要在线决定。 用小根堆保存已经用梯子覆盖的爬升；堆大小超过梯数时，把最小的一次改用砖。砖不够则停在当前位置。 若全程砖都够，则到达最后一栋。 梯子最好用在高度差较大的地方，因此我们可以将所有的高度差存入优先队列中，每次取出最小的高度差，如果梯子不够用，则用砖块填补，如果砖块不够用，则返回当前位置。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 heights 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1642.Furthest%20Building%20You%20Can%20Reach/README.md
namespace method1 {
class Solution {
public:
    int furthestBuilding(vector<int>& heights, int bricks, int ladders) {
        priority_queue<int, vector<int>, greater<int>> q;
        int n = heights.size();
        for (int i = 0; i < n - 1; ++i) {
            int a = heights[i], b = heights[i + 1];
            int d = b - a;
            if (d > 0) {
                q.push(d);
                if (q.size() > ladders) {
                    // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                    bricks -= q.top();
                    q.pop();
                    if (bricks < 0) {
                        return i;
                    }
                }
            }
        }
        return n - 1;
    }
};
}

// 解法 2 · 二分查找 On Buildings
// Instead of checking each building sequentially, we can use binary search to find the furthest reachable building. The key insight is that reachability is monotonic: if we can reach building `i`, we can also reach all buildings before it. This lets us binary search on the answer.
// 时间: O(n log ^ 2 n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/furthest-building-you-can-reach.md
namespace method2 {
class Solution {
public:
    int furthestBuilding(vector<int>& heights, int bricks, int ladders) {
        int l = ladders - 1, r = heights.size() - 1;

        while (l <= r) {
            int mid = (l + r) / 2;
            if (canReach(heights, mid, bricks, ladders)) {
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }

        return l - 1;
    }

private:
    bool canReach(vector<int>& heights, int mid, int bricks, int ladders) {
        vector<int> diffs;

        for (int i = 0; i < mid; i++) {
            if (heights[i + 1] > heights[i]) {
                diffs.push_back(heights[i + 1] - heights[i]);
            }
        }

        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(diffs.begin(), diffs.end());
        long long brickSum = 0;

        for (int j = 0; j < int(diffs.size()) - ladders; j++) {
            brickSum += diffs[j];
            if (brickSum > bricks) {
                return false;
            }
        }

        return true;
    }
};
}

// 解法 3 · 二分查找 On Buildings (优化)
// We can optimize the previous approach by pre-sorting all height differences once instead of sorting repeatedly for each binary search check. By storing differences with their indices and sorting them in descending order, we can efficiently determine for any target building which jumps to cover with ladders (the largest ones) and which to cover with bricks.
// 时间: O(n log n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/furthest-building-you-can-reach.md
namespace method3 {
class Solution {
public:
    int furthestBuilding(vector<int>& heights, int bricks, int ladders) {
        vector<pair<int, int>> diffs;
        for (int i = 1; i < heights.size(); i++) {
            if (heights[i] > heights[i - 1]) {
                diffs.emplace_back(heights[i] - heights[i - 1], i);
            }
        }

        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(diffs.rbegin(), diffs.rend()); // Sort in descending order

        int l = 1, r = heights.size() - 1;
        while (l <= r) {
            int mid = (l + r) >> 1;
            if (canReach(diffs, mid, bricks, ladders)) {
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }

        return l - 1;
    }

private:
    bool canReach(vector<pair<int, int>>& diffs, int index, int bricks, int ladders) {
        int useLadders = 0;
        long long useBricks = 0;
        for (auto& diff : diffs) {
            int jump = diff.first, i = diff.second;

            if (i > index) continue;

            if (useLadders < ladders) {
                useLadders++;
            } else {
                useBricks += jump;
                if (useBricks > bricks) {
                    return false;
                }
            }
        }
        return true;
    }
};
}

using Solution = method1::Solution;
