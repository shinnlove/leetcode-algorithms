// LeetCode 690 · 员工的重要性 / Employee Importance · Medium
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1201
// https://leetcode.cn/problems/employee-importance/
// 哈希表 + DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0690.Employee%20Importance/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + DFS
// 重要度是自身加全部下属的递归和。员工以列表给出，按 id 查找下属是线性。 先把 id 映到对象，再从给定 id DFS：返回 `importance` 加上各下属递归结果之和。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是员工的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0690.Employee%20Importance/README.md
namespace method1 {
/*
// Definition for Employee.
class Employee {
public:
    int id;
    int importance;
    vector<int> subordinates;
};
*/

class Solution {
public:
    int getImportance(vector<Employee*> employees, int id) {
        unordered_map<int, Employee*> d;
        for (auto& e : employees) {
            d[e->id] = e;
        }
        function<int(int)> dfs = [&](int i) -> int {
            int s = d[i]->importance;
            for (int j : d[i]->subordinates) {
                s += dfs(j);
            }
            return s;
        };
        return dfs(id);
    }
};
}

// 解法 2 · 深度优先搜索
// 代码使用递归调用。 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/690.%20Employee%20Importance
namespace method2 {
class Solution {
 public:
  int getImportance(vector<Employee*> employees, int id) {
    unordered_map<int, Employee*> idToEmployee;

    for (Employee* employee : employees)
      idToEmployee[employee->id] = employee;

    return dfs(id, idToEmployee);
  }

 private:
  int dfs(int id, const unordered_map<int, Employee*>& idToEmployee) {
    int values = 0;

    for (const int subId : idToEmployee.at(id)->subordinates)
      values += dfs(subId, idToEmployee);

    return idToEmployee.at(id)->importance + values;
  }
};
}


using Solution = method1::Solution;
