# TR08 · 为所有订单分配具体房间号 · Traveloka 模拟题
# 配套笔记  ../LT_TR08_堆与TopK_为所有订单分配具体房间号.md
from heapq import heappop, heappush


def assignRooms(bookings: list[list[int]]) -> list[int]:
    n = len(bookings)
    answer = [0] * n

    # 1. 只排序原下标。同一天到店的订单，原下标小的先选房。
    order = sorted(range(n), key=lambda i: (bookings[i][0], i))

    # 2. busy 按 (退房日, 房号) 排序，free 按房号排序。
    # 两个堆分别回答“谁最早退房”和“哪间空房的编号最小”。
    busy = []
    free = []
    next_id = 1

    for i in order:
        check_in, check_out = bookings[i]

        # 3. 退房当天即可复用。把已退的房间全部归还，再比较房号。
        while busy and busy[0][0] <= check_in:
            _, room = heappop(busy)
            heappush(free, room)

        # 4. 旧房号都小于 next_id，只有旧房全满时才开新房。
        if free:
            room = heappop(free)
        else:
            room = next_id
            next_id += 1

        # 5. 按原下标写答案，并记住这间房下一次何时可用。
        answer[i] = room
        heappush(busy, (check_out, room))

    return answer


if __name__ == "__main__":
    # 示例覆盖乱序、同日到店，以及最早退房的房号未必最小。
    tests = [
        ([[5, 7], [1, 5], [1, 3], [5, 6], [2, 8]], [1, 1, 2, 2, 3]),
        ([], []),
        ([[42, 43]], [1]),
        ([[1, 2], [2, 3], [3, 4]], [1, 1, 1]),
        ([[7, 10], [7, 8], [7, 9]], [1, 2, 3]),
        ([[1, 3], [1, 2], [3, 7], [4, 5]], [1, 2, 1, 2]),
        ([[3, 5], [1, 4], [1, 4], [4, 6]], [3, 1, 2, 1]),
        ([[999_999_999, 1_000_000_000], [1, 2]], [1, 1]),
    ]
    for index, (orders, expected) in enumerate(tests):
        actual = assignRooms(orders)
        if actual != expected:
            raise AssertionError(f"Expected {expected}, got {actual}")
        if index == 0:
            print("Sample:", actual)
    print(f"All {len(tests)} tests passed.")
