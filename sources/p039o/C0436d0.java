package p039o;

import A.G;
import E1.c;
import E1.e;
import F1.k;
import I0.q;
import J.C0139p0;
import J.InterfaceC0119f0;
import L.d;
import O0.a;
import O0.h;
import Y1.C0250n;
import android.content.Context;
import android.view.Choreographer;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputConnection;
import androidx.lifecycle.EnumC0289o;
import androidx.lifecycle.v;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import p007c1.AbstractC0329l;
import p007c1.r;
import p033m.h0;
import p044q.j;
import p045r.D;
import p045r.W;
import p046r0.O;
import p046r0.P;
import p050s1.f;
import p050s1.m;
import p051t.b;
import p051t.o;
import p051t.t;
import p052t0.Y;
import p054u.T;
import p055u0.C0600k0;
import p055u0.C0601l;
import p055u0.C0617t0;
import p055u0.I0;
import p055u0.h1;
import p055u0.i1;
import p066y.H;

/* JADX INFO: renamed from: o.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0436d0 extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5956i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f5957j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f5958k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0436d0(Object obj, int i2, Object obj2) {
        super(1);
        this.f5956i = i2;
        this.f5957j = obj;
        this.f5958k = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002e  */
    @Override // E1.c
    public final Object k(Object obj) {
        int i2;
        long jA;
        InputConnection inputConnection;
        boolean z2;
        boolean zD;
        int i3 = 6;
        int i4 = 5;
        int i5 = 1;
        switch (this.f5956i) {
            case 0:
                long j2 = ((C0464s) obj).a;
                if (((C0469u0) this.f5958k).f6065d == N.f5873i) {
                    i2 = 1;
                    jA = p003b0.c.a(j2, 0.0f, 1);
                } else {
                    i2 = 1;
                    jA = p003b0.c.a(j2, 0.0f, 2);
                }
                C0469u0 c0469u0 = ((C0463r0) this.f5957j).a;
                c0469u0.f6068g = i2;
                h0 h0Var = c0469u0.f6063b;
                if (h0Var == null || !(c0469u0.a.a() || c0469u0.a.e())) {
                    C0469u0.a(c0469u0, c0469u0.f6069h, jA, 1);
                } else {
                    h0Var.b(jA, c0469u0.f6068g, c0469u0.f6071j);
                }
                return m.a;
            case 1:
                ((Number) obj).longValue();
                X0 x2 = (X0) this.f5957j;
                float f2 = x2.f5939e;
                x2.f5939e = 0.0f;
                ((c) this.f5958k).k(Float.valueOf(f2));
                return m.a;
            case 2:
                W w2 = (W) this.f5957j;
                int i6 = w2.f6186s;
                View view = (View) this.f5958k;
                if (i6 == 0) {
                    int i7 = r.a;
                    D d2 = w2.f6187t;
                    AbstractC0329l.u(view, d2);
                    if (view.isAttachedToWindow()) {
                        view.requestApplyInsets();
                    }
                    view.addOnAttachStateChangeListener(d2);
                    r.b(view, d2);
                }
                w2.f6186s++;
                return new C0250n(w2, i4, view);
            case 3:
                O.m mVarB = ((t) this.f5957j).b(((Number) obj).intValue());
                List list = (List) mVarB.f2368b;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                int i8 = mVarB.a;
                int i9 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    int i11 = (int) ((b) list.get(i10)).a;
                    arrayList.add(new f(Integer.valueOf(i8), new a(((p051t.k) this.f5958k).a(i9, i11))));
                    i8++;
                    i9 += i11;
                }
                return arrayList;
            case 4:
                O o2 = (O) obj;
                List list2 = (List) this.f5957j;
                int size2 = list2.size();
                for (int i12 = 0; i12 < size2; i12 += i5) {
                    o oVar = (o) list2.get(i12);
                    if (oVar.f6585o == Integer.MIN_VALUE) {
                        throw new IllegalArgumentException("position() should be called first".toString());
                    }
                    List list3 = oVar.f6577g;
                    int size3 = list3.size();
                    int i13 = 0;
                    while (i13 < size3) {
                        P p = (P) list3.get(i13);
                        boolean z3 = oVar.f6573c;
                        if (z3) {
                            int i14 = p.f6275i;
                        } else {
                            int i15 = p.f6274h;
                        }
                        long jB = oVar.f6586q;
                        oVar.f6580j.a(i13, oVar.f6572b);
                        if (oVar.f6575e) {
                            jB = H1.a.b(z3 ? (int) (jB >> 32) : (oVar.f6585o - ((int) (jB >> 32))) - (z3 ? p.f6275i : p.f6274h), z3 ? (oVar.f6585o - ((int) (4294967295L & jB))) - (z3 ? p.f6275i : p.f6274h) : (int) (4294967295L & jB));
                        } else {
                            size3 = size3;
                        }
                        long jC = h.c(jB, oVar.f6578h);
                        if (z3) {
                            O.j(o2, p, jC);
                        } else {
                            O.h(o2, p, jC);
                        }
                        i13++;
                        size3 = size3;
                        i5 = 1;
                    }
                }
                ((InterfaceC0119f0) this.f5958k).getValue();
                return m.a;
            case 5:
                T t2 = (T) this.f5957j;
                LinkedHashSet linkedHashSet = t2.f6969c;
                Object obj2 = this.f5958k;
                linkedHashSet.remove(obj2);
                return new C0250n(t2, i3, obj2);
            case 6:
                Context context = (Context) this.f5957j;
                Context applicationContext = context.getApplicationContext();
                p055u0.O o3 = (p055u0.O) this.f5958k;
                applicationContext.registerComponentCallbacks(o3);
                return new C0250n(context, 7, o3);
            case 7:
                Context context2 = (Context) this.f5957j;
                Context applicationContext2 = context2.getApplicationContext();
                p055u0.P p2 = (p055u0.P) this.f5958k;
                applicationContext2.registerComponentCallbacks(p2);
                return new C0250n(context2, 8, p2);
            case 8:
                return new C0617t0((G) this.f5957j, new Y((p055u0.T) this.f5958k, 2));
            case 9:
                C0617t0 c0617t0 = (C0617t0) this.f5957j;
                synchronized (c0617t0.f7337c) {
                    try {
                        c0617t0.f7339e = true;
                        d dVar = c0617t0.f7338d;
                        int i16 = dVar.f2163j;
                        if (i16 > 0) {
                            Object[] objArr = dVar.f2161h;
                            int i17 = 0;
                            do {
                                q qVar = (q) ((WeakReference) objArr[i17]).get();
                                if (qVar != null && (inputConnection = qVar.f1706b) != null) {
                                    qVar.a(inputConnection);
                                    qVar.f1706b = null;
                                }
                                i17++;
                            } while (i17 < i16);
                        }
                        c0617t0.f7338d.g();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ((p055u0.T) this.f5958k).f7182i.a.b();
                return m.a;
            case 10:
                p055u0.Y y2 = (p055u0.Y) this.f5957j;
                Choreographer.FrameCallback frameCallback = (Choreographer.FrameCallback) this.f5958k;
                synchronized (y2.f7199l) {
                    y2.f7201n.remove(frameCallback);
                }
                return m.a;
            case 11:
                ((Choreographer) ((C0139p0) this.f5957j).f1940i).removeFrameCallback((Choreographer.FrameCallback) this.f5958k);
                return m.a;
            case 12:
                C0601l c0601l = (C0601l) obj;
                i1 i1Var = (i1) this.f5957j;
                if (!i1Var.f7280j) {
                    v vVarC = c0601l.a.c();
                    e eVar = (e) this.f5958k;
                    i1Var.f7282l = eVar;
                    if (i1Var.f7281k == null) {
                        i1Var.f7281k = vVarC;
                        vVarC.a(i1Var);
                    } else if (vVarC.f4287c.compareTo(EnumC0289o.f4281j) >= 0) {
                        i1Var.f7279i.e(new R.a(-2000640158, new h1(i1Var, eVar, i5), true));
                    }
                }
                return m.a;
            case 13:
                KeyEvent keyEvent = ((p031l0.b) obj).a;
                if (((p066y.T) this.f5957j).a() == H.f7524i && keyEvent.getKeyCode() == 4 && S1.a.w(p031l0.c.G(keyEvent), 1)) {
                    ((C.Y) this.f5958k).g(null);
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            case 14:
                KeyEvent keyEvent2 = ((p031l0.b) obj).a;
                InputDevice device = keyEvent2.getDevice();
                if (device == null || !device.supportsSource(513) || device.isVirtual() || !S1.a.w(p031l0.c.G(keyEvent2), 2) || keyEvent2.getSource() == 257) {
                    zD = false;
                } else {
                    boolean zI = p066y.O.i(keyEvent2, 19);
                    p000a0.h hVar = (p000a0.h) this.f5957j;
                    if (zI) {
                        zD = ((androidx.compose.ui.focus.b) hVar).d(5);
                    } else if (p066y.O.i(keyEvent2, 20)) {
                        zD = ((androidx.compose.ui.focus.b) hVar).d(6);
                    } else if (p066y.O.i(keyEvent2, 21)) {
                        zD = ((androidx.compose.ui.focus.b) hVar).d(3);
                    } else if (p066y.O.i(keyEvent2, 22)) {
                        zD = ((androidx.compose.ui.focus.b) hVar).d(4);
                    } else if (p066y.O.i(keyEvent2, 23)) {
                        I0 i18 = ((p066y.T) this.f5958k).f7552c;
                        if (i18 != null) {
                            ((C0600k0) i18).b();
                        }
                        zD = true;
                    } else {
                        zD = false;
                    }
                }
                return Boolean.valueOf(zD);
            default:
                return new C0250n((InterfaceC0119f0) this.f5957j, 9, (j) this.f5958k);
        }
    }
}
