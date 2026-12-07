// LeetCode 1792 · 最大平均通过率 / Maximum Average Pass Ratio · Medium
// 15_贪心 / 01_局部选择与证明 · 全局 #595
// https://leetcode.cn/problems/maximum-average-pass-ratio/
// 优先队列（增量大根堆）
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1792.Maximum%20Average%20Pass%20Ratio/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 优先队列（增量大根堆）
// 每个额外通过生只能进一个班，班级平均通过率的总和（再除以班数）要最大。增量 $\frac{a+1}{b+1}-\frac{a}{b}$ 随人数增加而递减，应每次把人分给当前增量最大的班。 用增量的相反数作小根堆（或直接按增量建堆）。分配一名学生后更新该班人数并重新入堆，最后求各班通过率均值。 假设一个班级当前的通过率为 $\frac{a}{b}$，那么如果我们将一个聪明的学生安排到此班级，那么班级的通过率就会变为 $\frac{a+1}{b+1}$。我们可以发现，通过率的增量为 $\frac{a+1}{b+1} - \frac{a}{b}$。 我们维护一个大根堆，堆中存储的是每个班级的通过率增量。 进行 `extraStudents` 次操作，每次从堆顶取出一个班级，将这个班级的人数和通过人数都加 $1$，然后将这个班级的通过率增量重新计算并放回堆中。重复这个过程，直到将所有的学生都分配完毕。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为班级数目。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1792.Maximum%20Average%20Pass%20Ratio/README.md
namespace method1 {
class Solution {
public:
    double maxAverageRatio(vector<vector<int>>& classes, int extraStudents) {
        priority_queue<tuple<double, int, int>> pq;
        for (auto& e : classes) {
            int a = e[0], b = e[1];
            double x = (double) (a + 1) / (b + 1) - (double) a / b;
            pq.push({x, a, b});
        }
        while (extraStudents--) {
            // 取出当前优先级最高的候选，后续更新可能产生新的候选。
            auto [_, a, b] = pq.top();
            pq.pop();
            a++;
            b++;
            double x = (double) (a + 1) / (b + 1) - (double) a / b;
            pq.push({x, a, b});
        }
        double ans = 0;
        while (pq.size()) {
            auto [_, a, b] = pq.top();
            pq.pop();
            ans += (double) a / b;
        }
        return ans / classes.size();
    }
};
}

// 解法 2 · 堆
// 完整实现位于本题的 C++ 文件。返回处 `return total + float(get<1>(x)) / get<2>(x)` 给出了这一版最终取值的位置。
// 时间 O(n + mlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-average-pass-ratio.cpp
namespace method2 {
// Time:  O(n + mlogn)
// Space: O(n)

class Solution {
public:
    double maxAverageRatio(vector<vector<int>>& classes, int extraStudents) {
        static const auto& profit = [](double a, double b) {
            return (a + 1) / (b + 1) - a / b;
        };

        vector<tuple<double, int, int>> max_heap;
        for (const auto& c : classes) {
            max_heap.emplace_back(profit(c[0], c[1]), c[0], c[1]);
        }
        make_heap(begin(max_heap), end(max_heap));
        for (; extraStudents > 0; --extraStudents) {
            auto [_, a, b] = max_heap.front();
            ++a, ++b;
            pop_heap(begin(max_heap), end(max_heap)); max_heap.pop_back();
            max_heap.emplace_back(profit(a, b), a, b); push_heap(begin(max_heap), end(max_heap));
        }
        return accumulate(cbegin(max_heap), cend(max_heap), 0.0,
                          [](const auto& total, const auto& x) {
                              return total + float(get<1>(x)) / get<2>(x);
                          }) / size(classes);
    }
};
}

// 解法 3 · 递归调用实现
// 代码使用递归调用。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
// 时间 C++/Java: O(／classes／ + ／extraStudents／ log ／classes／), Python: O((／classes／ + ／extraStudents／) log ／classes／)，空间 O(／classes／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1792.%20Maximum%20Average%20Pass%20Ratio
namespace method3 {
class Solution {
 public:
  double maxAverageRatio(vector<vector<int>>& classes, int extraStudents) {
    // (extra pass ratio, pass, total)
    priority_queue<tuple<double, int, int>> maxHeap;

    for (const vector<int>& c : classes) {
      const int pass = c[0];
      const int total = c[1];
      maxHeap.emplace(extraPassRatio(pass, total), pass, total);
    }

    for (int i = 0; i < extraStudents; ++i) {
      // 取出当前优先级最高的候选，后续更新可能产生新的候选。
      const auto [_, pass, total] = maxHeap.top();
      maxHeap.pop();
      maxHeap.emplace(extraPassRatio(pass + 1, total + 1), pass + 1, total + 1);
    }

    double ratioSum = 0;

    while (!maxHeap.empty()) {
      const auto [_, pass, total] = maxHeap.top();
      maxHeap.pop();
      ratioSum += pass / static_cast<double>(total);
    }

    return ratioSum / classes.size();
  }

 private:
  // Returns the extra pass ratio if a brilliant student joins.
  double extraPassRatio(int pass, int total) {
    return (pass + 1) / static_cast<double>(total + 1) -
           pass / static_cast<double>(total);
  }
};
}

using Solution = method1::Solution;
