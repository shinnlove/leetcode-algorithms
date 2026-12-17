// LeetCode 1146 · 快照数组 / Snapshot Array · Medium
// 配套笔记  ../LT_1146_数据结构设计_快照数组.md
// 按下标保存版本变更记录，snap 只推进版本号。
// 手算样例 1（参数列表 → 参考结果）  [["SnapshotArray","set","snap","set","get"],[[3],[0,5],[],[0,6],[0,0]]] → [null,null,0,null,5]
// 自测  连续访问同一个键，再覆盖旧值，核对条目数量、访问顺序或历史版本是否仍符合接口约定。
// 14_数据结构设计 / 01_缓存与版本索引 · 全局 #294
// https://leetcode.cn/problems/snapshot-array/
// 数组 + 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1146.Snapshot%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数组 + 二分查找
// 每次 `snap` 若复制整个数组，空间与快照次数、长度之积成正比。每个下标只记录「快照编号 $\to$ 值」的变更历史，`set` 追加当前快照号与新值。`get` 在该下标的有序历史上二分到 $≤ snap\_id$ 的最后一次修改；若无修改则默认为 $0$。 我们维护一个长度为 $length$ 的数组，数组中的每个元素是一个列表，用来存储每次设置的值以及对应的快照 ID。
// 调用 set 方法时，将值和快照 ID 添加到对应索引的列表中。时间复杂度 O(1)。 调用 snap 方法时，我们先将快照 ID 加一，然后返回快照 ID 减一。时间复杂度 O(1)。 调用 get 方法时，我们使用二分查找找到对应位置的第一个快照 ID 大于 snap\_id 的值，然后返回前一个的值。如果找不到，则返回 0。时间复杂度 O(log n)。 空间复杂度 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1146.Snapshot%20Array/README.md
namespace method1 {
class SnapshotArray {
public:
    SnapshotArray(int length) {
        arr.resize(length);
    }

    void set(int index, int val) {
        arr[index].emplace_back(i, val);
    }

    int snap() {
        return i++;
    }

    int get(int index, int snap_id) {
        // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        auto it = upper_bound(arr[index].begin(), arr[index].end(), make_pair(snap_id, INT_MAX));
        return it == arr[index].begin() ? 0 : prev(it)->second;
    }

private:
    vector<vector<pair<int, int>>> arr;
    int i = 0;
};

/**
 * Your SnapshotArray object will be instantiated and called as such:
 * SnapshotArray* obj = new SnapshotArray(length);
 * obj->set(index,val);
 * int param_2 = obj->snap();
 * int param_3 = obj->get(index,snap_id);
 */
}

using SnapshotArray = method1::SnapshotArray;
