package p007c1;

import B.j;
import X0.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class G {
    public final P a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c[] f4460b;

    public G() {
        this(new P());
    }

    public final void a() {
        c[] cVarArr = this.f4460b;
        if (cVarArr != null) {
            c cVarF = cVarArr[0];
            c cVarF2 = cVarArr[1];
            P p = this.a;
            if (cVarF2 == null) {
                cVarF2 = p.a.f(2);
            }
            if (cVarF == null) {
                cVarF = p.a.f(1);
            }
            f(c.a(cVarF, cVarF2));
            c cVar = this.f4460b[4];
            if (cVar != null) {
                e(cVar);
            }
            c cVar2 = this.f4460b[5];
            if (cVar2 != null) {
                d(cVar2);
            }
            c cVar3 = this.f4460b[6];
            if (cVar3 != null) {
                g(cVar3);
            }
        }
    }

    public abstract P b();

    public void c(int i2, c cVar) {
        char c2;
        if (this.f4460b == null) {
            this.f4460b = new c[9];
        }
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                c[] cVarArr = this.f4460b;
                if (i3 != 1) {
                    c2 = 2;
                    if (i3 == 2) {
                        c2 = 1;
                    } else if (i3 != 4) {
                        c2 = '\b';
                        if (i3 == 8) {
                            c2 = 3;
                        } else if (i3 == 16) {
                            c2 = 4;
                        } else if (i3 == 32) {
                            c2 = 5;
                        } else if (i3 == 64) {
                            c2 = 6;
                        } else if (i3 == 128) {
                            c2 = 7;
                        } else if (i3 != 256) {
                            throw new IllegalArgumentException(j.f("type needs to be >= FIRST and <= LAST, type=", i3));
                        }
                    }
                } else {
                    c2 = 0;
                }
                cVarArr[c2] = cVar;
            }
        }
    }

    public abstract void d(c cVar);

    public abstract void e(c cVar);

    public abstract void f(c cVar);

    public abstract void g(c cVar);

    public G(P p) {
        this.a = p;
    }
}
