package p039o;

import E1.e;
import F1.t;
import M1.A;
import O0.o;
import S0.h;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: o.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0462q0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0469u0 f6048l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public t f6049m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f6050n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6051o;
    public /* synthetic */ Object p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0469u0 f6052q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ t f6053r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ long f6054s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0462q0(C0469u0 c0469u0, t tVar, long j2, d dVar) {
        super(2, dVar);
        this.f6052q = c0469u0;
        this.f6053r = tVar;
        this.f6054s = j2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0462q0) l((C0463r0) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        C0462q0 c0462q0 = new C0462q0(this.f6052q, this.f6053r, this.f6054s, dVar);
        c0462q0.p = obj;
        return c0462q0;
    }

    @Override // p068y1.a
    public final Object o(Object obj) throws Throwable {
        C0469u0 c0469u0;
        t tVar;
        C0469u0 c0469u1;
        long j2;
        a aVar = a.f7495h;
        int i2 = this.f6051o;
        N n2 = N.f5873i;
        if (i2 == 0) {
            h.R(obj);
            C0463r0 c0463r0 = (C0463r0) this.p;
            c0469u0 = this.f6052q;
            C0460p0 c0460p0 = new C0460p0(c0469u0, c0463r0);
            C0453m c0453m = c0469u0.f6064c;
            tVar = this.f6053r;
            long j3 = tVar.f804h;
            N n3 = c0469u0.f6065d;
            long j4 = this.f6054s;
            float fC = c0469u0.c(n3 == n2 ? o.b(j4) : o.c(j4));
            this.p = c0469u0;
            this.f6048l = c0469u0;
            this.f6049m = tVar;
            this.f6050n = j3;
            this.f6051o = 1;
            c0453m.getClass();
            obj = A.w(c0453m.f6012b, new C0451l(fC, c0453m, c0460p0, null), this);
            if (obj == aVar) {
                return aVar;
            }
            c0469u1 = c0469u0;
            j2 = j3;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = this.f6050n;
            tVar = this.f6049m;
            c0469u0 = this.f6048l;
            c0469u1 = (C0469u0) this.p;
            h.R(obj);
        }
        float fC2 = c0469u1.c(((Number) obj).floatValue());
        tVar.f804h = c0469u0.f6065d == n2 ? o.a(fC2, 0.0f, 2, j2) : o.a(0.0f, fC2, 1, j2);
        return m.a;
    }
}
