package p046r0;

import E1.e;
import F1.h;
import H1.a;

/* JADX INFO: renamed from: r0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0503a extends h implements e {
    public static final C0503a p = new C0503a(2, a.class, "min", "min(II)I", 1);

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return Integer.valueOf(Math.min(((Number) obj).intValue(), ((Number) obj2).intValue()));
    }
}
