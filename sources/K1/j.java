package K1;

import A.z;
import C.A;
import C.B;
import C.C0012a;
import C.C0015d;
import C.C0016e;
import C.C0017f;
import C.C0018g;
import C.C0021j;
import C.C0023l;
import C.C0024m;
import C.C0029s;
import C.C0033w;
import C.C0034x;
import C.F;
import C.InterfaceC0025n;
import C.Q;
import C.S;
import C0.E;
import C0.J;
import C0.K;
import C0.r;
import C0.u;
import C0.v;
import F1.x;
import G.C0063b;
import J.C0114d;
import J.C0132m;
import J.C0152w0;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import J.L0;
import J.V0;
import M1.C0183q;
import N0.p;
import S.o;
import S0.C;
import android.content.Context;
import android.graphics.Bitmap;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CancellationException;
import p006c0.C0304f;
import p006c0.C0316s;
import p006c0.I;
import p006c0.InterfaceC0315q;
import p006c0.M;
import p006c0.P;
import p019h0.C0340e;
import p019h0.C0341f;
import p019h0.G;
import p037n0.q;
import p037n0.s;
import p045r.AbstractC0480c;
import p052t0.AbstractC0534f;
import p052t0.AbstractC0541m;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.D;
import p052t0.InterfaceC0538j;
import p052t0.m0;
import p055u0.AbstractC0596i0;
import p055u0.M0;
import p066y.b0;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static C0341f a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static C0341f f2144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C0341f f2145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static C0341f f2146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C0341f f2147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static C0341f f2148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static C0341f f2149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static C0341f f2150h;

    public static final int A(List list, float f2) {
        byte b2;
        if (f2 <= 0.0f) {
            return 0;
        }
        if (f2 >= ((r) p053t1.l.p0(list)).f580g) {
            return p053t1.m.Z(list);
        }
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            r rVar = (r) list.get(i3);
            if (rVar.f579f > f2) {
                b2 = 1;
            } else {
                b2 = rVar.f580g <= f2 ? (byte) -1 : (byte) 0;
            }
            if (b2 < 0) {
                i2 = i3 + 1;
            } else {
                if (b2 <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final void B(ArrayList arrayList, long j2, E1.c cVar) {
        int size = arrayList.size();
        for (int iY = y(arrayList, J.e(j2)); iY < size; iY++) {
            r rVar = (r) arrayList.get(iY);
            if (rVar.f575b >= J.d(j2)) {
                return;
            }
            if (rVar.f575b != rVar.f576c) {
                cVar.k(rVar);
            }
        }
    }

    public static final C0341f C() {
        C0341f c0341f = f2144b;
        if (c0341f != null) {
            return c0341f;
        }
        C0340e c0340e = new C0340e("Rounded.CheckCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i2 = G.a;
        P p = new P(C0316s.f4444b);
        V0 v2 = new V0(1);
        v2.h(12.0f, 2.0f);
        v2.b(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        v2.j(4.48f, 10.0f, 10.0f, 10.0f);
        v2.j(10.0f, -4.48f, 10.0f, -10.0f);
        v2.i(17.52f, 2.0f, 12.0f, 2.0f);
        v2.a();
        v2.h(9.29f, 16.29f);
        v2.f(5.7f, 12.7f);
        v2.c(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        v2.c(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        v2.f(10.0f, 14.17f);
        v2.g(6.88f, -6.88f);
        v2.c(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        v2.c(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        v2.g(-7.59f, 7.59f);
        v2.c(-0.38f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        v2.a();
        C0340e.a(c0340e, v2.f1883h, p);
        C0341f c0341fB = c0340e.b();
        f2144b = c0341fB;
        return c0341fB;
    }

    public static final C0341f D() {
        C0341f c0341f = f2145c;
        if (c0341f != null) {
            return c0341f;
        }
        C0340e c0340e = new C0340e("Rounded.ErrorOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i2 = G.a;
        P p = new P(C0316s.f4444b);
        V0 v2 = new V0(1);
        v2.h(12.0f, 7.0f);
        v2.c(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        v2.l(4.0f);
        v2.c(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        v2.j(-1.0f, -0.45f, -1.0f, -1.0f);
        v2.f(11.0f, 8.0f);
        v2.c(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        v2.a();
        v2.h(11.99f, 2.0f);
        v2.b(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        v2.j(4.47f, 10.0f, 9.99f, 10.0f);
        v2.b(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        v2.i(17.52f, 2.0f, 11.99f, 2.0f);
        v2.a();
        v2.h(12.0f, 20.0f);
        v2.c(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        v2.j(3.58f, -8.0f, 8.0f, -8.0f);
        v2.j(8.0f, 3.58f, 8.0f, 8.0f);
        v2.j(-3.58f, 8.0f, -8.0f, 8.0f);
        v2.a();
        v2.h(13.0f, 17.0f);
        v2.e(-2.0f);
        v2.l(-2.0f);
        v2.e(2.0f);
        v2.l(2.0f);
        v2.a();
        C0340e.a(c0340e, v2.f1883h, p);
        C0341f c0341fB = c0340e.b();
        f2145c = c0341fB;
        return c0341fB;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006c A[LOOP:0: B:4:0x000d->B:37:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x006f A[EDGE_INSN: B:42:0x006f->B:38:0x006f BREAK  A[LOOP:0: B:4:0x000d->B:37:0x006c], SYNTHETIC] */
    public static final m0 E(D d2) {
        V.n nVar = (V.n) d2.D.f2000f;
        Object obj = null;
        if ((nVar.f3047k & 8) != 0) {
            loop0: while (nVar != null) {
                if ((nVar.f3046j & 8) == 0) {
                    if ((nVar.f3047k & 8) != 0) {
                        break;
                        break;
                    }
                    nVar = nVar.f3049m;
                } else {
                    V.n nVarF = nVar;
                    L.d dVar = null;
                    while (nVarF != null) {
                        if (nVarF instanceof m0) {
                            if (((m0) nVarF).A()) {
                                obj = nVarF;
                                break loop0;
                            }
                        } else if ((nVarF.f3046j & 8) != 0 && (nVarF instanceof AbstractC0541m)) {
                            int i2 = 0;
                            for (V.n nVar2 = ((AbstractC0541m) nVarF).f6854v; nVar2 != null; nVar2 = nVar2.f3049m) {
                                if ((nVar2.f3046j & 8) != 0) {
                                    i2++;
                                    if (i2 == 1) {
                                        nVarF = nVar2;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new L.d(new V.n[16]);
                                        }
                                        if (nVarF != null) {
                                            dVar.b(nVarF);
                                            nVarF = null;
                                        }
                                        dVar.b(nVar2);
                                    }
                                }
                            }
                            if (i2 == 1) {
                            }
                        }
                        nVarF = AbstractC0534f.f(dVar);
                    }
                    if ((nVar.f3047k & 8) != 0) {
                        break;
                    }
                    nVar = nVar.f3049m;
                }
            }
        }
        return (m0) obj;
    }

    public static final C0341f F() {
        C0341f c0341f = f2148f;
        if (c0341f != null) {
            return c0341f;
        }
        C0340e c0340e = new C0340e("Rounded.Refresh", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i2 = G.a;
        P p = new P(C0316s.f4444b);
        V0 v2 = new V0(1);
        v2.h(17.65f, 6.35f);
        v2.c(-1.63f, -1.63f, -3.94f, -2.57f, -6.48f, -2.31f);
        v2.c(-3.67f, 0.37f, -6.69f, 3.35f, -7.1f, 7.02f);
        v2.b(3.52f, 15.91f, 7.27f, 20.0f, 12.0f, 20.0f);
        v2.c(3.19f, 0.0f, 5.93f, -1.87f, 7.21f, -4.56f);
        v2.c(0.32f, -0.67f, -0.16f, -1.44f, -0.9f, -1.44f);
        v2.c(-0.37f, 0.0f, -0.72f, 0.2f, -0.88f, 0.53f);
        v2.c(-1.13f, 2.43f, -3.84f, 3.97f, -6.8f, 3.31f);
        v2.c(-2.22f, -0.49f, -4.01f, -2.3f, -4.48f, -4.52f);
        v2.b(5.31f, 9.44f, 8.26f, 6.0f, 12.0f, 6.0f);
        v2.c(1.66f, 0.0f, 3.14f, 0.69f, 4.22f, 1.78f);
        v2.g(-1.51f, 1.51f);
        v2.c(-0.63f, 0.63f, -0.19f, 1.71f, 0.7f, 1.71f);
        v2.d(19.0f);
        v2.c(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        v2.k(6.41f);
        v2.c(0.0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f);
        v2.g(-0.64f, 0.65f);
        v2.a();
        C0340e.a(c0340e, v2.f1883h, p);
        C0341f c0341fB = c0340e.b();
        f2148f = c0341fB;
        return c0341fB;
    }

    public static final C0341f G() {
        C0341f c0341f = f2150h;
        if (c0341f != null) {
            return c0341f;
        }
        C0340e c0340e = new C0340e("Rounded.Wifi", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i2 = G.a;
        P p = new P(C0316s.f4444b);
        V0 v2 = new V0(1);
        v2.h(2.06f, 10.06f);
        v2.c(0.51f, 0.51f, 1.32f, 0.56f, 1.87f, 0.1f);
        v2.c(4.67f, -3.84f, 11.45f, -3.84f, 16.13f, -0.01f);
        v2.c(0.56f, 0.46f, 1.38f, 0.42f, 1.89f, -0.09f);
        v2.c(0.59f, -0.59f, 0.55f, -1.57f, -0.1f, -2.1f);
        v2.c(-5.71f, -4.67f, -13.97f, -4.67f, -19.69f, 0.0f);
        v2.c(-0.65f, 0.52f, -0.7f, 1.5f, -0.1f, 2.1f);
        v2.a();
        v2.h(9.82f, 17.82f);
        v2.g(1.47f, 1.47f);
        v2.c(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        v2.g(1.47f, -1.47f);
        v2.c(0.47f, -0.47f, 0.37f, -1.28f, -0.23f, -1.59f);
        v2.c(-1.22f, -0.63f, -2.68f, -0.63f, -3.91f, 0.0f);
        v2.c(-0.57f, 0.31f, -0.68f, 1.12f, -0.21f, 1.59f);
        v2.a();
        v2.h(6.09f, 14.09f);
        v2.c(0.49f, 0.49f, 1.26f, 0.54f, 1.83f, 0.13f);
        v2.c(2.44f, -1.73f, 5.72f, -1.73f, 8.16f, 0.0f);
        v2.c(0.57f, 0.4f, 1.34f, 0.36f, 1.83f, -0.13f);
        v2.g(0.01f, -0.01f);
        v2.c(0.6f, -0.6f, 0.56f, -1.62f, -0.13f, -2.11f);
        v2.c(-3.44f, -2.49f, -8.13f, -2.49f, -11.58f, 0.0f);
        v2.c(-0.69f, 0.5f, -0.73f, 1.51f, -0.12f, 2.12f);
        v2.a();
        C0340e.a(c0340e, v2.f1883h, p);
        C0341f c0341fB = c0340e.b();
        f2150h = c0341fB;
        return c0341fB;
    }

    public static final int H(int i2, int i3) {
        return (i2 >> i3) & 31;
    }

    public static final boolean I(p037n0.i iVar) {
        List list = iVar.a;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!q.e(((s) list.get(i2)).f5723i, 2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean J(char c2) {
        return Character.isWhitespace(c2) || Character.isSpaceChar(c2);
    }

    public static h K(E1.e eVar) {
        F1.j.e(eVar, "block");
        h hVar = new h();
        hVar.f2143j = p056u1.c.d(eVar, hVar, hVar);
        return hVar;
    }

    public static final z L(E1.e eVar, E1.c cVar) {
        C0063b c0063b = new C0063b(eVar, 2);
        x.d(1, cVar);
        z zVar = o.a;
        return new z(c0063b, 8, cVar);
    }

    public static final long M(float f2, long j2) {
        return (Float.isNaN(f2) || f2 >= 1.0f) ? j2 : C0316s.b(C0316s.d(j2) * f2, j2);
    }

    public static final void N(L0 l2, InterfaceC0116e interfaceC0116e, int i2) {
        while (true) {
            int i3 = l2.f1844v;
            if (i2 > i3 && i2 < l2.f1843u) {
                return;
            }
            if (i3 == 0 && i2 == 0) {
                return;
            }
            l2.G();
            if (C0114d.m(l2.f1825b, l2.p(l2.f1844v))) {
                interfaceC0116e.b();
            }
            l2.i();
        }
    }

    public static byte[] O(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i2 = (int) length;
            byte[] bArrCopyOf = new byte[i2];
            int i3 = i2;
            int i4 = 0;
            while (i3 > 0) {
                int i5 = fileInputStream.read(bArrCopyOf, i4, i3);
                if (i5 < 0) {
                    break;
                }
                i3 -= i5;
                i4 += i5;
            }
            if (i3 > 0) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i4);
                F1.j.d(bArrCopyOf, "copyOf(...)");
            } else {
                int i6 = fileInputStream.read();
                if (i6 != -1) {
                    C1.a aVar = new C1.a(8193);
                    aVar.write(i6);
                    p031l0.c.o(fileInputStream, aVar);
                    int size = aVar.size() + i2;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] bArrA = aVar.a();
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, size);
                    F1.j.d(bArrCopyOf, "copyOf(...)");
                    System.arraycopy(bArrA, 0, bArrCopyOf, i2, aVar.size());
                }
            }
            H1.a.n(fileInputStream, null);
            return bArrCopyOf;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                H1.a.n(fileInputStream, th);
                throw th2;
            }
        }
    }

    public static String P(File file) throws IOException {
        Charset charset = L1.a.a;
        F1.j.e(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strN = p031l0.c.N(inputStreamReader);
            H1.a.n(inputStreamReader, null);
            return strN;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                H1.a.n(inputStreamReader, th);
                throw th2;
            }
        }
    }

    public static final K Q(K k2, O0.k kVar) {
        int i2;
        C0.D d2 = k2.a;
        N0.m mVar = E.f504d;
        N0.m mVar2 = d2.a;
        if (mVar2.equals(N0.l.a)) {
            mVar2 = E.f504d;
        }
        N0.m mVar3 = mVar2;
        long j2 = d2.f488b;
        if (p031l0.c.J(j2)) {
            j2 = E.a;
        }
        long j3 = j2;
        H0.l lVar = d2.f489c;
        if (lVar == null) {
            lVar = H0.l.f1434j;
        }
        H0.l lVar2 = lVar;
        H0.j jVar = d2.f490d;
        H0.j jVar2 = new H0.j(jVar != null ? jVar.a : 0);
        H0.k kVar2 = d2.f491e;
        H0.k kVar3 = new H0.k(kVar2 != null ? kVar2.a : 1);
        H0.r rVar = d2.f492f;
        if (rVar == null) {
            rVar = H0.r.a;
        }
        H0.r rVar2 = rVar;
        String str = d2.f493g;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        long j4 = d2.f494h;
        if (p031l0.c.J(j4)) {
            j4 = E.f502b;
        }
        N0.a aVar = d2.f495i;
        N0.a aVar2 = new N0.a(aVar != null ? aVar.a : 0.0f);
        N0.n nVar = d2.f496j;
        if (nVar == null) {
            nVar = N0.n.f2332c;
        }
        N0.n nVar2 = nVar;
        J0.b bVarE = d2.f497k;
        if (bVarE == null) {
            J0.b bVar = J0.b.f2046j;
            bVarE = J0.c.a.e();
        }
        J0.b bVar2 = bVarE;
        long j5 = d2.f498l;
        if (j5 == 16) {
            j5 = E.f503c;
        }
        long j6 = j5;
        N0.j jVar3 = d2.f499m;
        if (jVar3 == null) {
            jVar3 = N0.j.f2329b;
        }
        N0.j jVar4 = jVar3;
        M m2 = d2.f500n;
        if (m2 == null) {
            m2 = M.f4411d;
        }
        M m3 = m2;
        p010e0.e eVar = d2.p;
        if (eVar == null) {
            eVar = p010e0.g.a;
        }
        C0.D d3 = new C0.D(mVar3, j3, lVar2, jVar2, kVar3, rVar2, str2, j4, aVar2, nVar2, bVar2, j6, jVar4, m3, d2.f501o, eVar);
        int i3 = v.f591b;
        u uVar = k2.f526b;
        int i4 = 5;
        int i5 = N0.i.a(uVar.a, Integer.MIN_VALUE) ? 5 : uVar.a;
        int i6 = uVar.f583b;
        if (N0.k.a(i6, 3)) {
            int iOrdinal = kVar.ordinal();
            if (iOrdinal == 0) {
                i4 = 4;
                i2 = 1;
            } else {
                if (iOrdinal != 1) {
                    throw new C0183q();
                }
                i2 = 1;
            }
        } else if (N0.k.a(i6, Integer.MIN_VALUE)) {
            int iOrdinal2 = kVar.ordinal();
            if (iOrdinal2 != 0) {
                i2 = 1;
                if (iOrdinal2 != 1) {
                    throw new C0183q();
                }
                i4 = 2;
            } else {
                i2 = 1;
                i4 = 1;
            }
        } else {
            i2 = 1;
            i4 = i6;
        }
        long j7 = uVar.f584c;
        if (p031l0.c.J(j7)) {
            j7 = v.a;
        }
        N0.o oVar = uVar.f585d;
        if (oVar == null) {
            oVar = N0.o.f2334c;
        }
        int i7 = uVar.f588g;
        if (i7 == 0) {
            i7 = N0.e.f2321b;
        }
        int i8 = uVar.f589h;
        if (N0.d.a(i8, Integer.MIN_VALUE)) {
            i8 = i2;
        }
        p pVar = uVar.f590i;
        if (pVar == null) {
            pVar = p.f2336c;
        }
        return new K(d3, new u(i5, i4, j7, oVar, uVar.f586e, uVar.f587f, i7, i8, pVar), k2.f527c);
    }

    public static I1.b R(I1.d dVar) {
        F1.j.e(dVar, "<this>");
        return new I1.b(dVar.f1720h, dVar.f1721i, dVar.f1722j > 0 ? 2 : -2);
    }

    public static final long S(long j2) {
        return S1.b.y((int) (j2 >> 32), (int) (j2 & 4294967295L));
    }

    public static I1.d T(int i2, int i3) {
        if (i3 > Integer.MIN_VALUE) {
            return new I1.d(i2, i3 - 1, 1);
        }
        I1.d dVar = I1.d.f1727k;
        return I1.d.f1727k;
    }

    public static final long U(long j2, long j3) {
        int iC;
        int iE = J.e(j2);
        int iD = J.d(j2);
        if (J.e(j3) >= J.d(j2) || J.e(j2) >= J.d(j3)) {
            if (iD > J.e(j3)) {
                iE -= J.c(j3);
                iC = J.c(j3);
                iD -= iC;
            }
        } else if (J.e(j3) > J.e(j2) || J.d(j2) > J.d(j3)) {
            if (J.e(j2) > J.e(j3) || J.d(j3) > J.d(j2)) {
                int iE2 = J.e(j3);
                if (iE >= J.d(j3) || iE2 > iE) {
                    iD = J.e(j3);
                } else {
                    iE = J.e(j3);
                    iC = J.c(j3);
                }
            } else {
                iC = J.c(j3);
            }
            iD -= iC;
        } else {
            iE = J.e(j3);
            iD = iE;
        }
        return H1.a.c(iE, iD);
    }

    public static void V(File file, String str) throws IOException {
        Charset charset = L1.a.a;
        F1.j.e(str, "text");
        F1.j.e(charset, "charset");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            W(fileOutputStream, str, charset);
            H1.a.n(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                H1.a.n(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static final void W(FileOutputStream fileOutputStream, String str, Charset charset) throws IOException {
        F1.j.e(str, "text");
        if (str.length() < 16384) {
            byte[] bytes = str.getBytes(charset);
            F1.j.d(bytes, "getBytes(...)");
            fileOutputStream.write(bytes);
            return;
        }
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetEncoder charsetEncoderOnUnmappableCharacter = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        CharBuffer charBufferAllocate = CharBuffer.allocate(8192);
        F1.j.b(charsetEncoderOnUnmappableCharacter);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8192 * ((int) Math.ceil(charsetEncoderOnUnmappableCharacter.maxBytesPerChar())));
        F1.j.d(byteBufferAllocate, "allocate(...)");
        int i2 = 0;
        int i3 = 0;
        while (i2 < str.length()) {
            int iMin = Math.min(8192 - i3, str.length() - i2);
            int i4 = i2 + iMin;
            char[] cArrArray = charBufferAllocate.array();
            F1.j.d(cArrArray, "array(...)");
            str.getChars(i2, i4, cArrArray, i3);
            charBufferAllocate.limit(iMin + i3);
            i3 = 1;
            if (!charsetEncoderOnUnmappableCharacter.encode(charBufferAllocate, byteBufferAllocate, i4 == str.length()).isUnderflow()) {
                throw new IllegalStateException("Check failed.".toString());
            }
            fileOutputStream.write(byteBufferAllocate.array(), 0, byteBufferAllocate.position());
            if (charBufferAllocate.position() != charBufferAllocate.limit()) {
                charBufferAllocate.put(0, charBufferAllocate.get());
            } else {
                i3 = 0;
            }
            charBufferAllocate.clear();
            byteBufferAllocate.clear();
            i2 = i4;
        }
    }

    public static final O0.d a(Context context) {
        float f2 = context.getResources().getConfiguration().fontScale;
        float f3 = context.getResources().getDisplayMetrics().density;
        P0.a aVarA = P0.b.a(f2);
        if (aVarA == null) {
            aVarA = new O0.l(f2);
        }
        return new O0.d(f3, f2, aVarA);
    }

    public static final long b(float f2, float f3) {
        return (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public static final void c(InterfaceC0025n interfaceC0025n, V.c cVar, R.a aVar, J.r rVar, int i2) {
        int i3;
        rVar.W(476043083);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? rVar.g(interfaceC0025n) : rVar.i(interfaceC0025n) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.g(cVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.i(aVar) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && rVar.A()) {
            rVar.P();
        } else {
            boolean z2 = false;
            boolean z3 = (i3 & 112) == 32;
            if ((i3 & 14) == 4 || ((i3 & 8) != 0 && rVar.g(interfaceC0025n))) {
                z2 = true;
            }
            boolean z4 = z3 | z2;
            Object objK = rVar.K();
            if (z4 || objK == C0132m.a) {
                objK = new C0024m(cVar, interfaceC0025n);
                rVar.e0(objK);
            }
            S0.o.a((C0024m) objK, null, new C(false, true, true, 1, true, false), aVar, rVar, ((i3 << 3) & 7168) | 384, 2);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0012a(interfaceC0025n, cVar, aVar, i2, 0);
        }
    }

    public static final long d(int i2, int i3) {
        return (((long) i3) & 4294967295L) | (((long) i2) << 32);
    }

    public static final void e(InterfaceC0025n interfaceC0025n, boolean z2, N0.h hVar, boolean z3, long j2, V.o oVar, J.r rVar, int i2) {
        int i3;
        int i4;
        long j3;
        boolean z4;
        long j4;
        rVar.W(-843755800);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? rVar.g(interfaceC0025n) : rVar.i(interfaceC0025n) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.h(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.g(hVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar.h(z3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= rVar.g(oVar) ? 131072 : 65536;
        }
        if ((74899 & i3) == 74898 && rVar.A()) {
            rVar.P();
            j4 = j2;
        } else {
            rVar.R();
            if ((i2 & 1) == 0 || rVar.z()) {
                i4 = i3 & (-57345);
                j3 = 9205357640488583168L;
            } else {
                rVar.P();
                i4 = i3 & (-57345);
                j3 = j2;
            }
            rVar.s();
            N0.h hVar2 = N0.h.f2327i;
            N0.h hVar3 = N0.h.f2326h;
            if (z2) {
                float f2 = F.a;
                z4 = (hVar == hVar3 && !z3) || (hVar == hVar2 && z3);
            } else {
                float f3 = F.a;
                z4 = !((hVar == hVar3 && !z3) || (hVar == hVar2 && z3));
            }
            V.d dVar = z4 ? V.a.f3019b : V.a.a;
            int i5 = i4 & 14;
            boolean zH = ((i4 & 112) == 32) | (i5 == 4 || ((i4 & 8) != 0 && rVar.i(interfaceC0025n))) | rVar.h(z4);
            Object objK = rVar.K();
            if (zH || objK == C0132m.a) {
                objK = new C0017f(interfaceC0025n, z2, z4);
                rVar.e0(objK);
            }
            c(interfaceC0025n, dVar, R.f.b(280174801, new C0015d((M0) rVar.l(AbstractC0596i0.f7274q), j3, z4, A0.j.a(oVar, false, (E1.c) objK), interfaceC0025n), rVar), rVar, i5 | 384);
            j4 = j3;
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0016e(interfaceC0025n, z2, hVar, z3, j4, oVar, i2);
        }
    }

    public static final void f(V.o oVar, E1.a aVar, boolean z2, J.r rVar, int i2) {
        int i3;
        rVar.W(2111672474);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.i(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.h(z2) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && rVar.A()) {
            rVar.P();
        } else {
            AbstractC0480c.b(rVar, V.a.b(androidx.compose.foundation.layout.d.h(oVar, F.a, F.f277b), new C0021j(aVar, z2)));
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0018g(oVar, aVar, z2, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0063 A[LOOP:0: B:4:0x000d->B:35:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0066 A[EDGE_INSN: B:40:0x0066->B:36:0x0066 BREAK  A[LOOP:0: B:4:0x000d->B:35:0x0063], SYNTHETIC] */
    public static final A0.m g(D d2, boolean z2) {
        V.n nVar = (V.n) d2.D.f2000f;
        Object obj = null;
        if ((nVar.f3047k & 8) != 0) {
            loop0: while (nVar != null) {
                if ((nVar.f3046j & 8) == 0) {
                    if ((nVar.f3047k & 8) != 0) {
                        break;
                        break;
                    }
                    nVar = nVar.f3049m;
                } else {
                    V.n nVarF = nVar;
                    L.d dVar = null;
                    while (nVarF != null) {
                        if (nVarF instanceof m0) {
                            obj = nVarF;
                            break loop0;
                        }
                        if ((nVarF.f3046j & 8) != 0 && (nVarF instanceof AbstractC0541m)) {
                            int i2 = 0;
                            for (V.n nVar2 = ((AbstractC0541m) nVarF).f6854v; nVar2 != null; nVar2 = nVar2.f3049m) {
                                if ((nVar2.f3046j & 8) != 0) {
                                    i2++;
                                    if (i2 == 1) {
                                        nVarF = nVar2;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new L.d(new V.n[16]);
                                        }
                                        if (nVarF != null) {
                                            dVar.b(nVarF);
                                            nVarF = null;
                                        }
                                        dVar.b(nVar2);
                                    }
                                }
                            }
                            if (i2 == 1) {
                            }
                        }
                        nVarF = AbstractC0534f.f(dVar);
                    }
                    if ((nVar.f3047k & 8) != 0) {
                        break;
                    }
                    nVar = nVar.f3049m;
                }
            }
        }
        F1.j.b(obj);
        V.n nVar3 = ((V.n) ((m0) obj)).f3044h;
        A0.i iVarP = d2.p();
        F1.j.b(iVarP);
        return new A0.m(nVar3, z2, d2, iVarP);
    }

    public static final void h(V.o oVar, R.a aVar, J.r rVar, int i2) {
        int i3;
        rVar.W(-2105228848);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.i(aVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && rVar.A()) {
            rVar.P();
        } else {
            Q q2 = Q.a;
            int i4 = rVar.f1964P;
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            V.o oVarD = V.a.d(rVar, oVar);
            InterfaceC0538j.f6850e.getClass();
            C0542n c0542n = C0537i.f6845b;
            int i5 = (((((i3 << 3) & 112) | (((i3 >> 3) & 14) | 384)) << 6) & 896) | 6;
            if (!(rVar.a instanceof InterfaceC0116e)) {
                C0114d.H();
                throw null;
            }
            rVar.Y();
            if (rVar.f1963O) {
                rVar.m(c0542n);
            } else {
                rVar.h0();
            }
            C0114d.T(C0537i.f6848e, rVar, q2);
            C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
            C0536h c0536h = C0537i.f6849f;
            if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i4))) {
                B.j.m(i4, rVar, i4, c0536h);
            }
            C0114d.T(C0537i.f6846c, rVar, oVarD);
            aVar.i(rVar, Integer.valueOf((i5 >> 6) & 14));
            rVar.r(true);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new S(oVar, aVar, i2, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[LOOP:0: B:19:0x004a->B:23:0x0059, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0034 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object i(p037n0.D r7, p062w1.d r8) {
        /*
            boolean r0 = r8 instanceof C.C0032v
            if (r0 == 0) goto L13
            r0 = r8
            C.v r0 = (C.C0032v) r0
            int r1 = r0.f431m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f431m = r1
            goto L18
        L13:
            C.v r0 = new C.v
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f430l
            x1.a r1 = p065x1.a.f7495h
            int r2 = r0.f431m
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            n0.D r7 = r0.f429k
            S0.h.R(r8)
            goto L41
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            S0.h.R(r8)
        L34:
            n0.j r8 = p037n0.j.f5707i
            r0.f429k = r7
            r0.f431m = r3
            java.lang.Object r8 = r7.a(r8, r0)
            if (r8 != r1) goto L41
            goto L5d
        L41:
            n0.i r8 = (p037n0.i) r8
            java.util.List r2 = r8.a
            int r4 = r2.size()
            r5 = 0
        L4a:
            if (r5 >= r4) goto L5c
            java.lang.Object r6 = r2.get(r5)
            n0.s r6 = (p037n0.s) r6
            boolean r6 = p037n0.q.a(r6)
            if (r6 != 0) goto L59
            goto L34
        L59:
            int r5 = r5 + 1
            goto L4a
        L5c:
            r1 = r8
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: K1.j.i(n0.D, w1.d):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:51:0x0101  */
    /* JADX WARN: Code duplicated, block: B:53:0x010d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object j(p037n0.D d2, A.F f2, C0023l c0023l, p037n0.i iVar, p062w1.d dVar) {
        C0033w c0033w;
        C.r rVar;
        List list;
        int size;
        s sVar;
        int i2 = 0;
        if (dVar instanceof C0033w) {
            c0033w = (C0033w) dVar;
            int i3 = c0033w.f435n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0033w.f435n = i3 - Integer.MIN_VALUE;
            } else {
                c0033w = new C0033w(dVar);
            }
        } else {
            c0033w = new C0033w(dVar);
        }
        Object objC = c0033w.f434m;
        p065x1.a aVar = p065x1.a.f7495h;
        int i4 = c0033w.f435n;
        if (i4 == 0) {
            S0.h.R(objC);
            s sVar2 = (s) c0023l.f404j;
            s sVar3 = (s) iVar.a.get(0);
            if (sVar2 != null) {
                long j2 = sVar3.f5716b - sVar2.f5716b;
                M0 m2 = (M0) c0023l.f403i;
                if (j2 < m2.g()) {
                    float f3 = p039o.C.a;
                    if (p003b0.c.c(p003b0.c.g(sVar2.f5717c, sVar3.f5717c)) < (q.e(sVar2.f5723i, 2) ? m2.b() * p039o.C.a : m2.b())) {
                        c0023l.f402h++;
                    } else {
                        c0023l.f402h = 1;
                    }
                } else {
                    c0023l.f402h = 1;
                }
            } else {
                c0023l.f402h = 1;
            }
            c0023l.f404j = sVar3;
            s sVar4 = (s) iVar.a.get(0);
            int i5 = c0023l.f402h;
            if (i5 != 1) {
                rVar = i5 != 2 ? C0029s.f420f : C0029s.f419e;
            } else {
                rVar = C0029s.f418d;
            }
            if (f2.w(sVar4.f5717c, rVar)) {
                C0034x c0034x = new C0034x(f2, i2, rVar);
                c0033w.f432k = d2;
                c0033w.f433l = f2;
                c0033w.f435n = 2;
                objC = p039o.C.c(d2, sVar4.a, c0034x, c0033w);
                if (objC == aVar) {
                    return aVar;
                }
                if (((Boolean) objC).booleanValue()) {
                    list = d2.f5673l.f5684z.a;
                    size = list.size();
                    while (i2 < size) {
                        sVar = (s) list.get(i2);
                        if (q.b(sVar)) {
                            sVar.a();
                        }
                        i2++;
                    }
                }
                f2.v();
            }
        } else if (i4 == 1) {
            A.F f4 = c0033w.f433l;
            p037n0.D d3 = c0033w.f432k;
            S0.h.R(objC);
            if (((Boolean) objC).booleanValue()) {
                List list2 = d3.f5673l.f5684z.a;
                int size2 = list2.size();
                while (i2 < size2) {
                    s sVar5 = (s) list2.get(i2);
                    if (q.b(sVar5)) {
                        sVar5.a();
                    }
                    i2++;
                }
            }
            f4.v();
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f2 = c0033w.f433l;
            d2 = c0033w.f432k;
            S0.h.R(objC);
            if (((Boolean) objC).booleanValue()) {
                list = d2.f5673l.f5684z.a;
                size = list.size();
                while (i2 < size) {
                    sVar = (s) list.get(i2);
                    if (q.b(sVar)) {
                        sVar.a();
                    }
                    i2++;
                }
            }
            f2.v();
        }
        return p050s1.m.a;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00ba A[Catch: CancellationException -> 0x0030, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:13:0x002b, B:40:0x00b2, B:42:0x00ba, B:44:0x00c6, B:46:0x00d2, B:47:0x00d5, B:48:0x00d7, B:49:0x00db, B:20:0x0041, B:26:0x0065, B:28:0x0069, B:30:0x0079, B:32:0x0085, B:37:0x0098, B:31:0x0081, B:23:0x004b), top: B:54:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c6 A[Catch: CancellationException -> 0x0030, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:13:0x002b, B:40:0x00b2, B:42:0x00ba, B:44:0x00c6, B:46:0x00d2, B:47:0x00d5, B:48:0x00d7, B:49:0x00db, B:20:0x0041, B:26:0x0065, B:28:0x0069, B:30:0x0079, B:32:0x0085, B:37:0x0098, B:31:0x0081, B:23:0x004b), top: B:54:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d2 A[Catch: CancellationException -> 0x0030, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:13:0x002b, B:40:0x00b2, B:42:0x00ba, B:44:0x00c6, B:46:0x00d2, B:47:0x00d5, B:48:0x00d7, B:49:0x00db, B:20:0x0041, B:26:0x0065, B:28:0x0069, B:30:0x0079, B:32:0x0085, B:37:0x0098, B:31:0x0081, B:23:0x004b), top: B:54:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00db A[Catch: CancellationException -> 0x0030, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:13:0x002b, B:40:0x00b2, B:42:0x00ba, B:44:0x00c6, B:46:0x00d2, B:47:0x00d5, B:48:0x00d7, B:49:0x00db, B:20:0x0041, B:26:0x0065, B:28:0x0069, B:30:0x0079, B:32:0x0085, B:37:0x0098, B:31:0x0081, B:23:0x004b), top: B:54:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object k(p037n0.D d2, b0 b0Var, p037n0.i iVar, p062w1.d dVar) {
        A a2;
        s sVar;
        List list;
        int size;
        s sVar2;
        int i2 = 0;
        if (dVar instanceof A) {
            a2 = (A) dVar;
            int i3 = a2.f265o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                a2.f265o = i3 - Integer.MIN_VALUE;
            } else {
                a2 = new A(dVar);
            }
        } else {
            a2 = new A(dVar);
        }
        Object objB = a2.f264n;
        p065x1.a aVar = p065x1.a.f7495h;
        int i4 = a2.f265o;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    s sVar3 = a2.f263m;
                    b0Var = a2.f262l;
                    p037n0.D d3 = a2.f261k;
                    S0.h.R(objB);
                    sVar = sVar3;
                    d2 = d3;
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    b0Var = a2.f262l;
                    d2 = a2.f261k;
                    S0.h.R(objB);
                }
                if (((Boolean) objB).booleanValue()) {
                    list = d2.f5673l.f5684z.a;
                    size = list.size();
                    while (i2 < size) {
                        sVar2 = (s) list.get(i2);
                        if (q.b(sVar2)) {
                            sVar2.a();
                        }
                        i2++;
                    }
                    b0Var.a();
                } else {
                    b0Var.onCancel();
                }
                return p050s1.m.a;
            }
            S0.h.R(objB);
            sVar = (s) p053t1.l.k0(iVar.a);
            long j2 = sVar.a;
            a2.f261k = d2;
            a2.f262l = b0Var;
            a2.f263m = sVar;
            a2.f265o = 1;
            objB = p039o.C.b(j2, d2, a2);
            if (objB == aVar) {
                return aVar;
            }
            s sVar4 = (s) objB;
            if (sVar4 != null) {
                long j3 = sVar4.f5717c;
                M0 m0E = d2.e();
                int i5 = sVar.f5723i;
                float f2 = p039o.C.a;
                if (p003b0.c.c(p003b0.c.g(sVar.f5717c, j3)) < (q.e(i5, 2) ? m0E.b() * p039o.C.a : m0E.b())) {
                    b0Var.c(j3);
                    long j4 = sVar4.a;
                    B b2 = new B(b0Var, i2);
                    a2.f261k = d2;
                    a2.f262l = b0Var;
                    a2.f263m = null;
                    a2.f265o = 2;
                    objB = p039o.C.c(d2, j4, b2, a2);
                    if (objB == aVar) {
                        return aVar;
                    }
                    if (((Boolean) objB).booleanValue()) {
                        list = d2.f5673l.f5684z.a;
                        size = list.size();
                        while (i2 < size) {
                            sVar2 = (s) list.get(i2);
                            if (q.b(sVar2)) {
                                sVar2.a();
                            }
                            i2++;
                        }
                        b0Var.a();
                    } else {
                        b0Var.onCancel();
                    }
                }
            }
            return p050s1.m.a;
        } catch (CancellationException e2) {
            b0Var.onCancel();
            throw e2;
        }
    }

    public static final void l(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(B.j.g("index: ", i2, ", size: ", i3));
        }
    }

    public static final void m(int i2, int i3) {
        if (i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException(B.j.g("index: ", i2, ", size: ", i3));
        }
    }

    public static void n(int i2) {
        if (2 > i2 || i2 >= 37) {
            StringBuilder sbJ = B.j.j(i2, "radix ", " was not in valid range ");
            sbJ.append(new I1.d(2, 36, 1));
            throw new IllegalArgumentException(sbJ.toString());
        }
    }

    public static final void o(int i2, int i3, int i4) {
        if (i2 >= 0 && i3 <= i4) {
            if (i2 > i3) {
                throw new IllegalArgumentException(B.j.g("fromIndex: ", i2, " > toIndex: ", i3));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i2 + ", toIndex: " + i3 + ", size: " + i4);
    }

    public static float p(float f2, float f3) {
        return f2 < f3 ? f3 : f2;
    }

    public static float q(float f2, float f3) {
        return f2 > f3 ? f3 : f2;
    }

    public static double r(double d2, double d3, double d4) {
        if (d3 <= d4) {
            if (d2 < d3) {
                return d3;
            }
            return d2 > d4 ? d4 : d2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d4 + " is less than minimum " + d3 + '.');
    }

    public static float s(float f2, float f3, float f4) {
        if (f3 <= f4) {
            if (f2 < f3) {
                return f3;
            }
            return f2 > f4 ? f4 : f2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f4 + " is less than minimum " + f3 + '.');
    }

    public static int t(int i2, int i3, int i4) {
        if (i3 <= i4) {
            if (i2 < i3) {
                return i3;
            }
            return i2 > i4 ? i4 : i2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i4 + " is less than minimum " + i3 + '.');
    }

    public static long u(long j2, long j3, long j4) {
        if (j3 <= j4) {
            if (j2 < j3) {
                return j3;
            }
            return j2 > j4 ? j4 : j2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j4 + " is less than minimum " + j3 + '.');
    }

    public static Comparable v(Float f2, I1.a aVar) {
        if (aVar.a()) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: " + aVar + '.');
        }
        float f3 = aVar.a;
        if (I1.a.b(f2, Float.valueOf(f3)) && !I1.a.b(Float.valueOf(f3), f2)) {
            return Float.valueOf(f3);
        }
        float f4 = aVar.f1719b;
        return (!I1.a.b(Float.valueOf(f4), f2) || I1.a.b(f2, Float.valueOf(f4))) ? f2 : Float.valueOf(f4);
    }

    public static final boolean w(p003b0.d dVar, float f2, float f3) {
        return f2 <= dVar.f4367c && dVar.a <= f2 && f3 <= dVar.f4368d && dVar.f4366b <= f3;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    public static final C0304f x(Z.c cVar, float f2) {
        p010e0.b bVar;
        int iCeil = ((int) Math.ceil(f2)) * 2;
        C0304f c0304fF = p031l0.c.a;
        InterfaceC0315q interfaceC0315qA = p031l0.c.f5364b;
        p010e0.b bVar2 = p031l0.c.f5365c;
        if (c0304fF == null || interfaceC0315qA == null) {
            c0304fF = I.f(iCeil, iCeil, 1);
            p031l0.c.a = c0304fF;
            interfaceC0315qA = I.a(c0304fF);
            p031l0.c.f5364b = interfaceC0315qA;
        } else {
            Bitmap bitmap = c0304fF.a;
            if (iCeil > bitmap.getWidth() || iCeil > bitmap.getHeight()) {
                c0304fF = I.f(iCeil, iCeil, 1);
                p031l0.c.a = c0304fF;
                interfaceC0315qA = I.a(c0304fF);
                p031l0.c.f5364b = interfaceC0315qA;
            }
        }
        C0304f c0304f = c0304fF;
        InterfaceC0315q interfaceC0315q = interfaceC0315qA;
        if (bVar2 == null) {
            bVar = new p010e0.b();
            p031l0.c.f5365c = bVar;
        } else {
            bVar = bVar2;
        }
        O0.k layoutDirection = cVar.f3904h.getLayoutDirection();
        Bitmap bitmap2 = c0304f.a;
        long jY = S1.b.y(bitmap2.getWidth(), bitmap2.getHeight());
        p010e0.a aVar = bVar.f4585h;
        O0.b bVar3 = aVar.a;
        O0.k kVar = aVar.f4582b;
        InterfaceC0315q interfaceC0315q2 = aVar.f4583c;
        long j2 = aVar.f4584d;
        aVar.a = cVar;
        aVar.f4582b = layoutDirection;
        aVar.f4583c = interfaceC0315q;
        aVar.f4584d = jY;
        interfaceC0315q.k();
        p010e0.b bVar4 = bVar;
        p010e0.d.j0(bVar4, C0316s.f4444b, 0L, bVar.c(), 58);
        p010e0.d.j0(bVar4, I.d(4278190080L), 0L, S1.b.y(f2, f2), 120);
        p010e0.b bVar5 = bVar;
        bVar5.S(I.d(4278190080L), f2, (120 & 4) != 0 ? bVar5.P() : S1.b.v(f2, f2), 1.0f, p010e0.g.a, null, 3);
        interfaceC0315q.c();
        aVar.a = bVar3;
        aVar.f4582b = kVar;
        aVar.f4583c = interfaceC0315q2;
        aVar.f4584d = j2;
        return c0304f;
    }

    public static final int y(ArrayList arrayList, int i2) {
        byte b2;
        int size = arrayList.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            r rVar = (r) arrayList.get(i4);
            if (rVar.f575b > i2) {
                b2 = 1;
            } else {
                b2 = rVar.f576c <= i2 ? (byte) -1 : (byte) 0;
            }
            if (b2 < 0) {
                i3 = i4 + 1;
            } else {
                if (b2 <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static final int z(int i2, List list) {
        byte b2;
        int size = list.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            r rVar = (r) list.get(i4);
            if (rVar.f577d > i2) {
                b2 = 1;
            } else {
                b2 = rVar.f578e <= i2 ? (byte) -1 : (byte) 0;
            }
            if (b2 < 0) {
                i3 = i4 + 1;
            } else {
                if (b2 <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }
}
