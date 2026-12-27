package p006c0;

import E1.e;
import F1.j;
import T.n;
import android.graphics.ColorSpace;
import java.util.ArrayList;
import java.util.List;
import p008d0.i;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v implements i {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4452b;

    public /* synthetic */ v(Object obj, int i2) {
        this.a = i2;
        this.f4452b = obj;
    }

    @Override // p008d0.i
    public double a(double d2) {
        switch (this.a) {
            case 0:
                return ((ColorSpace.Rgb) ((ColorSpace) this.f4452b)).getOetf().applyAsDouble(d2);
            default:
                return ((ColorSpace.Rgb) ((ColorSpace) this.f4452b)).getEotf().applyAsDouble(d2);
        }
    }

    public void b() {
        e eVar = (e) this.f4452b;
        synchronized (n.f2890b) {
            try {
                List list = n.f2895g;
                j.e(list, "<this>");
                ArrayList arrayList = new ArrayList(p053t1.n.d0(list));
                boolean z2 = false;
                for (Object obj : list) {
                    boolean z3 = true;
                    if (!z2 && j.a(obj, eVar)) {
                        z2 = true;
                        z3 = false;
                    }
                    if (z3) {
                        arrayList.add(obj);
                    }
                }
                n.f2895g = arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
