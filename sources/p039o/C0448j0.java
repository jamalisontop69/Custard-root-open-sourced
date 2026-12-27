package p039o;

import E1.e;
import M1.InterfaceC0190y;
import S0.h;
import p033m.a0;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: o.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0448j0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5988l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0454m0 f5989m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f5990n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0448j0(C0454m0 c0454m0, long j2, d dVar) {
        super(2, dVar);
        this.f5989m = c0454m0;
        this.f5990n = j2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0448j0) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new C0448j0(this.f5989m, this.f5990n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5988l;
        if (i2 == 0) {
            h.R(obj);
            C0469u0 c0469u0 = this.f5989m.f6020J;
            a0 a0Var = a0.f5449i;
            C0446i0 c0446i0 = new C0446i0(this.f5990n, null);
            this.f5988l = 1;
            if (c0469u0.e(a0Var, c0446i0, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h.R(obj);
        }
        return m.a;
    }
}
