// LeetCode 895 · 最大频率栈 / Maximum Frequency Stack · Hard
// 配套笔记  ../LT_0895_数据结构设计_最大频率栈.md
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #750
// https://leetcode.cn/problems/maximum-frequency-stack/
// 哈希表 + 优先队列（大根堆）、双哈希表、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0895.Maximum%20Frequency%20Stack/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-frequency-stack.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 优先队列（大根堆）
// 弹出当前频率最高且最近压入的值。操作达 $2· 10^4$，每次扫描栈不可行。需要同时知道频率与时间戳。 哈希表记频率，优先队列按频率、时间从高到低取值，Python 小顶堆对两个键取负。弹出堆顶后把该值频率减一；上一个频率的记录会重新代表这个值。例如两次压入 5 后可以连续弹出两次 5。 根据题目描述，我们需要设计一个支持弹出“出现频率最高”的元素的数据结构。如果存在多个元素出现频率相同，那么弹出最接近栈顶的元素。 我们可以使用哈希表 $cnt$ 记录每个元素出现的频率，用一个优先队列（大根堆） $q$ 维护元素频率以及对应的压栈时间戳。
// 执行压栈操作时，我们先将当前时间戳加一，即 ts ← ts + 1；然后将元素 val 的频率加一，即 cnt[val] ← cnt[val] + 1，最后将三元组 (cnt[val], ts, val) 加入优先队列 q 中。压栈操作的时间复杂度为 O(log n)。 执行弹栈操作时，我们直接从优先队列 q 中弹出一个元素即可。由于优先队列 q 中的元素按照频率降序排序，因此弹出的元素一定是出现频率最高的元素。如果存在多个元素出现频率相同，那么弹出最接近栈顶的元素，即弹出时间戳最大的元素。弹出后，我们将弹出元素的频率减一，即 cnt[val] ← cnt[val] - 1。弹栈操作的时间复杂度为 O(log n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0895.Maximum%20Frequency%20Stack/README.md
namespace method1 {
class FreqStack {
public:
    FreqStack() {
    }

    void push(int val) {
        ++cnt[val];
        q.emplace(cnt[val], ++ts, val);
    }

    int pop() {
        auto [a, b, val] = q.top();
        q.pop();
        --cnt[val];
        return val;
    }

private:
    unordered_map<int, int> cnt;
    priority_queue<tuple<int, int, int>> q;
    int ts = 0;
};

/**
 * Your FreqStack object will be instantiated and called as such:
 * FreqStack* obj = new FreqStack();
 * obj->push(val);
 * int param_2 = obj->pop();
 */
}

// 解法 2 · 双哈希表
// 堆里会留下过期的频率记录。若按频率分桶，第 $f$ 层是一个栈，专放当前频率恰为 $f$ 的值。 压入时把值推进 $f+1$ 层并更新最大频率；弹出只取最高层栈顶，该层空了再降低最大频率。每次操作均摊 $O(1)$。 实际上，我们可以用一个变量 $mx$ 记录当前出现频率的最大值，用一个哈希表 $d$ 记录每个出现频率对应的元素列表，与方法一相同，用一个哈希表 $cnt$ 记录每个元素出现的频率。
// 在方法一中，为了能弹出符合要求的元素，我们维护了一个优先队列，每次都需要对优先队列进行操作，时间复杂度为 O(log n)。如果我们能够在 O(1) 的时间内找到符合要求的元素，那么整个数据结构每次操作的时间复杂度就可以降低到 O(1)。 执行压栈操作时，我们将元素的频率加一，即 cnt[val] ← cnt[val] + 1，然后将元素 val 加入哈希表 d 中对应的频率列表中，即 d[cnt[val]].push(val)。如果当前元素的频率大于 mx，则更新 mx，即 mx ← cnt[val]。压栈操作的时间复杂度为 O(1)。 执行弹栈操作时，我们从哈希表 d 中取出频率为 mx 的元素列表，弹出列表中的最后一个元素 val，然后将 val 从哈希表 d 中移除，即 d[mx].pop()。最后将 val 的频率减一，即 cnt[val] ← cnt[val] - 1。如果 d[mx] 列表为空，说明当前出现频率最大的元素已经全部弹出，我们需要将 mx 减一…
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0895.Maximum%20Frequency%20Stack/README.md
namespace method2 {
class FreqStack {
public:
    FreqStack() {
    }

    void push(int val) {
        ++cnt[val];
        d[cnt[val]].push(val);
        // mx 是滚动维护的历史最大值。新候选 cnt[val] 不能改进时保留原值。
        mx = max(mx, cnt[val]);
    }

    int pop() {
        int val = d[mx].top();
        --cnt[val];
        d[mx].pop();
        if (d[mx].empty()) --mx;
        return val;
    }

private:
    unordered_map<int, int> cnt;
    unordered_map<int, stack<int>> d;
    int mx = 0;
};

/**
 * Your FreqStack object will be instantiated and called as such:
 * FreqStack* obj = new FreqStack();
 * obj->push(val);
 * int param_2 = obj->pop();
 */
}

// 解法 3 · 枚举所有候选
// The most straightforward approach is to maintain a regular stack along with a frequency count for each element. When we need to pop, we find the maximum frequency among all elements, then scan backwards through the stack to find the most recent element with that frequency. While simple to understand, this requires scanning the entire stack on every pop operation.
// 时间: 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-frequency-stack.md
namespace method3 {
class FreqStack {
private:
    unordered_map<int, int> cnt;
    vector<int> stack;

public:
    FreqStack() {}

    void push(int val) {
        stack.push_back(val);
        cnt[val]++;
    }

    int pop() {
        int maxCnt = 0;
        for (auto& [_, frequency] : cnt) {
            // maxCnt 是滚动维护的历史最大值。新候选 frequency 不能改进时保留原值。
            maxCnt = max(maxCnt, frequency);
        }
        int i = stack.size() - 1;
        while (cnt[stack[i]] != maxCnt) {
            i--;
        }
        int val = stack[i];
        stack.erase(stack.begin() + i);
        cnt[val]--;
        return val;
    }
};
}

using FreqStack = method1::FreqStack;
