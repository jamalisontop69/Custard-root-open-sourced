package p057v;

import C.C0034x;
import E1.a;
import E1.e;
import M1.C0173g;
import M1.InterfaceC0190y;
import S0.h;
import java.util.concurrent.CancellationException;
import p039o.C0443h;
import p039o.C0449k;
import p046r0.r;
import p050s1.m;
import p052t0.Z;
import p056u1.c;
import p062w1.d;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class f extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7454l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ i f7455m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ r f7456n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ a f7457o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, Z z2, a aVar, d dVar) {
        super(2, dVar);
        this.f7455m = iVar;
        this.f7456n = z2;
        this.f7457o = aVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((f) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new f(this.f7455m, (Z) this.f7456n, this.f7457o, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d2  */
    @Override // p068y1.a
    public final Object o(Object obj) {
        Object objQ;
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f7454l;
        m mVar = m.a;
        if (i2 == 0) {
            h.R(obj);
            i iVar = this.f7455m;
            C0449k c0449k = iVar.f7466u;
            e eVar = new e(iVar, (Z) this.f7456n, this.f7457o);
            this.f7454l = 1;
            c0449k.getClass();
            p003b0.d dVar = (p003b0.d) eVar.b();
            if (dVar == null || c0449k.K0(dVar, c0449k.f5993C)) {
                objQ = mVar;
            } else {
                C0173g c0173g = new C0173g(1, c.e(this));
                c0173g.s();
                C0443h c0443h = new C0443h(eVar, c0173g);
                p037n0.h hVar = c0449k.f5998y;
                hVar.getClass();
                p003b0.d dVar2 = (p003b0.d) eVar.b();
                if (dVar2 == null) {
                    c0173g.d(mVar);
                } else {
                    c0173g.u(new C0034x(hVar, 28, c0443h));
                    L.d dVar3 = hVar.a;
                    int i3 = new I1.d(0, dVar3.f2163j - 1, 1).f1721i;
                    if (i3 < 0) {
                        dVar3.a(0, c0443h);
                        break;
                    }
                    while (true) {
                        p003b0.d dVar4 = (p003b0.d) ((C0443h) dVar3.f2161h[i3]).a.b();
                        if (dVar4 != null) {
                            p003b0.d dVarE = dVar2.e(dVar4);
                            if (!dVarE.equals(dVar2)) {
                                if (!dVarE.equals(dVar4)) {
                                    CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                    int i4 = dVar3.f2163j - 1;
                                    if (i4 <= i3) {
                                        while (true) {
                                            ((C0443h) dVar3.f2161h[i3]).f5973b.C(cancellationException);
                                            if (i4 == i3) {
                                                break;
                                            }
                                            i4++;
                                        }
                                    }
                                }
                            } else {
                                dVar3.a(i3 + 1, c0443h);
                                break;
                            }
                        }
                        if (i3 == 0) {
                            dVar3.a(0, c0443h);
                            break;
                        }
                        i3--;
                    }
                    if (!c0449k.D) {
                        c0449k.L0();
                    }
                }
                objQ = c0173g.q();
                if (objQ != aVar) {
                    objQ = mVar;
                }
            }
            if (objQ == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h.R(obj);
        }
        return mVar;
    }
}
