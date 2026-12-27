package H1;

import A0.i;
import A0.t;
import C.C0026o;
import C.C0027p;
import C.C0028q;
import C.C0030t;
import C.C0031u;
import C.InterfaceC0022k;
import C0.C0043g;
import C0.F;
import C0.H;
import C0.J;
import C0.K;
import C0.o;
import D0.A;
import D0.C;
import H0.e;
import I0.z;
import J.V0;
import K1.j;
import N0.h;
import O0.b;
import O0.m;
import O0.n;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import java.io.Closeable;
import java.io.IOException;
import p003b0.c;
import p003b0.d;
import p006c0.C0316s;
import p006c0.I;
import p006c0.P;
import p019h0.C0340e;
import p019h0.C0341f;
import p019h0.G;
import p046r0.V;
import p046r0.r;
import p053t1.k;
import p055u0.M0;
import p066y.T;
import p066y.r0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static C0341f a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static C0341f f1449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C0341f f1450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static C0341f f1451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C0341f f1452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static C0341f f1453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static C0341f f1454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static C0341f f1455h;

    public static final long A(T t2, d dVar, int i2) {
        H h2;
        r0 r0VarD = t2.d();
        o oVar = (r0VarD == null || (h2 = r0VarD.a) == null) ? null : h2.f515b;
        r rVarC = t2.c();
        return (oVar == null || rVarC == null) ? J.f523b : oVar.f(dVar.i(rVarC.C(0L)), i2, F.f505b);
    }

    public static final C0043g B(z zVar) {
        C0043g c0043g = zVar.a;
        c0043g.getClass();
        long j2 = zVar.f1717b;
        return c0043g.subSequence(J.e(j2), J.d(j2));
    }

    public static final C0341f C() {
        C0341f c0341f = f1454g;
        if (c0341f != null) {
            return c0341f;
        }
        C0340e c0340e = new C0340e("Rounded.Settings", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i2 = G.a;
        P p = new P(C0316s.f4444b);
        V0 v2 = new V0(1);
        v2.h(19.5f, 12.0f);
        v2.c(0.0f, -0.23f, -0.01f, -0.45f, -0.03f, -0.68f);
        v2.g(1.86f, -1.41f);
        v2.c(0.4f, -0.3f, 0.51f, -0.86f, 0.26f, -1.3f);
        v2.g(-1.87f, -3.23f);
        v2.c(-0.25f, -0.44f, -0.79f, -0.62f, -1.25f, -0.42f);
        v2.g(-2.15f, 0.91f);
        v2.c(-0.37f, -0.26f, -0.76f, -0.49f, -1.17f, -0.68f);
        v2.g(-0.29f, -2.31f);
        v2.b(14.8f, 2.38f, 14.37f, 2.0f, 13.87f, 2.0f);
        v2.e(-3.73f);
        v2.b(9.63f, 2.0f, 9.2f, 2.38f, 9.14f, 2.88f);
        v2.f(8.85f, 5.19f);
        v2.c(-0.41f, 0.19f, -0.8f, 0.42f, -1.17f, 0.68f);
        v2.f(5.53f, 4.96f);
        v2.c(-0.46f, -0.2f, -1.0f, -0.02f, -1.25f, 0.42f);
        v2.f(2.41f, 8.62f);
        v2.c(-0.25f, 0.44f, -0.14f, 0.99f, 0.26f, 1.3f);
        v2.g(1.86f, 1.41f);
        v2.b(4.51f, 11.55f, 4.5f, 11.77f, 4.5f, 12.0f);
        v2.j(0.01f, 0.45f, 0.03f, 0.68f);
        v2.g(-1.86f, 1.41f);
        v2.c(-0.4f, 0.3f, -0.51f, 0.86f, -0.26f, 1.3f);
        v2.g(1.87f, 3.23f);
        v2.c(0.25f, 0.44f, 0.79f, 0.62f, 1.25f, 0.42f);
        v2.g(2.15f, -0.91f);
        v2.c(0.37f, 0.26f, 0.76f, 0.49f, 1.17f, 0.68f);
        v2.g(0.29f, 2.31f);
        v2.b(9.2f, 21.62f, 9.63f, 22.0f, 10.13f, 22.0f);
        v2.e(3.73f);
        v2.c(0.5f, 0.0f, 0.93f, -0.38f, 0.99f, -0.88f);
        v2.g(0.29f, -2.31f);
        v2.c(0.41f, -0.19f, 0.8f, -0.42f, 1.17f, -0.68f);
        v2.g(2.15f, 0.91f);
        v2.c(0.46f, 0.2f, 1.0f, 0.02f, 1.25f, -0.42f);
        v2.g(1.87f, -3.23f);
        v2.c(0.25f, -0.44f, 0.14f, -0.99f, -0.26f, -1.3f);
        v2.g(-1.86f, -1.41f);
        v2.b(19.49f, 12.45f, 19.5f, 12.23f, 19.5f, 12.0f);
        v2.a();
        v2.h(12.04f, 15.5f);
        v2.c(-1.93f, 0.0f, -3.5f, -1.57f, -3.5f, -3.5f);
        v2.j(1.57f, -3.5f, 3.5f, -3.5f);
        v2.j(3.5f, 1.57f, 3.5f, 3.5f);
        v2.i(13.97f, 15.5f, 12.04f, 15.5f);
        v2.a();
        C0340e.a(c0340e, v2.f1883h, p);
        C0341f c0341fB = c0340e.b();
        f1454g = c0341fB;
        return c0341fB;
    }

    public static final C0043g D(z zVar, int i2) {
        C0043g c0043g = zVar.a;
        long j2 = zVar.f1717b;
        return c0043g.subSequence(J.d(j2), Math.min(J.d(j2) + i2, zVar.a.a.length()));
    }

    public static final C0043g E(z zVar, int i2) {
        C0043g c0043g = zVar.a;
        long j2 = zVar.f1717b;
        return c0043g.subSequence(Math.max(0, J.e(j2) - i2), J.e(j2));
    }

    public static final C0341f F() {
        C0341f c0341f = f1455h;
        if (c0341f != null) {
            return c0341f;
        }
        C0340e c0340e = new C0340e("Rounded.Tune", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i2 = G.a;
        P p = new P(C0316s.f4444b);
        V0 v2 = new V0(1);
        v2.h(3.0f, 18.0f);
        v2.c(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        v2.e(5.0f);
        v2.l(-2.0f);
        v2.f(4.0f, 17.0f);
        v2.c(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        v2.a();
        v2.h(3.0f, 6.0f);
        v2.c(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        v2.e(9.0f);
        v2.f(13.0f, 5.0f);
        v2.f(4.0f, 5.0f);
        v2.c(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        v2.a();
        v2.h(13.0f, 20.0f);
        v2.l(-1.0f);
        v2.e(7.0f);
        v2.c(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        v2.j(-0.45f, -1.0f, -1.0f, -1.0f);
        v2.e(-7.0f);
        v2.l(-1.0f);
        v2.c(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        v2.j(-1.0f, 0.45f, -1.0f, 1.0f);
        v2.l(4.0f);
        v2.c(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        v2.j(1.0f, -0.45f, 1.0f, -1.0f);
        v2.a();
        v2.h(7.0f, 10.0f);
        v2.l(1.0f);
        v2.f(4.0f, 11.0f);
        v2.c(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        v2.j(0.45f, 1.0f, 1.0f, 1.0f);
        v2.e(3.0f);
        v2.l(1.0f);
        v2.c(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        v2.j(1.0f, -0.45f, 1.0f, -1.0f);
        v2.l(-4.0f);
        v2.c(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        v2.j(-1.0f, 0.45f, -1.0f, 1.0f);
        v2.a();
        v2.h(21.0f, 12.0f);
        v2.c(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        v2.e(-9.0f);
        v2.l(2.0f);
        v2.e(9.0f);
        v2.c(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        v2.a();
        v2.h(16.0f, 9.0f);
        v2.c(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        v2.f(17.0f, 7.0f);
        v2.e(3.0f);
        v2.c(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        v2.j(-0.45f, -1.0f, -1.0f, -1.0f);
        v2.e(-3.0f);
        v2.f(17.0f, 4.0f);
        v2.c(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        v2.j(-1.0f, 0.45f, -1.0f, 1.0f);
        v2.l(4.0f);
        v2.c(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        v2.a();
        C0340e.a(c0340e, v2.f1883h, p);
        C0341f c0341fB = c0340e.b();
        f1455h = c0341fB;
        return c0341fB;
    }

    public static final int G(int i2, int i3) {
        return (i2 >> i3) & 31;
    }

    public static final boolean H(int i2) {
        int type = Character.getType(i2);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final boolean I(int i2) {
        return Character.isWhitespace(i2) || i2 == 160;
    }

    public static final boolean J(int i2) {
        int type;
        return (!I(i2) || (type = Character.getType(i2)) == 14 || type == 13 || i2 == 10) ? false : true;
    }

    public static final float K(float f2, float f3, float f4) {
        return (f4 * f3) + ((1 - f4) * f2);
    }

    public static final int L(float f2, int i2, int i3) {
        return i2 + ((int) Math.round(((double) (i3 - i2)) * ((double) f2)));
    }

    public static final float M(long j2, float f2, b bVar) {
        float fC;
        long jB = m.b(j2);
        if (n.a(jB, 4294967296L)) {
            if (bVar.E() <= 1.05d) {
                return bVar.j(j2);
            }
            fC = m.c(j2) / m.c(bVar.H(f2));
        } else {
            if (!n.a(jB, 8589934592L)) {
                return Float.NaN;
            }
            fC = m.c(j2);
        }
        return fC * f2;
    }

    public static final long N(long j2) {
        int iRound = Math.round(c.d(j2));
        return (((long) Math.round(c.e(j2))) & 4294967295L) | (((long) iRound) << 32);
    }

    public static int O(float f2) {
        if (Float.isNaN(f2)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f2);
    }

    public static final void P(Spannable spannable, long j2, int i2, int i3) {
        if (j2 != 16) {
            spannable.setSpan(new ForegroundColorSpan(I.B(j2)), i2, i3, 33);
        }
    }

    public static final void Q(Spannable spannable, long j2, b bVar, int i2, int i3) {
        long jB = m.b(j2);
        if (n.a(jB, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(O(bVar.j(j2)), false), i2, i3, 33);
        } else if (n.a(jB, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(m.c(j2)), i2, i3, 33);
        }
    }

    public static final d R(r rVar) {
        d dVarE = V.e(rVar);
        long jO = rVar.o(S1.b.v(dVarE.a, dVarE.f4366b));
        long jO2 = rVar.o(S1.b.v(dVarE.f4367c, dVarE.f4368d));
        return new d(c.d(jO), c.e(jO), c.d(jO2), c.e(jO2));
    }

    public static O0.c a() {
        return new O0.c(1.0f, 1.0f);
    }

    public static final long b(int i2, int i3) {
        return (((long) i3) & 4294967295L) | (((long) i2) << 32);
    }

    public static final long c(int i2, int i3) {
        if (i2 < 0) {
            throw new IllegalArgumentException(("start cannot be negative. [start: " + i2 + ", end: " + i3 + ']').toString());
        }
        if (i3 >= 0) {
            long j2 = (((long) i3) & 4294967295L) | (((long) i2) << 32);
            int i4 = J.f524c;
            return j2;
        }
        throw new IllegalArgumentException(("end cannot be negative. [start: " + i2 + ", end: " + i3 + ']').toString());
    }

    public static final long d(float f2, float f3) {
        return (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public static final C0028q e(C.T t2, InterfaceC0022k interfaceC0022k) {
        boolean z2 = t2.f() == 1;
        C0026o c0026o = (C0026o) t2.f312d;
        return new C0028q(l(c0026o, z2, true, interfaceC0022k), l(c0026o, z2, false, interfaceC0022k), z2);
    }

    public static final long f(T t2, d dVar, d dVar2, int i2) {
        long jA = A(t2, dVar, i2);
        if (J.b(jA)) {
            return J.f523b;
        }
        long jA2 = A(t2, dVar2, i2);
        if (J.b(jA2)) {
            return J.f523b;
        }
        int i3 = (int) (jA >> 32);
        int i4 = (int) (jA2 & 4294967295L);
        return c(Math.min(i3, i3), Math.max(i4, i4));
    }

    public static final Object[] g(Object[] objArr, int i2, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        k.Y(objArr, objArr2, 0, i2, 6);
        k.W(objArr, objArr2, i2 + 2, i2, objArr.length);
        objArr2[i2] = obj;
        objArr2[i2 + 1] = obj2;
        return objArr2;
    }

    public static final boolean h(H h2, int i2) {
        int iE = h2.e(i2);
        if (i2 == h2.h(iE) || i2 == h2.d(iE, false)) {
            if (h2.i(i2) == h2.a(i2)) {
                return false;
            }
        } else if (h2.a(i2) == h2.a(i2 - 1)) {
            return false;
        }
        return true;
    }

    public static final Object[] i(int i2, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        k.Y(objArr, objArr2, 0, i2, 6);
        k.W(objArr, objArr2, i2, i2 + 2, objArr.length);
        return objArr2;
    }

    public static final Object[] j(int i2, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        k.Y(objArr, objArr2, 0, i2, 6);
        k.W(objArr, objArr2, i2, i2 + 1, objArr.length);
        return objArr2;
    }

    public static final C0027p k(C.T t2, C0026o c0026o, C0027p c0027p) {
        boolean z2 = t2.f310b;
        int i2 = c0026o.f408c;
        int i3 = c0026o.f407b;
        int i4 = z2 ? i3 : i2;
        p050s1.d dVarJ = S1.b.J(new C0031u(c0026o, i4));
        p050s1.d dVarJ2 = S1.b.J(new C0030t(c0026o, i4, z2 ? i2 : i3, t2, dVarJ));
        if (1 != c0027p.f412c) {
            return (C0027p) ((p050s1.n) dVarJ2).getValue();
        }
        int i5 = c0026o.f409d;
        if (i4 == i5) {
            return c0027p;
        }
        H h2 = (H) c0026o.f410e;
        if (((Number) ((p050s1.n) dVarJ).getValue()).intValue() != h2.e(i5)) {
            return (C0027p) ((p050s1.n) dVarJ2).getValue();
        }
        int i6 = c0027p.f411b;
        long jK = h2.k(i6);
        if (i5 != -1) {
            if (i4 != i5) {
                if (!(z2 ^ (i3 >= i2 && i3 > i2))) {
                }
            }
            return c0026o.a(i4);
        }
        int i7 = J.f524c;
        return (i6 == ((int) (jK >> 32)) || i6 == ((int) (4294967295L & jK))) ? (C0027p) ((p050s1.n) dVarJ2).getValue() : c0026o.a(i4);
    }

    public static final C0027p l(C0026o c0026o, boolean z2, boolean z3, InterfaceC0022k interfaceC0022k) {
        long j2;
        long jA = interfaceC0022k.a(c0026o, z3 ? c0026o.f407b : c0026o.f408c);
        if (z2 ^ z3) {
            int i2 = J.f524c;
            j2 = jA >> 32;
        } else {
            int i3 = J.f524c;
            j2 = 4294967295L & jA;
        }
        return c0026o.a((int) j2);
    }

    public static final C0027p m(C0027p c0027p, C0026o c0026o, int i2) {
        h hVarA = ((H) c0026o.f410e).a(i2);
        long j2 = c0027p.f412c;
        c0027p.getClass();
        return new C0027p(hVarA, i2, j2);
    }

    public static final void n(Closeable closeable, Throwable th) throws IOException {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                S1.a.o(th, th2);
            }
        }
    }

    public static final long o(long j2, int i2) {
        int i3 = J.f524c;
        int i4 = (int) (j2 >> 32);
        int iT = j.t(i4, 0, i2);
        int i5 = (int) (4294967295L & j2);
        int iT2 = j.t(i5, 0, i2);
        return (iT == i4 && iT2 == i5) ? j2 : c(iT, iT2);
    }

    public static final boolean p(d dVar, float f2, float f3) {
        return f2 <= dVar.f4367c && dVar.a <= f2 && f3 <= dVar.f4368d && dVar.f4366b <= f3;
    }

    public static final boolean q(int i2, int i3) {
        return i2 == i3;
    }

    public static final boolean r(int i2, int i3) {
        return i2 == i3;
    }

    public static final float s(float f2) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((((long) Float.floatToRawIntBits(f2)) & 8589934591L) / ((long) 3))) + 709952852);
        float f3 = fIntBitsToFloat - ((fIntBitsToFloat - (f2 / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f3 - ((f3 - (f2 / (f3 * f3))) * 0.33333334f);
    }

    public static B.b t(B.b bVar, O0.k kVar, K k2, b bVar2, e eVar) {
        if (bVar != null && kVar == bVar.a && F1.j.a(k2, bVar.f185b) && bVar2.g() == bVar.f186c.g() && eVar == bVar.f187d) {
            return bVar;
        }
        B.b bVar3 = B.b.f184h;
        if (bVar3 != null && kVar == bVar3.a && F1.j.a(k2, bVar3.f185b) && bVar2.g() == bVar3.f186c.g() && eVar == bVar3.f187d) {
            return bVar3;
        }
        B.b bVar4 = new B.b(kVar, j.Q(k2, kVar), new O0.c(bVar2.g(), bVar2.E()), eVar);
        B.b.f184h = bVar4;
        return bVar4;
    }

    public static final float u(Layout layout, int i2, Paint paint) {
        float fAbs;
        float width;
        float lineLeft = layout.getLineLeft(i2);
        A a2 = C.a;
        if (layout.getEllipsisCount(i2) <= 0 || layout.getParagraphDirection(i2) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i2) + layout.getLineStart(i2)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i2);
        if ((paragraphAlignment == null ? -1 : F0.d.a[paragraphAlignment.ordinal()]) == 1) {
            fAbs = Math.abs(lineLeft);
            width = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            fAbs = Math.abs(lineLeft);
            width = layout.getWidth() - fMeasureText;
        }
        return width + fAbs;
    }

    public static final float v(Layout layout, int i2, Paint paint) {
        float width;
        float width2;
        A a2 = C.a;
        if (layout.getEllipsisCount(i2) <= 0) {
            return 0.0f;
        }
        if (layout.getParagraphDirection(i2) != -1 || layout.getWidth() >= layout.getLineRight(i2)) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getLineRight(i2) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i2) + layout.getLineStart(i2)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i2);
        if ((paragraphAlignment != null ? F0.d.a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i2);
            width2 = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i2);
            width2 = layout.getWidth() - fMeasureText;
        }
        return width - width2;
    }

    public static final C0341f w() {
        C0341f c0341f = f1452e;
        if (c0341f != null) {
            return c0341f;
        }
        C0340e c0340e = new C0340e("Rounded.Layers", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i2 = G.a;
        P p = new P(C0316s.f4444b);
        V0 v2 = new V0(1);
        v2.h(12.6f, 18.06f);
        v2.c(-0.36f, 0.28f, -0.87f, 0.28f, -1.23f, 0.0f);
        v2.g(-6.15f, -4.78f);
        v2.c(-0.36f, -0.28f, -0.86f, -0.28f, -1.22f, 0.0f);
        v2.c(-0.51f, 0.4f, -0.51f, 1.17f, 0.0f, 1.57f);
        v2.g(6.76f, 5.26f);
        v2.c(0.72f, 0.56f, 1.73f, 0.56f, 2.46f, 0.0f);
        v2.g(6.76f, -5.26f);
        v2.c(0.51f, -0.4f, 0.51f, -1.17f, 0.0f, -1.57f);
        v2.g(-0.01f, -0.01f);
        v2.c(-0.36f, -0.28f, -0.86f, -0.28f, -1.22f, 0.0f);
        v2.g(-6.15f, 4.79f);
        v2.a();
        v2.h(13.23f, 15.04f);
        v2.g(6.76f, -5.26f);
        v2.c(0.51f, -0.4f, 0.51f, -1.18f, 0.0f, -1.58f);
        v2.g(-6.76f, -5.26f);
        v2.c(-0.72f, -0.56f, -1.73f, -0.56f, -2.46f, 0.0f);
        v2.f(4.01f, 8.21f);
        v2.c(-0.51f, 0.4f, -0.51f, 1.18f, 0.0f, 1.58f);
        v2.g(6.76f, 5.26f);
        v2.c(0.72f, 0.56f, 1.74f, 0.56f, 2.46f, -0.01f);
        v2.a();
        C0340e.a(c0340e, v2.f1883h, p);
        C0341f c0341fB = c0340e.b();
        f1452e = c0341fB;
        return c0341fB;
    }

    public static final int x(o oVar, long j2, M0 m2) {
        float fE = m2 != null ? m2.e() : 0.0f;
        int iC = oVar.c(c.e(j2));
        if (c.e(j2) < oVar.d(iC) - fE || c.e(j2) > oVar.b(iC) + fE || c.d(j2) < (-fE) || c.d(j2) > oVar.f564d + fE) {
            return -1;
        }
        return iC;
    }

    public static final Object y(i iVar, t tVar) {
        Object obj = iVar.f125h.get(tVar);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public static final C0341f z() {
        C0341f c0341f = f1453f;
        if (c0341f != null) {
            return c0341f;
        }
        C0340e c0340e = new C0340e("Rounded.PowerSettingsNew", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i2 = G.a;
        P p = new P(C0316s.f4444b);
        V0 v2 = new V0(1);
        v2.h(12.0f, 3.0f);
        v2.c(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        v2.l(8.0f);
        v2.c(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        v2.j(1.0f, -0.45f, 1.0f, -1.0f);
        v2.f(13.0f, 4.0f);
        v2.c(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        v2.a();
        v2.h(17.14f, 5.86f);
        v2.c(-0.39f, 0.39f, -0.38f, 1.0f, -0.01f, 1.39f);
        v2.c(1.13f, 1.2f, 1.83f, 2.8f, 1.87f, 4.57f);
        v2.c(0.09f, 3.83f, -3.08f, 7.13f, -6.91f, 7.17f);
        v2.b(8.18f, 19.05f, 5.0f, 15.9f, 5.0f, 12.0f);
        v2.c(0.0f, -1.84f, 0.71f, -3.51f, 1.87f, -4.76f);
        v2.c(0.37f, -0.39f, 0.37f, -1.0f, -0.01f, -1.38f);
        v2.c(-0.4f, -0.4f, -1.05f, -0.39f, -1.43f, 0.02f);
        v2.b(3.98f, 7.42f, 3.07f, 9.47f, 3.0f, 11.74f);
        v2.c(-0.14f, 4.88f, 3.83f, 9.1f, 8.71f, 9.25f);
        v2.c(5.1f, 0.16f, 9.29f, -3.93f, 9.29f, -9.0f);
        v2.c(0.0f, -2.37f, -0.92f, -4.51f, -2.42f, -6.11f);
        v2.c(-0.38f, -0.41f, -1.04f, -0.42f, -1.44f, -0.02f);
        v2.a();
        C0340e.a(c0340e, v2.f1883h, p);
        C0341f c0341fB = c0340e.b();
        f1453f = c0341fB;
        return c0341fB;
    }
}
