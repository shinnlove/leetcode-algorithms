// LeetCode 2241 · 设计一个 ATM 机器 / Design an ATM Machine · Medium
// 配套笔记  ../LT_2241_数据结构设计_设计一个_ATM_机器.md
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #1594
// https://leetcode.cn/problems/design-an-atm-machine/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2241.Design%20an%20ATM%20Machine/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 面额只有五种，存取调用合计 $5000$ 次，金额可达 $10^9$。按张模拟每一种组合不可行，题目要求尽量用大面额，这正是贪心取整。 用长度为 $5$ 的数组记下库存。存款按位累加。取款从 $500$ 到 $20$ 依次取 $min(⌊ amount/d_i ⌋, cnt[i])$ 张；若最后仍有余额则整笔失败且不改库存，否则再扣减。面额数是常数，单次 $O(1)$。
// 对于 deposit 操作，我们只需要将对应面额的钞票数量加上即可。时间复杂度 O(1)。 对于 withdraw 操作，我们从大到小枚举每种面额的钞票，取出尽可能多且不超过 amount 的钞票，然后将 amount 减去取出的钞票面额之和，如果最后 amount 仍大于 0，说明无法取出 amount 的钞票，返回 -1 即可。否则，返回取出的钞票数量即可。时间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2241.Design%20an%20ATM%20Machine/README.md
namespace method1 {
class ATM {
public:
    ATM() {
    }

    void deposit(vector<int> banknotesCount) {
        for (int i = 0; i < banknotesCount.size(); ++i) {
            cnt[i] += banknotesCount[i];
        }
    }

    vector<int> withdraw(int amount) {
        vector<int> ans(m);
        for (int i = m - 1; ~i; --i) {
            ans[i] = min(1ll * amount / d[i], cnt[i]);
            amount -= ans[i] * d[i];
        }
        // 边界自测  令 amount 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
        if (amount > 0) {
            return {-1};
        }
        for (int i = 0; i < m; ++i) {
            cnt[i] -= ans[i];
        }
        return ans;
    }

private:
    static constexpr int d[5] = {20, 50, 100, 200, 500};
    static constexpr int m = size(d);
    long long cnt[m] = {0};
};

/**
 * Your ATM object will be instantiated and called as such:
 * ATM* obj = new ATM();
 * obj->deposit(banknotesCount);
 * vector<int> param_2 = obj->withdraw(amount);
 */
}

using ATM = method1::ATM;
