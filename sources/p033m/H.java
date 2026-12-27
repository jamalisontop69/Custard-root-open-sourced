package p033m;

import E1.e;
import M1.InterfaceC0190y;
import S0.h;
import p050s1.m;
import p057v.k;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class H extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5399l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ I f5400m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(I i2, d dVar) {
        super(2, dVar);
        this.f5400m = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((H) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new H(this.f5400m, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5399l;
        if (i2 == 0) {
            h.R(obj);
            this.f5399l = 1;
            if (k.a(this.f5400m, null, this) == aVar) {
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
