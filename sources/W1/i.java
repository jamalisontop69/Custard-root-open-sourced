package W1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 W1.i[], still in use, count: 1, list:
  (r0v1 W1.i[]) from 0x0034: CONSTRUCTOR (r0v1 W1.i[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: z1.a.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class i {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("eureka"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("panther"),
    f3218j("hollywood"),
    f3219k("seacliff");


    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f3217i = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ p071z1.a f3221m;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3222h;

    static {
        f3221m = new p071z1.a(new i[]{r0, r1, r2, r3});
    }

    public i(String str) {
        super(str, i);
        this.f3222h = str;
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f3220l.clone();
    }
}
