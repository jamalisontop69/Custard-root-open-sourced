package p039o;

import E1.e;
import M1.InterfaceC0190y;
import S0.h;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class G0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5834l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Q f5835m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G0(Q q2, d dVar) {
        super(2, dVar);
        this.f5835m = q2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((G0) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new G0(this.f5835m, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5834l;
        if (i2 == 0) {
            h.R(obj);
            this.f5834l = 1;
            if (this.f5835m.a(this) == aVar) {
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
