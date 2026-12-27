package p066y;

import I0.t;
import I0.z;
import V.a;
import V.l;
import V.o;
import p006c0.AbstractC0313o;
import p021i.j;
import p021i.q;
import p027k.C0360f;
import p030l.B;
import p030l.L;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {
    public static final float a;

    static {
        q qVar = j.a;
        q qVar2 = new q();
        L l2 = new L(Float.valueOf(1.0f), B.f5101b);
        l2.f5126c = 0;
        qVar2.i(0, l2);
        L l3 = new L(Float.valueOf(1.0f), B.f5101b);
        l3.f5126c = 0;
        qVar2.i(499, l3);
        L l4 = new L(Float.valueOf(0.0f), B.f5101b);
        l4.f5126c = 0;
        qVar2.i(500, l4);
        L l5 = new L(Float.valueOf(0.0f), B.f5101b);
        l5.f5126c = 0;
        qVar2.i(999, l5);
        a = 2;
    }

    public static final o a(T t2, z zVar, t tVar, AbstractC0313o abstractC0313o, boolean z2) {
        l lVar = l.f3043b;
        return z2 ? a.b(lVar, new C0360f(abstractC0313o, t2, zVar, tVar, 1)) : lVar;
    }
}
