// LeetCode 604 · 迭代压缩字符串 / Design Compressed String Iterator · Easy
// 配套笔记  ../LT_0604_数据结构设计_迭代压缩字符串.md
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #1910
// https://leetcode.cn/problems/design-compressed-string-iterator/
// 解析存储、Demand-Computation
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0604.Design%20Compressed%20String%20Iterator/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/604.%20Design%20Compressed%20String%20Iterator
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 解析存储
// `next` 可能被多次调用，每次从压缩串现场解析数字，指针管理容易出错且重复扫描。 构造时按「字母 + 十进制次数」拆成 $(c, x)$ 列表，查询时只维护下标 $p$ 并递减次数。摊还后每次 $O(1)$。
// 初始化的时间复杂度为 O(n)，其余操作的时间复杂度为 O(1)。其中 n 为 compressedString 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0604.Design%20Compressed%20String%20Iterator/README.md
namespace method1 {
class StringIterator {
public:
    StringIterator(string compressedString) {
        int n = compressedString.size();
        int i = 0;
        // 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while (i < n) {
            char c = compressedString[i];
            int x = 0;
            while (++i < n && isdigit(compressedString[i])) {
                x = x * 10 + (compressedString[i] - '0');
            }
            d.push_back({c, x});
        }
    }

    char next() {
        if (!hasNext()) return ' ';
        char ans = d[p].first;
        if (--d[p].second == 0) {
            ++p;
        }
        return ans;
    }

    bool hasNext() {
        return p < d.size() && d[p].second > 0;
    }

private:
    vector<pair<char, int>> d;
    int p = 0;
};

/**
 * Your StringIterator object will be instantiated and called as such:
 * StringIterator* obj = new StringIterator(compressedString);
 * char param_1 = obj->next();
 * bool param_2 = obj->hasNext();
 */
}

// 解法 2 · Demand-Computation
// 时间 Constructor: O(／compressedString／) next(): O(1) hasNext(): O(1)，空间 O(／compressedString／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/604.%20Design%20Compressed%20String%20Iterator
namespace method2 {
class StringIterator {
 public:
  StringIterator(string compressedString) {
    int i = 0;  // compressedString's index
    // 边界自测  令 i 恰好等于 compressedString.length()，不会进入循环体。若改变比较符号，最小反例是什么？
    while (i < compressedString.length()) {
      const char c = compressedString[i++];
      int num = 0;
      while (i < compressedString.length() && isdigit(compressedString[i]))
        num = num * 10 + (compressedString[i++] - '0');
      q.emplace(c, num);
    }
  }

  char next() {
    if (!hasNext())
      return ' ';
    const char c = q.front().first;
    if (--q.front().second == 0)
      q.pop();
    return c;
  }

  bool hasNext() {
    return !q.empty();
  }

 private:
  queue<pair<char, int>> q;  // (currentChar, num)
};
}

using StringIterator = method1::StringIterator;
