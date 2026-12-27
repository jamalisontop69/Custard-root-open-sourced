package p048s;

import E1.e;
import M1.InterfaceC0190y;
import S0.h;
import p030l.AbstractC0377e;
import p030l.C0386n;
import p030l.U;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class v extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6460l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ x f6461m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar, d dVar) {
        super(2, dVar);
        this.f6461m = xVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((v) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new v(this.f6461m, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f6460l;
        if (i2 == 0) {
            h.R(obj);
            C0386n c0386n = this.f6461m.f6485w;
            Float f2 = new Float(0.0f);
            U uL = AbstractC0377e.l(400.0f, new Float(0.5f), 1);
            this.f6460l = 1;
            if (AbstractC0377e.e(c0386n, f2, uL, true, null, this, 8) == aVar) {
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
