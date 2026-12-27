package p045r;

import E1.c;
import J.C0114d;
import J.C0132m;
import J.r;
import O0.b;
import O0.k;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.WeakHashMap;
import p039o.C0436d0;

/* JADX INFO: renamed from: r.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0479b implements InterfaceC0483f {
    public final /* synthetic */ int a;

    public /* synthetic */ C0479b(int i2) {
        this.a = i2;
    }

    public static final C0478a b(String str, int i2) {
        WeakHashMap weakHashMap = W.f6169u;
        return new C0478a(str, i2);
    }

    public static final U d(String str, int i2) {
        WeakHashMap weakHashMap = W.f6169u;
        return new U(new F(0, 0, 0, 0), str);
    }

    public static W e(r rVar) {
        W w2;
        View view = (View) rVar.l(AndroidCompositionLocals_androidKt.f4212f);
        WeakHashMap weakHashMap = W.f6169u;
        synchronized (weakHashMap) {
            try {
                Object w3 = weakHashMap.get(view);
                if (w3 == null) {
                    w3 = new W(view);
                    weakHashMap.put(view, w3);
                }
                w2 = (W) w3;
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean zI = rVar.i(w2) | rVar.i(view);
        Object objK = rVar.K();
        if (zI || objK == C0132m.a) {
            objK = new C0436d0(w2, 2, view);
            rVar.e0(objK);
        }
        C0114d.c(w2, (c) objK, rVar);
        return w2;
    }

    @Override // p045r.InterfaceC0483f
    public void c(b bVar, int i2, int[] iArr, k kVar, int[] iArr2) {
        switch (this.a) {
            case 0:
                AbstractC0488k.b(iArr, iArr2, false);
                break;
            case 1:
                AbstractC0488k.c(i2, iArr, iArr2, false);
                break;
            case 2:
                if (kVar != k.f2388h) {
                    AbstractC0488k.b(iArr, iArr2, true);
                } else {
                    AbstractC0488k.c(i2, iArr, iArr2, false);
                }
                break;
            default:
                if (kVar != k.f2388h) {
                    AbstractC0488k.c(i2, iArr, iArr2, true);
                } else {
                    AbstractC0488k.b(iArr, iArr2, false);
                }
                break;
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return "AbsoluteArrangement#Left";
            case 1:
                return "AbsoluteArrangement#Right";
            case 2:
                return "Arrangement#End";
            case 3:
                return "Arrangement#Start";
            default:
                return super.toString();
        }
    }
}
