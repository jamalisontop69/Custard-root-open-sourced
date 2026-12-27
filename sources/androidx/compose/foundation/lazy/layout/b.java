package androidx.compose.foundation.lazy.layout;

import A.z;
import C.H;
import E1.e;
import E1.f;
import F1.k;
import G.C0081k;
import J.C0132m;
import J.InterfaceC0119f0;
import J.W0;
import J.Z;
import J.r;
import V.o;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Arrays;
import p030l.C0373a;
import p046r0.V;
import p046r0.Y;
import p050s1.m;
import p054u.C0576w;
import p054u.J;
import p054u.K;
import p054u.RunnableC0556b;
import p054u.X;

/* JADX INFO: loaded from: classes.dex */
public final class b extends k implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ J f4089i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ o f4090j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ e f4091k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ W0 f4092l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(J j2, o oVar, e eVar, InterfaceC0119f0 interfaceC0119f0) {
        super(3);
        this.f4089i = j2;
        this.f4090j = oVar;
        this.f4091k = eVar;
        this.f4092l = interfaceC0119f0;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        o oVarG;
        Object obj4;
        S.c cVar = (S.c) obj;
        r rVar = (r) obj2;
        ((Number) obj3).intValue();
        Object objK = rVar.K();
        Z z2 = C0132m.a;
        if (objK == z2) {
            objK = new C0576w(cVar, new H((InterfaceC0119f0) this.f4092l, 7));
            rVar.e0(objK);
        }
        C0576w c0576w = (C0576w) objK;
        Object objK2 = rVar.K();
        if (objK2 == z2) {
            objK2 = new Y(new z(c0576w));
            rVar.e0(objK2);
        }
        Y y2 = (Y) objK2;
        J j2 = this.f4089i;
        if (j2 != null) {
            rVar.U(205264983);
            rVar.U(6622915);
            p054u.z zVar = X.a;
            if (zVar != null) {
                rVar.U(1213893039);
                rVar.r(false);
                obj4 = zVar;
            } else {
                rVar.U(1213931944);
                View view = (View) rVar.l(AndroidCompositionLocals_androidKt.f4212f);
                boolean zG = rVar.g(view);
                Object objK3 = rVar.K();
                if (zG || objK3 == z2) {
                    objK3 = new RunnableC0556b(view);
                    rVar.e0(objK3);
                }
                rVar.r(false);
                obj4 = (RunnableC0556b) objK3;
            }
            rVar.r(false);
            Object[] objArr = {j2, c0576w, y2, obj4};
            boolean zG2 = rVar.g(j2) | rVar.i(c0576w) | rVar.i(y2) | rVar.i(obj4);
            Object objK4 = rVar.K();
            if (zG2 || objK4 == z2) {
                C0373a c0373a = new C0373a(j2, c0576w, y2, obj4, 3);
                rVar.e0(c0373a);
                objK4 = c0373a;
            }
            E1.c cVar2 = (E1.c) objK4;
            boolean zG3 = false;
            for (Object obj5 : Arrays.copyOf(objArr, 4)) {
                zG3 |= rVar.g(obj5);
            }
            Object objK5 = rVar.K();
            if (zG3 || objK5 == z2) {
                rVar.e0(new J.J(cVar2));
            }
            rVar.r(false);
        } else {
            rVar.U(205858881);
            rVar.r(false);
        }
        int i2 = K.f6949b;
        o oVar = this.f4090j;
        if (j2 != null && (oVarG = oVar.g(new TraversablePrefetchStateModifierElement(j2))) != null) {
            oVar = oVarG;
        }
        boolean zG4 = rVar.g(c0576w);
        e eVar = this.f4091k;
        boolean zG5 = zG4 | rVar.g(eVar);
        Object objK6 = rVar.K();
        if (zG5 || objK6 == z2) {
            objK6 = new C0081k(c0576w, 9, eVar);
            rVar.e0(objK6);
        }
        V.c(y2, oVar, (e) objK6, rVar, 8);
        return m.a;
    }
}
