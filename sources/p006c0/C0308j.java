package p006c0;

import android.graphics.PathMeasure;

/* JADX INFO: renamed from: c0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0308j {
    public final PathMeasure a;

    public C0308j(PathMeasure pathMeasure) {
        this.a = pathMeasure;
    }

    public final void a(float f2, float f3, G g2) {
        if (!(g2 instanceof C0307i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        this.a.getSegment(f2, f3, ((C0307i) g2).a, true);
    }
}
