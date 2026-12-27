package T;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d extends c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final c f2863o;
    public boolean p;

    public d(int i2, l lVar, E1.c cVar, E1.c cVar2, c cVar3) {
        super(i2, lVar, cVar, cVar2);
        this.f2863o = cVar3;
        cVar3.k();
    }

    @Override // T.c, T.g
    public final void c() {
        if (this.f2869c) {
            return;
        }
        super.c();
        if (this.p) {
            return;
        }
        this.p = true;
        this.f2863o.l();
    }

    @Override // T.c
    public final r v() {
        c cVar = this.f2863o;
        if (cVar.f2862m || cVar.f2869c) {
            return new h();
        }
        p021i.B b2 = this.f2857h;
        int i2 = this.f2868b;
        HashMap mapC = b2 != null ? n.c(cVar, this, cVar.e()) : null;
        Object obj = n.f2890b;
        synchronized (obj) {
            try {
                n.d(this);
                if (b2 == null || b2.f4888d == 0) {
                    a();
                } else {
                    r rVarY = y(this.f2863o.d(), mapC, this.f2863o.e());
                    if (!rVarY.equals(i.f2871b)) {
                        return rVarY;
                    }
                    p021i.B bW = this.f2863o.w();
                    if (bW != null) {
                        bW.i(b2);
                    } else {
                        this.f2863o.A(b2);
                        this.f2857h = null;
                    }
                }
                if (this.f2863o.d() < i2) {
                    this.f2863o.u();
                }
                c cVar2 = this.f2863o;
                cVar2.r(cVar2.e().b(i2).a(this.f2859j));
                this.f2863o.z(i2);
                c cVar3 = this.f2863o;
                int i3 = this.f2870d;
                this.f2870d = -1;
                if (i3 >= 0) {
                    int[] iArr = cVar3.f2860k;
                    F1.j.e(iArr, "<this>");
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i3;
                    cVar3.f2860k = iArrCopyOf;
                } else {
                    cVar3.getClass();
                }
                c cVar4 = this.f2863o;
                l lVar = this.f2859j;
                cVar4.getClass();
                synchronized (obj) {
                    cVar4.f2859j = cVar4.f2859j.d(lVar);
                    c cVar5 = this.f2863o;
                    int[] iArr2 = this.f2860k;
                    cVar5.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = cVar5.f2860k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                            F1.j.b(iArrCopyOf2);
                            iArr2 = iArrCopyOf2;
                        }
                        cVar5.f2860k = iArr2;
                    }
                }
                this.f2862m = true;
                if (!this.p) {
                    this.p = true;
                    this.f2863o.l();
                }
                return i.f2871b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
