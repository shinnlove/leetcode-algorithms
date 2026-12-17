// TR07 · 酒店价格异常检测 · Traveloka 模拟题
// 配套笔记  ../LT_TR07_滑动窗口_酒店价格异常检测.md
#include <iostream>
#include <stdexcept>
#include <vector>
using namespace std;

vector<int> detectPriceAnomalies(const vector<int>& prices, int k) {
    const int n = static_cast<int>(prices.size());
    // 第一个可判断的下标是 k，长度为 k 时也没有足够的历史。
    if (n <= k) return {};

    long long sum = 0;
    for (int i = 0; i < k; ++i) {
        sum += prices[i];
    }

    vector<int> result;
    for (int i = k; i < n; ++i) {
        // 此刻窗口是 [i-k, i)。先比较，避免当前价格进入自己的基准。
        // 从乘法的第一步开始使用 64 位整数，恰好相差 20% 不标记。
        const long long scaledPrice = 5LL * k * prices[i];
        if (scaledPrice < 4LL * sum || scaledPrice > 6LL * sum) {
            result.push_back(i);
        }

        // 不管今天是否异常，都要加入下一天使用的历史窗口。
        sum -= prices[i - k];
        sum += prices[i];
    }
    return result;
}

#ifndef TR_NO_MAIN
static void check(const vector<int>& prices, int k, const vector<int>& expected) {
    if (detectPriceAnomalies(prices, k) != expected) {
        throw runtime_error("TR07 test failed");
    }
}

int main() {
    const vector<int> sample = {1000, 1000, 1000, 1200, 800, 700, 1100, 1040};
    check(sample, 3, {4, 5, 6});
    check({1000, 800}, 1, {});
    check({1000, 1200}, 1, {});
    check({1000, 799, 959, 1000}, 1, {1, 2});
    check({2, 3, 2, 3, 4}, 2, {4});
    check({500, 600}, 2, {});
    check({500}, 3, {});
    check({}, 1, {});
    check({1'000'000'000, 1'000'000'000, 800'000'000, 700'000'000}, 2, {3});
    vector<int> large(100'000, 1'000'000'000);
    large.back() = 799'999'999;
    check(large, 99'999, {99'999});
    auto result = detectPriceAnomalies(sample, 3);
    cout << "Sample: [";
    for (size_t i = 0; i < result.size(); ++i) {
        if (i > 0) cout << ", ";
        cout << result[i];
    }
    cout << "]\nTR07: 10 tests passed.\n";
    return 0;
}
#endif
