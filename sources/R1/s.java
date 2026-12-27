package R1;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {
    public static final /* synthetic */ int a = 0;

    static {
        Object objT;
        Object objT2;
        Exception exc = new Exception();
        String simpleName = K1.j.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            objT = p068y1.a.class.getCanonicalName();
        } catch (Throwable th) {
            objT = S0.h.t(th);
        }
        if (p050s1.i.a(objT) != null) {
            objT = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            objT2 = s.class.getCanonicalName();
        } catch (Throwable th2) {
            objT2 = S0.h.t(th2);
        }
        if (p050s1.i.a(objT2) != null) {
            objT2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}
