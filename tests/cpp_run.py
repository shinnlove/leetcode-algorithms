"""Compile independent question namespaces, then invoke each judge entry against the shared JSON fixtures."""
from pathlib import Path
import json,sys,subprocess,os,re,argparse,concurrent.futures as cf,shutil,hashlib,collections,signal,itertools
from check import valid,eq
O=Path(__file__).resolve().parents[1];P=O.parent
def cpp_type(t):
 t=t.lower()
 if t.endswith('[]'):return 'vector<'+cpp_type(t[:-2])+'>'
 if t.startswith('list<') and t.endswith('>'):return 'vector<'+cpp_type(t[5:-1])+'>'
 return {'integer':'int','int':'int','long':'long long','double':'double','long long':'long long','boolean':'bool','character':'char','string':'string','treenode':'TreeNode*','listnode':'ListNode*','nestedinteger':'NestedInteger'}.get(t,'int')
def construct(d):
 return [(v.get('name') or '',cpp_type(v['type'])) for v in (d.get('constructor') or {}).get('params',[]) if not v.get('lang') or v.get('lang')=='cpp']
special={297:'auto root=binary<TreeNode>(x[0]);T codec;return binaryData(codec.deserialize(codec.serialize(root)));',449:'auto root=binary<TreeNode>(x[0]);T codec;return binaryData(codec.deserialize(codec.serialize(root)));',428:'auto a=nary(x[0]);T codec;return naryData(codec.deserialize(codec.serialize(a.empty()?nullptr:a[0])));',271:'T codec;auto a=x[0].get<vector<string>>();return codec.decode(codec.encode(a));',535:'T codec;return codec.decode(codec.encode(x[0].get<string>()));',1570:'auto a=x[0].get<vector<int>>(),b=x[1].get<vector<int>>();T one(a),two(b);return one.dotProduct(two);',341:'auto a=read<vector<NestedInteger>>(x[0],c);T it(a);J out=J::array();while(it.hasNext())out.push_back(it.next());return out;',281:'auto a=x[0].get<vector<int>>(),b=x[1].get<vector<int>>();T it(a,b);J out=J::array();while(it.hasNext())out.push_back(it.next());return out;',843:'Master m;m.secret=x[0];m.limit=x[2];auto words=x[1].get<vector<string>>();T t{};t.findSecretWord(words,m);return m.found;',470:'T t{};for(int j=0;j<x[0].get<int>();j++){int z=t.rand10();if(z<1||z>10)return false;}return true;',489:'Robot r;r.g=x[0].get<vector<vector<int>>>();r.r=x[1];r.c=x[2];T t{};t.cleanRoom(r);return r.cleaned.size();',157:'inputFile=x[0];fileCursor=0;T t{};vector<char> a(x[1].get<int>()+4);int n=t.read(a.data(),x[1]);return J::array({n,string(a.begin(),a.begin()+n)});',158:'inputFile=x[0];fileCursor=0;T t{};string text;J counts=J::array();for(int k:x[1]){vector<char>a(k+4);int n=t.read(a.data(),k);counts.push_back(n);text+=string(a.begin(),a.begin()+n);}return J::array({counts,text});',160:'auto a=linked(x[1]),b=linked(x[2]);ListNode *meet=nullptr;if(x[0]!=0){meet=a;for(int k=0;k<x[3];k++)meet=meet->next;if(x[4]==0)b=meet;else{auto*t=b;for(int k=1;k<x[4];k++)t=t->next;t->next=meet;}}T t{};return t.getIntersectionNode(a,b)==meet;',237:'auto h=linked(x[0]);auto p=h;while(p&&p->val!=x[1])p=p->next;T t{};t.deleteNode(p);return linkedData(h);',1379:'auto root=binary<TreeNode>(x[0]),clone=binary<TreeNode>(x[0]);auto expected=findNode(clone,x[1]);T t{};return t.getTargetCopy(root,clone,findNode(root,x[1]))==expected;',1660:'auto root=binary<TreeNode>(x[0]);findNode(root,x[1])->right=findNode(root,x[2]);T t{};return binaryData(t.correctBinaryTree(root));',1506:'auto all=nary(x[0]);T t{};return naryData(t.findRoot(all));'}
for i in (141,142):
 special[i]='auto h=linked(x[0]);ListNode*meet=nullptr,*tail=h;int k=0;for(auto*v=h;v;v=v->next,k++){tail=v;if(k==x[1])meet=v;}if(tail)tail->next=meet;T t{};return '+('t.hasCycle(h)==(meet!=nullptr);' if i==141 else 't.detectCycle(h)==meet;')
from cpp_special import SPECIAL
special.update(SPECIAL)
def body(m,d):
 i=m['id'];n=m['entry'];design=m['design'];n={2031:'subarraysWithMoreZerosThanOnes'}.get(i,n)
 if i in special:return special[i]
 if i==1628:return 'auto v=x[0].get<vector<string>>();T b;return b.buildTree(v)->evaluate();'
 if design:
  args=construct(d)
  if i==642:args=[('s','vector<string>'),('t','vector<int>')]
  if i in (919,1261,1586,173):args=[('tree','TreeNode*')]
  if i==382:args=[('list','ListNode*')]
  s='auto ops=x.at(0),all=x.at(1);const auto& a=all.at(0);'+' '.join(ty+' arg'+str(j)+'=read<'+ty+'>(a.at('+str(j)+'),c);' for j,(_,ty) in enumerate(args))+'T t{'+', '.join('arg'+str(j) for j in range(len(args)))+'};J out=J::array({nullptr});for(size_t j=1;j<ops.size();j++){string op=ops[j];'
  keys=[z['name'] for z in d.get('methods',[])];keys+=list(dict.fromkeys(k for z in cases[str(i)]['examples'] if len(z['inputs'])==2 for k in z['inputs'][0][1:] if isinstance(k,str)))
  for k in dict.fromkeys(keys):
   if not re.fullmatch(r'[a-zA-Z_]\w*',k):continue
   fun='createPath' if i==1166 and k=='create' else k
   s+=f'if(op=="{k}"){{if constexpr(requires{{ &T::{fun}; }})out.push_back(call(t,&T::{fun},all[j],c));else throw runtime_error("missing operation {fun}");continue;}}'
  return s+'throw runtime_error("unknown operation");} return out;'
 pre='auto a=x;'
 if i==897:pre+='a.push_back(nullptr);'
 if i==1095:pre+='a=J::array({x[1],x[0]});'
 if i in (1778,1810):pre+='a=J::array({x});'
 if i==278:pre+='firstBad=x[1];a=J::array({x[0]});'
 if i==374:pre+='guessTarget=x[1];a=J::array({x[0]});'
 if i==277:pre+='knowsGraph=x[0].get<vector<vector<int>>>();a=J::array({knowsGraph.size()});'
 if i==1236:pre+='unordered_map<string,vector<string>> g;auto u=x[0].get<vector<string>>();for(auto v:x[1])g[u[v[0].get<int>()]].push_back(u[v[1].get<int>()]);a=J::array({x[2].is_string()?x[2]:J(u[x[2].get<int>()]),g});'
 if i==1650:pre+='c.node=binary<Node>(x[0]);a=J::array({x[1],x[2]});'
 if i==510:pre+='c.node=binary<Node>(x[0]);a=J::array({x[1]});'
 return pre+f'if constexpr(requires{{&T::{n};}}){{T t{{}};return call(t,&T::{n},a,c);}}else throw runtime_error("entry unavailable");'
def checker(m,c,g):
 i=m['id'];x=c['inputs'];e=c['expected']
 if i in [160,141,142,1379,843,470,133,138,427,708,1485]:return g is True
 if i in (116,117):
  a=e.get('unparsed','') if isinstance(e,dict) else e
  if isinstance(a,str):a=[int(k) if k!='#' else '#' for k in a.strip('[]').split(',') if k]
  return g==a
 if i in (297,449,428,271,535):return eq(g,x[0])
 if i in (157,158):
  ct=e if i==157 else sum(e);return eq(g,[e,x[0][:ct]])
 if i==489:
  grid,a,b=x;seen={(a,b)};q=[(a,b)]
  for r,k in q:
   for h,t in ((r+1,k),(r-1,k),(r,k+1),(r,k-1)):
    if 0<=h<len(grid) and 0<=t<len(grid[h]) and grid[h][t] and (h,t) not in seen:seen.add((h,t));q.append((h,t))
  return g==len(seen)
 if m['design'] and i not in (341,281,1570):
  if not isinstance(g,list) or len(g)!=len(e):return False
  ops,args=x;present=[];used=set()
  for k,(op,r,w) in enumerate(zip(ops,g,e)):
   if i==379 and op=='get':
    ok=(r==-1 and len(used)==args[0][0]) or (0<=r<args[0][0] and r not in used)
    if r>=0:used.add(r)
   elif i==379 and op=='check':ok=(r==(args[k][0] not in used))
   elif i==379 and op=='release':used.discard(args[k][0]);ok=r is None
   elif i==528 and op=='pickIndex':ok=0<=r<len(args[0][0]) and args[0][0][r]>0
   elif i==710 and op=='pick':ok=0<=r<args[0][0] and r not in args[0][1]
   elif i==497 and op=='pick':ok=any(a<=r[0]<=b and c<=r[1]<=d for a,c,b,d in args[0][0])
   elif i==398 and op=='pick':ok=args[0][0][r]==args[k][0]
   elif i==384 and op=='shuffle':ok=sorted(r)==sorted(args[0][0])
   elif i==382 and op=='getRandom':ok=r in args[0][0]
   elif i in (380,381) and op=='getRandom':ok=r in present
   else:ok=eq(r,w)
   if not ok:return False
   if i in (380,381) and op=='insert' and (r or i==381):present.append(args[k][0])
   if i in (380,381) and op=='remove' and r:present.remove(args[k][0])
  return True
 if i==776:g=[z or [] for z in g]
 return valid(i,x,g,e)
def overloads(s,n):
 result=[]
 for mat in re.finditer(r'(?m)^\s*(?:inline\s+)?((?:unsigned |long |const )*[\w:<>*, ]+?)\s*([*&]?)\s*\b'+re.escape(n)+r'\s*\(([^(){};]*)\)\s*(const\s*)?\{',s):
  ret=(mat[1].strip()+mat[2]).strip();params=mat[3]
  if ret.startswith(('return','if','auto ','while','for')) or not re.fullmatch(r'[\w:<>*, ]+',ret) or any(z in ret for z in ['static ','template','using ']):continue
  args=[];temp='';lev=0
  for c in params+',':
   if c=='<' :lev+=1
   if c=='>' :lev-=1
   if c==',' and lev==0:
    arg=temp.split('=')[0].strip();temp=''
    if arg:args.append(re.sub(r'\s*\b\w+$','',arg).strip())
   else:temp+=c
  if any(not z for z in args) or 'auto' in args:continue
  typ=ret+' (T::*)('+','.join(args)+')'+(' const' if mat[4] else '')
  if typ not in result:result.append(typ)
 return result
def makebody(m,d,src):
 s=body(m,d);n=m['entry'];needle='else throw runtime_error("entry unavailable");'
 if needle not in s:return s
 opts=[]
 for ty in overloads(src,n):
  method='static_cast<'+ty+'>(&T::'+n+')'
  if any(x in ty for x in [' ll',' pair','NodeCopy','MOD','NodeMap','vector<P>','TrieNode','vector<T>','uint ','int64 ','i64','vector<ll>',' ListIterator','vector<pii>']):continue
  if not re.fullmatch(r'(?:[\w:<>, &*()]+)',ty) or re.search(r'\b(?:ll|P|Int|pii|uint|i64|int64|Edge|Pos|Board|graph|Iterator|Matrix|Key)\b',ty):continue
  opts.append('else if constexpr(requires{'+method+';}){T t{};return call(t,'+method+',a,c);}')
 return s.replace(needle,''.join(opts)+needle)
def code(m):
 i=m['id'];s=(O/m['cpp']).read_text();s=re.sub(r'(?m)^#include[^\n]*','',s);s+='\nusing namespace study;\ntemplate<class T> study::J execute(const study::J& x){study::Context c{'+str(i)+'};'+makebody(m,cases[str(i)]['meta'],s)+'}\n';s+='study::J solve(int k,const study::J& x){switch(k){'+''.join('case '+str(j)+':return execute<method'+str(j)+'::'+n+'>(x);' for j,n in enumerate(m['cpptypes'],1))+'default:throw runtime_error("variant");}}\n'
 return 'namespace question'+str(i)+' {\n#line 1 "Q'+str(i)+'.cpp"\n'+s+'\n}\n'
def batch(ms):
 tag='g'+str(ms[0]['id']);src=build/(tag+'.cpp');binary=build/(tag+'.bin')
 codebody=''.join(code(m) for m in ms);dispatch=''.join('case '+str(m['id'])+':g=question'+str(m['id'])+'::solve(k,x);break;' for m in ms)
 codebody+='\nint main(){using study::J;string line;while(getline(cin,line)){try{auto a=J::parse(line);int i=a[0],k=a[1];auto x=a[2];J g;switch(i){'+dispatch+'}cout<<g.dump()<<endl;}catch(exception&ex){cout<<J({{"study_error",ex.what()}}).dump()<<endl;}}}\n'
 digest=hashlib.sha256((codebody+hdrhash).encode()).hexdigest();hs=build/(tag+'.hash')
 if not binary.exists() or not hs.exists() or hs.read_text()!=digest:
  src.write_text(codebody)
  r=subprocess.run([compiler,*flags,str(src),'-o',str(binary)],env=env,capture_output=True)
  if r.returncode:
   e=r.stderr.decode(errors='replace');(build/(tag+'.err')).write_text(e)
   if len(ms)>1:
    mid=len(ms)//2;return {**batch(ms[:mid]),**batch(ms[mid:])}
   return {str(ms[0]['id']):[{'passed':0,'error':'test adapter compile: '+next((l for l in e.splitlines() if 'error:' in l),e[:160])} for _ in ms[0]['cpptypes']]}
  hs.write_text(digest)
 result={}
 for m in ms:
  i=m['id'];out=[];q=cases[str(i)]['examples']
  for j,_ in enumerate(m['cpptypes'],1):
   count=0;err='';lines='\n'.join(json.dumps([i,j,e['inputs']],ensure_ascii=False) for e in q)+'\n'
   try:
    r=subprocess.run([str(binary)],input=lines,text=True,capture_output=True,timeout=4);results=r.stdout.splitlines()
    for k,case in enumerate(q):
     if k>=len(results):raise ValueError('terminated '+str(r.returncode))
     got=json.loads(results[k])
     if isinstance(got,dict) and 'study_error' in got:raise ValueError(got['study_error'])
     if not checker(m,case,got):raise ValueError('got '+repr(got)[:90]+' expected '+repr(case['expected'])[:70])
     count+=1
   except Exception as e:err='case '+str(count+1)+': '+str(e)[:220]
   out.append({'passed':count,'error':err})
  result[str(i)]=out
 return result
if __name__=='__main__':
 ap=argparse.ArgumentParser();ap.add_argument('--id',nargs='*',type=int);ap.add_argument('--result');ap.add_argument('--build-dir');ap.add_argument('--jobs',type=int,default=4);ap.add_argument('--compiler');args=ap.parse_args()
 cases=json.load(open(O/'tests/cases.json'));m=json.load(open(O/'manifest.json'));build=Path(args.build_dir or str(O/'.build/cpp')).resolve();build.mkdir(parents=True,exist_ok=True)
 compiler=args.compiler or os.getenv('CXX') or shutil.which('clang++') or shutil.which('g++');env=os.environ.copy();flags=['-std=gnu++23','-w','-O0','-g0'];header=O/'support/cpp/runtime.hpp';hdrhash=hashlib.sha256(b''.join((O/'support/cpp'/s).read_bytes() for s in ('runtime.hpp','platform.hpp','json.hpp'))).hexdigest()
 if 'clang' in compiler:
  pch=build/'runtime.pch';sig=build/'runtime.hash'
  if not pch.exists() or not sig.exists() or sig.read_text()!=hdrhash:
   subprocess.run([compiler,*flags,'-x','c++-header',str(header),'-o',str(pch)],env=env,check=True);sig.write_text(hdrhash)
  flags+=['-include-pch',str(pch)]
 else:flags+=['-include',str(header)]
 selected=[z for z in m if not args.id or z['id'] in args.id];resultfile=Path(args.result or str(build/'results.json'));old=json.load(open(resultfile)) if resultfile.exists() else {};size=24 if not args.id else 16
 with cf.ThreadPoolExecutor(args.jobs) as pool:
  tasks=[pool.submit(batch,selected[j:j+size]) for j in range(0,len(selected),size)]
  for k,x in enumerate(cf.as_completed(tasks),1):
   old.update(x.result());resultfile.write_text(json.dumps(old,ensure_ascii=False));print('groups',k,'/',len(tasks),'questions',len(old),flush=True)
 print('passed',sum(all(not y['error'] for y in row) for row in old.values()),'of',len(old))
