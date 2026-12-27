package androidx.compose.foundation;

import A0.f;
import V.l;
import V.o;
import p006c0.N;
import p033m.C0417u;
import p033m.P;
import p033m.V;
import p044q.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final o a(o oVar, long j2, N n2) {
        return oVar.g(new BackgroundElement(j2, n2));
    }

    public static final o b(o oVar, j jVar, P p, boolean z2, String str, f fVar, E1.a aVar) {
        o oVarG;
        if (p instanceof V) {
            oVarG = new ClickableElement(jVar, (V) p, z2, str, fVar, aVar);
        } else if (p == null) {
            oVarG = new ClickableElement(jVar, null, z2, str, fVar, aVar);
        } else {
            l lVar = l.f3043b;
            oVarG = jVar != null ? d.a(lVar, jVar, p).g(new ClickableElement(jVar, null, z2, str, fVar, aVar)) : V.a.b(lVar, new b(p, z2, str, fVar, aVar));
        }
        return oVar.g(oVarG);
    }

    public static /* synthetic */ o c(o oVar, j jVar, P p, boolean z2, f fVar, E1.a aVar, int i2) {
        if ((i2 & 16) != 0) {
            fVar = null;
        }
        return b(oVar, jVar, p, z2, null, fVar, aVar);
    }

    public static o d(o oVar, boolean z2, String str, E1.a aVar, int i2) {
        if ((i2 & 1) != 0) {
            z2 = true;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return V.a.b(oVar, new C0417u(z2, str, null, aVar));
    }
}
