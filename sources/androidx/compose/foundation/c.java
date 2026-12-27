package androidx.compose.foundation;

import V.l;
import V.n;
import V.o;
import p033m.E;
import p044q.j;
import p052t0.Q;
import p055u0.M;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    static {
        int i2 = M.f7126e;
        new Q() { // from class: androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1
            public final boolean equals(Object obj) {
                return this == obj;
            }

            public final int hashCode() {
                return System.identityHashCode(this);
            }

            @Override // p052t0.Q
            public final n j() {
                return new E();
            }

            @Override // p052t0.Q
            public final /* bridge */ /* synthetic */ void k(n nVar) {
            }
        };
    }

    public static final o a(o oVar, boolean z2, j jVar) {
        return oVar.g(z2 ? new FocusableElement(jVar) : l.f3043b);
    }
}
