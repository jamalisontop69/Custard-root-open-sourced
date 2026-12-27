package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.lifecycle.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0288n {
    private static final /* synthetic */ EnumC0288n[] $VALUES;
    public static final C0286l Companion;
    public static final EnumC0288n ON_ANY;
    public static final EnumC0288n ON_CREATE;
    public static final EnumC0288n ON_DESTROY;
    public static final EnumC0288n ON_PAUSE;
    public static final EnumC0288n ON_RESUME;
    public static final EnumC0288n ON_START;
    public static final EnumC0288n ON_STOP;

    static {
        EnumC0288n enumC0288n = new EnumC0288n("ON_CREATE", 0);
        ON_CREATE = enumC0288n;
        EnumC0288n enumC0288n2 = new EnumC0288n("ON_START", 1);
        ON_START = enumC0288n2;
        EnumC0288n enumC0288n3 = new EnumC0288n("ON_RESUME", 2);
        ON_RESUME = enumC0288n3;
        EnumC0288n enumC0288n4 = new EnumC0288n("ON_PAUSE", 3);
        ON_PAUSE = enumC0288n4;
        EnumC0288n enumC0288n5 = new EnumC0288n("ON_STOP", 4);
        ON_STOP = enumC0288n5;
        EnumC0288n enumC0288n6 = new EnumC0288n("ON_DESTROY", 5);
        ON_DESTROY = enumC0288n6;
        EnumC0288n enumC0288n7 = new EnumC0288n("ON_ANY", 6);
        ON_ANY = enumC0288n7;
        $VALUES = new EnumC0288n[]{enumC0288n, enumC0288n2, enumC0288n3, enumC0288n4, enumC0288n5, enumC0288n6, enumC0288n7};
        Companion = new C0286l();
    }

    public static EnumC0288n valueOf(String str) {
        return (EnumC0288n) Enum.valueOf(EnumC0288n.class, str);
    }

    public static EnumC0288n[] values() {
        return (EnumC0288n[]) $VALUES.clone();
    }

    public final EnumC0289o a() {
        switch (AbstractC0287m.a[ordinal()]) {
            case 1:
            case 2:
                return EnumC0289o.f4281j;
            case 3:
            case 4:
                return EnumC0289o.f4282k;
            case 5:
                return EnumC0289o.f4283l;
            case 6:
                return EnumC0289o.f4279h;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
