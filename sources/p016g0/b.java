package p016g0;

import A.F;
import F1.j;
import O0.k;
import p003b0.f;
import p006c0.C0305g;
import p006c0.C0310l;
import p010e0.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public C0305g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0310l f4640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4641c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f4642d = k.f2388h;

    public abstract void a(float f2);

    public abstract void b(C0310l c0310l);

    public final void c(d dVar, long j2, float f2, C0310l c0310l) {
        if (this.f4641c != f2) {
            a(f2);
            this.f4641c = f2;
        }
        if (!j.a(this.f4640b, c0310l)) {
            b(c0310l);
            this.f4640b = c0310l;
        }
        k layoutDirection = dVar.getLayoutDirection();
        if (this.f4642d != layoutDirection) {
            this.f4642d = layoutDirection;
        }
        float fD = f.d(dVar.c()) - f.d(j2);
        float fB = f.b(dVar.c()) - f.b(j2);
        ((F) dVar.B().a).t(0.0f, 0.0f, fD, fB);
        if (f2 > 0.0f) {
            try {
                if (f.d(j2) > 0.0f && f.b(j2) > 0.0f) {
                    e(dVar);
                }
            } finally {
                ((F) dVar.B().a).t(-0.0f, -0.0f, -fD, -fB);
            }
        }
    }

    public abstract long d();

    public abstract void e(d dVar);
}
