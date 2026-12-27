package androidx.compose.ui.draw;

import E1.c;
import V.o;
import p006c0.C0310l;
import p016g0.b;
import p046r0.K;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final o a(o oVar, c cVar) {
        return oVar.g(new DrawBehindElement(cVar));
    }

    public static final o b(o oVar, c cVar) {
        return oVar.g(new DrawWithCacheElement(cVar));
    }

    public static final o c(o oVar, c cVar) {
        return oVar.g(new DrawWithContentElement(cVar));
    }

    public static o d(float f2, int i2, V.c cVar, o oVar, C0310l c0310l, b bVar, K k2) {
        if ((i2 & 4) != 0) {
            cVar = V.b.f3025l;
        }
        V.c cVar2 = cVar;
        if ((i2 & 16) != 0) {
            f2 = 1.0f;
        }
        return oVar.g(new PainterElement(bVar, true, cVar2, k2, f2, c0310l));
    }
}
