package p027k;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final x f5088h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final x f5089i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final x f5090j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ x[] f5091k;

    static {
        x xVar = new x("PreEnter", 0);
        f5088h = xVar;
        x xVar2 = new x("Visible", 1);
        f5089i = xVar2;
        x xVar3 = new x("PostExit", 2);
        f5090j = xVar3;
        f5091k = new x[]{xVar, xVar2, xVar3};
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) f5091k.clone();
    }
}
