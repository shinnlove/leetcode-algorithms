// LeetCode 2349 · 设计数字容器系统 / Design a Number Container System · Medium
// 配套笔记  ../LT_2349_数据结构设计_设计数字容器系统.md
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #1489
// https://leetcode.cn/problems/design-a-number-container-system/
// 哈希表 + 有序集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2349.Design%20a%20Number%20Container%20System/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 有序集合
// 需要改下标上的数，并查询某数出现的最小下标。操作达 $10^5$，线性扫描不可行。 哈希表 $d$ 记每个下标的当前值，有序集合 $g[number]$ 记该值的全部下标。修改时先从旧集合删除再插入新集合； $find$ 取有序集合首元。
// 调用 change 方法时，我们先判断下标是否已经存在，如果存在，我们就将原来的数字从对应的下标集合中删除，然后将新的数字添加到对应的下标集合中。时间复杂度 O(log n)。 调用 find 方法时，我们直接返回对应数字的下标集合的第一个元素即可。时间复杂度 O(1)。 空间复杂度 O(n)。其中 n 为数字的个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2349.Design%20a%20Number%20Container%20System/README.md
namespace method1 {
class NumberContainers {
public:
    NumberContainers() {
    }

    void change(int index, int number) {
        if (d.contains(index)) {
            int oldNumber = d[index];
            g[oldNumber].erase(index);
            if (g[oldNumber].empty()) {
                g.erase(oldNumber);
            }
        }
        d[index] = number;
        g[number].insert(index);
    }

    int find(int number) {
        return g.contains(number) ? *g[number].begin() : -1;
    }

private:
    unordered_map<int, int> d;
    unordered_map<int, set<int>> g;
};

/**
 * Your NumberContainers object will be instantiated and called as such:
 * NumberContainers* obj = new NumberContainers();
 * obj->change(index,number);
 * int param_2 = obj->find(number);
 */
}

using NumberContainers = method1::NumberContainers;
