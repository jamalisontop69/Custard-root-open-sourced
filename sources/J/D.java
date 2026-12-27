package J;

import M1.InterfaceC0190y;
import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final class D extends p068y1.i implements E1.e {
    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((D) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new D(2, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        S0.h.R(obj);
        return Choreographer.getInstance();
    }
}
