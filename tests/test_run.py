"""用题库中的真实源码测试 run.py 的导出入口，无需安装 JDK 或 C++ 编译器。"""
from pathlib import Path
import subprocess
import sys
import unittest


ROOT = Path(__file__).resolve().parents[1]


class ExportMethodTest(unittest.TestCase):
    def export(self, lang, *args, number=1):
        return subprocess.run(
            [sys.executable, "run.py", "--id", str(number), "--lang", lang, "--export", *args],
            cwd=ROOT, capture_output=True, encoding="utf-8", timeout=30,
        )

    def test_judge_exports_exclude_interview_follow_up(self):
        for lang in ("java", "python", "cpp"):
            for method in ("1", "2", "3"):
                with self.subTest(lang=lang, method=method):
                    result = self.export(lang, "--method", method, number=129)
                    self.assertEqual(result.returncode, 0, result.stderr)
                    self.assertIn("sumNumbers", result.stdout)
                    self.assertNotIn("sumAfterUpdates", result.stdout)
                    self.assertNotIn("DigitNode", result.stdout)

    def test_invalid_method_writes_no_code(self):
        for lang in ("java", "python", "cpp"):
            for method in ("0", "-1", "999"):
                with self.subTest(lang=lang, method=method):
                    result = self.export(lang, "--method", method)
                    self.assertNotEqual(result.returncode, 0)
                    self.assertEqual(result.stdout, "")
                    self.assertIn("--method", result.stderr)

    def test_only_omitted_method_defaults_to_first(self):
        for lang in ("java", "python", "cpp"):
            with self.subTest(lang=lang):
                default = self.export(lang)
                first = self.export(lang, "--method", "1")
                second = self.export(lang, "--method", "2")
                for result in (default, first, second):
                    self.assertEqual(result.returncode, 0, result.stderr)
                    self.assertTrue(result.stdout.strip())
                self.assertEqual(default.stdout, first.stdout)
                self.assertNotEqual(first.stdout, second.stdout)


if __name__ == "__main__":
    unittest.main()
