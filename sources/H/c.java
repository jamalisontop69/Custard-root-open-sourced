package H;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f1355h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f1356i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f1357j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ c[] f1358k;

    static {
        c cVar = new c("Focused", 0);
        f1355h = cVar;
        c cVar2 = new c("UnfocusedEmpty", 1);
        f1356i = cVar2;
        c cVar3 = new c("UnfocusedNotEmpty", 2);
        f1357j = cVar3;
        f1358k = new c[]{cVar, cVar2, cVar3};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f1358k.clone();
    }
}
