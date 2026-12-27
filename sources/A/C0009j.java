package A;

import C.Y;
import android.os.CancellationSignal;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import p055u0.M0;
import p066y.T;

/* JADX INFO: renamed from: A.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0009j {
    public static final C0009j a = new C0009j();

    public final void a(T t2, Y y2, HandwritingGesture handwritingGesture, M0 m2, Executor executor, IntConsumer intConsumer, E1.c cVar) {
        int iJ = t2 != null ? w.a.j(t2, handwritingGesture, y2, m2, cVar) : 3;
        if (intConsumer == null) {
            return;
        }
        if (executor != null) {
            executor.execute(new RunnableC0008i(iJ, 0, intConsumer));
        } else {
            intConsumer.accept(iJ);
        }
    }

    public final boolean b(T t2, Y y2, PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        if (t2 != null) {
            return w.a.B(t2, previewableHandwritingGesture, y2, cancellationSignal);
        }
        return false;
    }
}
