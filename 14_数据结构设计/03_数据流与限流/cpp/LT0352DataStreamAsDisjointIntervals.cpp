// LeetCode 352 · 将数据流变为多个不相交区间 / Data Stream as Disjoint Intervals · Hard
// 配套笔记  ../LT_0352_数据结构设计_将数据流变为多个不相交区间.md
// 自测  让两个操作紧邻边界发生，检查旧记录何时失效，以及重复调用会不会累计两次。
// 14_数据结构设计 / 03_数据流与限流 · 全局 #1574
// https://leetcode.cn/problems/data-stream-as-disjoint-intervals/
// 题解实现、哈希集合 + 排序、Ordered Map
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0352.Data%20Stream%20as%20Disjoint%20Intervals/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/data-stream-as-disjoint-intervals.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 维护互不重叠的有序区间
// 数据流中的整数要动态合并成不相交区间。每次全排序再合并偏慢。有序映射按左端点维护区间，插入只影响左右邻居。 用 `bisect` 找到后继与前驱：若正好填上两边空隙则合并三段；只贴一侧则扩展该段；否则新建单点。`getIntervals` 直接列出有序值。
// 设 s 为不相交区间数。平衡树插入、查邻居和合并 O(log(s+1))，getIntervals 输出 O(s)，索引 O(s)。使用数组插入时移动可为 O(s)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0352.Data%20Stream%20as%20Disjoint%20Intervals/README.md
namespace method1 {
class SummaryRanges {
private:
    map<int, vector<int>> mp;

public:
    SummaryRanges() {
    }

    void addNum(int val) {
        // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        auto r = mp.upper_bound(val);
        auto l = r == mp.begin() ? mp.end() : prev(r);
        if (l != mp.end() && r != mp.end() && l->second[1] + 1 == val && r->second[0] - 1 == val) {
            l->second[1] = r->second[1];
            mp.erase(r);
        } else if (l != mp.end() && val <= l->second[1] + 1)
            l->second[1] = max(val, l->second[1]);
        else if (r != mp.end() && val >= r->second[0] - 1)
            r->second[0] = min(val, r->second[0]);
        else
            mp[val] = {val, val};
    }

    vector<vector<int>> getIntervals() {
        vector<vector<int>> res;
        for (auto& range : mp) res.push_back(range.second);
        return res;
    }
};

/**
 * Your SummaryRanges object will be instantiated and called as such:
 * SummaryRanges* obj = new SummaryRanges();
 * obj->addNum(val);
 * vector<vector<int>> param_2 = obj->getIntervals();
 */
}

// 解法 2 · 哈希集合 + 排序
// The brute force approach stores duplicates, which wastes space and processing time during sorting. By using a hash set instead of a list, we automatically eliminate duplicates. This makes the interval computation cleaner since we only deal with unique values.
// 时间: 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/data-stream-as-disjoint-intervals.md
namespace method2 {
class SummaryRanges {
private:
    set<int> arr;

public:
    SummaryRanges() {}

    void addNum(int value) {
        arr.insert(value);
    }

    vector<vector<int>> getIntervals() {
        vector<vector<int>> res;
        if (arr.empty()) return res;

        vector<int> lst(arr.begin(), arr.end());
        int start = lst[0];

        for (int i = 1; i < lst.size(); i++) {
            if (lst[i] - lst[i - 1] > 1) {
                res.push_back({start, lst[i - 1]});
                start = lst[i];
            }
        }
        res.push_back({start, lst.back()});
        return res;
    }
};
}

// 解法 3 · Ordered Map
// Using an ordered map (like TreeMap or SortedDict), we can maintain elements in sorted order as they are inserted. This eliminates the need to sort during `getIntervals()`. We simply iterate through the keys in order and merge consecutive numbers into intervals on the fly.
// 时间: 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/data-stream-as-disjoint-intervals.md
namespace method3 {
class SummaryRanges {
private:
    map<int, bool> treeMap;

public:
    SummaryRanges() {}

    void addNum(int value) {
        treeMap[value] = true;
    }

    vector<vector<int>> getIntervals() {
        vector<vector<int>> res;
        for (auto& [n, _] : treeMap) {
            if (!res.empty() && res.back()[1] + 1 == n) {
                res.back()[1] = n;
            } else {
                res.push_back({n, n});
            }
        }
        return res;
    }
};
}

using SummaryRanges = method1::SummaryRanges;
