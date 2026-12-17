// LeetCode 1381 · 设计一个支持增量操作的栈 / Design a Stack With Increment Operation · Medium
// 配套笔记  ../LT_1381_数据结构设计_设计一个支持增量操作的栈.md
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #907
// https://leetcode.cn/problems/design-a-stack-with-increment-operation/
// 数组模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1381.Design%20a%20Stack%20With%20Increment%20Operation/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数组模拟
// $increment$ 要把栈底 $k$ 个元素都加 $val$。若每次扫描栈内，三种操作各 $10^3$ 次尚可，但可以做到 $O(1)$：差分数组 $add[i]$ 表示位置 $i$ 及以下应加的增量。增量记在第 $min(k,size)-1$ 位；弹出时把该位增量传给下一层并清零，使懒标记随出栈下沉。 我们可以用一个数组 $stk$ 来模拟栈，用一个整数 $i$ 表示下一个入栈的元素位置。另外，我们还需要一个数组 $add$ 来记录每个位置上的增量累加值。 调用 $push(x)$ 时，如果 $i \lt maxSize$，我们将 $x$ 放入 $stk[i]$ 中，并将 $i$ 加一。 调用 $pop()$ 时，如果 $i ≤ 0$，说明栈为空，返回 $-1$。否则我们将 $i$ 减一，答案为 $stk[i] + add[i]$，然后我们将 $add[i - 1]$ 加上 $add[i]$，并将 $add[i]$ 清零。最后返回答案。
// 时间复杂度 O(1)，空间复杂度 O(n)。其中 n 是栈的最大容量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1381.Design%20a%20Stack%20With%20Increment%20Operation/README.md
namespace method1 {
class CustomStack {
public:
    CustomStack(int maxSize) {
        stk.resize(maxSize);
        add.resize(maxSize);
        i = 0;
    }

    void push(int x) {
        // 边界自测  令 i 恰好等于 stk.size()，不会进入这一分支。若改变比较符号，最小反例是什么？
        if (i < stk.size()) {
            stk[i++] = x;
        }
    }

    int pop() {
        if (i <= 0) {
            return -1;
        }
        int ans = stk[--i] + add[i];
        if (i > 0) {
            add[i - 1] += add[i];
        }
        add[i] = 0;
        return ans;
    }

    void increment(int k, int val) {
        if (i > 0) {
            add[min(k, i) - 1] += val;
        }
    }

private:
    vector<int> stk;
    vector<int> add;
    int i;
};

/**
 * Your CustomStack object will be instantiated and called as such:
 * CustomStack* obj = new CustomStack(maxSize);
 * obj->push(x);
 * int param_2 = obj->pop();
 * obj->increment(k,val);
 */
}

using CustomStack = method1::CustomStack;
