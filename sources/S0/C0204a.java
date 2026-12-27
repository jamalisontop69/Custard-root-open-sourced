package S0;

import C.Y;
import J.K;
import android.view.View;
import androidx.lifecycle.J;
import java.util.Iterator;
import p002b.InterfaceC0296c;
import p030l.k0;
import p054u.C0575v;
import p054u.F;
import p055u0.C0602l0;
import p055u0.i1;

/* JADX INFO: renamed from: S0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0204a implements K {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2759b;

    public /* synthetic */ C0204a(Object obj, int i2) {
        this.a = i2;
        this.f2759b = obj;
    }

    @Override // J.K
    public final void a() {
        switch (this.a) {
            case 0:
                x xVar = (x) this.f2759b;
                xVar.dismiss();
                u uVar = xVar.f2817n;
                i1 i1Var = uVar.f7211j;
                if (i1Var != null) {
                    i1Var.a();
                }
                uVar.f7211j = null;
                uVar.requestLayout();
                break;
            case 1:
                z zVar = (z) this.f2759b;
                i1 i1Var2 = zVar.f7211j;
                if (i1Var2 != null) {
                    i1Var2.a();
                }
                zVar.f7211j = null;
                zVar.requestLayout();
                J.i(zVar, null);
                zVar.f2834u.removeViewImmediate(zVar);
                break;
            case 2:
                ((View) this.f2759b).setKeepScreenOn(false);
                break;
            case 3:
                Iterator it = ((p005c.c) this.f2759b).f4346b.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0296c) it.next()).cancel();
                }
                break;
            case 4:
                k0 k0Var = (k0) this.f2759b;
                k0Var.i();
                k0Var.a.getClass();
                break;
            case 5:
                ((C0575v) this.f2759b).f7039d = null;
                break;
            case 6:
                ((p054u.J) this.f2759b).f6948c = null;
                break;
            case 7:
                F f2 = (F) this.f2759b;
                int iA = f2.a();
                for (int i2 = 0; i2 < iA; i2++) {
                    f2.c();
                }
                break;
            case 8:
                ((C0602l0) this.f2759b).a.b();
                break;
            default:
                ((Y) this.f2759b).m();
                break;
        }
    }
}
