"""测试 run.py 的导出入口和样例结果汇总，无需安装 JDK 或 C++ 编译器。"""
import json
from pathlib import Path
import subprocess
import sys
import tempfile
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


class ResultIsolationTest(unittest.TestCase):
    def test_overlapping_runs_read_their_own_results(self):
        # 第一题写完结果后、父进程读取前，插入一次同语言的第二题验证。
        runner = """
import json
from pathlib import Path
import subprocess
import sys

log = Path(sys.argv[sys.argv.index('--result') + 1])
number = sys.argv[sys.argv.index('--id') + 1]
log.write_text(json.dumps({number: [{'passed': 1, 'error': ''}]}))
if number == '1':
    lang = Path(__file__).stem.split('_')[0]
    subprocess.run([sys.executable, 'run.py', '--lang', lang, '--id', '2'], check=True)
"""
        with tempfile.TemporaryDirectory() as tmp:
            root = Path(tmp)
            (root / "tests").mkdir()
            (root / "run.py").write_bytes((ROOT / "run.py").read_bytes())
            rows = [{"id": i, "cases": 1} for i in (1, 2)]
            (root / "manifest.json").write_text(json.dumps(rows))
            for lang in ("python", "cpp"):
                with self.subTest(lang=lang):
                    (root / "tests" / f"{lang}_run.py").write_text(runner)
                    result = subprocess.run(
                        [sys.executable, "run.py", "--lang", lang, "--id", "1"],
                        cwd=root, capture_output=True, encoding="utf-8", timeout=30,
                    )
                    self.assertEqual(result.returncode, 0, result.stdout + result.stderr)
                    latest = root / ".build" / f"{lang}-last.json"
                    self.assertEqual(list(json.loads(latest.read_text())), ["1"])


if __name__ == "__main__":
    unittest.main()
