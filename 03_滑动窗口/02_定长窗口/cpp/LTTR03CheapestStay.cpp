// TR03 · 连续入住的最低价格 · Traveloka 模拟题
// 配套笔记  ../LT_TR03_滑动窗口_连续入住的最低价格.md
#include <iostream>
#include <stdexcept>
#include <vector>

using std::vector;

vector<long long> cheapestStay(const vector<int>& prices, int nights) {
    // 1. 先排除无法形成完整入住区间的请求。
    const int n = static_cast<int>(prices.size());
    if (nights <= 0 || nights > n) {
        return {-1, -1};
    }

    // 2. 用 64 位整数从第一晚开始累加，避免合计超过 int 上限。
    long long window = 0;
    for (int day = 0; day < nights; ++day) {
        window += prices[day];
    }
    int bestDay = 0;
    long long minCost = window;

    // 3. right 表示新加入的那一晚，旧窗口第一晚的下标为 right - nights。
    for (int right = nights; right < n; ++right) {
        window -= prices[right - nights];
        window += prices[right];

        // 4. 同价时保留旧的入住日，即最早日期。
        if (window < minCost) {
            minCost = window;
            bestDay = right - nights + 1;
        }
    }
    return {bestDay, minCost};
}

#ifndef TR_NO_MAIN
int main() {
    const vector<int> sample{15000, 11000, 9000, 13000, 9000, 9000, 18000};
    const auto check = [](const vector<int>& prices, int nights,
                          long long day, long long cost) {
        const auto actual = cheapestStay(prices, nights);
        if (actual != vector<long long>{day, cost}) {
            throw std::runtime_error("入住日期或总价与期望值不符");
        }
    };
    check(sample, 3, 2, 31000);
    check({100, 800, 100}, 2, 0, 900);
    check({800, 0, 0, 400}, 1, 1, 0);
    check({400, 300, 200}, 3, 0, 900);
    check({400, 300, 200}, 2, 1, 500);
    check({700, 800}, 3, -1, -1);
    check({}, 1, -1, -1);
    check(sample, 0, -1, -1);
    check(sample, -1, -1, -1);
    check(vector<int>(100000, 1000000000), 100000, 0, 100000000000000LL);
    const auto answer = cheapestStay(sample, 3);
    std::cout << "全部测试通过，示例结果为 [" << answer[0] << ", " << answer[1] << "]\n";
}
#endif
