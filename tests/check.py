from collections import Counter,deque
from math import isclose
import json,itertools

def eq(x,y):
    if isinstance(x,(tuple,set)):x=list(x)
    if isinstance(x,list) and isinstance(y,list):return len(x)==len(y) and all(eq(a,b) for a,b in zip(x,y))
    if isinstance(x,float) or isinstance(y,float):return isinstance(x,(int,float)) and isinstance(y,(int,float)) and isclose(x,y,rel_tol=1e-5,abs_tol=1e-5)
    return x==y

def valid(i,inp,actual,expected):
    if eq(actual,expected):return True
    A=actual;E=expected;v=inp
    if i in (1,167):
        if not isinstance(A,(list,tuple)) or len(A)!=2:return False
        j,k=A;shift=int(i==167);j-=shift;k-=shift;return 0<=j<len(v[0]) and 0<=k<len(v[0]) and j!=k and v[0][j]+v[0][k]==v[1]
    if i in (15,18,39,40,49,77,78,90,216,249,609):return sorted(sorted(z) for z in A)==sorted(sorted(z) for z in E)
    if i in (17,22,46,47,51,93,95,126,131,140,187,212,229,247,257,282,301,347,349,350,417,442,448,652,721,784,797,863,973,1110,1233,1236,500,1237,2032,1408,1452,2248,916,970,260,3211,508,1557,2150,2456,2092,442,2115,884,811,401,241,3289,472,491,587,599,967,1520,1948):return sorted(json.dumps(x,sort_keys=True) for x in A)==sorted(json.dumps(x,sort_keys=True) for x in E)
    if i in (108,109):
        q=deque([0]);children={};j=1
        if not A:return not v[0]
        while q:
            n=q.popleft();lr=[]
            for _ in range(2):
                t=j if j<len(A) and A[j] is not None else None;j+=1;lr.append(t)
                if t is not None:q.append(t)
            children[n]=lr
        order=[]
        def walk(u):
            if u is None:return 0
            l,r=children[u];h=walk(l);order.append(A[u]);k=walk(r)
            return max(h,k)+1 if min(h,k)>=0 and abs(h-k)<=1 else -10000
        return walk(0)>=0 and order==v[0]
    if i==905:return Counter(A)==Counter(v[0]) and [x%2 for x in A]==sorted(x%2 for x in A)
    if i==1304:return len(A)==v[0] and len(set(A))==len(A) and sum(A)==0
    if i==1054:return Counter(A)==Counter(v[0]) and all(x!=y for x,y in zip(A,A[1:]))
    if i==1980:return len(A)==len(v[0]) and set(A)<=set('01') and A not in v[0]
    if i==2178:return len(A)==len(E) and len(set(A))==len(A) and all(x>0 and x%2==0 for x in A) and sum(A)==(v[0] if E else 0)
    if i==1282:return sorted(x for z in A for x in z)==list(range(len(v[0]))) and all(all(v[0][k]==len(z) for k in z) for z in A)
    if i==984:return A.count('a')==v[0] and A.count('b')==v[1] and len(A)==sum(v) and 'aaa' not in A and 'bbb' not in A
    if i==969:
        ls=v[0][:]
        if len(A)>10*len(ls):return False
        for k in A:
            if not 1<=k<=len(ls):return False
            ls[:k]=ls[:k][::-1]
        return ls==sorted(ls)
    if i==3669:return len(A)==v[1] and all(isinstance(x,int) and x>=1 for x in A) and __import__('math').prod(A)==v[0] and max(A)-min(A)==max(E)-min(E)
    if i==2392:
        n=v[0];pos={z:(x,y) for x,row in enumerate(A) for y,z in enumerate(row) if z}
        return ((not A) if not E else len(A)==n and all(len(r)==n for r in A) and sum(bool(z) for row in A for z in row)==n and set(pos)==set(range(1,n+1)) and all(pos[x][0]<pos[y][0] for x,y in v[1]) and all(pos[x][1]<pos[y][1] for x,y in v[2]))
    if i==1203:
        n,_,group,dep=v
        if not E:return not A
        if sorted(A)!=list(range(n)) or any(A.index(x)>A.index(k) for k in range(n) for x in dep[k]):return False
        gr=[group[j] if group[j]>=0 else -1-j for j in A];return len([k for k,_ in itertools.groupby(gr)])==len(set(gr))
    if i==411:
        def parts(s):return __import__('re').findall(r'[0-9]+|[^0-9]',s)
        def fits(w):
            k=0
            for t in parts(A):
                if t.isdigit():
                    if t[0]=='0':return False
                    k+=int(t)
                else:
                    if k>=len(w) or w[k]!=t:return False
                    k+=1
            return k==len(w)
        return fits(v[0]) and not any(fits(w) for w in v[1]) and len(parts(A))==len(parts(E))
    if i==742:
        from models import tree,find
        root=tree(v[0]);t=find(root,v[1]);g={};leaves=set()
        def rec(u,p=None):
            if u is None:return
            g[u.val]=[w.val for w in [u.left,u.right,p] if w]
            if not u.left and not u.right:leaves.add(u.val)
            rec(u.left,u);rec(u.right,u)
        rec(root);front={t.val};seen=set()
        while front:
            if front&leaves:return A in front&leaves
            seen|=front;front={z for x in front for z in g[x]}-seen
        return False
    if i==280:return Counter(A)==Counter(v[0]) and all((a<=b if j%2==0 else a>=b) for j,(a,b) in enumerate(zip(A,A[1:])))
    if i==358:
        if not E:return not A
        if Counter(A)!=Counter(v[0]):return False
        seen={}
        for j,z in enumerate(A):
            if z in seen and j-seen[z]<v[1]:return False
            seen[z]=j
        return True
    if i==2028:return (not A if not E else len(A)==v[2] and all(1<=x<=6 for x in A) and sum(A)+sum(v[0])==v[1]*(len(v[0])+v[2]))
    if i==1405:return len(A)==len(E) and all(A.count(c)<=k for c,k in zip('abc',v)) and not any(c*3 in A for c in 'abc')
    if i==1743:return (A==E or list(reversed(A))==E)
    if i==753:
        n,k=v;w={A[j:j+n] for j in range(len(A)-n+1)}
        return len(A)==k**n+n-1 and len(w)==k**n and set(A)<=set(str(x) for x in range(k))
    if i==366:return [sorted(z) for z in A]==[sorted(z) for z in E]
    if i==922:return Counter(A)==Counter(v[0]) and all(z%2==j%2 for j,z in enumerate(A))
    if i==324:return Counter(A)==Counter(v[0]) and all((a<b if j%2==0 else a>b) for j,(a,b) in enumerate(zip(A,A[1:])))
    if i==1192:return sorted(sorted(z) for z in A)==sorted(sorted(z) for z in E)
    if i==2097:return Counter(tuple(z) for z in A)==Counter(tuple(z) for z in v[0]) and all(a[1]==b[0] for a,b in zip(A,A[1:]))
    if i==210:return (not A and not E) or (sorted(A)==list(range(v[0])) and all(A.index(b)<A.index(a) for a,b in v[1]))
    if i==269:
        if not E:return A==''
        if len(A)!=len(set(''.join(v[0]))) or set(A)!=set(''.join(v[0])):return False
        for x,y in zip(v[0],v[0][1:]):
            delta=[(a,b) for a,b in zip(x,y) if a!=b]
            if delta and A.index(delta[0][0])>=A.index(delta[0][1]) or not delta and len(x)>len(y):return False
        return True
    if i==162:return 0<=A<len(v[0]) and (A==0 or v[0][A]>v[0][A-1]) and (A==len(v[0])-1 or v[0][A]>v[0][A+1])
    if i==5:return A==A[::-1] and A in v[0] and len(A)==len(E)
    if i==368:return len(A)==len(E) and len(set(A))==len(A) and set(A)<=set(v[0]) and all(x%y==0 or y%x==0 for x,y in itertools.combinations(A,2))
    if i==791:return Counter(A)==Counter(v[1]) and ''.join(c for c in A if c in v[0])==''.join(c for c in v[0] for _ in range(v[1].count(c)))
    if i==2215:return len(A)==2 and all(sorted(a)==sorted(b) for a,b in zip(A,E))
    if i==373:return len(A)==len(E) and sorted(sum(x) for x in A)==sorted(sum(x) for x in E) and all(x in v[0] and y in v[1] for x,y in A)
    if i==932:return sorted(A)==list(range(1,v[0]+1)) and not any(A[j]*2==A[k]+A[l] for k in range(len(A)) for j in range(k+1,len(A)) for l in range(j+1,len(A)))
    if i==2099:
        it=iter(v[0]);return len(A)==v[1] and sum(A)==sum(sorted(v[0])[-v[1]:]) and all(any(z==x for z in it) for x in A)
    if i==1111:
        dep=[0,0];m=0;maxall=0
        if len(A)!=len(v[0]):return False
        for c,g in zip(v[0],A):
            if g not in (0,1):return False
            dep[g]+=1 if c=='(' else -1;m=max(m,*dep);maxall=max(maxall,sum(dep))
            if min(dep)<0:return False
        return sum(dep)==0 and m<=(maxall+1)//2
    if i==451:return Counter(A)==Counter(v[0]) and list(map(lambda t:t[0],itertools.groupby(A)))==list(dict.fromkeys(A)) and all(A.count(x)>=A.count(y) for x,y in zip(A,A[1:]))
    if i==767:return (A=='' if E=='' else Counter(A)==Counter(v[0]) and all(x!=y for x,y in zip(A,A[1:])))
    return False
