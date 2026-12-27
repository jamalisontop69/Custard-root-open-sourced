package p046r0;

import E1.e;
import F1.h;
import H1.a;

/* JADX INFO: renamed from: r0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0504b extends h implements e {
    public static final C0504b p = new C0504b(2, a.class, "max", "max(II)I", 1);

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return Integer.valueOf(Math.max(((Number) obj).intValue(), ((Number) obj2).intValue()));
    }
}
