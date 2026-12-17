# TR05 · 实时预订与取消订单 · Traveloka 模拟题
# 配套笔记  ../LT_TR05_区间与扫描线_实时预订与取消订单.md
class HotelCalendar:
    def __init__(self, capacity: int):
        self.capacity = capacity
        self.delta = {}
        self.active = {}

    def _add(self, day: int, change: int) -> None:
        # 同一天的退房和入住先合并，移除没有净变化的端点。
        value = self.delta.get(day, 0) + change
        if value == 0:
            self.delta.pop(day, None)
        else:
            self.delta[day] = value

    def _apply(self, stay, sign: int) -> None:
        # 预订和撤销共用一套逻辑，避免回滚时只修改一个端点。
        rooms, start, end = stay
        self._add(start, sign * rooms)
        self._add(end, -sign * rooms)

    def book(self, id: int, rooms: int, checkIn: int, checkOut: int) -> bool:
        if (id <= 0 or id in self.active or rooms <= 0
                or not 0 <= checkIn < checkOut <= 10**9):
            return False

        # 1. 试订，仅修改两个端点。
        candidate = (rooms, checkIn, checkOut)
        self._apply(candidate, 1)

        # 2. 字典按插入顺序迭代。先排序日期，再求各晚占用量。
        occupied = 0
        for day in sorted(self.delta):
            occupied += self.delta[day]
            if occupied > self.capacity:
                self._apply(candidate, -1)
                return False

        # 3. 全部满足容量约束才登记订单。
        self.active[id] = candidate
        return True

    def cancel(self, id: int) -> bool:
        # 取出并删除，保证同一笔有效订单只能被取消一次。
        stay = self.active.pop(id, None)
        if stay is None:
            return False
        self._apply(stay, -1)
        return True


def check(step: int, actual: bool, expected: bool) -> None:
    if actual != expected:
        raise AssertionError(f"step {step}: expected {expected}, got {actual}")
    print(step, str(actual).lower())


if __name__ == "__main__":
    # 同一个日历连续操作，观察失败回滚、相邻区间、重复取消和编号复用。
    c = HotelCalendar(3)
    check(1, c.book(101, 2, 20, 23), True)
    check(2, c.book(102, 1, 21, 22), True)
    check(3, c.book(103, 1, 20, 22), False)
    check(4, c.book(103, 1, 20, 21), True)
    check(5, c.book(104, 3, 23, 25), True)
    check(6, c.book(102, 1, 25, 26), False)
    check(7, c.cancel(102), True)
    check(8, c.cancel(102), False)
    check(9, c.book(102, 1, 21, 23), True)
    check(10, c.book(105, 1, 21, 22), False)
    check(11, c.cancel(104), True)
    check(12, c.book(106, 3, 23, 10**9), True)
    check(13, c.book(0, 1, 25, 26), False)
    check(14, c.book(107, 0, 25, 26), False)
    check(15, c.book(107, 1, 25, 25), False)

    # Python 整数不会发生 32 位溢出，保留这个跨语言边界测试。
    large = HotelCalendar(2**31 - 1)
    check(16, large.book(1, 2**31 - 1, 0, 2), True)
    check(17, large.book(2, 1, 1, 2), False)
    check(18, large.cancel(1), True)
    check(19, large.book(2, 2**31 - 1, 1, 2), True)
