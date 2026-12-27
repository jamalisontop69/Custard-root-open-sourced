package p046r0;

import E1.e;
import O0.a;
import java.util.List;
import p052t0.B;

/* JADX INFO: loaded from: classes.dex */
public final class A extends B {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D f6248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f6249c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(D d2, e eVar, String str) {
        super(str);
        this.f6248b = d2;
        this.f6249c = eVar;
    }

    @Override // p046r0.H
    public final I d(J j2, List list, long j3) {
        D d2 = this.f6248b;
        d2.f6258o.f6329h = j2.getLayoutDirection();
        d2.f6258o.f6330i = j2.g();
        d2.f6258o.f6331j = j2.E();
        boolean zY = j2.Y();
        e eVar = this.f6249c;
        if (zY || d2.f6251h.f6653j == null) {
            d2.f6254k = 0;
            I i2 = (I) eVar.i(d2.f6258o, new a(j3));
            return new C0527z(i2, d2, d2.f6254k, i2, 1);
        }
        d2.f6255l = 0;
        I i3 = (I) eVar.i(d2.p, new a(j3));
        return new C0527z(i3, d2, d2.f6255l, i3, 0);
    }
}
