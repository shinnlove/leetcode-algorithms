"""执行独立样例，按题意对多解输出、链表身份和设计类调用序列进行判断。"""
from pathlib import Path
import json,sys,traceback,inspect,random,copy,types,signal,re,itertools,argparse,math
from collections import deque,Counter
HOME_DIR=Path(__file__).resolve().parents[1];sys.path.insert(0,str(HOME_DIR/'support/python'))
from models import *
from check import valid,eq

def cv(t,x,prev=None):
    t=t.lower()
    if t in ('listnode','listnode*'):return chain(x)
    if t=='treenode':return find(prev,x) if isinstance(x,int) else tree(x)
    if t in ('listnode[]','list<listnode>'):return [chain(v) for v in x]
    if t in ('treenode[]','list<treenode>'):return [find(prev,v) if isinstance(v,int) else tree(v) for v in x]
    if t=='nestedinteger':return nested(x)
    if 'nestedinteger' in t:return [nested(v) for v in x]
    if t=='interval':return Interval(*x)
    if 'interval' in t:
        if x and isinstance(x[0],list) and x[0] and isinstance(x[0][0],list):return [[Interval(*z) for z in v] for v in x]
        return [Interval(*v) for v in x]
    if t=='character[]' and isinstance(x,str):return list(x)
    return x

def normalize(x):
    if x is None or isinstance(x,(int,float,str,bool)):return x
    if isinstance(x,ListNode):return chainlist(x)
    if isinstance(x,TreeNode) or (not isinstance(x,Node) and all(hasattr(x,k) for k in ('val','left','right'))):return treelist(x)
    if isinstance(x,Interval) or all(hasattr(x,k) for k in ('start','end')):return [x.start,x.end]
    if isinstance(x,NestedInteger):return nestout(x)
    if isinstance(x,dict):return {k:normalize(v) for k,v in x.items()}
    if hasattr(x,'__iter__'):return [normalize(v) for v in x]
    return x

def once(m,meta,solver,case,g):
    i=m['id'];saved=case['inputs'];x=copy.deepcopy(saved);e=case['expected'];n=m['entry'];prev=None
    if i in (297,449,428,271,535):
        o=solver();sample=x[0];a=tree(sample) if i in (297,449) else nary(sample)[0] if i==428 else sample
        if i in (271,535):return eq(o.decode(o.encode(a)),a)
        got=o.deserialize(o.serialize(a));return eq(naryout(got) if i==428 else treelist(got),sample)
    if i==1570:return solver(x[0]).dotProduct(solver(x[1]))==e
    if i==341:
        o=solver([nested(v) for v in x[0]]);a=[]
        while o.hasNext():a.append(o.next())
        return eq(a,e)
    if i==281:
        o=solver(*x);a=[]
        while o.hasNext():a.append(o.next())
        return eq(a,e)
    if i==843:
        master=Master(*x);solver().findSecretWord(x[1],master);return master.ok
    if i==470:
        g['rand7']=lambda:random.randrange(1,8);o=solver()
        values=[o.rand10() for _ in range(x[0])]
        return all(type(value) is int and 1 <= value <= 10 for value in values)
    if i in (157,158):
        st=iter(x[0]);o=solver()
        def read4(a):
            for j in range(4):
                c=next(st,None)
                if c is None:return j
                a[j]=c
            return 4
        g['read4']=read4;qs=[x[1]] if i==157 else x[1];read=[];out=''
        for num in qs:
            buf=['']*max(num,4);k=o.read(buf,num);read.append(k);out+=''.join(buf[:k])
        return eq(read,[e] if i==157 else e) and out==x[0][:sum(read)]
    if m['design'] or (isinstance(x[0],list) and x[0] and isinstance(x[0][0],str) and len(x)==2 and isinstance(e,list) and x[0][0]==m['cpptypes'][0]):
        ops,args=x;cons=list(args[0]);
        if i in (382,):cons[0]=chain(cons[0]);
        if i in (173,1586,919,1261):cons[0]=tree(cons[0]);
        original=list(cons[0]) if i==384 else None;o=solver(*cons);seen=[]
        for j,(method,inputs) in enumerate(zip(ops[1:],args[1:]),1):
            if i==1166 and method=='create':method='createPath'
            got=getattr(o,method)(*inputs);v=e[j]
            if i==919 and method=='get_root':got=treelist(got)
            if i==604 and method=='hasNext':got=bool(got)
            if (i==384 and method=='shuffle'):ok=sorted(got)==sorted(original)
            elif i==528 and method=='pickIndex':ok=isinstance(got,int) and 0<=got<len(cons[0]) and cons[0][got]>0
            elif i==710 and method=='pick':ok=0<=got<cons[0] and got not in cons[1]
            elif i==497 and method=='pick':ok=any(l<=got[0]<=r and b<=got[1]<=t for l,b,r,t in cons[0])
            elif i==398 and method=='pick':ok=0<=got<len(cons[0]) and cons[0][got]==inputs[0]
            elif i==382:ok=got in saved[1][0][0]
            elif i in (380,381) and method=='getRandom':ok=got in seen
            else:ok=eq(normalize(got),v)
            if not ok:raise AssertionError((method,j,normalize(got),v))
            if i in (380,381):
                if method=='insert' and (i==381 or got):seen.append(inputs[0]);
                if method=='remove' and got:seen.remove(inputs[0])
        return True
    s=solver();fn=getattr(s,n);args=[]
    for j,v in enumerate(x):
        ps=meta.get('params') or [];typ=ps[j]['type'] if j<len(ps) else '';arg=cv(typ,v,prev) if not (i in (133,138,160,142,141,1650,510,2689,1506,1485,1666,1597,1612,1634,1778,1810,1236,1237,690,1628,430,427,708,426,116,117,1485,428,1676,489,1095,339,364,385,759,1490,589,559,1522,429,237)) else v
        if isinstance(arg,TreeNode) and prev is None:prev=arg
        args.append(arg)
    if i in (235,236,1644):
        root=tree(x[0]);args=[root,find(root,x[1]) or TreeNode(x[1]),find(root,x[2]) or TreeNode(x[2])]
    if i in (863,1602,285):
        root=tree(x[0]);args=[root,find(root,x[1])]+x[2:]
    if i==1379:
        root=tree(x[0]);cloned=tree(x[0]);answer=fn(root,cloned,find(root,x[1]));return answer is find(cloned,x[1])
    if i==1660:
        root=tree(x[0]);find(root,x[1]).right=find(root,x[2]);args=[root]
    if i in (116,117,426):args=[tree(x[0],Node)]
    if i in (141,142):
        h=chain(x[0]);target=nth(h,x[1]) if x[1]>=0 else None
        if h and target:nth(h,len(x[0])-1).next=target
        got=fn(h);return (got is target) if i==142 else got==(target is not None)
    if i==160:
        _,a,b,sa,sb=x;h=chain(a);t=nth(h,sa) if x[0] else None;j=chain(b[:sb]) if t else chain(b)
        if t and sb:nth(j,sb-1).next=t
        if t and not sb:j=t
        return fn(h,j) is t
    if i==237:
        h=chain(x[0]);fn(nth(h,x[0].index(x[1])));return chainlist(h)==e
    if i==1676:
        h=tree(x[0]);return fn(h,[find(h,v) for v in x[1]]).val==e
    if i in (1650,510,1666):
        t=tree(x[0],Node);p=find(t,x[1]);args=[p,find(t,x[2])] if i==1650 else [p] if i==510 else [t,p]
    if i==1095:args=[x[1],MountainArray(x[0])]
    if i==277:g['knows']=lambda a,b:x[0][a][b];args=[len(x[0])]
    if i==278:g['isBadVersion']=lambda v:v>=x[1];args=x[:1]
    if i==374:g['guess']=lambda v:(x[1]>v)-(x[1]<v);args=x[:1]
    if i==1778:args=[GridMaster(*x)]
    if i==1810:args=[GridMaster(x[0],x[1:3],x[3:5])]
    if i==489:
        robot=Robot(*x);fn(robot);return len(robot.cleaned)==sum(sum(r) for r in x[0])
    if i in (589,559,1490,429,1522,1506):
        t,allnodes=nary(x[0]);args=[allnodes if i==1506 else t]
    if i==138:
        ns=[Node(v[0]) for v in x[0]]
        for k,(_,r) in enumerate(x[0]):ns[k].next=ns[k+1] if k+1<len(ns) else None;ns[k].random=ns[r] if r is not None else None
        head=fn(ns[0] if ns else None);cl=[]
        while head and len(cl)<=len(ns):cl.append(head);head=head.next
        return not set(cl)&set(ns) and [[v.val,cl.index(v.random) if v.random else None] for v in cl]==x[0]
    if i==133:
        arr=x[0];ns=[Node(j+1) for j in range(len(arr))]
        for t,vs in zip(ns,arr):t.neighbors=[ns[k-1] for k in vs]
        h=fn(ns[0] if ns else None);seen={};todo=[h] if h else []
        while todo:
            t=todo.pop()
            if t.val in seen:continue
            if t in ns:return False
            seen[t.val]=sorted(v.val for v in t.neighbors);todo.extend(t.neighbors)
        return [seen[k] for k in sorted(seen)]==arr
    if i in (339,364):args=[[nested(v) for v in x[0]]]
    if i==759:args=[[[Interval(*z) for z in v] for v in x[0]]]
    if i==1612:args=[tree(x[0],Node),tree(x[1],Node)]
    if i==690:
        em=[]
        for a,b,c in x[0]:v=Employee();v.id=a;v.importance=b;v.subordinates=c;em.append(v)
        args=[em,x[1]]
    if i==1237:args=[CustomFunction(x[0]),x[1]]
    if i==1236:
        # Serialized website: URLs, directed edges, starting URL.
        urls,edges,start=x;gph={s:[] for s in urls}
        for a,b in edges:gph[urls[a]].append(urls[b]);
        args=[urls[start] if isinstance(start,int) else start,HtmlParser(gph)]
    if i==708:
        ns=[Node(z) for z in x[0]]
        for k,t in enumerate(ns):t.next=ns[(k+1)%len(ns)]
        h=fn(ns[0] if ns else None,x[1]);vals=[];cur=h
        for _ in range(len(ns)+1):vals.append(cur.val);cur=cur.next
        return cur is h and sorted(vals)==sorted(x[0]+[x[1]]) and sum(vals[k]>vals[(k+1)%len(vals)] for k in range(len(vals)))<=1
    if i==430:
        a=x[0];k=0;parent=None
        while k<len(a):
            level=[]
            while k<len(a) and a[k] is not None:
                z=Node(a[k]);k+=1
                if level:z.prev=level[-1];level[-1].next=z
                level.append(z)
            if parent:parent.child=level[0]
            else:h=level[0] if level else None
            k+=1;off=0
            while k<len(a) and a[k] is None:off+=1;k+=1
            if k<len(a):parent=level[off]
        got=fn(h if a else None);return chainlist(got)==e
    if i==1634:
        def poly(a):
            head=None
            for c,p in reversed(a):head=PolyNode(c,p,head)
            return head
        t=fn(poly(x[0]),poly(x[1]));arr=[]
        while t:arr.append([t.coefficient,t.power]);t=t.next
        return arr==e
    if i==2689:
        t=tree(x[0],RopeTreeNode);todo=[t]
        while todo:
            h=todo.pop();v=h.val;h.len=v if isinstance(v,int) else 0;h.val=v if isinstance(v,str) else '';todo.extend(z for z in [h.left,h.right] if z)
        args=[t,x[1]]
    if i==1485:
        a=x[0];t=tree([z[0] if z else None for z in a],Node);ns=[];qu=deque([t])
        while len(ns)<len(a):
            v=qu.popleft();ns.append(v)
            if v:qu.extend((v.left,v.right))
        for nd,z in zip(ns,a):
            if nd:nd.random=ns[z[1]] if z[1] is not None else None
        h=fn(t);nn=[];qu=deque([h]);
        while len(nn)<len(a):
            v=qu.popleft();nn.append(v)
            if v:qu.extend((v.left,v.right))
        return not (set(z for z in ns if z)&set(z for z in nn if z)) and [None if v is None else [v.val,nn.index(v.random) if v.random else None] for v in nn]==a
    got=fn(*args)
    if i in (1597,1666):return eq(treelist(got),e)
    if i in (1506,1490):return eq(naryout(got),e)
    if i in (510,1650):return eq(got.val if got else None,e)
    if i==1628:return got.evaluate()==e
    if i==427:
        grid=x[0]
        def paint(n,r,c,w):
            if n.isLeaf:return all(bool(grid[a][b])==bool(n.val) for a in range(r,r+w) for b in range(c,c+w))
            z=w//2;return z>0 and all(paint(t,r+di*z,c+dj*z,z) for t,di,dj in [(n.topLeft,0,0),(n.topRight,0,1),(n.bottomLeft,1,0),(n.bottomRight,1,1)])
        return paint(got,0,0,len(grid))
    if i in (116,117):
        level=[got] if got else []
        while level:
            if any(t.next is not (level[j+1] if j+1<len(level) else None) for j,t in enumerate(level)):return False
            level=[v for t in level for v in (t.left,t.right) if v]
        return True
    if i==426:
        vals=[];cur=got
        while cur and len(vals)<=len(x[0]):
            if cur.right.left is not cur or cur.left.right is not cur:return False
            vals.append(cur.val);cur=cur.right
            if cur is got:break
        return vals==e
    if i in (26,27,80):return got==e and (sorted(args[0][:got])==sorted(v for v in saved[0] if v!=saved[1]) if i==27 else args[0][:got]==[v for v,arr in itertools.groupby(saved[0]) for _ in range(min(len(list(arr)),2 if i==80 else 1))])
    if got is None and (meta.get('return') or {}).get('type')=='void':got=args[0]
    if i in (236,235,700,1123,865,1602,1644,285) and got is not None and isinstance(e,int):got=got.val
    if i==385:got=nestout(got)
    if i==725:got=[chainlist(v) for v in got]
    if got is None and e==[]:got=[]
    got=normalize(got)
    if i==776:got=[z or [] for z in got]
    if valid(i,saved,got,e):return True
    raise AssertionError(('got',str(got)[:120],'want',str(e)[:120]))

def run(m,cases):
    f=HOME_DIR/m['py'];res=[];module=types.ModuleType('lc_sample_'+str(m['id']));sys.modules[module.__name__]=module;g=module.__dict__;g.update({k:v for k,v in globals().items() if not k.startswith('__')});g['__file__']=str(f)
    try:exec(compile(f.read_text(),str(f),'exec'),g)
    except Exception as ex:return [{'passed':0,'error':repr(ex)} for _ in m['pytypes']]
    for key in m['pytypes']:
        count=0;msg='';
        try:
            for j,case in enumerate(cases['examples']):
                signal.alarm(4);ok=once(m,cases['meta'],g[key],case,g);signal.alarm(0)
                if not ok:raise AssertionError('predicate')
                count+=1
        except Exception as ex:msg=f'example {count+1}: {ex!r}';
        finally:signal.alarm(0)
        res.append({'passed':count,'error':msg})
    return res
if __name__=='__main__':
    signal.signal(signal.SIGALRM,lambda *_:(_ for _ in ()).throw(TimeoutError('sample time limit')));random.seed(867);ms=json.load(open(HOME_DIR/'manifest.json'));cs=json.load(open(HOME_DIR/'tests/cases.json'));ap=argparse.ArgumentParser();ap.add_argument('--id',type=int,nargs='*');ap.add_argument('--result');arg=ap.parse_args();rows={}
    for m in ms:
        if arg.id and m['id'] not in arg.id:continue
        rows[str(m['id'])]=run(m,cs[str(m['id'])]);
    if arg.result:Path(arg.result).write_text(json.dumps(rows,ensure_ascii=False,indent=1))
    failures={k:v for k,v in rows.items() if any(z['error'] for z in v)};print('questions',len(rows),'all variants passed',len(rows)-len(failures),'failures',len(failures));
    if arg.id:print(json.dumps(failures or rows,ensure_ascii=False)[:1800])
