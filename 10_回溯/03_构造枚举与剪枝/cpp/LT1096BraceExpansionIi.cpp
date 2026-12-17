// LeetCode 1096 · 花括号展开 II / Brace Expansion II · Hard
// 配套笔记  ../LT_1096_回溯_花括号展开_II.md
// 手算样例 1（参数列表 → 参考结果）  ["{a,b}{c,{d,e}}"] → ["ac","ad","ae","bc","bd","be"]
// 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
// 10_回溯 / 03_构造枚举与剪枝 · 全局 #1132
// https://leetcode.cn/problems/brace-expansion-ii/
// 递归、语法分析、写法二：用栈模拟递归
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1096.Brace%20Expansion%20II/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/142/d/1096.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归
// 以 dfs(expression) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 表达式含并、连接与多层花括号，求展开后的去重有序集合。表达式长 $≤ 60$，可递归把最内层花括号展开后拼回再处理。 找到第一个 `}` 及其匹配的 `{`，前缀 $a$、选项 $b_i$、后缀 $c$ 拼成 $a+b_i+c$ 继续递归；不再含括号则加入集合。 集合去重后排序输出。
// 时间复杂度 O(3^{n/6})，空间复杂度 O(n 3^{n/7})。其中 n 为表达式 expression 的长度。最坏时间出现在 \{\ldots\{a,b,c\},a,b\} 这种逐层套上三路并集的表达式上：每增加 6 个字符，递归树就大约变成原来的 3 倍，各层字符串长度之和为 \Theta(3^{n/6})。连续拼接的 \{a,b,c\} 会生成 \Theta(3^{n/7}) 个长度为 O(n) 的字符串，去重后的结果集占 O(n 3^{n/7}) 空间，排序它们的开销是 O(n^2 3^{n/7})，仍低于上面的时间上界。递归栈深度为 O(n)，栈上字符串共 O(n^2)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1096.Brace%20Expansion%20II/README.md
namespace method1 {
class Solution {
public:
    vector<string> braceExpansionII(string expression) {
        dfs(expression);
        return vector<string>(s.begin(), s.end());
    }

private:
    set<string> s;

    void dfs(string exp) {
        int j = exp.find_first_of('}');
        if (j == string::npos) {
            s.insert(exp);
            return;
        }
        int i = exp.rfind('{', j);
        string a = exp.substr(0, i);
        string c = exp.substr(j + 1);
        stringstream ss(exp.substr(i + 1, j - i - 1));
        string b;
        while (getline(ss, b, ',')) {
            dfs(a + b + c);
        }
    }
};
}

// 解法 2 · 语法分析
// 方法一每选中一个选项，就把还没展开的后缀再复制一份递归处理。像 $\{\ldots\{a,b,c\},a,b\}$ 这样层层嵌套时，同一段后缀被重复扫描，时间达到 $O(3^{n/6})$，不同单词却可能只有常数个。 逗号只出现在花括号里，表示并；括号外相邻的因子表示连接。按这个文法从左到右解析，每个子表达式只求一次集合。 因子是一段连续小写字母，或一对花括号中的表达式。连接把当前集合与因子集合做笛卡尔积，逗号把若干连接结果取并。哈希集合负责去重，全部解析完再按字典序排序。
// 时间复杂度 O(n^2 3^{n/7})，空间复杂度 O(n 3^{n/7})。其中 n 为表达式长度。最坏情况是连续拼接的 `{a,b,c}`，需要生成 \Theta(3^{n/7}) 个长度为 O(n) 的字符串；构造这些字符串是 O(n 3^{n/7})，排序是 O(n^2 3^{n/7})。嵌套的三路并集在本方法里每层集合大小为 O(1)，时间只需 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1096.Brace%20Expansion%20II/README.md
namespace method2 {
class Solution {
public:
    vector<string> braceExpansionII(string expression) {
        exp = std::move(expression);
        i = 0;
        set<string> ans = parseExpr();
        return vector<string>(ans.begin(), ans.end());
    }

private:
    string exp;
    int i = 0;

    set<string> parseExpr() {
        set<string> res = parseTerm();
        while (i < exp.size() && exp[i] == ',') {
            ++i;
            set<string> other = parseTerm();
            res.insert(other.begin(), other.end());
        }
        return res;
    }

    set<string> parseTerm() {
        set<string> res{""};
        while (i < (int) exp.size() && exp[i] != ',' && exp[i] != '}') {
            set<string> cur;
            if (exp[i] == '{') {
                ++i;
                cur = parseExpr();
                ++i;
            } else {
                int j = i + 1;
                while (j < (int) exp.size() && exp[j] >= 'a' && exp[j] <= 'z') {
                    ++j;
                }
                cur.insert(exp.substr(i, j - i));
                i = j;
            }
            set<string> nxt;
            for (const string& a : res) {
                for (const string& b : cur) {
                    nxt.insert(a + b);
                }
            }
            res.swap(nxt);
        }
        return res;
    }
};
}

// 解法 3 · 写法二：用栈模拟递归
// 把递归改写成非递归写法。 简单来说，在往下「递」的时候，计算机会把当前函数中的局部变量保存到一个栈中（这个栈由计算机管理）；下层递归函数「归」之后，再从栈中把保存的变量取出。我们可以手动模拟这个过程，具体实现如下。
// 时间复杂度：O(n^2 3^{n/7})，其中 n 是 expression 的长度。瓶颈在排序上，需要 O(3^{n/7}log (3^{n/7})) = O(n 3^{n/7}) 次比较，每次比两个长为 O(n) 的字符串需要 O(n) 的时间，所以排序的时间复杂度为 O(n^2 3^{n/7})。 空间复杂度：O(3^{n/7})。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/142/d/1096.md
namespace method3 {
class Solution {
public:
    vector<string> braceExpansionII(string expression) {
        using Set = unordered_set<string>;
        stack<pair<Set, Set>> stk;
        Set res;
        Set cur = {""}; // 加个空串，简化后续判断逻辑

        for (char ch : expression) {
            if (islower(ch)) { // 字母
                Set new_set;
                for (auto& s : cur) {
                    new_set.insert(s + ch); // 把 ch 添加到 cur 每个字符串的末尾
                }
                cur = move(new_set);
            } else if (ch == ',') { // 取并集
                res.insert(cur.begin(), cur.end()); // 把 cur 中的字符串都添加到 res 中
                cur = {""};
            } else if (ch == '{') { // 递
                // 模拟递归
                stk.emplace(move(res), move(cur)); // 递归前，把局部变量 res 和 cur 保存到栈中
                res = {}; // 递归，初始化 res 和 cur
                cur = {""};
            } else { // 归
                res.insert(cur.begin(), cur.end());
                auto sub_res = move(res); // 递归结束，返回值为 sub_res

                // 从栈中恢复递归之前保存的局部变量
                res = move(stk.top().first);
                cur = move(stk.top().second);
                stk.pop();

                // 计算 cur 和 sub_res 的笛卡尔积
                Set new_set;
                for (auto& s : cur) {
                    for (auto& t : sub_res) {
                        new_set.insert(s + t);
                    }
                }
                cur = move(new_set);
            }
        }

        res.insert(cur.begin(), cur.end());
        vector<string> ans(res.begin(), res.end());
        // 直接重排 ans 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        ranges::sort(ans);
        return ans;
    }
};
}

using Solution = method1::Solution;
