#!/usr/bin/env python3
"""按题号或全局排名运行 Java、Python、C++ 样例，或导出单个判题入口。"""
import argparse
import concurrent.futures
import csv
import hashlib
import json
import os
from pathlib import Path
import re
import shutil
import subprocess
import sys
import textwrap
import tempfile

ROOT = Path(__file__).resolve().parent
BUILD = ROOT / '.build'
LANG_KEYS = {'java': 'java', 'python': 'py', 'cpp': 'cpp'}

def compile_java(manifest):
    java = shutil.which('java')
    if not java:
        raise SystemExit('需要完整 JDK 21，请设置 JAVA_HOME 和 PATH。')
    classes = BUILD / 'java'
    classes.mkdir(parents=True, exist_ok=True)
    sources = sorted([ROOT / problem['java'] for problem in manifest]
                     + list((ROOT / 'support/java').rglob('*.java')))
    digest = hashlib.sha256()
    for src in sources:
        digest.update(str(src.relative_to(ROOT)).encode())
        digest.update(src.read_bytes())
    stamp = classes / 'source.sha256'
    if not stamp.exists() or stamp.read_text() != digest.hexdigest():
        source_list = classes / 'sources.txt'
        source_list.write_text('\n'.join('"'+str(s.relative_to(ROOT))+'"' for s in sources), encoding='utf-8')
        command = [java, '-Xmx1800m', '-m', 'jdk.compiler/com.sun.tools.javac.Main',
                   '-encoding', 'UTF-8', '-d', str(classes), '@'+str(source_list)]
        subprocess.run(command, cwd=ROOT, check=True)
        stamp.write_text(digest.hexdigest())
    return java, classes

def export(m, k, index):
    names = m[{'java':'javatypes','py':'pytypes','cpp':'cpptypes'}[k]]
    if not 1 <= index <= len(names):
        raise SystemExit(f'--method {index} 越界，该题所选语言的解法编号范围为 1 到 {len(names)}。')
    src = (ROOT / m[k]).read_text(encoding='utf-8')
    target = names[index-1]
    if k == 'java':
        mark = re.search(r'(?m)^    public static class Method'+str(index)+r' \{\n', src)
        end = re.search(r'(?m)^    \}', src[mark.end():])
        body = textwrap.dedent(src[mark.end():mark.end()+end.start()])
        body = re.sub(r'(?m)^public static (class|interface|record|enum|final class|abstract class)',r'\1',body)
        imports = [s for s in src.splitlines() if s.startswith('import java.') or s.startswith('import javax.')]
        return '\n'.join(imports)+'\n\n'+body.rstrip()+'\n'
    if k == 'cpp':
        marks=list(re.finditer(r'(?m)^namespace method(\d+) \{\n',src))
        last=re.search(r'(?m)^using\s+\w+\s*=\s*method1::',src)
        a=marks[index-1].end(); b=marks[index].start() if index<len(marks) else last.start()
        body=src[a:b].rsplit('\n}',1)[0]
        includes=[s for s in src.splitlines() if s.startswith('#include')]
        return '\n'.join(dict.fromkeys(includes))+'\nusing namespace std;\n\n'+body.strip()+'\n'
    # Python 的最后一解通常延伸到文件末尾。追问使用独立接口，不能随原题导出。
    src = src.partition('\n# Follow-up · ')[0]
    marks=list(re.finditer(r'(?m)^# (?:语言补充)?解法\s*(\d+)\s*·',src))
    body=src[marks[index-1].start():marks[index].start() if index<len(marks) else len(src)]
    public=names[0].removesuffix('V1')
    body=re.sub(r'(?m)^\w+\s*=\s*'+re.escape(names[0])+r'\s*$','',body)
    header=src[:marks[0].start()]
    imports=[s for s in src.splitlines() if s.startswith('from sortedcontainers import ')]
    return header.rstrip()+'\n'+'\n'.join(dict.fromkeys(imports))+'\n\n'+body.rstrip()+'\n\n'+public+' = '+target+'\n'

def run_java(rows, method, jobs, manifest):
    exe, classes = compile_java(manifest)
    def check(m):
        prop=['-Dlc.method='+str(method)] if method else []
        p=subprocess.run([exe,'-Xmx300m','-Xss8m',*prop,'-cp',str(classes),m['pkg']+'.'+m['cls']],cwd=ROOT,stdout=subprocess.PIPE,stderr=subprocess.PIPE,text=True,timeout=120)
        if len(rows)==1 or p.returncode:print(p.stdout.strip() or p.stderr.strip())
        return p.returncode==0
    with concurrent.futures.ThreadPoolExecutor(max_workers=jobs) as pool:
        return sum(pool.map(check,rows))

def run_other(rows, lang, selected_all, args):
    BUILD.mkdir(exist_ok=True)
    log=BUILD/(lang+'-last.json')
    script=ROOT/'tests'/('python_run.py' if lang=='python' else 'cpp_run.py')
    cmd=[sys.executable,str(script)]
    if not selected_all:cmd+=['--id',*[str(m['id']) for m in rows]]
    if lang=='cpp':
        cmd+=['--jobs',str(args.jobs)]
        if args.compiler:cmd+=['--compiler',args.compiler]
    # 同语言的并发运行各自读取独立结果，解析成功后再原子替换最近一次报告。
    with tempfile.TemporaryDirectory(dir=BUILD) as tmp:
        report = Path(tmp) / log.name
        subprocess.run([*cmd, '--result', str(report)], cwd=ROOT, check=True)
        results = json.loads(report.read_text())
        report.replace(log)
    return sum(bool(ds) and all(not v['error'] and v['passed']==m['cases'] for v in ds)
               for m in rows for ds in [results.get(str(m['id']),[])])

def run_practice(args, parser):
    """场景题按整份文件运行。复用题交给原有的 LeetCode 验证流程。"""
    if args.method is not None or args.export:
        parser.error('--practice 运行整题自测，不能搭配 --method 或 --export')
    with (ROOT / '索引/面试场景题.csv').open(encoding='utf-8-sig', newline='') as src:
        rows = {r['练习编号'].lower(): r for r in csv.DictReader(src)}
    key = args.practice.lower()
    if key == 'all':
        selected = [r for r in rows.values() if not r['复用题号']]
    elif key not in rows:
        parser.error('未知练习编号，请查看 索引/面试场景题.csv')
    elif rows[key]['复用题号']:
        args.id = int(rows[key]['复用题号'])
        print(f"{rows[key]['练习编号']} 复用 LeetCode {args.id}，运行原题样例", flush=True)
        return False
    else:
        selected = [rows[key]]

    field = {'java': 'Java路径', 'python': 'Python路径', 'cpp': 'C++路径'}[args.lang]
    with tempfile.TemporaryDirectory() as tmp:
        for row in selected:
            src = ROOT / row[field]
            print(row['练习编号'], row['题目'], flush=True)
            if args.lang == 'java':
                cmd = ['java', '-ea', '-Dfile.encoding=UTF-8', str(src)]
            elif args.lang == 'python':
                cmd = [sys.executable, '-B', str(src)]
            else:
                compiler = args.compiler or shutil.which('g++') or shutil.which('clang++')
                if not compiler:
                    parser.error('未找到 C++17 编译器，请通过 --compiler 指定')
                out = Path(tmp) / src.stem
                subprocess.run([compiler, '-std=c++17', '-O1', str(src), '-o', str(out)],
                               check=True, timeout=120)
                cmd = [str(out)]
            subprocess.run(cmd, cwd=ROOT, check=True, timeout=120)
    print(f'{args.lang} 通过 {len(selected)} 道场景题自测')
    return True


def main():
    p=argparse.ArgumentParser(description=__doc__)
    pick=p.add_mutually_exclusive_group(required=True)
    pick.add_argument('--id',type=int,help='LeetCode 题号')
    pick.add_argument('--practice',help='练习编号，例如 BK001、TR05、Nomura002，或 all 运行独立场景题')
    pick.add_argument('--through',type=int,help='运行全局排名 1…N 的题目')
    pick.add_argument('--all',action='store_true',help='运行全部 2000 题')
    p.add_argument('--lang',choices=LANG_KEYS,default='java')
    p.add_argument('--method',type=int,help='解法编号从 1 开始，导出时默认选第 1 种，本地运行仅支持 Java 单题')
    p.add_argument('--export',action='store_true',help='将单个方法的平台代码输出到标准输出')
    p.add_argument('--jobs',type=int,default=4)
    p.add_argument('--compiler',help='C++ 编译器路径，例如 clang++-19')
    args=p.parse_args()
    if args.jobs<1:p.error('--jobs 需要正整数')
    if args.through is not None and not 1<=args.through<=2000:p.error('--through 范围为 1…2000')
    if args.practice is not None and run_practice(args, p):
        return
    ms=json.loads((ROOT/'manifest.json').read_text(encoding='utf-8'))
    rows=[m for m in ms if args.all or (args.id is not None and m['id']==args.id) or (args.through and m['rank']<=args.through)]
    if not rows:p.error('这个题号未入选本版')
    if args.export:
        if args.id is None:p.error('--export 需要一个 --id')
        method = 1 if args.method is None else args.method
        sys.stdout.write(export(rows[0], LANG_KEYS[args.lang], method))
        return
    if args.method is not None:
        if args.id is None or args.lang!='java':p.error('运行单个方法需 --lang java --id；Python/C++ 一次验证该题的全部方法')
        if not 1<=args.method<=len(rows[0]['javatypes']):p.error('方法编号越界')
    ok=run_java(rows,args.method,args.jobs,ms) if args.lang=='java' else run_other(rows,args.lang,args.all,args)
    print(args.lang, '通过',ok,'/',len(rows),'题')
    raise SystemExit(0 if ok==len(rows) else 1)
if __name__=='__main__':
    main()
