package p048s;

import A.z;
import H1.a;
import J.C0132m;
import J.r;
import p031l0.c;
import p039o.N;
import p053t1.t;
import p062w1.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class A {
    public static final float a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f6347b = new o(null, 0, false, 0.0f, new y(0), 0.0f, false, M1.A.a(j.f7487h), a.a(), c.b(0, 0, 15), t.f6911h, 0, 0, 0, N.f5872h, 0, 0);

    public static final x a(r rVar) {
        int i2 = 0;
        Object[] objArr = new Object[0];
        z zVar = x.f6464x;
        boolean zE = rVar.e(0) | rVar.e(0);
        Object objK = rVar.K();
        if (zE || objK == C0132m.a) {
            objK = new z(i2, i2, 0);
            rVar.e0(objK);
        }
        return (x) c.O(objArr, zVar, (E1.a) objK, rVar, 0, 4);
    }
}
