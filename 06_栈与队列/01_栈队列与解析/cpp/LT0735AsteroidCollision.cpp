// LeetCode 735 · 小行星碰撞 / Asteroid Collision · Medium
// 配套笔记  ../LT_0735_栈与队列_小行星碰撞.md
// 只有右行与后续左行相遇时才碰撞。
// 手算样例 1（参数列表 → 参考结果）  [[5,10,-5]] → [5,10]
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #110
// https://leetcode.cn/problems/asteroid-collision/
// 栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0735.Asteroid%20Collision/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 栈
// 行星只在「右行遇到左行」时相撞，同向或相离都不会撞。 $n≤ 10^4$，模拟每一对碰撞需要按存活序列处理，栈正好保存仍向右、尚未被摧毁的行星。 正数不会与左侧相撞，直接入栈。负数则不断与栈顶的正数比质量：栈顶更小则爆炸并继续，相等则双方消失，栈顶更大则当前行星消失。 从左到右扫一遍，每个行星至多入栈出栈一次，时间 $O(n)$。 我们从左到右遍历每个小行星 $x$，由于每个小行星可能与之前的多个小行星发生碰撞，考虑用栈来存储。 - 对于当前小行星，如果 $x \gt 0$，那么它一定不会跟前面的小行星发生碰撞，我们可以直接将 $x$ 入栈。 - 否则，如果栈不为空并且栈顶元素大于 $0$，且栈顶元素小于 $-x$，那么栈顶元素对应的小行星会发生爆炸，我们循环将栈顶元素出栈，直到不满足条件。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 asteroids 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0735.Asteroid%20Collision/README.md
namespace method1 {
class Solution {
public:
    vector<int> asteroidCollision(vector<int>& asteroids) {
        vector<int> stk;
        for (int x : asteroids) {
            // 边界自测  令 x 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (x > 0) {
                stk.push_back(x);
            } else {
                while (stk.size() && stk.back() > 0 && stk.back() < -x) {
                    stk.pop_back();
                }
                if (stk.size() && stk.back() == -x) {
                    stk.pop_back();
                } else if (stk.empty() || stk.back() < 0) {
                    stk.push_back(x);
                }
            }
        }
        return stk;
    }
};
}

using Solution = method1::Solution;
