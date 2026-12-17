// LeetCode 2502 · 设计内存分配器 / Design Memory Allocator · Medium
// 配套笔记  ../LT_2502_数据结构设计_设计内存分配器.md
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #514
// https://leetcode.cn/problems/design-memory-allocator/
// 模拟、哈希表 + 有序集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2502.Design%20Memory%20Allocator/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 分配需在下标最小的连续空闲段中放入 $size$ 个单元，释放则回收某一 $mID$ 占据的全部单元。 $n,q≤ 10^3$，即便每次扫描整段内存也只需 $O(nq)$。 为此用长度为 $n$ 的数组标记占用：空闲记 $0$，分配时累计连续 $0$ 的个数，凑满 $size$ 后写入 $mID$；释放时扫一遍把等于 $mID$ 的位置清零并计数。 题目数据范围不大，可以直接用数组模拟内存空间。 初始化时，将数组中的每个元素置为 $0$，表示空闲。 当调用 `allocate` 方法时，遍历数组，找到连续的 $size$ 个空闲内存单元，将其置为 $mID$，并返回第一个下标。 当调用 `free` 方法时，遍历数组，将所有等于 $mID$ 的内存单元置为 $0$，表示空闲。
// 时间复杂度 O(nq)，空间复杂度 O(n)。其中 n 和 q 分别为内存空间的大小和方法调用的次数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2502.Design%20Memory%20Allocator/README.md
namespace method1 {
class Allocator {
public:
    vector<int> m;

    Allocator(int n) {
        m = vector<int>(n, 0);
    }

    int allocate(int size, int mID) {
        int cnt = 0;
        for (int i = 0; i < m.size(); ++i) {
            if (m[i] > 0) {
                cnt = 0;
            } else if (++cnt == size) {
                fill(m.begin() + i - size + 1, m.begin() + i + 1, mID);
                return i - size + 1;
            }
        }
        return -1;
    }

    int freeMemory(int mID) {
        int ans = 0;
        for (int i = 0; i < m.size(); ++i) {
            if (m[i] == mID) {
                m[i] = 0;
                ++ans;
            }
        }
        return ans;
    }
};

/**
 * Your Allocator object will be instantiated and called as such:
 * Allocator* obj = new Allocator(n);
 * int param_1 = obj->allocate(size,mID);
 * int param_2 = obj->freeMemory(mID);
 */
}

// 解法 2 · 哈希表 + 有序集合
// 方法一对每次调用都线性扫描整段内存。若只维护已占用区间，则空闲段是相邻占用块之间的空隙。 用有序集合保存占用区间并在两端各放哨兵 $(-1,-1)$ 与 $(n,n)$，分配时按空隙长度做首次适配；再用哈希表记录每个 $mID$ 对应的若干区间，释放时按块删除。单次代价降为对占用块数量的对数。 我们可以用有序集合维护所有已分配的内存单元的起始下标和结束下标，其中起始下标为键，结束下标为值；另外用哈希表维护 $mID$ 和其对应的内存单元的起始下标。 当调用 `allocate` 方法时，遍历有序集合，找到第一个长度大于等于 `size` 的空闲区间，将其分配给 $mID$，并更新有序集合。然后将 $mID$ 和其对应的内存单元的起始下标加入哈希表。 当调用 `free` 方法时，从哈希表中找到 $mID$ 对应的内存单元的起始下标，然后将其从有序集合中删除，再将 $mID$ 从哈希表中删除。
// 时间复杂度 O(q log n)，空间复杂度 O(n)。其中 n 和 q 分别为内存空间的大小和方法调用的次数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2502.Design%20Memory%20Allocator/README.md
namespace method2 {
class Allocator {
public:
    Allocator(int n) {
        tm[-1] = -1;
        tm[n] = n;
    }

    int allocate(int size, int mID) {
        int s = -1;
        for (auto& [v, c] : tm) {
            if (s != -1) {
                int e = v - 1;
                if (e - s + 1 >= size) {
                    tm[s] = s + size - 1;
                    d[mID].emplace_back(s);
                    return s;
                }
            }
            s = c + 1;
        }
        return -1;
    }

    int freeMemory(int mID) {
        int ans = 0;
        for (int& s : d[mID]) {
            int e = tm[s];
            tm.erase(s);
            ans += e - s + 1;
        }
        d.erase(mID);
        return ans;
    }

private:
    map<int, int> tm;
    unordered_map<int, vector<int>> d;
};

/**
 * Your Allocator object will be instantiated and called as such:
 * Allocator* obj = new Allocator(n);
 * int param_1 = obj->allocate(size,mID);
 * int param_2 = obj->freeMemory(mID);
 */
}

using Allocator = method1::Allocator;
