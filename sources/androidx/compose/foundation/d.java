package androidx.compose.foundation;

import C.I;
import J.X0;
import V.o;
import p033m.P;
import p033m.S;
import p033m.V;
import p044q.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final X0 a = new X0(S.f5420j);

    public static final o a(o oVar, j jVar, P p) {
        if (p == null) {
            return oVar;
        }
        return p instanceof V ? oVar.g(new IndicationModifierElement(jVar, (V) p)) : V.a.b(oVar, new I(p, 2, jVar));
    }
}
