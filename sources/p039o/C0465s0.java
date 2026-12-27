package p039o;

import E1.e;
import O0.o;
import S0.h;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: o.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0465s0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f6055l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6056m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public /* synthetic */ long f6057n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0469u0 f6058o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0465s0(C0469u0 c0469u0, d dVar) {
        super(2, dVar);
        this.f6058o = c0469u0;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        long j2 = ((o) obj).a;
        C0465s0 c0465s0 = new C0465s0(this.f6058o, (d) obj2);
        c0465s0.f6057n = j2;
        return c0465s0.o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        C0465s0 c0465s0 = new C0465s0(this.f6058o, dVar);
        c0465s0.f6057n = ((o) obj).a;
        return c0465s0;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0074 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0075  */
    @Override // p068y1.a
    public final Object o(Object obj) {
        long j2;
        Object objB;
        Object objB2;
        long j3;
        long j4;
        Object objA;
        long j5;
        a aVar = a.f7495h;
        int i2 = this.f6056m;
        C0469u0 c0469u0 = this.f6058o;
        if (i2 != 0) {
            if (i2 == 1) {
                j2 = this.f6057n;
                h.R(obj);
                objB = obj;
            } else if (i2 == 2) {
                j3 = this.f6055l;
                j2 = this.f6057n;
                h.R(obj);
                objB2 = obj;
                j4 = ((o) objB2).a;
                p034m0.d dVar = c0469u0.f6067f;
                long jD = o.d(j3, j4);
                this.f6057n = j2;
                this.f6055l = j4;
                this.f6056m = 3;
                objA = dVar.a(jD, j4, this);
                if (objA == aVar) {
                    return aVar;
                }
                j5 = j2;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j6 = this.f6055l;
                j5 = this.f6057n;
                h.R(obj);
                j4 = j6;
                objA = obj;
            }
            return new o(o.d(j5, o.d(j4, ((o) objA).a)));
        }
        h.R(obj);
        j2 = this.f6057n;
        p034m0.d dVar2 = c0469u0.f6067f;
        this.f6057n = j2;
        this.f6056m = 1;
        objB = dVar2.b(j2, this);
        if (objB == aVar) {
            return aVar;
        }
        long jD2 = o.d(j2, ((o) objB).a);
        this.f6057n = j2;
        this.f6055l = jD2;
        this.f6056m = 2;
        objB2 = c0469u0.b(jD2, this);
        if (objB2 == aVar) {
            return aVar;
        }
        j3 = jD2;
        j4 = ((o) objB2).a;
        p034m0.d dVar3 = c0469u0.f6067f;
        long jD3 = o.d(j3, j4);
        this.f6057n = j2;
        this.f6055l = j4;
        this.f6056m = 3;
        objA = dVar3.a(jD3, j4, this);
        if (objA == aVar) {
            return aVar;
        }
        j5 = j2;
        return new o(o.d(j5, o.d(j4, ((o) objA).a)));
    }
}
