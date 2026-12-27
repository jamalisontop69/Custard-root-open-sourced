package M1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: M1.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0191z {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC0191z f2285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EnumC0191z f2286i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final EnumC0191z f2287j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final EnumC0191z f2288k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ EnumC0191z[] f2289l;

    static {
        EnumC0191z enumC0191z = new EnumC0191z("DEFAULT", 0);
        f2285h = enumC0191z;
        EnumC0191z enumC0191z2 = new EnumC0191z("LAZY", 1);
        f2286i = enumC0191z2;
        EnumC0191z enumC0191z3 = new EnumC0191z("ATOMIC", 2);
        f2287j = enumC0191z3;
        EnumC0191z enumC0191z4 = new EnumC0191z("UNDISPATCHED", 3);
        f2288k = enumC0191z4;
        f2289l = new EnumC0191z[]{enumC0191z, enumC0191z2, enumC0191z3, enumC0191z4};
    }

    public static EnumC0191z valueOf(String str) {
        return (EnumC0191z) Enum.valueOf(EnumC0191z.class, str);
    }

    public static EnumC0191z[] values() {
        return (EnumC0191z[]) f2289l.clone();
    }
}
