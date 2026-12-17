"""面试场景的边界回归。逐一调用三种 Python 解法，不改动历史样例集。"""
from copy import deepcopy
import json
from pathlib import Path
import runpy
import unittest


ROOT = Path(__file__).resolve().parents[1]
PROBLEMS = {item["id"]: item for item in json.loads(
    (ROOT / "manifest.json").read_text(encoding="utf-8")
)}


class GuidedExamples(unittest.TestCase):
    def check_all_methods(self, number, examples):
        item = PROBLEMS[number]
        module = runpy.run_path(str(ROOT / item["py"]))
        for name in item["pytypes"]:
            for args, expected in examples:
                with self.subTest(problem=number, method=name, args=args):
                    fn = getattr(module[name](), item["entry"])
                    self.assertEqual(fn(*deepcopy(args)), expected)

    def test_merge(self):
        self.check_all_methods(56, [
            (([[1, 8], [2, 6], [8, 10]],), [[1, 10]]),
            (([[0, 0]],), [[0, 0]]),
            (([[8, 10], [1, 3], [15, 18], [2, 6], [9, 12]],),
             [[1, 6], [8, 12], [15, 18]]),
        ])

    def test_car_pooling(self):
        self.check_all_methods(1094, [
            (([[2, 1, 5], [3, 3, 7], [2, 5, 8]], 5), True),
            (([[2, 1, 5], [3, 3, 7], [2, 4, 8]], 5), False),
            (([[5, 0, 3], [5, 3, 1000]], 5), True),
            (([[3, 1, 8], [3, 1, 8]], 5), False),
        ])

    def test_top_k_words(self):
        # 频率为 n 的桶也必须参与扫描。同频跨越入选线时要比较词名。
        self.check_all_methods(692, [
            ((["shanghai", "shanghai"], 1), ["shanghai"]),
            ((["a"], 1), ["a"]),
            ((["b", "a", "b", "a"], 1), ["a"]),
            ((["tokyo", "shanghai", "paris", "tokyo", "london",
               "paris", "tokyo", "shanghai"], 3), ["tokyo", "paris", "shanghai"]),
        ])


if __name__ == "__main__":
    unittest.main()
