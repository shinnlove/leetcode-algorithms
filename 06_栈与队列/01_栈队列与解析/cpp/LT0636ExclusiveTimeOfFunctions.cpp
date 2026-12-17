// LeetCode 636 · 函数的独占时间 / Exclusive Time of Functions · Medium
// 配套笔记  ../LT_0636_栈与队列_函数的独占时间.md
// 函数开始结束日志按时间差结算，结束时间包含当前单位。
// 手算样例 1（参数列表 → 参考结果）  [2,["0:start:0","1:start:2","1:end:5","0:end:6"]] → [3,4]
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #374
// https://leetcode.cn/problems/exclusive-time-of-functions/
// 栈 + 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0636.Exclusive%20Time%20of%20Functions/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 栈 + 模拟
// 函数可嵌套，日志给出起止时刻，要求每函数的独占时间。若按时间轴逐秒模拟，区间可达 $10^9$。 嵌套结构对应栈：新函数启动时，把栈顶已跑过的片段结算到 $pre$；结束时把闭区间 $[pre, cur]$ 加给自己，并把 $pre$ 接到 $cur+1$。一次扫完日志。 我们定义一个栈 $stk$，用于存储当前正在执行的函数的标识符。同时，我们定义一个数组 $ans$，用于存储每个函数的独占时间，初始时每个函数的独占时间都为 $0$。用一个变量 $pre$ 记录上一个时间戳。 遍历日志数组，对于每一条日志，我们首先将其按照冒号分隔，得到函数标识符 $i$，操作类型 $op$ 和时间戳 $t$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为日志数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0636.Exclusive%20Time%20of%20Functions/README.md
namespace method1 {
class Solution {
public:
    vector<int> exclusiveTime(int n, vector<string>& logs) {
        vector<int> ans(n);
        stack<int> stk;
        int pre = 0;
        for (const auto& log : logs) {
            int i, cur;
            char c[10];
            sscanf(log.c_str(), "%d:%[^:]:%d", &i, c, &cur);
            if (c[0] == 's') {
                if (stk.size()) {
                    ans[stk.top()] += cur - pre;
                }
                stk.push(i);
                pre = cur;
            } else {
                ans[stk.top()] += cur - pre + 1;
                stk.pop();
                pre = cur + 1;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
