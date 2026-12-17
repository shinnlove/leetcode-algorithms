// LeetCode 1441 · 用栈操作构建数组 / Build an Array With Stack Operations · Medium
// 配套笔记  ../LT_1441_栈与队列_用栈操作构建数组.md
// 手算样例 1（参数列表 → 参考结果）  [[1,3],3] → ["Push","Push","Pop","Push"]
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #1354
// https://leetcode.cn/problems/build-an-array-with-stack-operations/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1441.Build%20an%20Array%20With%20Stack%20Operations/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 流是 $1,2,\ldots,n$， $target$ 严格递增。对 $target$ 中未出现的数必须 $Push$ 再立刻 $Pop$，出现的数只 $Push$。 用指针 $cur$ 表示下一个读入的数，对每个目标值 $x$，先把空隙填成 Push/Pop，再 Push $x$。 $n≤ 100$，模拟即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 target 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1441.Build%20an%20Array%20With%20Stack%20Operations/README.md
namespace method1 {
class Solution {
public:
    vector<string> buildArray(vector<int>& target, int n) {
        vector<string> ans;
        int cur = 1;
        for (int x : target) {
            // 边界自测  令 cur 恰好等于 x，不会进入循环体。若改变比较符号，最小反例是什么？
            while (cur < x) {
                ans.push_back("Push");
                ans.push_back("Pop");
                ++cur;
            }
            ans.push_back("Push");
            ++cur;
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
