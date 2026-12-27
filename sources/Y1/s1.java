package Y1;

import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class s1 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3792l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f3793m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Context f3794n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3795o;
    public final /* synthetic */ InterfaceC0119f0 p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3796q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3797r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(boolean z2, Context context, InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, InterfaceC0119f0 interfaceC0119f2, InterfaceC0119f0 interfaceC0119f3, p062w1.d dVar) {
        super(2, dVar);
        this.f3793m = z2;
        this.f3794n = context;
        this.f3795o = interfaceC0119f0;
        this.p = interfaceC0119f1;
        this.f3796q = interfaceC0119f2;
        this.f3797r = interfaceC0119f3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((s1) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new s1(this.f3793m, this.f3794n, this.f3795o, this.p, this.f3796q, this.f3797r, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) throws Throwable {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f3792l;
        Context context = this.f3794n;
        boolean z2 = this.f3793m;
        if (i2 != 0) {
            if (i2 == 1) {
                S0.h.R(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                S0.h.R(obj);
            }
            return p050s1.m.a;
        }
        S0.h.R(obj);
        T1.d dVar = M1.G.f2211b;
        r1 r1Var = new r1(context, z2, null);
        this.f3792l = 1;
        obj = M1.A.w(dVar, r1Var, this);
        if (obj == aVar) {
            return aVar;
        }
        p050s1.f fVar = (p050s1.f) obj;
        boolean zBooleanValue = ((Boolean) fVar.f6499h).booleanValue();
        String str = (String) fVar.f6500i;
        float f2 = A1.a;
        this.f3795o.setValue(Boolean.FALSE);
        InterfaceC0119f0 interfaceC0119f0 = this.f3796q;
        InterfaceC0119f0 interfaceC0119f1 = this.p;
        if (zBooleanValue) {
            interfaceC0119f1.setValue(Boolean.valueOf(z2));
            interfaceC0119f0.setValue(Boolean.valueOf(z2));
        } else {
            if (L1.i.g0(str)) {
                str = "could not " + (z2 ? "enable" : "disable") + " SystemUX";
            }
            this.f3797r.setValue(str);
            this.f3792l = 2;
            if (A1.f(context, interfaceC0119f1, interfaceC0119f0, this) == aVar) {
                return aVar;
            }
        }
        return p050s1.m.a;
    }
}
