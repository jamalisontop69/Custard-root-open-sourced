package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.lifecycle.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0289o {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC0289o f4279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EnumC0289o f4280i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final EnumC0289o f4281j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final EnumC0289o f4282k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final EnumC0289o f4283l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ EnumC0289o[] f4284m;

    static {
        EnumC0289o enumC0289o = new EnumC0289o("DESTROYED", 0);
        f4279h = enumC0289o;
        EnumC0289o enumC0289o2 = new EnumC0289o("INITIALIZED", 1);
        f4280i = enumC0289o2;
        EnumC0289o enumC0289o3 = new EnumC0289o("CREATED", 2);
        f4281j = enumC0289o3;
        EnumC0289o enumC0289o4 = new EnumC0289o("STARTED", 3);
        f4282k = enumC0289o4;
        EnumC0289o enumC0289o5 = new EnumC0289o("RESUMED", 4);
        f4283l = enumC0289o5;
        f4284m = new EnumC0289o[]{enumC0289o, enumC0289o2, enumC0289o3, enumC0289o4, enumC0289o5};
    }

    public static EnumC0289o valueOf(String str) {
        return (EnumC0289o) Enum.valueOf(EnumC0289o.class, str);
    }

    public static EnumC0289o[] values() {
        return (EnumC0289o[]) f4284m.clone();
    }
}
