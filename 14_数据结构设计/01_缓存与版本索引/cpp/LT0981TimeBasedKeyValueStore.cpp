// LeetCode 981 · 基于时间的键值存储 / Time Based Key-Value Store · Medium
// 配套笔记  ../LT_0981_数据结构设计_基于时间的键值存储.md
// 每个键保存按时间排序的历史，查找最后一个不晚于查询的值。
// 自测  连续访问同一个键，再覆盖旧值，核对条目数量、访问顺序或历史版本是否仍符合接口约定。
// 14_数据结构设计 / 01_缓存与版本索引 · 全局 #184
// https://leetcode.cn/problems/time-based-key-value-store/
// 哈希表 + 有序集合（或二分查找）、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0981.Time%20Based%20Key-Value%20Store/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/time-based-key-value-store.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 有序集合（或二分查找）
// $set$ 的时间戳严格递增，同一 key 的历史天然有序。 $get$ 要不超过给定时间戳的最近一次值，线性扫描在 $2× 10^5$ 次调用下偏慢。按 key 存 $(timestamp,value)$ 列表，查询时二分上界即可。 我们可以用哈希表 $kvt$ 记录键值对，其中键为字符串 $key$，值为一个有序集合，集合中的每个元素为一个二元组 $(timestamp, value)$，表示键 $key$ 在时间戳 $timestamp$ 时对应的值为 $value$。 当我们需要查询键 $key$ 在时间戳 $timestamp$ 时对应的值时，我们可以通过有序集合的方法找到最大的时间戳 $timestamp'$，使得 $timestamp' ≤ timestamp$，然后返回对应的值即可。
// 时间复杂度方面，对于 set 操作，由于哈希表的插入操作的时间复杂度为 O(1)，因此时间复杂度为 O(1)。对于 get 操作，由于哈希表的查找操作的时间复杂度为 O(1)，而有序集合的查找操作的时间复杂度为 O(log n)，因此时间复杂度为 O(log n)。空间复杂度为 O(n)，其中 n 为 set 操作的次数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0981.Time%20Based%20Key-Value%20Store/README.md
namespace method1 {
class TimeMap {
public:
    TimeMap() {
    }

    void set(string key, string value, int timestamp) {
        ktv[key].emplace_back(timestamp, value);
    }

    string get(string key, int timestamp) {
        auto& pairs = ktv[key];
        pair<int, string> p = {timestamp, string({127})};
        // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        auto i = upper_bound(pairs.begin(), pairs.end(), p);
        return i == pairs.begin() ? "" : (i - 1)->second;
    }

private:
    unordered_map<string, vector<pair<int, string>>> ktv;
};

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap* obj = new TimeMap();
 * obj->set(key,value,timestamp);
 * string param_2 = obj->get(key,timestamp);
 */
}

// 解法 2 · 枚举所有候选
// We want to store values for a key along with timestamps, and when someone asks for a value at a given time, we must return the latest value set at or before that timestamp. The brute-force idea is: store everything as-is, and while retrieving, look through all timestamps for that key and pick the best match. It's easy to implement, but slow because we scan all timestamps every time we call `get()`.
// 时间: O(1) for set() and O(n) for get(). 空间: O(m * n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/time-based-key-value-store.md
namespace method2 {
class TimeMap {
public:
    unordered_map<string, unordered_map<int, vector<string>>> keyStore;
    TimeMap() {}

    void set(string key, string value, int timestamp) {
        keyStore[key][timestamp].push_back(value);
    }

    string get(string key, int timestamp) {
        if (keyStore.find(key) == keyStore.end()) {
            return "";
        }
        int seen = -1;
        for (const auto& [time, _] : keyStore[key]) {
            if (time <= timestamp) {
                // seen 是滚动维护的历史最大值。新候选 time 不能改进时保留原值。
                seen = max(seen, time);
            }
        }
        return seen == -1 ? "" : keyStore[key][seen].back();
    }
};
}

using TimeMap = method1::TimeMap;
