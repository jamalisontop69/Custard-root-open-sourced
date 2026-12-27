package p055u0;

import F1.j;
import S1.a;
import S1.b;
import android.graphics.Outline;
import android.graphics.Path;
import p003b0.c;
import p003b0.d;
import p003b0.e;
import p003b0.f;
import p006c0.C;
import p006c0.C0307i;
import p006c0.D;
import p006c0.E;
import p006c0.F;
import p006c0.G;
import p006c0.I;
import p006c0.InterfaceC0315q;

/* JADX INFO: renamed from: u0.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0627y0 {
    public boolean a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Outline f7422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public F f7423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0307i f7424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public G f7425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7427g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public G f7428h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f7429i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f7430j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f7431k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f7432l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7433m;

    public C0627y0() {
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.f7422b = outline;
        this.f7431k = 0L;
        this.f7432l = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
    public final void a(InterfaceC0315q interfaceC0315q) {
        d();
        G g2 = this.f7425e;
        if (g2 != null) {
            interfaceC0315q.g(g2, 1);
            return;
        }
        float f2 = this.f7430j;
        if (f2 <= 0.0f) {
            interfaceC0315q.p(c.d(this.f7431k), c.e(this.f7431k), c.d(this.f7431k) + f.d(this.f7432l), c.e(this.f7431k) + f.b(this.f7432l), 1);
            return;
        }
        G gH = this.f7428h;
        e eVar = this.f7429i;
        if (gH != null) {
            long j2 = this.f7431k;
            long j3 = this.f7432l;
            if (eVar == null || !a.D(eVar)) {
                float fD = c.d(this.f7431k);
                float fE = c.e(this.f7431k);
                float fD2 = f.d(this.f7432l) + c.d(this.f7431k);
                float fB = f.b(this.f7432l) + c.e(this.f7431k);
                float f3 = this.f7430j;
                long jM = b.m(f3, f3);
                long jM2 = b.m(p003b0.a.b(jM), p003b0.a.c(jM));
                e eVar2 = new e(fD, fE, fD2, fB, jM2, jM2, jM2, jM2);
                if (gH == null) {
                    gH = I.h();
                } else {
                    ((C0307i) gH).e();
                }
                G.b(gH, eVar2);
                this.f7429i = eVar2;
                this.f7428h = gH;
            } else {
                if (eVar.a == c.d(j2)) {
                    if (eVar.f4369b == c.e(j2)) {
                        if (eVar.f4370c == f.d(j3) + c.d(j2)) {
                            if (eVar.f4371d != f.b(j3) + c.e(j2) || p003b0.a.b(eVar.f4372e) != f2) {
                                float fD3 = c.d(this.f7431k);
                                float fE2 = c.e(this.f7431k);
                                float fD4 = f.d(this.f7432l) + c.d(this.f7431k);
                                float fB2 = f.b(this.f7432l) + c.e(this.f7431k);
                                float f4 = this.f7430j;
                                long jM3 = b.m(f4, f4);
                                long jM4 = b.m(p003b0.a.b(jM3), p003b0.a.c(jM3));
                                e eVar3 = new e(fD3, fE2, fD4, fB2, jM4, jM4, jM4, jM4);
                                if (gH == null) {
                                    gH = I.h();
                                } else {
                                    ((C0307i) gH).e();
                                }
                                G.b(gH, eVar3);
                                this.f7429i = eVar3;
                                this.f7428h = gH;
                            }
                        } else {
                            float fD5 = c.d(this.f7431k);
                            float fE3 = c.e(this.f7431k);
                            float fD6 = f.d(this.f7432l) + c.d(this.f7431k);
                            float fB3 = f.b(this.f7432l) + c.e(this.f7431k);
                            float f5 = this.f7430j;
                            long jM5 = b.m(f5, f5);
                            long jM6 = b.m(p003b0.a.b(jM5), p003b0.a.c(jM5));
                            e eVar4 = new e(fD5, fE3, fD6, fB3, jM6, jM6, jM6, jM6);
                            if (gH == null) {
                                gH = I.h();
                            } else {
                                ((C0307i) gH).e();
                            }
                            G.b(gH, eVar4);
                            this.f7429i = eVar4;
                            this.f7428h = gH;
                        }
                    } else {
                        float fD7 = c.d(this.f7431k);
                        float fE4 = c.e(this.f7431k);
                        float fD8 = f.d(this.f7432l) + c.d(this.f7431k);
                        float fB4 = f.b(this.f7432l) + c.e(this.f7431k);
                        float f6 = this.f7430j;
                        long jM7 = b.m(f6, f6);
                        long jM8 = b.m(p003b0.a.b(jM7), p003b0.a.c(jM7));
                        e eVar5 = new e(fD7, fE4, fD8, fB4, jM8, jM8, jM8, jM8);
                        if (gH == null) {
                            gH = I.h();
                        } else {
                            ((C0307i) gH).e();
                        }
                        G.b(gH, eVar5);
                        this.f7429i = eVar5;
                        this.f7428h = gH;
                    }
                } else {
                    float fD9 = c.d(this.f7431k);
                    float fE5 = c.e(this.f7431k);
                    float fD10 = f.d(this.f7432l) + c.d(this.f7431k);
                    float fB5 = f.b(this.f7432l) + c.e(this.f7431k);
                    float f7 = this.f7430j;
                    long jM9 = b.m(f7, f7);
                    long jM10 = b.m(p003b0.a.b(jM9), p003b0.a.c(jM9));
                    e eVar6 = new e(fD9, fE5, fD10, fB5, jM10, jM10, jM10, jM10);
                    if (gH == null) {
                        gH = I.h();
                    } else {
                        ((C0307i) gH).e();
                    }
                    G.b(gH, eVar6);
                    this.f7429i = eVar6;
                    this.f7428h = gH;
                }
            }
        } else {
            float fD11 = c.d(this.f7431k);
            float fE6 = c.e(this.f7431k);
            float fD12 = f.d(this.f7432l) + c.d(this.f7431k);
            float fB6 = f.b(this.f7432l) + c.e(this.f7431k);
            float f8 = this.f7430j;
            long jM11 = b.m(f8, f8);
            long jM12 = b.m(p003b0.a.b(jM11), p003b0.a.c(jM11));
            e eVar7 = new e(fD11, fE6, fD12, fB6, jM12, jM12, jM12, jM12);
            if (gH == null) {
                gH = I.h();
            } else {
                ((C0307i) gH).e();
            }
            G.b(gH, eVar7);
            this.f7429i = eVar7;
            this.f7428h = gH;
        }
        interfaceC0315q.g(gH, 1);
    }

    public final Outline b() {
        d();
        if (this.f7433m && this.a) {
            return this.f7422b;
        }
        return null;
    }

    public final boolean c(F f2, float f3, boolean z2, float f4, long j2) {
        this.f7422b.setAlpha(f3);
        boolean z3 = !j.a(this.f7423c, f2);
        if (z3) {
            this.f7423c = f2;
            this.f7426f = true;
        }
        this.f7432l = j2;
        boolean z4 = f2 != null && (z2 || f4 > 0.0f);
        if (this.f7433m != z4) {
            this.f7433m = z4;
            this.f7426f = true;
        }
        return z3;
    }

    public final void d() {
        if (this.f7426f) {
            this.f7431k = 0L;
            this.f7430j = 0.0f;
            this.f7425e = null;
            this.f7426f = false;
            this.f7427g = false;
            F f2 = this.f7423c;
            Outline outline = this.f7422b;
            if (f2 == null || !this.f7433m || f.d(this.f7432l) <= 0.0f || f.b(this.f7432l) <= 0.0f) {
                outline.setEmpty();
                return;
            }
            this.a = true;
            if (f2 instanceof D) {
                d dVar = ((D) f2).a;
                float f3 = dVar.a;
                float f4 = dVar.f4366b;
                this.f7431k = b.v(f3, f4);
                this.f7432l = b.y(dVar.d(), dVar.c());
                outline.setRect(Math.round(dVar.a), Math.round(f4), Math.round(dVar.f4367c), Math.round(dVar.f4368d));
                return;
            }
            if (!(f2 instanceof E)) {
                if (f2 instanceof C) {
                    e(((C) f2).a);
                    return;
                }
                return;
            }
            e eVar = ((E) f2).a;
            float fB = p003b0.a.b(eVar.f4372e);
            float f5 = eVar.a;
            float f6 = eVar.f4369b;
            this.f7431k = b.v(f5, f6);
            this.f7432l = b.y(eVar.b(), eVar.a());
            if (a.D(eVar)) {
                this.f7422b.setRoundRect(Math.round(f5), Math.round(f6), Math.round(eVar.f4370c), Math.round(eVar.f4371d), fB);
                this.f7430j = fB;
                return;
            }
            C0307i c0307iH = this.f7424d;
            if (c0307iH == null) {
                c0307iH = I.h();
                this.f7424d = c0307iH;
            }
            c0307iH.e();
            G.b(c0307iH, eVar);
            e(c0307iH);
        }
    }

    public final void e(G g2) {
        if (!(g2 instanceof C0307i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = ((C0307i) g2).a;
        Outline outline = this.f7422b;
        outline.setConvexPath(path);
        this.f7427g = !outline.canClip();
        this.f7425e = g2;
    }
}
