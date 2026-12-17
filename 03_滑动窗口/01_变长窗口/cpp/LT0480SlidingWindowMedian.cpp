// LeetCode 480 · 滑动窗口中位数 / Sliding Window Median · Hard
// 配套笔记  ../LT_0480_滑动窗口_滑动窗口中位数.md
// 手算样例 1（参数列表 → 参考结果）  [[1,3,-1,-3,5,3,6,7],3] → [1.0,-1.0,-1.0,3.0,5.0,6.0]
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #524
// https://leetcode.cn/problems/sliding-window-median/
// 双优先队列（大小根堆） + 延迟删除、有序集合、枚举所有候选 (排序)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0480.Sliding%20Window%20Median/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sliding-window-median.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双优先队列（大小根堆） + 延迟删除
// 滑动窗口中位数。每次排序窗口是 $O(nk log k)$。堆可以维护中位数，但堆不能任意删除离开窗口的元素。 对顶堆：大根堆存较小一半，小根堆存较大一半，另用哈希表延迟删除。加入、弹出后只在堆顶清理过期值，再平衡两边的有效大小。 延迟删除把「任意删」变成堆顶弹出；有效大小用计数维护，堆顶始终是当前中位数的候选。 我们可以使用两个优先队列（大小根堆）维护当前窗口中的元素，其中一个优先队列存储当前窗口中较小的一半元素，另一个优先队列存储当前窗口中较大的一半元素。这样，当前窗口的中位数就是两个优先队列的堆顶元素的平均值或其中的一个。 我们设计一个类 $MedianFinder$，用于维护当前窗口中的元素。该类包含以下方法： - `add_num(num)`：将 $num$ 加入当前窗口中。 - `find_median()`：返回当前窗口中元素的中位数。 - `remove_num(num)`：将 $num$ 从当前窗口中移除。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0480.Sliding%20Window%20Median/README.md
namespace method1 {
class MedianFinder {
public:
    MedianFinder(int k) {
        this->k = k;
    }

    void addNum(int num) {
        if (small.empty() || num <= small.top()) {
            small.push(num);
            ++smallSize;
        } else {
            large.push(num);
            ++largeSize;
        }
        reblance();
    }

    void removeNum(int num) {
        // 1. delayed 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
        ++delayed[num];
        if (num <= small.top()) {
            --smallSize;
            if (num == small.top()) {
                prune(small);
            }
        } else {
            --largeSize;
            if (num == large.top()) {
                prune(large);
            }
        }
        reblance();
    }

    double findMedian() {
        return k & 1 ? small.top() : ((double) small.top() + large.top()) / 2.0;
    }

private:
    // 2. 默认优先队列先取最大值。若存放的是相反数，比较时要把符号换回。
    priority_queue<int> small;
    priority_queue<int, vector<int>, greater<int>> large;
    unordered_map<int, int> delayed;
    int smallSize = 0;
    int largeSize = 0;
    int k;

    template <typename T>
    void prune(T& pq) {
        while (!pq.empty() && delayed[pq.top()]) {
            if (--delayed[pq.top()] == 0) {
                delayed.erase(pq.top());
            }
            pq.pop();
        }
    }

    void reblance() {
        if (smallSize > largeSize + 1) {
            large.push(small.top());
            small.pop();
            --smallSize;
            ++largeSize;
            prune(small);
        } else if (smallSize < largeSize) {
            small.push(large.top());
            large.pop();
            ++smallSize;
            --largeSize;
            prune(large);
        }
    }
};

class Solution {
public:
    vector<double> medianSlidingWindow(vector<int>& nums, int k) {
        MedianFinder finder(k);
        for (int i = 0; i < k; ++i) {
            finder.addNum(nums[i]);
        }
        vector<double> ans = {finder.findMedian()};
        for (int i = k; i < nums.size(); ++i) {
            finder.addNum(nums[i]);
            finder.removeNum(nums[i - k]);
            ans.push_back(finder.findMedian());
        }
        return ans;
    }
};
}

// 解法 2 · 有序集合
// 方法一的延迟删除实现较长。有序集合支持 $O(log k)$ 插入删除。左边集合存较小一半，右边存较大一半，每次先入右再把最小移到左并平衡。窗口满后读两端，再删滑出的值。 代码更短，代价是需要有序表结构。 我们可以用两个有序集合来维护当前窗口中的元素，其中有序集合 $l$ 存储当前窗口中较小的一半元素，有序集合 $r$ 存储当前窗口中较大的一半元素。 遍历数组 $nums$，对于每个元素 $x$，我们将其加入有序集合 $r$，然后将有序集合 $r$ 的最小值加入有序集合 $l$。如果有序集合 $l$ 的大小比有序集合 $r$ 的大小大于 $1$，我们将有序集合 $l$ 的最大值加入有序集合 $r$。 如果当前窗口元素总数为 $k$，大小为奇数，则有序集合 $l$ 的最大值就是中位数；如果当前窗口的大小为偶数，则有序集合 $l$ 的最大值和有序集合 $r$ 的最小值的平均值就是中位数。然后，我们将窗口的最左边元素移除，继续遍历数组。
// 时间复杂度 O(n log k)，空间复杂度 O(k)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0480.Sliding%20Window%20Median/README.md
namespace method2 {
class Solution {
public:
    vector<double> medianSlidingWindow(vector<int>& nums, int k) {
        multiset<int> l, r;
        int n = nums.size();
        vector<double> ans;
        for (int i = 0; i < n; ++i) {
            r.insert(nums[i]);
            l.insert(*r.begin());
            r.erase(r.begin());
            while (l.size() - r.size() > 1) {
                r.insert(*l.rbegin());
                l.erase(prev(l.end()));
            }
            int j = i - k + 1;
            // 边界自测  令 j 恰好等于 0，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if (j >= 0) {
                ans.push_back(k % 2 ? *l.rbegin() : ((double) *l.rbegin() + *r.begin()) / 2);
                auto it = l.find(nums[j]);
                if (it != l.end()) {
                    l.erase(it);
                } else {
                    r.erase(r.find(nums[j]));
                }
            }
        }
        return ans;
    }
};
}

// 解法 3 · 枚举所有候选 (排序)
// The simplest way to find the median of a window is to extract the elements, sort them, and pick the middle value(s). For each position of the sliding window, we create a copy of the current k elements, sort them, and compute the median based on whether k is odd or even.
// 时间: O(n * klog k) 空间:
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sliding-window-median.md
namespace method3 {
class Solution {
public:
    vector<double> medianSlidingWindow(vector<int>& nums, int k) {
        vector<double> res;
        for (int i = 0; i <= nums.size() - k; ++i) {
            vector<int> tmp(nums.begin() + i, nums.begin() + i + k);
            // 直接重排 tmp 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            sort(tmp.begin(), tmp.end());
            if (k % 2 == 1) {
                res.push_back(tmp[k / 2]);
            } else {
                res.push_back((tmp[k / 2] + 0LL + tmp[(k - 1) / 2]) / 2.0);
            }
        }
        return res;
    }
};
}

using Solution = method1::Solution;
