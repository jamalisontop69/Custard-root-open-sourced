package O1;

import M1.InterfaceC0172f;
import R1.t;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final k a = new k(-1, null, null, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f2410b = R1.a.j("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f2411c = R1.a.j("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t f2412d = new t("BUFFERED", 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t f2413e = new t("SHOULD_BUFFER", 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t f2414f = new t("S_RESUMING_BY_RCV", 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final t f2415g = new t("RESUMING_BY_EB", 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final t f2416h = new t("POISONED", 0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final t f2417i = new t("DONE_RCV", 0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final t f2418j = new t("INTERRUPTED_SEND", 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final t f2419k = new t("INTERRUPTED_RCV", 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final t f2420l = new t("CHANNEL_CLOSED", 0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final t f2421m = new t("SUSPEND", 0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final t f2422n = new t("SUSPEND_NO_WAITER", 0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final t f2423o = new t("FAILED", 0);
    public static final t p = new t("NO_RECEIVE_RESULT", 0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final t f2424q = new t("CLOSE_HANDLER_CLOSED", 0);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final t f2425r = new t("CLOSE_HANDLER_INVOKED", 0);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final t f2426s = new t("NO_CLOSE_CAUSE", 0);

    public static final boolean a(InterfaceC0172f interfaceC0172f, Object obj, E1.c cVar) {
        t tVarH = interfaceC0172f.h(obj, cVar);
        if (tVarH == null) {
            return false;
        }
        interfaceC0172f.w(tVarH);
        return true;
    }
}
