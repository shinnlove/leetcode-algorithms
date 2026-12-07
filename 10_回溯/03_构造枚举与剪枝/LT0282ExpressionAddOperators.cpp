// LeetCode 282 · 给表达式添加运算符 / Expression Add Operators · Hard
// 10_回溯 / 03_构造枚举与剪枝 · 全局 #511
// https://leetcode.cn/problems/expression-add-operators/
// DFS
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/282.%20Expression%20Add%20Operators
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。
// 时间 O(n4^{n - 1})，空间 O(n^2)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/282.%20Expression%20Add%20Operators
namespace method1 {
class Solution {
 public:
  vector<string> addOperators(string num, int target) {
    vector<string> ans;
    dfs(num, target, 0, 0, 0, {}, ans);
    return ans;
  }

 private:
  string join(const vector<string>& path) {
    string joined;
    for (const string& s : path)
      joined += s;
    return joined;
  }

  void dfs(const string& num, int target, int start, long prev, long eval,
           vector<string>&& path, vector<string>& ans) {
    if (start == num.length()) {
      if (eval == target)
        ans.push_back(join(path));
      return;
    }

    for (int i = start; i < num.length(); ++i) {
      if (i > start && num[start] == '0')
        return;
      const string& s = num.substr(start, i - start + 1);
      const long curr = stol(s);
      if (start == 0) {
        path.push_back(s);
        dfs(num, target, i + 1, curr, curr, std::move(path), ans);
        path.pop_back();
      } else {
        for (const string& op : {"+", "-", "*"}) {
          path.push_back(op + s);
          if (op == "+")
            dfs(num, target, i + 1, curr, eval + curr, std::move(path), ans);
          else if (op == "-")
            dfs(num, target, i + 1, -curr, eval - curr, std::move(path), ans);
          else
            dfs(num, target, i + 1, prev * curr, eval - prev + prev * curr,
                std::move(path), ans);
          path.pop_back();
        }
      }
    }
  }
};
}

// 解法 2 · 逐项维护状态
// 完整实现位于本题的 C++ 文件。返回处 `return stream.str()` 给出了这一版最终取值的位置。
// 时间 O(4^n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/expression-add-operators.cpp
namespace method2 {
// Time:  O(4^n)
// Space: O(n)

class Solution {
public:
    vector<string> addOperators(string num, int target) {
        vector<string> result;
        vector<string> expr;
        int val = 0;
        string val_str;
        for (int i = 0; i < num.length(); ++i) {
            val = val * 10 + num[i] - '0';
            val_str.push_back(num[i]);
            // Avoid overflow and "00...".
            if (to_string(val) != val_str) {
                break;
            }
            expr.emplace_back(val_str);
            addOperatorsDFS(num, target, i + 1, 0, val, &expr, &result);
            expr.pop_back();
        }
        return result;
    }

    void addOperatorsDFS(const string& num, const int& target, const int& pos,
                         const int& operand1, const int& operand2,
                         vector<string> *expr, vector<string> *result) {
        if (pos == num.length() && operand1 + operand2 == target) {
            result->emplace_back(join(*expr));
        } else {
            int val = 0;
            string val_str;
            for (int i = pos; i < num.length(); ++i) {
                val = val * 10 + num[i] - '0';
                val_str.push_back(num[i]);
                // Avoid overflow and "00...".
                if (to_string(val) != val_str) {
                    break;
                }
    
                // Case '+':
                expr->emplace_back("+" + val_str);
                addOperatorsDFS(num, target, i + 1, operand1 + operand2, val, expr, result);
                expr->pop_back();
    
                // Case '-':
                expr->emplace_back("-" + val_str);
                addOperatorsDFS(num, target, i + 1, operand1 + operand2, -val, expr, result);
                expr->pop_back();
        
                // Case '*':
                expr->emplace_back("*" + val_str);
                addOperatorsDFS(num, target, i + 1, operand1, operand2 * val, expr, result);
                expr->pop_back();
            }
        }
    }
    
    string join(const vector<string>& expr) {
        ostringstream stream;
        copy(expr.cbegin(), expr.cend(), ostream_iterator<string>(stream));
        return stream.str();
    }
};
}

using Solution = method1::Solution;
