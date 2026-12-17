// TR08 · 为所有订单分配具体房间号 · Traveloka 模拟题
// 配套笔记  ../LT_TR08_堆与TopK_为所有订单分配具体房间号.md
#include <algorithm>
#include <functional>
#include <iostream>
#include <numeric>
#include <queue>
#include <utility>
#include <vector>
using namespace std;

vector<int> assignRooms(const vector<vector<int>>& bookings) {
    int n = static_cast<int>(bookings.size());
    vector<int> answer(n);

    // 1. 只排序原下标。同一天到店的订单，原下标小的先选房。
    vector<int> order(n);
    iota(order.begin(), order.end(), 0);
    sort(order.begin(), order.end(), [&](int i, int j) {
        if (bookings[i][0] != bookings[j][0]) {
            return bookings[i][0] < bookings[j][0];
        }
        return i < j;
    });

    // 2. C++ 默认是大顶堆，用 greater 改成小顶堆。
    // busy 按 (退房日, 房号) 排序，freeRooms 按房号排序。
    using Stay = pair<int, int>;
    priority_queue<Stay, vector<Stay>, greater<Stay>> busy;
    priority_queue<int, vector<int>, greater<int>> freeRooms;
    int nextId = 1;

    for (int i : order) {
        int checkIn = bookings[i][0];
        int checkOut = bookings[i][1];

        // 3. 退房当天即可复用。把已退的房间全部归还，再比较房号。
        while (!busy.empty() && busy.top().first <= checkIn) {
            freeRooms.push(busy.top().second);
            busy.pop();
        }

        // 4. 旧房号都小于 nextId，只有旧房全满时才开新房。
        int room;
        if (freeRooms.empty()) {
            room = nextId++;
        } else {
            room = freeRooms.top();
            freeRooms.pop();
        }

        // 5. 按原下标写答案，并记住这间房下一次何时可用。
        answer[i] = room;
        busy.emplace(checkOut, room);
    }
    return answer;
}

#ifndef TR_NO_MAIN
int main() {
    // 示例覆盖乱序、同日到店，以及最早退房的房号未必最小。
    const vector<pair<vector<vector<int>>, vector<int>>> tests = {
        {{{5, 7}, {1, 5}, {1, 3}, {5, 6}, {2, 8}}, {1, 1, 2, 2, 3}},
        {{}, {}},
        {{{42, 43}}, {1}},
        {{{1, 2}, {2, 3}, {3, 4}}, {1, 1, 1}},
        {{{7, 10}, {7, 8}, {7, 9}}, {1, 2, 3}},
        {{{1, 3}, {1, 2}, {3, 7}, {4, 5}}, {1, 2, 1, 2}},
        {{{3, 5}, {1, 4}, {1, 4}, {4, 6}}, {3, 1, 2, 1}},
        {{{999'999'999, 1'000'000'000}, {1, 2}}, {1, 1}},
    };
    for (size_t i = 0; i < tests.size(); ++i) {
        const auto& [orders, expected] = tests[i];
        auto actual = assignRooms(orders);
        if (actual != expected) {
            cerr << "Test " << i + 1 << " failed.\n";
            return 1;
        }
        if (i == 0) {
            cout << "Sample: [";
            for (size_t j = 0; j < actual.size(); ++j) {
                if (j > 0) cout << ", ";
                cout << actual[j];
            }
            cout << "]\n";
        }
    }
    cout << "All " << tests.size() << " tests passed.\n";
    return 0;
}
#endif
