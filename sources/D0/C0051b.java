package D0;

import android.graphics.RectF;
import android.text.Layout;
import android.text.SegmentFinder;

/* JADX INFO: renamed from: D0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0051b {
    public static final C0051b a = new C0051b();

    /* JADX WARN: Type inference failed for: r6v2, types: [D0.a] */
    public final int[] a(B b2, RectF rectF, int i2, final E1.e eVar) {
        SegmentFinder segmentFinderH;
        if (i2 == 1) {
            segmentFinderH = E0.b.a.a(new A.z(b2.f619f.getText(), 2, b2.j()));
        } else {
            A.t.l();
            segmentFinderH = A.t.h(A.t.g(b2.f619f.getText(), b2.a));
        }
        return b2.f619f.getRangeForRect(rectF, segmentFinderH, new Layout.TextInclusionStrategy() { // from class: D0.a
            @Override // android.text.Layout.TextInclusionStrategy
            public final boolean isSegmentInside(RectF rectF2, RectF rectF3) {
                return ((Boolean) eVar.i(rectF2, rectF3)).booleanValue();
            }
        });
    }
}
