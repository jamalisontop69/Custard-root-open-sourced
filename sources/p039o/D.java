package p039o;

import C.C0034x;
import C.I;
import E1.a;
import E1.c;
import E1.e;
import E1.f;
import F1.t;
import G.C0081k;
import M1.A;
import M1.InterfaceC0190y;
import O1.g;
import S0.h;
import java.util.concurrent.CancellationException;
import p037n0.F;
import p050s1.m;
import p062w1.d;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class D extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5805l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f5806m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0454m0 f5807n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ F f5808o;
    public final /* synthetic */ f p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ c f5809q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ a f5810r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ a f5811s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ e f5812t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(C0454m0 c0454m0, F f2, I i2, C0034x c0034x, E e2, E e3, C0081k c0081k, d dVar) {
        super(2, dVar);
        this.f5807n = c0454m0;
        this.f5808o = f2;
        this.p = i2;
        this.f5809q = c0034x;
        this.f5810r = e2;
        this.f5811s = e3;
        this.f5812t = c0081k;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((D) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        D d2 = new D(this.f5807n, this.f5808o, (I) this.p, (C0034x) this.f5809q, (E) this.f5810r, (E) this.f5811s, (C0081k) this.f5812t, dVar);
        d2.f5806m = obj;
        return d2;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0068  */
    @Override // p068y1.a
    public final Object o(Object obj) {
        InterfaceC0190y interfaceC0190y;
        g gVar;
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f5805l;
        m mVar = m.a;
        C0454m0 c0454m0 = this.f5807n;
        if (i2 == 0) {
            h.R(obj);
            InterfaceC0190y interfaceC0190y2 = (InterfaceC0190y) this.f5806m;
            try {
                N n2 = c0454m0.f6026w;
                F f2 = this.f5808o;
                f fVar = this.p;
                c cVar = this.f5809q;
                a aVar2 = this.f5810r;
                a aVar3 = this.f5811s;
                e eVar = this.f5812t;
                this.f5806m = interfaceC0190y2;
                this.f5805l = 1;
                float f3 = C.a;
                Object objQ = S1.a.q(f2, new A(aVar3, new t(), n2, fVar, eVar, aVar2, cVar, null), this);
                if (objQ != aVar) {
                    objQ = mVar;
                }
                if (objQ == aVar) {
                    return aVar;
                }
            } catch (CancellationException e2) {
                e = e2;
                interfaceC0190y = interfaceC0190y2;
                gVar = c0454m0.f6013A;
                if (gVar != null) {
                    gVar.y(r.a);
                }
                if (!A.m(interfaceC0190y)) {
                    throw e;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC0190y = (InterfaceC0190y) this.f5806m;
            try {
                h.R(obj);
            } catch (CancellationException e3) {
                e = e3;
                gVar = c0454m0.f6013A;
                if (gVar != null) {
                    gVar.y(r.a);
                }
                if (!A.m(interfaceC0190y)) {
                    throw e;
                }
            }
        }
        return mVar;
    }
}
