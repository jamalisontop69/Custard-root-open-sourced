package V1;

import G.G0;
import p045r.P;

/* JADX INFO: renamed from: V1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0210b implements E1.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0210b f3103h = new C0210b();

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        J.r rVar = (J.r) obj2;
        int iIntValue = ((Number) obj3).intValue();
        F1.j.e((P) obj, "$this$TextButton");
        if ((iIntValue & 17) == 16 && rVar.A()) {
            rVar.P();
        } else {
            G0.b("close", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar, 6, 0, 131070);
        }
        return p050s1.m.a;
    }
}
