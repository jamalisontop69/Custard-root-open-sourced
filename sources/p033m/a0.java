package p033m;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a0 f5448h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a0 f5449i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ a0[] f5450j;

    static {
        a0 a0Var = new a0("Default", 0);
        f5448h = a0Var;
        a0 a0Var2 = new a0("UserInput", 1);
        f5449i = a0Var2;
        f5450j = new a0[]{a0Var, a0Var2, new a0("PreventUserInput", 2)};
    }

    public static a0 valueOf(String str) {
        return (a0) Enum.valueOf(a0.class, str);
    }

    public static a0[] values() {
        return (a0[]) f5450j.clone();
    }
}
