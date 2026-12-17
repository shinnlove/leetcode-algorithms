"""校验题目清单、教学章节、源码往返路径与检索入口。只用 Python 标准库。"""

import collections
import csv
import html
import json
from pathlib import Path
import re
import xml.etree.ElementTree as ET
from urllib.parse import unquote
from zipfile import ZipFile


ROOT = Path(__file__).resolve().parents[1]
LANGUAGES = {'java': 'java', 'py': 'python', 'cpp': 'cpp'}


def read(path):
    return (ROOT / path).read_text(encoding='utf-8')


def rows(path):
    with (ROOT / path).open(encoding='utf-8-sig', newline='') as source:
        yield from csv.DictReader(source)


def check_question(problem, files):
    number = problem['id']
    note = Path(problem['note'])
    body = read(note)
    sections = re.split(r'(?m)^## (\d{2}) · [^\n]+\n', body)
    assert sections[1::2] == [f'{n:02d}' for n in range(1, 16)], number
    chapters = dict(zip(sections[1::2], sections[2::2]))
    assert all(part.strip() for part in chapters.values()), number
    assert body.count('<details>') == body.count('</details>'), number
    assert body.count('```') % 2 == 0, number
    assert chapters['07'].count('<summary>') >= 3, number
    assert 'TODO' in chapters['08'] and '<details>' in chapters['08'], number
    assert '```java' in chapters['09'] and '<details>' in chapters['09'], number
    assert re.search(r'\b[a-zA-Z]{4,}\b', chapters['14']), number
    code = f'{number:04d}' if isinstance(number, int) else number
    assert note.name.startswith(f'LT_{code}_'), note
    assert note.parts[0].split('_', 1)[1] in note.name, note
    links = re.findall(r'\]\(<([^>]+)>\)', body)
    for href in links:
        target = (ROOT / note.parent / unquote(href)).resolve().relative_to(ROOT)
        assert target.as_posix() in files, (note, href)
    for key, directory in LANGUAGES.items():
        path = Path(problem[key])
        assert path.parent == note.parent / directory, path
        assert f'{directory}/{path.name}' in links, path
        source = read(path)
        assert '../' + note.name in source, path
        if key == 'java':
            assert f"package {problem['pkg']};" in source, path
        if isinstance(number, int):
            assert len(problem[key + 'types']) == len(problem['lang_methods'][key]), path
    return len(links)


def check_indexes(items, files):
    table = list(rows('LeetCode_2000题_总索引.csv'))
    data = re.search(r'<script id="records" type="application/json">(.*?)</script>',
                     read('题库检索.html'), re.S)
    for m, row, record in zip(items, table, json.loads(data[1]), strict=True):
        assert int(row['CN题号']) == int(record[2]) == m['id']
        assert int(row['全局排名']) == int(record[0]) == m['rank']
        assert [row[k + '路径'] for k in ('笔记', 'Java', 'Python', 'C++')] == (
            record[13:17]) == [m[k] for k in ('note', *LANGUAGES)]
    by_id = {m['id']: m for m in items}
    for row in rows('索引/关联题与迁移理由.csv'):
        assert row['关联笔记路径'] == by_id[int(row['关联题'])]['note']
    lang = {'Java': 'java', 'Python': 'py', 'C++': 'cpp'}
    implementations = set()
    for row in rows('索引/逐题实现与复杂度.csv'):
        m = by_id[int(row['题号'])]
        key = lang[row['语言']]
        method = int(row['文件内方法号'])
        assert row['方法'] == m['lang_methods'][key][method - 1], row
        assert row['源码路径'] == m[key]
        implementations.add((m['id'], key, method))
    assert len(implementations) == sum(
        len(m[key + 'types']) for m in items for key in LANGUAGES)
    for queue in (ROOT / '索引/复习队列').glob('前*题.csv'):
        batch = items[:int(queue.stem[1:-1])]
        for row, m in zip(rows(queue), batch, strict=True):
            assert row['笔记路径'] == m['note'] and int(row['CN题号']) == m['id']
    with ZipFile(ROOT / 'LeetCode_2000题_分类与复习路线.xmind') as archive:
        assert archive.testzip() is None
        for fmt in ['json', 'xml']:
            content = archive.read('content.' + fmt).decode()
            if fmt == 'json':
                json.loads(content)
                content = content.replace('\\n', '\n')
                nodes = set(re.findall(r'"id"\s*:\s*"(\w+)"', content))
            else:
                ET.fromstring(content)
                content = html.unescape(content)
                nodes = set(re.findall(r' id="(\w+)"', content))
            refs = re.findall(r'(?:笔记|Java|Python|C\+\+) (\d\d_\S+?\.(?:md|java|py|cpp))\n', content)
            assert set(refs) == files, fmt
            assert set(re.findall(r'xmind:#(\w+)', content)) <= nodes, fmt
    return len(implementations)


def practice_files(items):
    """单独核对面试题索引、HTML 入口、专题与复用路径，保持排名题库不变。"""
    entries = list(rows('索引/面试场景题.csv'))
    data = re.search(r'<script id="practiceData" type="application/json">(.*?)</script>',
                     read('题库检索.html'), re.S)
    originals = {m['id']: m for m in items}
    packages = {Path(m['note']).parent: m['pkg'] for m in items}
    result = []
    codes = set()
    for row, record in zip(entries, json.loads(data[1]), strict=True):
        code = row['练习编号']
        assert code.lower() not in codes and re.fullmatch(r'[A-Za-z]+[0-9]+', code), code
        codes.add(code.lower())
        paths = [row[k + '路径'] for k in ('笔记', 'Java', 'Python', 'C++')]
        folder = Path(paths[0]).parent
        assert record == [code, row['题目'], row['来源'], row['复用题号'],
                          *paths, folder.as_posix(), row['训练重点']], code
        assert packages[folder] == row['Java包'], code
        if row['复用题号']:
            original = originals[int(row['复用题号'])]
            assert paths == [original[k] for k in ('note', *LANGUAGES)], code
        else:
            problem = dict(zip(('note', *LANGUAGES), paths, strict=True))
            problem.update(id=code, pkg=row['Java包'])
            result.append(problem)
    assert len(entries) == 12 and len(result) == 9
    return result


def main():
    if not __debug__:
        raise SystemExit('请去掉 Python 的 -O 选项后再检查。')
    items = json.loads(read('manifest.json'))
    files = {m[key] for m in items for key in ('note', *LANGUAGES)}
    assert len(items) == 2000 == len({m['id'] for m in items})
    assert len(files) == 4 * len(items)
    assert [m['rank'] for m in items] == list(range(1, len(items) + 1))
    folders = collections.Counter(Path(m['note']).parent for m in items)
    assert len(folders) == 72 and len({f.parent for f in folders}) == 22
    practice = practice_files(items)
    extra = {m[k] for m in practice for k in ('note', *LANGUAGES)}
    assert len(extra) == 4 * len(practice) and files.isdisjoint(extra)
    folders.update(Path(m['note']).parent for m in practice)
    for folder, count in folders.items():
        path = ROOT / folder
        assert len(list(path.glob('LT_*.md'))) == count
        for ext, language in LANGUAGES.items():
            assert not any(path.glob('*.' + ext)), path
            assert len(list((path / language).glob('*.' + ext))) == count
    links = sum(check_question(item, files) for item in items)
    methods = check_indexes(items, files)
    practice_links = sum(check_question(item, files | extra) for item in practice)
    print(f'场景题通过检查，共 {len(practice)} 篇新增笔记，{len(extra)} 个题目文件，'
          f'{practice_links} 条笔记内相对链接。')
    print(f'通过检查，共 {len(items)} 篇笔记，{links} 条笔记内相对链接，'
          f'{len(files)} 个题目文件，{methods} 个实现。')


if __name__ == '__main__':
    main()
