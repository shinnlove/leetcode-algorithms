// LeetCode 3484 · 设计电子表格 / Design Spreadsheet · Medium
// 配套笔记  ../LT_3484_数据结构设计_设计电子表格.md
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #1816
// https://leetcode.cn/problems/design-spreadsheet/
// 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3484.Design%20Spreadsheet/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 单元格按引用读写，公式固定为 $=X+Y$，其中 $X,Y$ 是引用或整数。调用次数 $10^4$，用哈希表即可，不必开完整网格。 未赋值的引用视为 $0$，重置即删除键。 $getValue$ 去掉等号后按 $+$ 拆开：数字段直接转换，引用段用 $d.get(cell,0)$。
// 时间复杂度 O(L)，空间复杂度 O(L)。其中 L 为公式的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3484.Design%20Spreadsheet/README.md
namespace method1 {
class Spreadsheet {
private:
    unordered_map<string, int> d;

public:
    Spreadsheet(int rows) {}

    void setCell(string cell, int value) {
        d[cell] = value;
    }

    void resetCell(string cell) {
        d.erase(cell);
    }

    int getValue(string formula) {
        int ans = 0;
        stringstream ss(formula.substr(1));
        string cell;
        while (getline(ss, cell, '+')) {
            if (isdigit(cell[0])) {
                ans += stoi(cell);
            } else {
                ans += d.count(cell) ? d[cell] : 0;
            }
        }
        return ans;
    }
};

/**
 * Your Spreadsheet object will be instantiated and called as such:
 * Spreadsheet* obj = new Spreadsheet(rows);
 * obj->setCell(cell,value);
 * obj->resetCell(cell);
 * int param_3 = obj->getValue(formula);
 */
}

using Spreadsheet = method1::Spreadsheet;
