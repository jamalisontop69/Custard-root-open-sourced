package A;

import S0.C0204a;
import java.io.Serializable;
import p006c0.AbstractC0313o;
import p052t0.AbstractC0534f;
import p055u0.AbstractC0596i0;
import p055u0.M0;
import p066y.T;
import p066y.d0;
import p066y.r0;

/* JADX INFO: renamed from: A.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0000a extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f48i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f49j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f50k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f51l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f52m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f53n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0000a(r rVar, I0.t tVar, I0.z zVar, T t2, AbstractC0313o abstractC0313o) {
        super(1);
        this.f48i = 2;
        this.f50k = rVar;
        this.f51l = tVar;
        this.f49j = zVar;
        this.f52m = t2;
        this.f53n = abstractC0313o;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        C0.H h2;
        p050s1.m mVar = p050s1.m.a;
        Object obj2 = this.f53n;
        Object obj3 = this.f52m;
        Object obj4 = this.f51l;
        Object obj5 = this.f49j;
        Object obj6 = this.f50k;
        switch (this.f48i) {
            case 0:
                G g2 = (G) obj;
                B b2 = ((C0007h) obj6).a;
                g2.f30h = (I0.z) obj5;
                g2.f31i = (I0.m) obj4;
                g2.f25c = (E1.c) obj3;
                g2.f26d = (E1.c) obj2;
                g2.f27e = b2 != null ? b2.f4v : null;
                g2.f28f = b2 != null ? b2.f5w : null;
                g2.f29g = b2 != null ? (M0) AbstractC0534f.i(b2, AbstractC0596i0.f7274q) : null;
                return mVar;
            case 1:
                S0.z zVar = (S0.z) obj5;
                zVar.f2834u.addView(zVar, zVar.f2835v);
                zVar.i((E1.a) obj6, (S0.C) obj4, (String) obj3, (O0.k) obj2);
                return new C0204a(zVar, 1);
            default:
                p052t0.F f2 = (p052t0.F) obj;
                f2.a();
                float fG = ((r) obj6).f83b.g();
                if (fG != 0.0f) {
                    long j2 = ((I0.z) obj5).f1717b;
                    int i2 = C0.J.f524c;
                    int iA = ((I0.t) obj4).a((int) (j2 >> 32));
                    r0 r0VarD = ((T) obj3).d();
                    p003b0.d dVar = (r0VarD == null || (h2 = r0VarD.a) == null) ? new p003b0.d(0.0f, 0.0f, 0.0f, 0.0f) : h2.c(iA);
                    float fT0 = f2.t0(d0.a);
                    float f3 = fT0 / 2;
                    float fP = K1.j.p(K1.j.q(dVar.a + f3, p003b0.f.d(f2.f6678h.c()) - f3), f3);
                    f2.d((AbstractC0313o) obj2, S1.b.v(fP, dVar.f4366b), S1.b.v(fP, dVar.f4368d), fT0, 0, fG, null, 3);
                }
                return mVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0000a(Object obj, Object obj2, Object obj3, Serializable serializable, Object obj4, int i2) {
        super(1);
        this.f48i = i2;
        this.f49j = obj;
        this.f50k = obj2;
        this.f51l = obj3;
        this.f52m = serializable;
        this.f53n = obj4;
    }
}
