# BK001 · 酒店活跃预订异常检测 · Booking 面试复盘
# 配套笔记  ../LT_BK001_前后缀与差分_酒店活跃预订异常检测.md
"""BK001 酒店预订异常日检测。日期从 0 开始，入住日计入，退房日不计入。"""

from typing import List


class Solution:
    @staticmethod
    def detectAnomalyDays(
        reservationIds: List[int], checkins: List[int], checkouts: List[int]
    ) -> List[int]:
        """基础解法：逐晚计数，逐日计算阈值，再单独筛选结果。"""
        # 1. 三个数组按下标对应。订单号只标识订单，每条记录贡献一个入住区间。
        n = len(reservationIds)
        if n == 0 or len(checkins) != n or len(checkouts) != n:
            return []

        # 2. 最后一个退房日仍需检测，因此保留 day = last 的位置。
        last = max(checkouts)
        active = [0] * (last + 1)
        for start, end in zip(checkins, checkouts):
            for day in range(start, end):
                active[day] += 1

        # 3. 第 7 天第一次拥有完整的七天历史。计算阈值时排除当天。
        thresholds = [0.0] * (last + 1)
        for day in range(7, last + 1):
            historical_sum = 0
            for previous in range(day - 7, day):
                historical_sum += active[previous]
            thresholds[day] = historical_sum / 7.0 * 0.8

        # 4. 只有严格低于阈值才算异常，按日期升序收集。
        result = []
        for day in range(7, last + 1):
            if active[day] < thresholds[day]:
                result.append(day)
        return result

    @staticmethod
    def detectAnomalyDaysV2(
        reservationIds: List[int], checkins: List[int], checkouts: List[int]
    ) -> List[int]:
        """优化解法：差分记录边界，前缀和还原每天的在住数，滑窗维护历史总数。"""
        # 1. 不足七天历史时，没有可以判断的日期。
        n = len(reservationIds)
        if n == 0 or len(checkins) != n or len(checkouts) != n:
            return []
        last = max(checkouts)
        if last < 7:
            return []

        # 2. 每笔预订只改两个端点。退房日直接减一，当晚不再占房。
        diff = [0] * (last + 1)
        for start, end in zip(checkins, checkouts):
            diff[start] += 1
            diff[end] -= 1

        # 3. 累加到当天的净变化，得到当天真实在住数。没有订单的日期也保留。
        active = [0] * (last + 1)
        running = 0
        for day in range(last + 1):
            running += diff[day]
            active[day] = running

        # 4. 判断前保持窗口为 [day - 7, day)。两边乘 35 后可以精确比较。
        historical_sum = sum(active[:7])
        result = []
        for day in range(7, last + 1):
            if 35 * active[day] < 4 * historical_sum:
                result.append(day)
            # 先判断，再移出最早一天并加入当天，供下一轮使用。
            historical_sum += active[day] - active[day - 7]
        return result


if __name__ == "__main__":
    cases = [
        ([123,435,444,532,232,221], [0,3,2,5,9,10], [6,7,13,9,12,12], [8,9,12,13]),
        ([], [], [], []),
        ([1], [0], [6], []),
        ([1], [0], [7], [7]),
        ([1,2,3], [0,0,0], [9,1,1], [7,9]),
        ([1,2,3,4,5], [0,0,0,0,0], [8,8,8,8,7], [8]),
        ([1], [1], [], []),
    ]
    for ids, starts, ends, expected in cases:
        for solve in (Solution.detectAnomalyDays, Solution.detectAnomalyDaysV2):
            got = solve(ids, starts, ends)
            if got != expected:
                raise AssertionError((got, expected))
    print("BK001 OK", Solution.detectAnomalyDaysV2(*cases[0][:3]))
