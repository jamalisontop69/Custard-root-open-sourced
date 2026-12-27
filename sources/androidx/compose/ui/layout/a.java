package androidx.compose.ui.layout;

import E1.c;
import E1.f;
import V.o;
import p046r0.C0520s;
import p046r0.G;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final Object a(G g2) {
        Object objN = g2.N();
        C0520s c0520s = objN instanceof C0520s ? (C0520s) objN : null;
        if (c0520s != null) {
            return c0520s.f6314u;
        }
        return null;
    }

    public static final o b(o oVar, f fVar) {
        return oVar.g(new LayoutElement(fVar));
    }

    public static final o c(o oVar, String str) {
        return oVar.g(new LayoutIdElement(str));
    }

    public static final o d(o oVar, c cVar) {
        return oVar.g(new OnGloballyPositionedElement(cVar));
    }

    public static final o e(o oVar, c cVar) {
        return oVar.g(new OnSizeChangedModifier(cVar));
    }
}
