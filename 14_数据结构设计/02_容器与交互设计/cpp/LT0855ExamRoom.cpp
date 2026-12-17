// LeetCode 855 · 考场就座 / Exam Room · Medium
// 配套笔记  ../LT_0855_数据结构设计_考场就座.md
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #1400
// https://leetcode.cn/problems/exam-room/
// 有序集合 + 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0855.Exam%20Room/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 有序集合 + 哈希表
// 每次在最大化「到最近已坐者距离」的位置入座，离开则腾空。若每次扫描全部座位， $n$ 与操作次数都会偏大。关键是维护空区间，入座只分裂当前最优区间。 有序集合按「区间能提供的距离、左端点」排序，哈希表记下每个端点的左右邻居。入座取堆顶区间中点（端点区间坐到 $0$ 或 $n-1$），离开则合并两侧区间。
// 时间复杂度 O(log n)，空间复杂度 O(n)。其中 n 为考场的座位数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0855.Exam%20Room/README.md
namespace method1 {
int N;

int dist(const pair<int, int>& p) {
    auto [l, r] = p;
    if (l == -1 || r == N) return r - l - 1;
    return (r - l) >> 1;
}

struct cmp {
    bool operator()(const pair<int, int>& a, const pair<int, int>& b) const {
        int d1 = dist(a), d2 = dist(b);
        return d1 == d2 ? a.first < b.first : d1 > d2;
    };
};

class ExamRoom {
public:
    ExamRoom(int n) {
        N = n;
        this->n = n;
        add({-1, n});
    }

    int seat() {
        auto s = *ts.begin();
        int p = (s.first + s.second) >> 1;
        if (s.first == -1) {
            p = 0;
        } else if (s.second == n) {
            p = n - 1;
        }
        del(s);
        add({s.first, p});
        add({p, s.second});
        return p;
    }

    void leave(int p) {
        int l = left[p], r = right[p];
        del({l, p});
        del({p, r});
        add({l, r});
    }

private:
    set<pair<int, int>, cmp> ts;
    unordered_map<int, int> left;
    unordered_map<int, int> right;
    int n;

    void add(pair<int, int> s) {
        ts.insert(s);
        left[s.second] = s.first;
        right[s.first] = s.second;
    }

    void del(pair<int, int> s) {
        ts.erase(s);
        left.erase(s.second);
        right.erase(s.first);
    }
};

/**
 * Your ExamRoom object will be instantiated and called as such:
 * ExamRoom* obj = new ExamRoom(n);
 * int param_1 = obj->seat();
 * obj->leave(p);
 */
}

using ExamRoom = method1::ExamRoom;
