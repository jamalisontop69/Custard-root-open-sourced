package p055u0;

import A0.a;
import A0.h;
import A0.i;
import A0.m;
import A0.n;
import A0.p;
import A0.t;
import C0.H;
import J.Z;
import M1.C0183q;
import O0.k;
import T.o;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Binder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p003b0.b;
import p003b0.d;
import p003b0.e;
import p003b0.f;
import p006c0.C;
import p006c0.C0307i;
import p006c0.E;
import p006c0.F;
import p006c0.G;
import p006c0.I;
import p021i.j;
import p021i.q;
import p046r0.V;
import p046r0.r;
import p050s1.c;
import p052t0.AbstractC0534f;
import p052t0.D;

/* JADX INFO: loaded from: classes.dex */
public abstract class M implements L0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f7123b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Class[] f7124c = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f7125d = new d(0.0f, 0.0f, 10.0f, 10.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f7126e = 0;

    public static final boolean j(m mVar) {
        return !mVar.i().f125h.containsKey(p.f162i);
    }

    public static final boolean k(m mVar) {
        return mVar.f132c.f6668z == k.f2389i;
    }

    public static final boolean l(Object obj) {
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (oVar.c() != Z.f1889j && oVar.c() != Z.f1892m && oVar.c() != Z.f1890k) {
                return false;
            }
            Object value = oVar.getValue();
            if (value == null) {
                return true;
            }
            return l(value);
        }
        if ((obj instanceof c) && (obj instanceof Serializable)) {
            return false;
        }
        Class[] clsArr = f7124c;
        for (int i2 = 0; i2 < 7; i2++) {
            if (clsArr[i2].isInstance(obj)) {
                return true;
            }
        }
        return false;
    }

    public static final float m(float[] fArr, int i2, float[] fArr2, int i3) {
        int i4 = i2 * 4;
        return (fArr[i4 + 3] * fArr2[12 + i3]) + (fArr[i4 + 2] * fArr2[8 + i3]) + (fArr[i4 + 1] * fArr2[4 + i3]) + (fArr[i4] * fArr2[i3]);
    }

    public static final q n(n nVar) {
        m mVarA = nVar.a();
        q qVar = j.a;
        q qVar2 = new q();
        D d2 = mVarA.f132c;
        if (d2.F() && d2.E()) {
            d dVarE = mVarA.e();
            o(new Region(Math.round(dVarE.a), Math.round(dVarE.f4366b), Math.round(dVarE.f4367c), Math.round(dVarE.f4368d)), mVarA, qVar2, mVarA, new Region());
        }
        return qVar2;
    }

    public static final void o(Region region, m mVar, q qVar, m mVar2, Region region2) {
        D d2;
        Object objE;
        boolean zF = mVar2.f132c.F();
        D d3 = mVar2.f132c;
        boolean z2 = (zF && d3.E()) ? false : true;
        boolean zIsEmpty = region.isEmpty();
        int i2 = mVar.f136g;
        int i3 = mVar2.f136g;
        if (!zIsEmpty || i3 == i2) {
            if (!z2 || mVar2.f134e) {
                i iVar = mVar2.f133d;
                boolean z3 = iVar.f126i;
                Object obj = mVar2.a;
                if (z3 && (objE = K1.j.E(d3)) != null) {
                    obj = objE;
                }
                V.n nVar = ((V.n) obj).f3044h;
                Object obj2 = iVar.f125h.get(h.f101b);
                if (obj2 == null) {
                    obj2 = null;
                }
                boolean z4 = obj2 != null;
                boolean z5 = nVar.f3044h.f3055t;
                d dVar = d.f4365e;
                if (z5) {
                    if (z4) {
                        p052t0.Z zR = AbstractC0534f.r(nVar, 8);
                        if (zR.Q0().f3055t) {
                            r rVarG = V.g(zR);
                            b bVar = zR.f6796G;
                            if (bVar == null) {
                                bVar = new b();
                                bVar.a = 0.0f;
                                bVar.f4362b = 0.0f;
                                bVar.f4363c = 0.0f;
                                bVar.f4364d = 0.0f;
                                zR.f6796G = bVar;
                            }
                            long jG0 = zR.G0(zR.P0());
                            bVar.a = -f.d(jG0);
                            bVar.f4362b = -f.b(jG0);
                            bVar.f4363c = f.d(jG0) + zR.X();
                            bVar.f4364d = f.b(jG0) + ((int) (zR.f6276j & 4294967295L));
                            while (true) {
                                if (zR == rVarG) {
                                    dVar = new d(bVar.a, bVar.f4362b, bVar.f4363c, bVar.f4364d);
                                    break;
                                }
                                zR.f1(bVar, false, true);
                                if (bVar.b()) {
                                    break;
                                }
                                zR = zR.f6806v;
                                F1.j.b(zR);
                            }
                        }
                    } else {
                        p052t0.Z zR2 = AbstractC0534f.r(nVar, 8);
                        dVar = V.g(zR2).d(zR2, true);
                    }
                }
                int iRound = Math.round(dVar.a);
                int iRound2 = Math.round(dVar.f4366b);
                int iRound3 = Math.round(dVar.f4367c);
                int iRound4 = Math.round(dVar.f4368d);
                region2.set(iRound, iRound2, iRound3, iRound4);
                if (i3 == i2) {
                    i3 = -1;
                }
                if (!region2.op(region, Region.Op.INTERSECT)) {
                    if (mVar2.f134e) {
                        m mVarJ = mVar2.j();
                        d dVarE = (mVarJ == null || (d2 = mVarJ.f132c) == null || !d2.F()) ? f7125d : mVarJ.e();
                        qVar.i(i3, new H0(mVar2, new Rect(Math.round(dVarE.a), Math.round(dVarE.f4366b), Math.round(dVarE.f4367c), Math.round(dVarE.f4368d))));
                        return;
                    } else {
                        if (i3 == -1) {
                            qVar.i(i3, new H0(mVar2, region2.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                qVar.i(i3, new H0(mVar2, region2.getBounds()));
                List listH = m.h(mVar2, true, 4);
                for (int size = listH.size() - 1; -1 < size; size--) {
                    o(region, mVar, qVar, (m) listH.get(size), region2);
                }
                if (r(mVar2)) {
                    region.op(iRound, iRound2, iRound3, iRound4, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static final H p(i iVar) {
        E1.c cVar;
        ArrayList arrayList = new ArrayList();
        t tVar = h.a;
        a aVar = (a) H1.a.y(iVar, h.a);
        if (aVar == null || (cVar = (E1.c) aVar.f90b) == null || !((Boolean) cVar.k(arrayList)).booleanValue()) {
            return null;
        }
        return (H) arrayList.get(0);
    }

    public static final boolean q(float[] fArr, float[] fArr2) {
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = fArr[6];
        float f9 = fArr[7];
        float f10 = fArr[8];
        float f11 = fArr[9];
        float f12 = fArr[10];
        float f13 = fArr[11];
        float f14 = fArr[12];
        float f15 = fArr[13];
        float f16 = fArr[14];
        float f17 = fArr[15];
        float f18 = (f2 * f7) - (f3 * f6);
        float f19 = (f2 * f8) - (f4 * f6);
        float f20 = (f2 * f9) - (f5 * f6);
        float f21 = (f3 * f8) - (f4 * f7);
        float f22 = (f3 * f9) - (f5 * f7);
        float f23 = (f4 * f9) - (f5 * f8);
        float f24 = (f10 * f15) - (f11 * f14);
        float f25 = (f10 * f16) - (f12 * f14);
        float f26 = (f10 * f17) - (f13 * f14);
        float f27 = (f11 * f16) - (f12 * f15);
        float f28 = (f11 * f17) - (f13 * f15);
        float f29 = (f12 * f17) - (f13 * f16);
        float f30 = (f23 * f24) + (((f21 * f26) + ((f20 * f27) + ((f18 * f29) - (f19 * f28)))) - (f22 * f25));
        if (f30 == 0.0f) {
            return false;
        }
        float f31 = 1.0f / f30;
        fArr2[0] = ((f9 * f27) + ((f7 * f29) - (f8 * f28))) * f31;
        fArr2[1] = (((f4 * f28) + ((-f3) * f29)) - (f5 * f27)) * f31;
        fArr2[2] = ((f17 * f21) + ((f15 * f23) - (f16 * f22))) * f31;
        fArr2[3] = (((f12 * f22) + ((-f11) * f23)) - (f13 * f21)) * f31;
        float f32 = -f6;
        fArr2[4] = (((f8 * f26) + (f32 * f29)) - (f9 * f25)) * f31;
        fArr2[5] = ((f5 * f25) + ((f29 * f2) - (f4 * f26))) * f31;
        float f33 = -f14;
        fArr2[6] = (((f16 * f20) + (f33 * f23)) - (f17 * f19)) * f31;
        fArr2[7] = ((f13 * f19) + ((f23 * f10) - (f12 * f20))) * f31;
        fArr2[8] = ((f9 * f24) + ((f6 * f28) - (f7 * f26))) * f31;
        fArr2[9] = (((f26 * f3) + ((-f2) * f28)) - (f5 * f24)) * f31;
        fArr2[10] = ((f17 * f18) + ((f14 * f22) - (f15 * f20))) * f31;
        fArr2[11] = (((f20 * f11) + ((-f10) * f22)) - (f13 * f18)) * f31;
        fArr2[12] = (((f7 * f25) + (f32 * f27)) - (f8 * f24)) * f31;
        fArr2[13] = ((f4 * f24) + ((f2 * f27) - (f3 * f25))) * f31;
        fArr2[14] = (((f15 * f19) + (f33 * f21)) - (f16 * f18)) * f31;
        fArr2[15] = ((f12 * f18) + ((f10 * f21) - (f11 * f19))) * f31;
        return true;
    }

    public static final boolean r(m mVar) {
        i iVar = mVar.f133d;
        if (!iVar.f126i) {
            Set setKeySet = iVar.f125h.keySet();
            if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    if (((t) it.next()).f182c) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean s(F f2, float f3, float f4, G g2, G g3) {
        boolean zU;
        if (!(f2 instanceof p006c0.D)) {
            if (!(f2 instanceof E)) {
                if (f2 instanceof C) {
                    return t(((C) f2).a, f3, f4, g2, g3);
                }
                throw new C0183q();
            }
            e eVar = ((E) f2).a;
            if (f3 < eVar.a) {
                return false;
            }
            float f5 = eVar.f4370c;
            if (f3 >= f5) {
                return false;
            }
            float f6 = eVar.f4369b;
            if (f4 < f6) {
                return false;
            }
            float f7 = eVar.f4371d;
            if (f4 >= f7) {
                return false;
            }
            long j2 = eVar.f4372e;
            float fB = p003b0.a.b(j2);
            long j3 = eVar.f4373f;
            if (p003b0.a.b(j3) + fB <= eVar.b()) {
                long j4 = eVar.f4375h;
                float fB2 = p003b0.a.b(j4);
                long j5 = eVar.f4374g;
                if (p003b0.a.b(j5) + fB2 <= eVar.b()) {
                    if (p003b0.a.c(j4) + p003b0.a.c(j2) <= eVar.a()) {
                        if (p003b0.a.c(j5) + p003b0.a.c(j3) <= eVar.a()) {
                            float fB3 = p003b0.a.b(j2);
                            float f8 = eVar.a;
                            float f9 = fB3 + f8;
                            float fC = p003b0.a.c(j2) + f6;
                            float fB4 = f5 - p003b0.a.b(j3);
                            float fC2 = p003b0.a.c(j3) + f6;
                            float fB5 = f5 - p003b0.a.b(j5);
                            float fC3 = f7 - p003b0.a.c(j5);
                            float fC4 = f7 - p003b0.a.c(j4);
                            float fB6 = f8 + p003b0.a.b(j4);
                            if (f3 < f9 && f4 < fC) {
                                zU = u(f3, f4, eVar.f4372e, f9, fC);
                            } else if (f3 < fB6 && f4 > fC4) {
                                zU = u(f3, f4, eVar.f4375h, fB6, fC4);
                            } else if (f3 > fB4 && f4 < fC2) {
                                zU = u(f3, f4, eVar.f4373f, fB4, fC2);
                            } else if (f3 > fB5 && f4 > fC3) {
                                zU = u(f3, f4, eVar.f4374g, fB5, fC3);
                            }
                            return zU;
                        }
                    }
                }
            }
            G gH = g3 == null ? I.h() : g3;
            G.b(gH, eVar);
            return t(gH, f3, f4, g2, g3);
        }
        d dVar = ((p006c0.D) f2).a;
        if (dVar.a > f3 || f3 >= dVar.f4367c || dVar.f4366b > f4 || f4 >= dVar.f4368d) {
            return false;
        }
        return true;
    }

    public static final boolean t(G g2, float f2, float f3, G g3, G g4) {
        d dVar = new d(f2 - 0.005f, f3 - 0.005f, f2 + 0.005f, f3 + 0.005f);
        if (g3 == null) {
            g3 = I.h();
        }
        G.a(g3, dVar);
        if (g4 == null) {
            g4 = I.h();
        }
        C0307i c0307i = (C0307i) g4;
        c0307i.d(g2, g3, 1);
        boolean zIsEmpty = c0307i.a.isEmpty();
        c0307i.e();
        ((C0307i) g3).e();
        return !zIsEmpty;
    }

    public static final boolean u(float f2, float f3, long j2, float f4, float f5) {
        float f6 = f2 - f4;
        float f7 = f3 - f5;
        float fB = p003b0.a.b(j2);
        float fC = p003b0.a.c(j2);
        return ((f7 * f7) / (fC * fC)) + ((f6 * f6) / (fB * fB)) <= 1.0f;
    }

    public static final void v(float[] fArr, float[] fArr2) {
        float fM = m(fArr2, 0, fArr, 0);
        float fM2 = m(fArr2, 0, fArr, 1);
        float fM3 = m(fArr2, 0, fArr, 2);
        float fM4 = m(fArr2, 0, fArr, 3);
        float fM5 = m(fArr2, 1, fArr, 0);
        float fM6 = m(fArr2, 1, fArr, 1);
        float fM7 = m(fArr2, 1, fArr, 2);
        float fM8 = m(fArr2, 1, fArr, 3);
        float fM9 = m(fArr2, 2, fArr, 0);
        float fM10 = m(fArr2, 2, fArr, 1);
        float fM11 = m(fArr2, 2, fArr, 2);
        float fM12 = m(fArr2, 2, fArr, 3);
        float fM13 = m(fArr2, 3, fArr, 0);
        float fM14 = m(fArr2, 3, fArr, 1);
        float fM15 = m(fArr2, 3, fArr, 2);
        float fM16 = m(fArr2, 3, fArr, 3);
        fArr[0] = fM;
        fArr[1] = fM2;
        fArr[2] = fM3;
        fArr[3] = fM4;
        fArr[4] = fM5;
        fArr[5] = fM6;
        fArr[6] = fM7;
        fArr[7] = fM8;
        fArr[8] = fM9;
        fArr[9] = fM10;
        fArr[10] = fM11;
        fArr[11] = fM12;
        fArr[12] = fM13;
        fArr[13] = fM14;
        fArr[14] = fM15;
        fArr[15] = fM16;
    }

    public static final R0.k w(C0584c0 c0584c0, int i2) {
        Object next;
        Iterator<T> it = c0584c0.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((D) ((Map.Entry) next).getKey()).f6652i != i2);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (R0.k) entry.getValue();
        }
        return null;
    }

    public static final String x(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }

    public static final String y(int i2) {
        if (A0.f.a(i2, 0)) {
            return "android.widget.Button";
        }
        if (A0.f.a(i2, 1)) {
            return "android.widget.CheckBox";
        }
        if (A0.f.a(i2, 3)) {
            return "android.widget.RadioButton";
        }
        if (A0.f.a(i2, 5)) {
            return "android.widget.ImageView";
        }
        if (A0.f.a(i2, 6)) {
            return "android.widget.Spinner";
        }
        return null;
    }

    public static void z(View view) {
        try {
            if (!O0.f7159z) {
                O0.f7159z = true;
                O0.f7157x = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                O0.f7158y = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                Method method = O0.f7157x;
                if (method != null) {
                    method.setAccessible(true);
                }
                Field field = O0.f7158y;
                if (field != null) {
                    field.setAccessible(true);
                }
            }
            Field field2 = O0.f7158y;
            if (field2 != null) {
                field2.setBoolean(view, true);
            }
            Method method2 = O0.f7157x;
            if (method2 != null) {
                method2.invoke(view, null);
            }
        } catch (Throwable unused) {
            O0.f7155A = true;
        }
    }
}
