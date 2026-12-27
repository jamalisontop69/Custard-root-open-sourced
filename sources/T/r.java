package T;

import J.C0114d;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    public static final Object a = new Object();

    public static final void a(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException("index (" + i2 + ") is out of bound of [0, " + i3 + ')');
        }
    }

    public static final int b(int[] iArr, int i2) {
        int length = iArr.length - 1;
        int i3 = 0;
        while (i3 <= length) {
            int i4 = (i3 + length) >>> 1;
            int i5 = iArr[i4];
            if (i2 > i5) {
                i3 = i4 + 1;
            } else {
                if (i2 >= i5) {
                    return i4;
                }
                length = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static g c() {
        return (g) n.a.c();
    }

    public static g d(g gVar) {
        if (gVar instanceof A) {
            A a2 = (A) gVar;
            if (a2.f2844t == C0114d.A()) {
                a2.f2842r = null;
                return gVar;
            }
        }
        if (gVar instanceof B) {
            B b2 = (B) gVar;
            if (b2.f2849i == C0114d.A()) {
                b2.f2848h = null;
                return gVar;
            }
        }
        g gVarH = n.h(gVar, null, false);
        gVarH.j();
        return gVarH;
    }

    public static Object e(E1.c cVar, E1.a aVar) {
        g a2;
        if (cVar == null) {
            return aVar.b();
        }
        g gVar = (g) n.a.c();
        if (gVar instanceof A) {
            A a3 = (A) gVar;
            if (a3.f2844t == C0114d.A()) {
                E1.c cVar2 = a3.f2842r;
                E1.c cVar3 = a3.f2843s;
                try {
                    ((A) gVar).f2842r = n.l(cVar, cVar2, true);
                    ((A) gVar).f2843s = n.b(null, cVar3);
                    return aVar.b();
                } finally {
                    a3.f2842r = cVar2;
                    a3.f2843s = cVar3;
                }
            }
        }
        if (gVar == null || (gVar instanceof c)) {
            a2 = new A(gVar instanceof c ? (c) gVar : null, cVar, null, true, false);
        } else {
            if (cVar == null) {
                return aVar.b();
            }
            a2 = gVar.t(cVar);
        }
        try {
            g gVarJ = a2.j();
            try {
                Object objB = aVar.b();
                g.p(gVarJ);
                a2.c();
                return objB;
            } catch (Throwable th) {
                g.p(gVarJ);
                throw th;
            }
        } catch (Throwable th2) {
            a2.c();
            throw th2;
        }
    }

    public static void f(g gVar, g gVar2, E1.c cVar) {
        if (gVar != gVar2) {
            gVar2.getClass();
            g.p(gVar);
            gVar2.c();
        } else if (gVar instanceof A) {
            ((A) gVar).f2842r = cVar;
        } else if (gVar instanceof B) {
            ((B) gVar).f2848h = cVar;
        } else {
            throw new IllegalStateException(("Non-transparent snapshot was reused: " + gVar).toString());
        }
    }

    public static final void g() {
        throw new UnsupportedOperationException();
    }
}
