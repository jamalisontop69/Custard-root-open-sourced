package p055u0;

import android.graphics.Matrix;
import android.graphics.RenderNode;

/* JADX INFO: loaded from: classes.dex */
public final class C0 {
    public final RenderNode a = new RenderNode("Compose");

    public final void a(Matrix matrix) {
        this.a.getMatrix(matrix);
    }

    public final boolean b() {
        return this.a.setHasOverlappingRendering(true);
    }
}
