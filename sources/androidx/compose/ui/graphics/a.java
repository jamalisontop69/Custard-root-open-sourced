package androidx.compose.ui.graphics;

import E1.c;
import V.o;
import p006c0.I;
import p006c0.N;
import p006c0.S;
import p006c0.z;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final o a(o oVar, c cVar) {
        return oVar.g(new BlockGraphicsLayerElement(cVar));
    }

    public static o b(o oVar, float f2, float f3, N n2, boolean z2, int i2) {
        float f4 = (i2 & 4) != 0 ? 1.0f : f2;
        float f5 = (i2 & 32) != 0 ? 0.0f : f3;
        long j2 = S.f4429b;
        N n3 = (i2 & 2048) != 0 ? I.a : n2;
        boolean z3 = (i2 & 4096) != 0 ? false : z2;
        long j3 = z.a;
        return oVar.g(new GraphicsLayerElement(1.0f, 1.0f, f4, 0.0f, 0.0f, f5, 0.0f, 0.0f, 0.0f, 8.0f, j2, n3, z3, j3, j3, 0));
    }
}
