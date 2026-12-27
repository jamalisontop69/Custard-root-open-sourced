package p055u0;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import p058v0.a;

/* JADX INFO: loaded from: classes.dex */
public final class W extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        Choreographer choreographer = Choreographer.getInstance();
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            throw new IllegalStateException("no Looper on this thread".toString());
        }
        Y y2 = new Y(choreographer, Handler.createAsync(looperMyLooper));
        return a.d(y2, y2.f7205s);
    }
}
