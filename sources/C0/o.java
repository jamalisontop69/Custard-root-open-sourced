package C0;

import android.graphics.Matrix;
import android.graphics.Shader;
import android.text.Layout;
import java.util.ArrayList;
import java.util.List;
import p006c0.AbstractC0313o;
import p006c0.C0314p;
import p006c0.InterfaceC0315q;
import p006c0.P;

/* JADX INFO: loaded from: classes.dex */
public final class o {
    public final q a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f568h;

    public o(q qVar, long j2, int i2, boolean z2) {
        boolean z3;
        int iG;
        this.a = qVar;
        this.f562b = i2;
        if (O0.a.j(j2) != 0 || O0.a.i(j2) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.".toString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = qVar.a;
        int size = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        float f2 = 0.0f;
        while (true) {
            if (i3 >= size) {
                z3 = false;
                break;
            }
            s sVar = (s) arrayList2.get(i3);
            t tVar = sVar.a;
            int iH = O0.a.h(j2);
            if (O0.a.c(j2)) {
                iG = O0.a.g(j2) - ((int) Math.ceil(f2));
                if (iG < 0) {
                    iG = 0;
                }
            } else {
                iG = O0.a.g(j2);
            }
            C0038b c0038b = new C0038b((K0.d) tVar, this.f562b - i4, z2, p031l0.c.b(iH, iG, 5));
            float fB = c0038b.b() + f2;
            D0.B b2 = c0038b.f532d;
            int i5 = i4 + b2.f620g;
            arrayList.add(new r(c0038b, sVar.f581b, sVar.f582c, i4, i5, f2, fB));
            if (b2.f617d) {
                i4 = i5;
            } else {
                i4 = i5;
                if (i4 != this.f562b || i3 == p053t1.m.Z(this.a.a)) {
                    i3++;
                    f2 = fB;
                }
            }
            z3 = true;
            f2 = fB;
            break;
        }
        this.f565e = f2;
        this.f566f = i4;
        this.f563c = z3;
        this.f568h = arrayList;
        this.f564d = O0.a.h(j2);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i6 = 0; i6 < size2; i6++) {
            r rVar = (r) arrayList.get(i6);
            List list = rVar.a.f534f;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i7 = 0; i7 < size3; i7++) {
                p003b0.d dVar = (p003b0.d) list.get(i7);
                arrayList4.add(dVar != null ? dVar.i(S1.b.v(0.0f, rVar.f579f)) : null);
            }
            p053t1.r.f0(arrayList3, arrayList4);
        }
        if (arrayList3.size() < this.a.f572c.size()) {
            int size4 = this.a.f572c.size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i8 = 0; i8 < size4; i8++) {
                arrayList5.add(null);
            }
            arrayList3 = p053t1.l.s0(arrayList3, arrayList5);
        }
        this.f567g = arrayList3;
    }

    public static void g(o oVar, InterfaceC0315q interfaceC0315q, long j2, p006c0.M m2, N0.j jVar, p010e0.e eVar) {
        oVar.getClass();
        interfaceC0315q.k();
        ArrayList arrayList = oVar.f568h;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            r rVar = (r) arrayList.get(i2);
            rVar.a.f(interfaceC0315q, j2, m2, jVar, eVar, 3);
            interfaceC0315q.q(0.0f, rVar.a.b());
        }
        interfaceC0315q.c();
    }

    public static void h(o oVar, InterfaceC0315q interfaceC0315q, AbstractC0313o abstractC0313o, float f2, p006c0.M m2, N0.j jVar, p010e0.e eVar) {
        oVar.getClass();
        interfaceC0315q.k();
        ArrayList arrayList = oVar.f568h;
        if (arrayList.size() <= 1 || (abstractC0313o instanceof P)) {
            K0.k.b(oVar, interfaceC0315q, abstractC0313o, f2, m2, jVar, eVar, 3);
        } else if (abstractC0313o instanceof p006c0.L) {
            int size = arrayList.size();
            float fMax = 0.0f;
            float fB = 0.0f;
            for (int i2 = 0; i2 < size; i2++) {
                r rVar = (r) arrayList.get(i2);
                fB += rVar.a.b();
                fMax = Math.max(fMax, rVar.a.d());
            }
            Shader shaderB = ((p006c0.L) abstractC0313o).b(S1.b.y(fMax, fB));
            Matrix matrix = new Matrix();
            shaderB.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                r rVar2 = (r) arrayList.get(i3);
                rVar2.a.g(interfaceC0315q, new C0314p(shaderB), f2, m2, jVar, eVar, 3);
                C0038b c0038b = rVar2.a;
                interfaceC0315q.q(0.0f, c0038b.b());
                matrix.setTranslate(0.0f, -c0038b.b());
                shaderB.setLocalMatrix(matrix);
            }
        }
        interfaceC0315q.c();
    }

    public final void a(long j2, float[] fArr) {
        i(J.e(j2));
        j(J.d(j2));
        F1.s sVar = new F1.s();
        sVar.f803h = 0;
        K1.j.B(this.f568h, j2, new n(j2, fArr, sVar, new F1.r()));
    }

    public final float b(int i2) {
        k(i2);
        ArrayList arrayList = this.f568h;
        r rVar = (r) arrayList.get(K1.j.z(i2, arrayList));
        C0038b c0038b = rVar.a;
        return c0038b.f532d.e(i2 - rVar.f577d) + rVar.f579f;
    }

    public final int c(float f2) {
        ArrayList arrayList = this.f568h;
        r rVar = (r) arrayList.get(K1.j.A(arrayList, f2));
        int i2 = rVar.f576c - rVar.f575b;
        int i3 = rVar.f577d;
        if (i2 == 0) {
            return i3;
        }
        float f3 = f2 - rVar.f579f;
        D0.B b2 = rVar.a.f532d;
        return i3 + b2.f619f.getLineForVertical(((int) f3) - b2.f621h);
    }

    public final float d(int i2) {
        k(i2);
        ArrayList arrayList = this.f568h;
        r rVar = (r) arrayList.get(K1.j.z(i2, arrayList));
        C0038b c0038b = rVar.a;
        return c0038b.f532d.g(i2 - rVar.f577d) + rVar.f579f;
    }

    public final int e(long j2) {
        ArrayList arrayList = this.f568h;
        r rVar = (r) arrayList.get(K1.j.A(arrayList, p003b0.c.e(j2)));
        int i2 = rVar.f576c;
        int i3 = rVar.f575b;
        if (i2 - i3 == 0) {
            return i3;
        }
        long jV = S1.b.v(p003b0.c.d(j2), p003b0.c.e(j2) - rVar.f579f);
        C0038b c0038b = rVar.a;
        c0038b.getClass();
        int iE = (int) p003b0.c.e(jV);
        D0.B b2 = c0038b.f532d;
        int i4 = iE - b2.f621h;
        Layout layout = b2.f619f;
        int lineForVertical = layout.getLineForVertical(i4);
        return i3 + layout.getOffsetForHorizontal(lineForVertical, (b2.b(lineForVertical) * (-1)) + p003b0.c.d(jV));
    }

    public final long f(p003b0.d dVar, int i2, C.r rVar) {
        long jA;
        long j2;
        ArrayList arrayList = this.f568h;
        int iA = K1.j.A(arrayList, dVar.f4366b);
        float f2 = ((r) arrayList.get(iA)).f580g;
        float f3 = dVar.f4368d;
        if (f2 >= f3 || iA == p053t1.m.Z(arrayList)) {
            r rVar2 = (r) arrayList.get(iA);
            return rVar2.a(rVar2.a.c(dVar.i(S1.b.v(0.0f, -rVar2.f579f)), i2, rVar), true);
        }
        int iA2 = K1.j.A(arrayList, f3);
        long jA2 = J.f523b;
        while (true) {
            jA = J.f523b;
            if (!J.a(jA2, jA) || iA > iA2) {
                break;
            }
            r rVar3 = (r) arrayList.get(iA);
            jA2 = rVar3.a(rVar3.a.c(dVar.i(S1.b.v(0.0f, -rVar3.f579f)), i2, rVar), true);
            iA++;
        }
        if (J.a(jA2, jA)) {
            return jA;
        }
        while (true) {
            j2 = J.f523b;
            if (!J.a(jA, j2) || iA > iA2) {
                break;
            }
            r rVar4 = (r) arrayList.get(iA2);
            jA = rVar4.a(rVar4.a.c(dVar.i(S1.b.v(0.0f, -rVar4.f579f)), i2, rVar), true);
            iA2--;
        }
        return J.a(jA, j2) ? jA2 : H1.a.c((int) (jA2 >> 32), (int) (4294967295L & jA));
    }

    public final void i(int i2) {
        q qVar = this.a;
        if (i2 < 0 || i2 >= ((C0043g) qVar.f571b).a.length()) {
            StringBuilder sbJ = B.j.j(i2, "offset(", ") is out of bounds [0, ");
            sbJ.append(((C0043g) qVar.f571b).a.length());
            sbJ.append(')');
            throw new IllegalArgumentException(sbJ.toString().toString());
        }
    }

    public final void j(int i2) {
        q qVar = this.a;
        if (i2 < 0 || i2 > ((C0043g) qVar.f571b).a.length()) {
            StringBuilder sbJ = B.j.j(i2, "offset(", ") is out of bounds [0, ");
            sbJ.append(((C0043g) qVar.f571b).a.length());
            sbJ.append(']');
            throw new IllegalArgumentException(sbJ.toString().toString());
        }
    }

    public final void k(int i2) {
        int i3 = this.f566f;
        if (i2 < 0 || i2 >= i3) {
            throw new IllegalArgumentException(("lineIndex(" + i2 + ") is out of bounds [0, " + i3 + ')').toString());
        }
    }
}
