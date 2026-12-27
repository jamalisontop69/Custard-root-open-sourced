package C;

import F.C0053a;
import F.C0060h;
import G.L0;
import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import P1.InterfaceC0197f;
import java.util.List;
import p006c0.C0316s;
import p030l.C0376d;
import p052t0.AbstractC0534f;

/* JADX INFO: loaded from: classes.dex */
public final class K implements InterfaceC0197f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f291h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f292i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f293j;

    public /* synthetic */ K(Object obj, int i2, Object obj2) {
        this.f291h = i2;
        this.f293j = obj;
        this.f292i = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    @Override // P1.InterfaceC0197f
    public final Object a(Object obj, p062w1.d dVar) {
        P1.m mVar;
        switch (this.f291h) {
            case 0:
                long j2 = ((p003b0.c) obj).a;
                C0376d c0376d = (C0376d) this.f293j;
                boolean zH = S1.b.H(((p003b0.c) c0376d.d()).a);
                p050s1.m mVar2 = p050s1.m.a;
                if (zH && S1.b.H(j2) && p003b0.c.e(((p003b0.c) c0376d.d()).a) != p003b0.c.e(j2)) {
                    M1.A.p((InterfaceC0190y) this.f292i, null, null, new J(c0376d, j2, null), 3);
                    return mVar2;
                }
                Object objE = c0376d.e(new p003b0.c(j2), dVar);
                return objE == p065x1.a.f7495h ? objE : mVar2;
            case 1:
                p044q.i iVar = (p044q.i) obj;
                boolean z2 = iVar instanceof p044q.l;
                F.v vVar = (F.v) this.f293j;
                if (z2) {
                    p044q.l lVar = (p044q.l) iVar;
                    C0053a c0053a = (C0053a) vVar;
                    F.r rVarA = c0053a.f692o;
                    if (rVarA == null) {
                        rVarA = F.C.a(c0053a.f691n);
                        c0053a.f692o = rVarA;
                        F1.j.b(rVarA);
                    }
                    F.u uVarA = rVarA.a(c0053a);
                    uVarA.b(lVar, c0053a.f687j, c0053a.f694r, c0053a.f695s, ((C0316s) c0053a.f689l.getValue()).a, ((C0060h) c0053a.f690m.getValue()).f710d, c0053a.f696t);
                    c0053a.p.setValue(uVarA);
                } else if (iVar instanceof p044q.m) {
                    p044q.l lVar2 = ((p044q.m) iVar).a;
                    F.u uVar = (F.u) ((C0053a) vVar).p.getValue();
                    if (uVar != null) {
                        uVar.d();
                    }
                } else if (iVar instanceof p044q.k) {
                    p044q.l lVar3 = ((p044q.k) iVar).a;
                    F.u uVar2 = (F.u) ((C0053a) vVar).p.getValue();
                    if (uVar2 != null) {
                        uVar2.d();
                    }
                } else {
                    vVar.f752i.b(iVar, (InterfaceC0190y) this.f292i);
                }
                return p050s1.m.a;
            case 2:
                p044q.i iVar2 = (p044q.i) obj;
                boolean z3 = iVar2 instanceof p044q.n;
                F.y yVar = (F.y) this.f293j;
                if (!z3) {
                    F.F f2 = yVar.f764z;
                    if (f2 == null) {
                        f2 = new F.F(yVar.f763y, yVar.f760v);
                        AbstractC0534f.m(yVar);
                        yVar.f764z = f2;
                    }
                    f2.b(iVar2, (InterfaceC0190y) this.f292i);
                } else if (yVar.f758C) {
                    yVar.K0((p044q.n) iVar2);
                } else {
                    yVar.D.a(iVar2);
                }
                return p050s1.m.a;
            case 3:
                p044q.i iVar3 = (p044q.i) obj;
                boolean z4 = iVar3 instanceof p044q.l;
                F1.s sVar = (F1.s) this.f293j;
                if (z4) {
                    sVar.f803h++;
                } else if ((iVar3 instanceof p044q.m) || (iVar3 instanceof p044q.k)) {
                    sVar.f803h--;
                }
                boolean z5 = sVar.f803h > 0;
                L0 l2 = (L0) this.f292i;
                if (l2.f926w != z5) {
                    l2.f926w = z5;
                    AbstractC0534f.n(l2);
                }
                return p050s1.m.a;
            case 4:
                if (dVar instanceof P1.m) {
                    mVar = (P1.m) dVar;
                    int i2 = mVar.f2495m;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        mVar.f2495m = i2 - Integer.MIN_VALUE;
                    } else {
                        mVar = new P1.m(this, dVar);
                    }
                } else {
                    mVar = new P1.m(this, dVar);
                }
                Object objI = mVar.f2494l;
                p065x1.a aVar = p065x1.a.f7495h;
                int i3 = mVar.f2495m;
                if (i3 == 0) {
                    S0.h.R(objI);
                    mVar.f2493k = this;
                    mVar.f2497o = obj;
                    mVar.f2495m = 1;
                    objI = ((E1.e) this.f293j).i(obj, mVar);
                    if (objI == aVar) {
                        return aVar;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = mVar.f2497o;
                    this = mVar.f2493k;
                    S0.h.R(objI);
                }
                if (!((Boolean) objI).booleanValue()) {
                    return p050s1.m.a;
                }
                ((F1.u) this.f292i).f805h = obj;
                throw new Q1.a(this);
            case 5:
                return b(((Number) obj).intValue(), dVar);
            default:
                p044q.i iVar4 = (p044q.i) obj;
                boolean z6 = iVar4 instanceof p044q.d;
                List list = (List) this.f293j;
                if (z6) {
                    list.add(iVar4);
                } else if (iVar4 instanceof p044q.e) {
                    list.remove(((p044q.e) iVar4).a);
                }
                ((InterfaceC0119f0) this.f292i).setValue(Boolean.valueOf(!list.isEmpty()));
                return p050s1.m.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(int i2, p062w1.d dVar) {
        P1.D d2;
        if (dVar instanceof P1.D) {
            d2 = (P1.D) dVar;
            int i3 = d2.f2444m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                d2.f2444m = i3 - Integer.MIN_VALUE;
            } else {
                d2 = new P1.D(this, dVar);
            }
        } else {
            d2 = new P1.D(this, dVar);
        }
        Object obj = d2.f2442k;
        p065x1.a aVar = p065x1.a.f7495h;
        int i4 = d2.f2444m;
        p050s1.m mVar = p050s1.m.a;
        if (i4 == 0) {
            S0.h.R(obj);
            if (i2 > 0) {
                F1.q qVar = (F1.q) this.f293j;
                if (!qVar.f801h) {
                    qVar.f801h = true;
                    P1.z zVar = P1.z.f2533h;
                    d2.f2444m = 1;
                    if (((InterfaceC0197f) this.f292i).a(zVar, d2) == aVar) {
                        return aVar;
                    }
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S0.h.R(obj);
        }
        return mVar;
    }
}
