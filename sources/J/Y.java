package J;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends CancellationException {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f1887h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Y(String str, int i2) {
        super(str);
        this.f1887h = i2;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.f1887h) {
            case 0:
                setStackTrace(new StackTraceElement[0]);
                break;
            case 1:
                setStackTrace(new StackTraceElement[0]);
                break;
            case 2:
                setStackTrace(V.a.f3020c);
                break;
            case 3:
                setStackTrace(new StackTraceElement[0]);
                break;
            case 4:
                setStackTrace(new StackTraceElement[0]);
                break;
            default:
                setStackTrace(p037n0.q.f5715b);
                break;
        }
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y() {
        super("The coroutine scope left the composition");
        this.f1887h = 0;
    }
}
