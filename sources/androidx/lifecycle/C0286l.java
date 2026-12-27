package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0286l {
    public static EnumC0288n a(EnumC0289o enumC0289o) {
        F1.j.e(enumC0289o, "state");
        int iOrdinal = enumC0289o.ordinal();
        if (iOrdinal == 1) {
            return EnumC0288n.ON_CREATE;
        }
        if (iOrdinal == 2) {
            return EnumC0288n.ON_START;
        }
        if (iOrdinal != 3) {
            return null;
        }
        return EnumC0288n.ON_RESUME;
    }
}
