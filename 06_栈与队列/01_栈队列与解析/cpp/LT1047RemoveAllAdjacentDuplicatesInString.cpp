// LeetCode 1047 · 删除字符串中的所有相邻重复项 / Remove All Adjacent Duplicates In String · Easy
// 配套笔记  ../LT_1047_栈与队列_删除字符串中的所有相邻重复项.md
// 相邻相同字符两两抵消。
// 手算样例 1（参数列表 → 参考结果）  ["abbaca"] → "ca"
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #345
// https://leetcode.cn/problems/remove-all-adjacent-duplicates-in-string/
// 栈、状态遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1047.Remove%20All%20Adjacent%20Duplicates%20In%20String/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/137/b/1047.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 栈
// 反复扫描删除相邻相等对， $n≤ 10^5$ 时可能多次重扫。一次删除后新的相邻对应立即可见，适合用栈维护「当前压缩结果」。 读入字符若与栈顶相同则弹出（消掉这一对），否则入栈。 扫完后栈中剩余字符即为消除完毕的串。 遍历字符串 `s` 中的每个字符 `c`，若栈为空或者栈顶值不等于字符 `c`，将 `c` 入栈，否则栈顶元素出栈。 最后返回栈中元素所组成的字符串。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1047.Remove%20All%20Adjacent%20Duplicates%20In%20String/README.md
namespace method1 {
class Solution {
public:
    string removeDuplicates(string s) {
        string stk;
        for (char c : s) {
            if (!stk.empty() && stk[stk.size() - 1] == c) {
                stk.pop_back();
            } else {
                stk += c;
            }
        }
        return stk;
    }
};
}

// 解法 2 · 逐项维护状态
// 思考：消除顺序是否影响最终结果？如果不影响，那么可以从左到右消除。 情况一：不重叠的相邻重复项。 设 $s = … a_1a_2… b_1b_2…$ 其中 $a_1=a_2$ 且 $b_1=b_2$。$(a_1,a_2)$ 和 $(b_1,b_2)$ 谁先谁后消除，产生的新字符串是完全一致的。 情况二：重叠的相邻重复项。 设 $s = … a_1a_2a_3…$ 其中 $a_1=a_2=a_3$。如果先消除 $(a_1,a_2)$，则剩下 $a_3$；如果先消除 $(a_2,a_3)$，则剩下 $a_1$。由于 $a_1=a_3$，所以两种消除方式产生的新字符串是完全一致的。 所以不同的消除顺序不影响最终结果，我们可以从左到右消除。 思考：如何知道左侧最近未被消除的字母？ 以 $s = abbaca$ 为例。先消除 $bb$，得到 $a\_\_aca$。
// 时间复杂度：O(n)，其中 n 是 s 的长度。 空间复杂度：O(n) 或 O(1)。原地做法见 C 语言写法二。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/137/b/1047.md
namespace method2 {
class Solution {
public:
    string removeDuplicates(string s) {
        string st;
        for (char ch : s) {
            if (!st.empty() && st.back() == ch) {
                st.pop_back();
            } else {
                st += ch;
            }
        }
        return st;
    }
};
}

using Solution = method1::Solution;
