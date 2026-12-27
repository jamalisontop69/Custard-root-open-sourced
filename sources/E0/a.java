package E0;

import android.text.SegmentFinder;

/* JADX INFO: loaded from: classes.dex */
public final class a extends SegmentFinder {
    public final /* synthetic */ c a;

    public a(c cVar) {
        this.a = cVar;
    }

    public final int nextEndBoundary(int i2) {
        return this.a.i(i2);
    }

    public final int nextStartBoundary(int i2) {
        return this.a.l(i2);
    }

    public final int previousEndBoundary(int i2) {
        return this.a.m(i2);
    }

    public final int previousStartBoundary(int i2) {
        return this.a.h(i2);
    }
}
