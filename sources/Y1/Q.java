package Y1;

import java.util.List;
import p019h0.C0341f;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v1 Y1.Q[], still in use, count: 1, list:
  (r4v1 Y1.Q[]) from 0x0067: CONSTRUCTOR (r4v1 Y1.Q[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: z1.a.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(Unknown Source)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class Q {
    ROOT("Root", "Root", p031l0.c.B()),
    TWEAKS("Tweaks", "Tweaks", H1.a.F()),
    TERMINAL("Terminal", "Shell", p031l0.c.E()),
    SETTINGS("Settings", "Settings", H1.a.C()),
    ADB("ADB", "ADB", K1.j.G());


    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final P f3445k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final List f3446l;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ p071z1.a f3452s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3454i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0341f f3455j;

    static {
        Q q2 = ROOT;
        Q q4 = TWEAKS;
        Q q5 = TERMINAL;
        Q q6 = SETTINGS;
        Q q7 = ADB;
        f3452s = new p071z1.a(qArr);
        f3445k = new P();
        f3446l = p053t1.m.a0(q2, q4, q5, q6, q7);
    }

    public Q(String str, String str2, C0341f c0341f) {
        super(str, i);
        this.f3453h = str;
        this.f3454i = str2;
        this.f3455j = c0341f;
    }

    public static Q valueOf(String str) {
        return (Q) Enum.valueOf(Q.class, str);
    }

    public static Q[] values() {
        return (Q[]) f3451r.clone();
    }
}
