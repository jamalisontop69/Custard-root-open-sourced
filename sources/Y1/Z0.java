package Y1;

import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Z0 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3534l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f3535m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ E1.c f3536n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3537o;
    public final /* synthetic */ InterfaceC0119f0 p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3538q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3539r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3540s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3541t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z0(Context context, E1.c cVar, InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, InterfaceC0119f0 interfaceC0119f2, InterfaceC0119f0 interfaceC0119f3, InterfaceC0119f0 interfaceC0119f4, InterfaceC0119f0 interfaceC0119f5, p062w1.d dVar) {
        super(2, dVar);
        this.f3535m = context;
        this.f3536n = cVar;
        this.f3537o = interfaceC0119f0;
        this.p = interfaceC0119f1;
        this.f3538q = interfaceC0119f2;
        this.f3539r = interfaceC0119f3;
        this.f3540s = interfaceC0119f4;
        this.f3541t = interfaceC0119f5;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((Z0) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new Z0(this.f3535m, this.f3536n, this.f3537o, this.p, this.f3538q, this.f3539r, this.f3540s, this.f3541t, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) throws Throwable {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f3534l;
        Context context = this.f3535m;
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
        Y0 y2 = new Y0(context, this.f3536n, null);
        this.f3534l = 1;
        obj = M1.A.w(dVar, y2, this);
        if (obj == aVar) {
            return aVar;
        }
        p050s1.f fVar = (p050s1.f) obj;
        String str = (String) fVar.f6500i;
        List list = AbstractC0225a1.a;
        this.f3537o.setValue(str);
        this.p.setValue(Boolean.valueOf(!((Boolean) fVar.f6499h).booleanValue()));
        this.f3538q.setValue(null);
        this.f3534l = 2;
        if (AbstractC0225a1.d(context, this.f3539r, this.f3540s, this.f3541t, this) == aVar) {
            return aVar;
        }
        return p050s1.m.a;
    }
}
