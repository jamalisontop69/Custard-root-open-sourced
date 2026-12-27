package p000a0;

import M1.C0183q;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final s f3966h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final s f3967i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final s f3968j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ s[] f3969k;

    static {
        s sVar = new s("Active", 0);
        f3966h = sVar;
        s sVar2 = new s("ActiveParent", 1);
        f3967i = sVar2;
        s sVar3 = new s("Captured", 2);
        s sVar4 = new s("Inactive", 3);
        f3968j = sVar4;
        f3969k = new s[]{sVar, sVar2, sVar3, sVar4};
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f3969k.clone();
    }

    public final boolean a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return true;
            }
            if (iOrdinal != 3) {
                throw new C0183q();
            }
        }
        return false;
    }
}
