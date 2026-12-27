package p053t1;

import A0.i;
import C.E;
import C.InterfaceC0025n;
import E1.c;
import E1.e;
import F1.j;
import F1.k;
import I0.q;
import J.B;
import J.C0127j0;
import J.InterfaceC0119f0;
import O1.g;
import S0.C0204a;
import android.content.res.Configuration;
import android.os.CancellationSignal;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.lang.ref.WeakReference;
import java.util.Map;
import p006c0.InterfaceC0315q;
import p010e0.d;
import p013f0.b;
import p046r0.V;
import p046r0.r;
import p050s1.m;
import p054u.C0575v;
import p054u.F;
import p055u0.AbstractC0612q0;
import p055u0.C0602l0;
import p055u0.C0613r0;
import p055u0.C0617t0;
import p066y.G;
import p066y.p0;

/* JADX INFO: renamed from: t1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0554a extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6898i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f6899j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0554a(Object obj, int i2) {
        super(1);
        this.f6898i = i2;
        this.f6899j = obj;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        int i2 = 0;
        m mVar = m.a;
        Object obj2 = this.f6899j;
        switch (this.f6898i) {
            case 0:
                return obj == ((b) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                j.e(entry, "it");
                f fVar = (f) obj2;
                fVar.getClass();
                StringBuilder sb = new StringBuilder();
                Object key = entry.getKey();
                sb.append(key == fVar ? "(this Map)" : String.valueOf(key));
                sb.append('=');
                Object value = entry.getValue();
                sb.append(value != fVar ? String.valueOf(value) : "(this Map)");
                return sb.toString();
            case 2:
                return new C0204a((C0575v) obj2, 5);
            case 3:
                return new C0204a((F) obj2, 7);
            case 4:
                Configuration configuration = new Configuration((Configuration) obj);
                B b2 = AndroidCompositionLocals_androidKt.a;
                ((InterfaceC0119f0) obj2).setValue(configuration);
                return mVar;
            case 5:
                return new C0204a((C0602l0) obj2, 8);
            case 6:
                if (AbstractC0612q0.f7308b.compareAndSet(false, true)) {
                    ((g) obj2).y(mVar);
                }
                return mVar;
            case 7:
                d dVar = (d) obj;
                InterfaceC0315q interfaceC0315qD = dVar.B().d();
                e eVar = ((C0613r0) obj2).f7315k;
                if (eVar != null) {
                    eVar.i(interfaceC0315qD, (b) dVar.B().f1704b);
                }
                return mVar;
            case 8:
                q qVar = (q) obj;
                InputConnection inputConnection = qVar.f1706b;
                if (inputConnection != null) {
                    qVar.a(inputConnection);
                    qVar.f1706b = null;
                }
                C0617t0 c0617t0 = (C0617t0) obj2;
                L.d dVar2 = c0617t0.f7338d;
                int i3 = dVar2.f2163j;
                if (i3 > 0) {
                    Object[] objArr = dVar2.f2161h;
                    while (!j.a((WeakReference) objArr[i2], qVar)) {
                        i2++;
                        if (i2 >= i3) {
                            i2 = -1;
                        }
                    }
                } else {
                    i2 = -1;
                }
                L.d dVar3 = c0617t0.f7338d;
                if (i2 >= 0) {
                    dVar3.n(i2);
                }
                if (dVar3.k()) {
                    c0617t0.f7336b.b();
                }
                return mVar;
            case 9:
                ((i) obj).c(C.F.f278c, new E(G.f7519h, ((InterfaceC0025n) obj2).a(), 2, true));
                return mVar;
            case 10:
                float[] fArr = ((p006c0.B) obj).a;
                r rVar = (r) obj2;
                if (rVar.M()) {
                    V.g(rVar).b(rVar, fArr);
                }
                return mVar;
            case 11:
                float fFloatValue = ((Number) obj).floatValue();
                p0 p0Var = (p0) obj2;
                float fG = p0Var.a.g() + fFloatValue;
                C0127j0 c0127j0 = p0Var.f7755b;
                float fG2 = c0127j0.g();
                C0127j0 c0127j1 = p0Var.a;
                if (fG > fG2) {
                    fFloatValue = c0127j0.g() - c0127j1.g();
                } else if (fG < 0.0f) {
                    fFloatValue = -c0127j1.g();
                }
                c0127j1.h(c0127j1.g() + fFloatValue);
                return Float.valueOf(fFloatValue);
            default:
                if (((Throwable) obj) != null) {
                    ((CancellationSignal) obj2).cancel();
                }
                return mVar;
        }
    }
}
