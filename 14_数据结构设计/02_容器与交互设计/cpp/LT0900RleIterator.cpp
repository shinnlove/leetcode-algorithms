// LeetCode 900 · RLE 迭代器 / RLE Iterator · Medium
// 配套笔记  ../LT_0900_数据结构设计_RLE_迭代器.md
// 手算样例 1（参数列表 → 参考结果）  [["RLEIterator","next","next","next","next"],[[[3,8,0,9,2,5]],[2],[1],[1],[2]]] → [null,8,8,5,-1]
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #1821
// https://leetcode.cn/problems/rle-iterator/
// 维护两个指针
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0900.RLE%20Iterator/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 维护两个指针
// 游程次数可达 $10^9$，若将编码展开成完整序列，空间无法承受；每次 `next` 的 $n$ 同样可达 $10^9$，按元素逐个消耗也不现实。 因此必须直接在压缩表示上消耗。当前游程剩余量为 $encoding[i]-j$，若小于待消耗的 $n$，则整段跳过并把 $i$ 前进 $2$；否则只在本段内推进 $j$。两个指针只向前移动，全部查询合计线性扫描一遍编码。
// 时间复杂度 O(n + q)，空间复杂度 O(n)。其中 n 是游程编码的长度，而 q 是调用 `next(n)` 的次数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0900.RLE%20Iterator/README.md
namespace method1 {
class RLEIterator {
public:
    RLEIterator(vector<int>& encoding) {
        this->encoding = encoding;
    }

    int next(int n) {
        // 边界自测  令 i 恰好等于 encoding.size()，不会进入循环体。若改变比较符号，最小反例是什么？
        while (i < encoding.size()) {
            if (encoding[i] - j < n) {
                n -= (encoding[i] - j);
                i += 2;
                j = 0;
            } else {
                j += n;
                return encoding[i + 1];
            }
        }
        return -1;
    }

private:
    vector<int> encoding;
    int i = 0;
    int j = 0;
};

/**
 * Your RLEIterator object will be instantiated and called as such:
 * RLEIterator* obj = new RLEIterator(encoding);
 * int param_1 = obj->next(n);
 */
}

using RLEIterator = method1::RLEIterator;
