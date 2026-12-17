// LeetCode 1993 · 树上的操作 / Operations on Tree · Medium
// 配套笔记  ../LT_1993_数据结构设计_树上的操作.md
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #1292
// https://leetcode.cn/problems/operations-on-tree/
// DFS、显式栈、广度优先搜索
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1993.Operations%20on%20Tree/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/operations-on-tree.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 以 dfs(y) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 加锁、解锁是单点更新；升级要求自身与祖先均未锁、且子孙中至少一把锁，成功后解开全部子孙并锁住自身。 $n≤ 2000$，沿父链与 DFS 子孙均可接受。 数组记下锁的用户，邻接表存孩子。升级先爬父指针拒绝已锁祖先，再 DFS 解锁子孙并记录是否找到锁。
// 时间复杂度方面，初始化和 upgrade 函数的时间复杂度均为 O(n)，而 lock 和 unlock 函数的时间复杂度均为 O(1)。空间复杂度 O(n)。其中 n 是节点的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1993.Operations%20on%20Tree/README.md
namespace method1 {
class LockingTree {
public:
    LockingTree(vector<int>& parent) {
        int n = parent.size();
        locked = vector<int>(n, -1);
        this->parent = parent;
        children.resize(n);
        for (int i = 1; i < n; ++i) {
            children[parent[i]].push_back(i);
        }
    }

    bool lock(int num, int user) {
        if (locked[num] == -1) {
            locked[num] = user;
            return true;
        }
        return false;
    }

    bool unlock(int num, int user) {
        if (locked[num] == user) {
            locked[num] = -1;
            return true;
        }
        return false;
    }

    bool upgrade(int num, int user) {
        int x = num;
        while (x != -1) {
            if (locked[x] != -1) {
                return false;
            }
            x = parent[x];
        }
        bool find = false;
        function<void(int)> dfs = [&](int x) {
            for (int y : children[x]) {
                if (locked[y] != -1) {
                    find = true;
                    locked[y] = -1;
                }
                dfs(y);
            }
        };
        dfs(num);
        if (!find) {
            return false;
        }
        locked[num] = user;
        return true;
    }

private:
    vector<int> locked;
    vector<int> parent;
    vector<vector<int>> children;
};

/**
 * Your LockingTree object will be instantiated and called as such:
 * LockingTree* obj = new LockingTree(parent);
 * bool param_1 = obj->lock(num,user);
 * bool param_2 = obj->unlock(num,user);
 * bool param_3 = obj->upgrade(num,user);
 */
}

// 解法 2 · 显式栈
// 加锁、解锁是单点更新。升级要求自身与祖先都没锁，并且子孙里至少有一把锁，成功后解开全部子孙再锁住自身。 $n≤ 2000$，祖先可以沿父亲指针向上走；若对子孙递归，链长达到 $1000$ 就会超出 Python 的递归上限。子孙是否上锁与顺序无关，只要每个孩子都被看过。因此升级在确认祖先未锁之后，用栈从当前节点的孩子开始展开：弹出节点时若它被锁就解开并记下找到过锁，再把它的孩子压入栈。至少解开过一把锁，才把当前节点锁给该用户。
// 时间复杂度方面，初始化和 upgrade 函数的时间复杂度均为 O(n)，而 lock 和 unlock 函数的时间复杂度均为 O(1)。空间复杂度 O(n)。其中 n 是节点的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1993.Operations%20on%20Tree/README.md
namespace method2 {
class LockingTree {
public:
    LockingTree(vector<int>& parent) {
        int n = parent.size();
        locked = vector<int>(n, -1);
        this->parent = parent;
        children.resize(n);
        for (int i = 1; i < n; ++i) {
            children[parent[i]].push_back(i);
        }
    }

    bool lock(int num, int user) {
        if (locked[num] == -1) {
            locked[num] = user;
            return true;
        }
        return false;
    }

    bool unlock(int num, int user) {
        if (locked[num] == user) {
            locked[num] = -1;
            return true;
        }
        return false;
    }

    bool upgrade(int num, int user) {
        int x = num;
        while (x != -1) {
            if (locked[x] != -1) {
                return false;
            }
            x = parent[x];
        }
        bool find = false;
        vector<int> stk = children[num];
        while (!stk.empty()) {
            int x = stk.back();
            stk.pop_back();
            if (locked[x] != -1) {
                find = true;
                locked[x] = -1;
            }
            for (int y : children[x]) {
                stk.push_back(y);
            }
        }
        if (!find) {
            return false;
        }
        locked[num] = user;
        return true;
    }

private:
    vector<int> locked;
    vector<int> parent;
    vector<vector<int>> children;
};

/**
 * Your LockingTree object will be instantiated and called as such:
 * LockingTree* obj = new LockingTree(parent);
 * bool param_1 = obj->lock(num,user);
 * bool param_2 = obj->unlock(num,user);
 * bool param_3 = obj->upgrade(num,user);
 */
}

// 解法 3 · 广度优先搜索
// This solution replaces the recursive `dfs` for the descendant traversal with an iterative BFS using a queue. The logic remains identical: `lock` and `unlock` are O(1) operations, while `upgrade` requires ancestor and descendant checks. BFS processes nodes level by level, which can be more cache-friendly in some cases and avoids potential stack overflow issues with very deep trees.
// 时间: 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/operations-on-tree.md
namespace method3 {
class LockingTree {
private:
    vector<int> parent;
    vector<vector<int>> child;
    vector<int> locked;

public:
    LockingTree(vector<int>& parent) : parent(parent), locked(parent.size()) {
        int n = parent.size();
        child.resize(n);
        for (int node = 1; node < n; node++) {
            child[parent[node]].push_back(node);
        }
    }

    bool lock(int num, int user) {
        if (locked[num]) {
            return false;
        }
        locked[num] = user;
        return true;
    }

    bool unlock(int num, int user) {
        if (locked[num] != user) {
            return false;
        }
        locked[num] = 0;
        return true;
    }

    bool upgrade(int num, int user) {
        int node = num;
        while (node != -1) {
            if (locked[node]) {
                return false;
            }
            node = parent[node];
        }

        int lockedCount = 0;
        queue<int> q;
        q.push(num);

        while (!q.empty()) {
            node = q.front(); q.pop();
            if (locked[node]) {
                locked[node] = 0;
                lockedCount++;
            }
            for (int nei : child[node]) {
                q.push(nei);
            }
        }

        // 边界自测  令 lockedCount 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
        if (lockedCount > 0) {
            locked[num] = user;
            return true;
        }
        return false;
    }
};
}

using LockingTree = method1::LockingTree;
