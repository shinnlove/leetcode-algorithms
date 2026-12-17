// Nomura002 · 篮球移入连续箱位的最少次数 · Nomura 笔试复盘
// 配套笔记  ../LT_Nomura002_滑动窗口_篮球移入连续箱位的最少次数.md
#include <algorithm>
#include <iostream>
#include <stdexcept>
#include <utility>
#include <vector>

using std::vector;

// 方法一：把“连续三个球的最小跨度”推广到 k 个球。
int solutionBySpan(const vector<int>& A) {
    vector<int> positions = A;
    std::sort(positions.begin(), positions.end());
    const int n = static_cast<int>(positions.size());

    const auto canKeep = [&](int k) {
        // 选定左端后，紧接着取 k 个球可使跨度最小。
        for (int left = 0; left + k <= n; ++left) {
            const int right = left + k - 1;
            // 最少需要的箱子数是跨度加一。发现任意一组满足条件就能返回。
            if (positions[right] - positions[left] < n) {
                return true;
            }
        }
        return false;
    };

    // 若能保留 k 个球，也能保留任意更少的球。二分最大的可行 k。
    int low = 1, high = n;
    while (low < high) {
        // 取上中位数，避免只剩两个值时停在原地。
        const int k = low + (high - low + 1) / 2;
        if (canKeep(k)) {
            low = k;
        } else {
            high = k - 1;
        }
    }
    return n - low;  // 其余球各搬一次。
}

// 方法二：固定目标箱子数 n，用两个指针找出最多能保留的球数。
int solution(const vector<int>& A) {
    vector<int> positions = A;
    std::sort(positions.begin(), positions.end());
    const int n = static_cast<int>(positions.size());

    int left = 0, maxKept = 0;
    for (int right = 0; right < n; ++right) {
        // 右端加入新球，若所需箱子数超过 n，就逐个排除左端的球。
        // 以后右端只会更远，已排除的左端不会重新可行。
        while (positions[right] - positions[left] >= n) {
            ++left;
        }
        // 用下标差求球数，两端都要计入。箱号差则用于判断跨度。
        maxKept = std::max(maxKept, right - left + 1);
    }
    return n - maxKept;
}

// 追问：输出每一步的 (源箱号, 目标箱号)，不修改原数组。
vector<std::pair<int, int>> movePlan(const vector<int>& A) {
    vector<int> positions = A;
    std::sort(positions.begin(), positions.end());
    const int n = static_cast<int>(positions.size());
    int left = 0, kept = 0, start = 1;
    for (int right = 0; right < n; ++right) {
        while (positions[right] - positions[left] >= n) {
            ++left;
        }
        // 1. 记录第一个最优窗口。若右端越界，向左平移到合法范围。
        if (right - left + 1 > kept) {
            kept = right - left + 1;
            start = std::min(positions[left], 1'000'000'000 - n + 1);
        }
    }

    // 2. 窗口内的球不动。先将窗口外的球按源箱号写入计划。
    vector<std::pair<int, int>> plan;
    for (int from : positions) {
        if (from < start || from >= start + n) {
            plan.emplace_back(from, 0);
        }
    }

    // 3. 顺序扫描目标区间，跳过已有球的箱子，每个空位只使用一次。
    int i = 0, k = 0;
    for (int to = start; to < start + n; ++to) {
        while (i < n && positions[i] < to) {
            ++i;
        }
        if (i == n || positions[i] != to) {
            plan[k++].second = to;
        }
    }
    return plan;
}

#ifndef TR_NO_MAIN
int main() {
    const vector<int> sample{6, 4, 1, 7, 10};
    const auto check = [](const vector<int>& boxes, int expected) {
        const int bySpan = solutionBySpan(boxes);
        const int byWindow = solution(boxes);
        if (bySpan != expected || byWindow != expected) {
            throw std::runtime_error("二分或双指针的结果与期望不符");
        }
    };
    check(sample, 2);
    check({1, 3, 8, 10, 12, 13, 17, 19}, 4);
    check({2, 5, 9, 14, 15}, 3);
    check({2, 5, 9, 13, 15, 17}, 3);
    check({2, 7, 9, 11, 15, 17, 18, 21, 22}, 4);
    check({2, 1}, 0);
    check({1, 3, 5}, 1);
    check({1, 2, 4, 5, 7}, 1);
    check({42}, 0);
    check({1000000000, 1, 999999999}, 1);
    check({1, 4, 7}, 2);
    // 两端都有球需要移入、已连续、窗口贴近最大箱号。
    using Plan = vector<std::pair<int, int>>;
    if (movePlan(sample) != Plan{{1, 5}, {10, 8}}
            || !movePlan({2, 1}).empty()
            || movePlan({1000000000, 1, 999999999}) != Plan{{1, 999999998}}) {
        throw std::runtime_error("搬移计划不正确");
    }
    std::cout << "两种解法全部测试通过，示例最少搬动 " << solution(sample) << " 次\n";
}
#endif
