package p033m;

import A.I;
import E1.e;
import M1.A;
import S0.h;
import p037n0.F;
import p039o.C0471v0;
import p039o.E0;
import p039o.Q;
import p039o.U0;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: m.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0406i extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5488l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f5489m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0419w f5490n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0406i(C0419w c0419w, d dVar) {
        super(2, dVar);
        this.f5490n = c0419w;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0406i) l((F) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        C0406i c0406i = new C0406i(this.f5490n, dVar);
        c0406i.f5489m = obj;
        return c0406i;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5488l;
        m mVar = m.a;
        if (i2 == 0) {
            h.R(obj);
            F f2 = (F) this.f5489m;
            this.f5488l = 1;
            C0419w c0419w = this.f5490n;
            c0419w.getClass();
            C0418v c0418v = new C0418v(c0419w, null);
            I i3 = new I(c0419w, 20);
            C0471v0 c0471v0 = U0.a;
            Object objD = A.d(new E0(f2, c0418v, i3, new Q(f2), null), this);
            if (objD != aVar) {
                objD = mVar;
            }
            if (objD != aVar) {
                objD = mVar;
            }
            if (objD == aVar) {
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
