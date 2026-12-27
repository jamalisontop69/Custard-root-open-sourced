package p055u0;

import A.C0002c;
import E1.e;
import M1.C0183q;
import M1.InterfaceC0190y;
import P1.I;
import S0.h;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class Z0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7206l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ I f7207m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0623w0 f7208n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z0(I i2, C0623w0 c0623w0, d dVar) {
        super(2, dVar);
        this.f7207m = i2;
        this.f7208n = c0623w0;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        ((Z0) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
        return a.f7495h;
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new Z0(this.f7207m, this.f7208n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f7206l;
        if (i2 == 0) {
            h.R(obj);
            C0002c c0002c = new C0002c(this.f7208n, 2);
            this.f7206l = 1;
            if (this.f7207m.g(c0002c, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h.R(obj);
        }
        throw new C0183q();
    }
}
