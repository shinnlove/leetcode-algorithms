// LeetCode 946 · 验证栈序列 / Validate Stack Sequences · Medium
// 配套笔记  ../LT_0946_栈与队列_验证栈序列.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5],[4,5,3,2,1]] → true
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #725
// https://leetcode.cn/problems/validate-stack-sequences/
// 栈模拟、双指针
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0946.Validate%20Stack%20Sequences/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/validate-stack-sequences.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 栈模拟
// 判断 $popped$ 是否为某次入栈顺序下的合法出栈。元素互不相同，按 $pushed$ 入栈，栈顶与下一个应出元素相等就弹出。能弹出全部则序列合法。 我们遍历 $pushed$ 数组，对于当前遍历到的元素 $x$，我们将其压入栈 $stk$ 中，然后判断栈顶元素是否和 $popped$ 数组中下一个要弹出的元素相等，如果相等，我们就将栈顶元素弹出并将 $popped$ 数组中下一个要弹出的元素的索引 $i$ 加一。最后，如果要弹出的元素都能按照 $popped$ 数组的顺序弹出，返回 $true$，否则返回 $false$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 pushed 数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0946.Validate%20Stack%20Sequences/README.md
namespace method1 {
class Solution {
public:
    bool validateStackSequences(vector<int>& pushed, vector<int>& popped) {
        stack<int> stk;
        int i = 0;
        for (int x : pushed) {
            stk.push(x);
            while (stk.size() && stk.top() == popped[i]) {
                stk.pop();
                ++i;
            }
        }
        return i == popped.size();
    }
};
}

// 解法 2 · 双指针
// Instead of using a separate stack, we can reuse the `pushed` array itself as the stack. The left portion of the array acts as our stack, eliminating the need for extra space. This works because as we process elements, we overwrite positions that are no longer needed.
// 时间: O(n) 空间: O(1) extra space.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/validate-stack-sequences.md
namespace method2 {
class Solution {
public:
    bool validateStackSequences(vector<int>& pushed, vector<int>& popped) {
        int l = 0, r = 0;
        for (int& num : pushed) {
            pushed[l++] = num;
            while (l > 0 && pushed[l - 1] == popped[r]) {
                r++;
                l--;
            }
        }
        return l == 0;
    }
};
}

using Solution = method1::Solution;
