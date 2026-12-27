package p020h1;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class t {
    public final SparseArray a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u f4876b;

    public t(int i2) {
        this.a = new SparseArray(i2);
    }

    public final void a(u uVar, int i2, int i3) {
        int iA = uVar.a(i2);
        SparseArray sparseArray = this.a;
        t tVar = sparseArray == null ? null : (t) sparseArray.get(iA);
        if (tVar == null) {
            tVar = new t(1);
            sparseArray.put(uVar.a(i2), tVar);
        }
        if (i3 > i2) {
            tVar.a(uVar, i2 + 1, i3);
        } else {
            tVar.f4876b = uVar;
        }
    }
}
