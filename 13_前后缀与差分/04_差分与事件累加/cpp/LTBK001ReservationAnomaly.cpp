// BK001 · 酒店活跃预订异常检测 · Booking 面试复盘
// 配套笔记  ../LT_BK001_前后缀与差分_酒店活跃预订异常检测.md
// BK001 酒店预订异常日检测。日期从 0 开始，入住日计入，退房日不计入。
#include <algorithm>
#include <cstddef>
#include <iostream>
#include <numeric>
#include <vector>

class Solution {
public:
    // 基础解法：逐晚计数，逐日计算阈值，再单独筛选结果。
    static std::vector<int> detectAnomalyDays(
        const std::vector<int>& reservationIds,
        const std::vector<int>& checkins,
        const std::vector<int>& checkouts) {
        // 1. 三个数组按下标对应。订单号只标识订单，每条记录贡献一个入住区间。
        const std::size_t n = reservationIds.size();
        if (n == 0 || checkins.size() != n || checkouts.size() != n) {
            return {};
        }

        // 2. 最后一个退房日仍需检测，因此保留 day = last 的位置。
        const std::size_t last = *std::max_element(checkouts.begin(), checkouts.end());
        std::vector<long long> active(last + 1, 0);
        for (std::size_t i = 0; i < n; ++i) {
            for (int day = checkins[i]; day < checkouts[i]; ++day) {
                ++active[day];
            }
        }

        // 3. 第 7 天第一次拥有完整的七天历史。计算阈值时排除当天。
        std::vector<double> thresholds(last + 1, 0.0);
        for (std::size_t day = 7; day <= last; ++day) {
            long long historicalSum = 0;
            for (std::size_t previous = day - 7; previous < day; ++previous) {
                historicalSum += active[previous];
            }
            thresholds[day] = historicalSum / 7.0 * 0.8;
        }

        // 4. 只有严格低于阈值才算异常，按日期升序收集。
        std::vector<int> result;
        for (std::size_t day = 7; day <= last; ++day) {
            if (active[day] < thresholds[day]) {
                result.push_back(static_cast<int>(day));
            }
        }
        return result;
    }

    // 优化解法：差分记录边界，前缀和还原每天的在住数，滑窗维护历史总数。
    static std::vector<int> detectAnomalyDaysV2(
        const std::vector<int>& reservationIds,
        const std::vector<int>& checkins,
        const std::vector<int>& checkouts) {
        // 1. 不足七天历史时，没有可以判断的日期。
        const std::size_t n = reservationIds.size();
        if (n == 0 || checkins.size() != n || checkouts.size() != n) {
            return {};
        }
        const std::size_t last = *std::max_element(checkouts.begin(), checkouts.end());
        if (last < 7) {
            return {};
        }

        // 2. 每笔预订只改两个端点。退房日直接减一，当晚不再占房。
        std::vector<long long> diff(last + 1, 0);
        for (std::size_t i = 0; i < n; ++i) {
            ++diff[checkins[i]];
            --diff[checkouts[i]];
        }

        // 3. 累加到当天的净变化，得到当天真实在住数。没有订单的日期也保留。
        std::vector<long long> active(last + 1, 0);
        std::partial_sum(diff.begin(), diff.end(), active.begin());

        // 4. 判断前保持窗口为 [day - 7, day)。两边乘 35 后可以精确比较。
        long long historicalSum = std::accumulate(active.begin(), active.begin() + 7, 0LL);
        std::vector<int> result;
        for (std::size_t day = 7; day <= last; ++day) {
            if (35LL * active[day] < 4LL * historicalSum) {
                result.push_back(static_cast<int>(day));
            }
            // 先判断，再移出最早一天并加入当天，供下一轮使用。
            historicalSum += active[day] - active[day - 7];
        }
        return result;
    }
};

#ifndef TR_NO_MAIN
#include <stdexcept>
int main() {
    using List = std::vector<int>;
    auto check = [](const List& ids, const List& in, const List& out, const List& expected) {
        if (Solution::detectAnomalyDays(ids, in, out) != expected ||
            Solution::detectAnomalyDaysV2(ids, in, out) != expected)
            throw std::runtime_error("BK001 regression");
    };
    check({123,435,444,532,232,221},{0,3,2,5,9,10},{6,7,13,9,12,12},{8,9,12,13});
    check({},{},{},{});
    check({1},{0},{6},{});
    check({1},{0},{7},{7});
    check({1,2,3},{0,0,0},{9,1,1},{7,9});
    check({1,2,3,4,5},{0,0,0,0,0},{8,8,8,8,7},{8});
    check({1},{1},{},{});
    std::cout << "BK001 OK [8, 9, 12, 13]" << std::endl;
}
#endif
