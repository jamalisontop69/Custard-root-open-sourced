package V1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 V1.z[], still in use, count: 1, list:
  (r0v1 V1.z[]) from 0x0050: CONSTRUCTOR (r0v1 V1.z[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: z1.a.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class z {
    LIBRARY("Library", "com.oculus.panelapp.library.LibraryActivity"),
    QUICK_CONTROLS("Quick controls", "com.oculus.panelapp.notifications.NotificationsActivity"),
    APP_MENU("App menu", "com.oculus.panelapp.appmenu.AppMenuActivity"),
    HOME_MENU("Home menu", "com.oculus.homeinworldmenu.HomeInWorldMenu", null),
    ASSISTANT("Assistant", "com.oculus.panelapp.assistant.AssistantActivity");


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ p071z1.a f3181q;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3182h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3183i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f3184j;

    static {
        f3181q = new p071z1.a(zVarArr);
    }

    public /* synthetic */ z(String str, String str2) {
        this(str, str2, "com.oculus.intent.category.2D");
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) p.clone();
    }

    public z(String str, String str2, String str3) {
        super(str, i);
        this.f3182h = str;
        this.f3183i = str2;
        this.f3184j = str3;
    }
}
