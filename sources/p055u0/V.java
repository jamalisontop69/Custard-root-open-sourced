package p055u0;

import E1.e;
import M1.InterfaceC0190y;
import S0.h;
import android.view.Choreographer;
import p050s1.m;
import p062w1.d;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class V extends i implements e {
    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((V) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new V(2, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        h.R(obj);
        return Choreographer.getInstance();
    }
}
