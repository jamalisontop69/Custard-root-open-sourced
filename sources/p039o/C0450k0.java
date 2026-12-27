package p039o;

import E1.e;
import M1.InterfaceC0190y;
import S0.h;
import S1.b;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: o.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0450k0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6000l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0454m0 f6001m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f6002n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f6003o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0450k0(C0454m0 c0454m0, float f2, float f3, d dVar) {
        super(2, dVar);
        this.f6001m = c0454m0;
        this.f6002n = f2;
        this.f6003o = f3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0450k0) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new C0450k0(this.f6001m, this.f6002n, this.f6003o, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f6000l;
        if (i2 == 0) {
            h.R(obj);
            C0469u0 c0469u0 = this.f6001m.f6020J;
            long jV = b.v(this.f6002n, this.f6003o);
            this.f6000l = 1;
            if (androidx.compose.foundation.gestures.a.a(c0469u0, jV, this) == aVar) {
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
