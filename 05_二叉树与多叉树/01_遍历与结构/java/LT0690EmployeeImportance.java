package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;
import java.util.stream.Collectors;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 690 · 员工的重要性 / Employee Importance · Medium
 * 配套笔记  ../LT_0690_二叉树与多叉树_员工的重要性.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,5,[2,3]],[2,3,[]],[3,3,[]]],1] → 11
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1201
 * https://leetcode.cn/problems/employee-importance/
 * 哈希表 + DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0690.Employee%20Importance/README.md
 */
public class LT0690EmployeeImportance {
    public int getImportance(List<Employee> employees, int id) {
        return new Method1.Solution().getImportance(employees, id);
    }

    /**
     * 解法 1 · 哈希表 + DFS
     * 重要度是自身加全部下属的递归和。员工以列表给出，按 id 查找下属是线性。 先把 id 映到对象，再从给定 id DFS：返回 `importance` 加上各下属递归结果之和。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是员工的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0690.Employee%20Importance/README.md
     */
    public static class Method1 {
        /*
        // Definition for Employee.
        public static class Employee {
            public int id;
            public int importance;
            public List<Integer> subordinates;
        };
        */

        public static class Solution {
            private final Map<Integer, Employee> d = new HashMap<>();

            public int getImportance(List<Employee> employees, int id) {
                for (var e : employees) {
                    d.put(e.id, e);
                }
                return dfs(id);
            }

            private int dfs(int i) {
                Employee e = d.get(i);
                // 1. 样例 1 中，观察本行执行后 s 的变化（节选）  5 → 3 → 3。
                int s = e.importance;
                for (int j : e.subordinates) {
                    // 2. 本轮对 s 的贡献是 dfs(j)。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += dfs(j);
                }
                return s;
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0601_0700/s0690_employee_importance/Solution.java
     */
    public static class Method2 {
        /*
        // Definition for Employee.
        public static class Employee {
            public int id;
            public int importance;
            public List<Integer> subordinates;
        };
        */
        public static class Solution {
            public int getImportance(List<Employee> employees, int id) {
                Map<Integer, Employee> map = new HashMap<>();
                for (Employee emp : employees) {
                    map.put(emp.id, emp);
                }
                return calculateImportance(id, map);
            }

            private int calculateImportance(int id, Map<Integer, Employee> map) {
                Employee employee = map.get(id);
                // 样例 1 中，观察本行执行后 sum 的变化（节选）  5 → 3 → 3。
                int sum = employee.importance;
                for (int sub : employee.subordinates) {
                    sum += calculateImportance(sub, map);
                }
                return sum;
            }
        }
    }


    /**
     * 解法 3 · 省去散列表的实现
     * 与首解相比，省去散列表。 完整实现位于本题的 Java 文件。返回处 `return total` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_690.java
     */
    public static class Method3 {
        public static class Solution {

        int total = 0;

        public int getImportance(List<Employee> employees, int id) {
            Employee manager =
                    employees.stream().filter(e -> e.id == id).collect(Collectors.toList()).get(0);
            // 本轮对 total 的贡献是 manager.importance。手推时保留累加前后的两个值，检查是否多算了一次。
            total += manager.importance;
            manager.subordinates.forEach(subId -> getImportance(employees, subId));

            /*The above line is equivalent to below for loop*/
            //            for (int subId : manager.subordinates) {
            //                getImportance(employees, subId);
            //            }

            return total;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(690, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":690,\"name\":\"getImportance\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,5,[2,3]],[2,3,[]],[3,3,[]]],1],\"expected\":11},{\"inputs\":[[[1,2,[5]],[5,-3,[]]],5],\"expected\":-3}]}";
}
