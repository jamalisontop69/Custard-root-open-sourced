package androidx.compose.ui.platform;

import E1.c;
import E1.e;
import F1.j;
import G.E0;
import H.g;
import J.AbstractC0146t0;
import J.B;
import J.C0114d;
import J.C0132m;
import J.C0148u0;
import J.C0152w0;
import J.InterfaceC0119f0;
import J.X0;
import J.Z;
import J.r;
import S.k;
import S.l;
import S.m;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.F;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import konata.app.R;
import p029k1.b;
import p039o.C0436d0;
import p041o1.f;
import p053t1.C0554a;
import p055u0.AbstractC0596i0;
import p055u0.C0601l;
import p055u0.C0602l0;
import p055u0.C0604m0;
import p055u0.C0605n;
import p055u0.C0618u;
import p055u0.N;
import p055u0.O;
import p055u0.P;
import p067y0.d;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidCompositionLocals_androidKt {
    public static final B a = new B(N.f7136j, Z.f1892m);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final X0 f4208b = new X0(N.f7137k);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final X0 f4209c = new X0(N.f7138l);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final X0 f4210d = new X0(N.f7139m);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final X0 f4211e = new X0(N.f7140n);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final X0 f4212f = new X0(N.f7141o);

    public static final void a(C0618u c0618u, e eVar, r rVar, int i2) {
        LinkedHashMap linkedHashMap;
        boolean z2;
        int i3 = 4;
        rVar.W(1396852028);
        int i4 = (i2 & 6) == 0 ? (rVar.i(c0618u) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i4 |= rVar.i(eVar) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && rVar.A()) {
            rVar.P();
        } else {
            Context context = c0618u.getContext();
            Object objK = rVar.K();
            Object obj = C0132m.a;
            if (objK == obj) {
                objK = C0114d.M(new Configuration(context.getResources().getConfiguration()), Z.f1892m);
                rVar.e0(objK);
            }
            InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) objK;
            Object objK2 = rVar.K();
            if (objK2 == obj) {
                objK2 = new C0554a(interfaceC0119f0, i3);
                rVar.e0(objK2);
            }
            c0618u.setConfigurationChangeObserver((c) objK2);
            Object objK3 = rVar.K();
            if (objK3 == obj) {
                objK3 = new p055u0.Z();
                rVar.e0(objK3);
            }
            p055u0.Z z3 = (p055u0.Z) objK3;
            C0601l viewTreeOwners = c0618u.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            Object objK4 = rVar.K();
            f fVar = viewTreeOwners.f7283b;
            if (objK4 == obj) {
                Object parent = c0618u.getParent();
                j.c(parent, "null cannot be cast to non-null type android.view.View");
                View view = (View) parent;
                Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
                String strValueOf = tag instanceof String ? (String) tag : null;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(view.getId());
                }
                String str = k.class.getSimpleName() + ':' + strValueOf;
                p041o1.e eVarB = fVar.b();
                Bundle bundleA = eVarB.a(str);
                if (bundleA != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str2 : bundleA.keySet()) {
                        ArrayList parcelableArrayList = bundleA.getParcelableArrayList(str2);
                        j.c(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }");
                        linkedHashMap.put(str2, parcelableArrayList);
                        bundleA = bundleA;
                    }
                } else {
                    linkedHashMap = null;
                }
                C0605n c0605n = C0605n.f7295m;
                X0 x2 = m.a;
                l lVar = new l(linkedHashMap, c0605n);
                try {
                    eVarB.c(str, new F(lVar, 2));
                    z2 = true;
                } catch (IllegalArgumentException unused) {
                    z2 = false;
                }
                Object c0602l0 = new C0602l0(lVar, new C0604m0(z2, eVarB, str));
                rVar.e0(c0602l0);
                objK4 = c0602l0;
            }
            Object obj2 = (C0602l0) objK4;
            p050s1.m mVar = p050s1.m.a;
            boolean zI = rVar.i(obj2);
            Object objK5 = rVar.K();
            if (zI || objK5 == obj) {
                objK5 = new C0554a(obj2, 5);
                rVar.e0(objK5);
            }
            C0114d.c(mVar, (c) objK5, rVar);
            Configuration configuration = (Configuration) interfaceC0119f0.getValue();
            Object objK6 = rVar.K();
            if (objK6 == obj) {
                objK6 = new p067y0.c();
                rVar.e0(objK6);
            }
            p067y0.c cVar = (p067y0.c) objK6;
            Object objK7 = rVar.K();
            Object obj3 = objK7;
            if (objK7 == obj) {
                Configuration configuration2 = new Configuration();
                if (configuration != null) {
                    configuration2.setTo(configuration);
                }
                rVar.e0(configuration2);
                obj3 = configuration2;
            }
            Configuration configuration3 = (Configuration) obj3;
            Object objK8 = rVar.K();
            if (objK8 == obj) {
                objK8 = new O(configuration3, cVar);
                rVar.e0(objK8);
            }
            O o2 = (O) objK8;
            boolean zI2 = rVar.i(context);
            Object objK9 = rVar.K();
            if (zI2 || objK9 == obj) {
                objK9 = new C0436d0(context, 6, o2);
                rVar.e0(objK9);
            }
            C0114d.c(cVar, (c) objK9, rVar);
            Object objK10 = rVar.K();
            if (objK10 == obj) {
                objK10 = new d();
                rVar.e0(objK10);
            }
            d dVar = (d) objK10;
            Object objK11 = rVar.K();
            if (objK11 == obj) {
                objK11 = new P(dVar);
                rVar.e0(objK11);
            }
            P p = (P) objK11;
            boolean zI3 = rVar.i(context);
            Object objK12 = rVar.K();
            if (zI3 || objK12 == obj) {
                objK12 = new C0436d0(context, 7, p);
                rVar.e0(objK12);
            }
            C0114d.c(dVar, (c) objK12, rVar);
            AbstractC0146t0 abstractC0146t0 = AbstractC0596i0.f7277t;
            C0114d.b(new C0148u0[]{a.a((Configuration) interfaceC0119f0.getValue()), f4208b.a(context), b.a.a(viewTreeOwners.a), f4211e.a(fVar), m.a.a(obj2), f4212f.a(c0618u.getView()), f4209c.a(cVar), f4210d.a(dVar), abstractC0146t0.a(Boolean.valueOf(((Boolean) rVar.l(abstractC0146t0)).booleanValue() | c0618u.getScrollCaptureInProgress$ui_release()))}, R.f.b(1471621628, new g(c0618u, z3, eVar, 4), rVar), rVar, 56);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new E0(i2, 8, c0618u, eVar);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    public static final AbstractC0146t0 getLocalLifecycleOwner() {
        return b.a;
    }
}
