// LeetCode 380 · O(1) 时间插入、删除和获取随机元素 / Insert Delete GetRandom O(1) · Medium
// 配套笔记  ../LT_0380_数据结构设计_O(1)_时间插入、删除和获取随机元素.md
// 数组支持随机下标，哈希支持定位，删除与末尾交换。
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #69
// https://leetcode.cn/problems/insert-delete-getrandom-o1/
// 稠密数组与位置哈希，交换末项删除、留下空槽，拒绝采样并按占用率压紧、哈希集合上的水塘采样
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0380.Insert%20Delete%20GetRandom%20O%281%29/README.md
// 本版依据题面独立实现
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 稠密数组与位置哈希，交换末项删除
// 集合支持插入、删除与等概率随机，均须 $O(1)$。仅哈希表无法按下标随机；仅动态数组删除为 $O(n)$。 数组存元素，哈希表存下标。插入追加到末尾；删除时与末尾交换再弹出，并更新被换元素的下标。随机即在数组上 `choice`。 我们定义一个动态列表 $q$，用于存储集合中的元素，定义一个哈希表 $d$，用于存储每个元素在 $q$ 中的下标。 插入元素时，如果元素已经存在于哈希表 $d$ 中，直接返回 `false`；否则，我们将元素插入到动态列表 $q$ 的末尾，同时将元素和其在 $q$ 中的下标插入到哈希表 $d$ 中，最后返回 `true`。
// 时间复杂度 O(1)，空间复杂度 O(n)。其中 n 为集合中元素的个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0380.Insert%20Delete%20GetRandom%20O%281%29/README.md
namespace method1 {
class RandomizedSet {
public:
    RandomizedSet() {
    }

    bool insert(int val) {
        if (d.count(val)) {
            return false;
        }
        d[val] = q.size();
        q.push_back(val);
        return true;
    }

    bool remove(int val) {
        if (!d.count(val)) {
            return false;
        }
        int i = d[val];
        d[q.back()] = i;
        q[i] = q.back();
        q.pop_back();
        d.erase(val);
        return true;
    }

    int getRandom() {
        return q[rand() % q.size()];
    }

private:
    unordered_map<int, int> d;
    vector<int> q;
};

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet* obj = new RandomizedSet();
 * bool param_1 = obj->insert(val);
 * bool param_2 = obj->remove(val);
 * int param_3 = obj->getRandom();
 */
}

// 解法 2 · 留下空槽，拒绝采样并按占用率压紧
// 删除时留下空槽，随机下标触及空槽便重试。当活跃数不足槽数的一半时重新压紧，保证随机命中概率至少约 1/2。每个活跃槽位被选中的条件概率相同。
// 插入、删除均摊期望 O(1)，取样期望 O(1)，存储 O(n+1)。
// 本版依据题面独立实现
namespace method2 {
class RandomizedSet {
    unordered_map<int,size_t> pos;vector<optional<int>> slots;mt19937 gen{random_device{}()};
public:
    bool insert(int v){if(pos.contains(v))return false;pos[v]=slots.size();slots.emplace_back(v);return true;}
    bool remove(int v){auto it=pos.find(v);if(it==pos.end())return false;slots[it->second].reset();pos.erase(it);
        if(slots.size()>2*pos.size()+1){vector<optional<int>> now;for(auto& [x,j]:pos){j=now.size();now.emplace_back(x);}slots.swap(now);}return true;}
    int getRandom(){uniform_int_distribution<size_t>d(0,slots.size()-1);for(;;){auto v=slots[d(gen)];if(v)return *v;}}
};
}

// 解法 3 · 哈希集合上的水塘采样
// 顺序遇到第 j 个活跃元素时以 1/j 概率替换候选。遍历结束每个元素的保留概率均为 1/n，无需维护随机访问数组。
// 插入、删除期望 O(1)，取样 O(n)，存储 O(n)。取样时间用于与题面要求的 O(1) 版本作对照。
// 本版依据题面独立实现
namespace method3 {
class RandomizedSet {
    unordered_set<int> values;mt19937 gen{random_device{}()};
public:
    bool insert(int v){return values.insert(v).second;}
    bool remove(int v){return values.erase(v)>0;}
    int getRandom(){int count=0,chosen=0;for(int v:values)if(uniform_int_distribution<int>(1,++count)(gen)==1)chosen=v;return chosen;}
};
}

using RandomizedSet = method1::RandomizedSet;
