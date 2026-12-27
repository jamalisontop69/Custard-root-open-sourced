package p013f0;

import I0.n;
import K1.j;
import O0.k;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import p003b0.a;
import p003b0.d;
import p003b0.e;
import p003b0.f;
import p006c0.C;
import p006c0.C0300b;
import p006c0.C0305g;
import p006c0.C0307i;
import p006c0.D;
import p006c0.E;
import p006c0.F;
import p006c0.G;
import p010e0.c;
import p021i.B;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final c a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Outline f4596e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f4600i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public F f4601j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public G f4602k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0307i f4603l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4604m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C0305g f4605n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4606o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4607q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f4608r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f4609s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f4610t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public O0.b f4593b = c.a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f4594c = k.f2388h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public E1.c f4595d = a.f4592i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4597f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f4598g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4599h = 9205357640488583168L;
    public final F.F p = new F.F();

    public b(c cVar) {
        this.a = cVar;
        cVar.g(false);
        this.f4608r = 0L;
        this.f4609s = 0L;
        this.f4610t = 9205357640488583168L;
    }

    public final void a() {
        if (this.f4597f) {
            c cVar = this.a;
            if (cVar.f4628t || cVar.f4622m > 0.0f) {
                G g2 = this.f4602k;
                if (g2 != null) {
                    int i2 = Build.VERSION.SDK_INT;
                    Outline outline = this.f4596e;
                    if (outline == null) {
                        outline = new Outline();
                        this.f4596e = outline;
                    }
                    if (i2 >= 30) {
                        d.a.a(outline, g2);
                    } else {
                        if (!(g2 instanceof C0307i)) {
                            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                        }
                        outline.setConvexPath(((C0307i) g2).a);
                    }
                    this.f4604m = !outline.canClip();
                    this.f4602k = g2;
                    f(cVar.f4616g);
                    cVar.f4612c.setOutline(outline);
                    cVar.f4615f = true;
                    cVar.a();
                } else {
                    Outline outline2 = this.f4596e;
                    if (outline2 == null) {
                        outline2 = new Outline();
                        this.f4596e = outline2;
                    }
                    long jS = j.S(this.f4609s);
                    long j2 = this.f4598g;
                    long j3 = this.f4599h;
                    if (j3 != 9205357640488583168L) {
                        jS = j3;
                    }
                    outline2.setRoundRect(Math.round(p003b0.c.d(j2)), Math.round(p003b0.c.e(j2)), Math.round(f.d(jS) + p003b0.c.d(j2)), Math.round(f.b(jS) + p003b0.c.e(j2)), this.f4600i);
                    outline2.setAlpha(cVar.f4616g);
                    cVar.f4612c.setOutline(outline2);
                    cVar.f4615f = true;
                    cVar.a();
                }
            } else {
                cVar.f4612c.setOutline(null);
                cVar.f4615f = false;
                cVar.a();
            }
        }
        this.f4597f = false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005e A[LOOP:0: B:14:0x0027->B:24:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0061 A[EDGE_INSN: B:29:0x0061->B:25:0x0061 BREAK  A[LOOP:0: B:14:0x0027->B:24:0x005e], SYNTHETIC] */
    public final void b() {
        if (this.f4607q && this.f4606o == 0) {
            F.F f2 = this.p;
            b bVar = (b) f2.f679b;
            if (bVar != null) {
                bVar.d();
                f2.f679b = null;
            }
            B b2 = (B) f2.f681d;
            if (b2 != null) {
                Object[] objArr = b2.f4886b;
                long[] jArr = b2.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j2 = jArr[i2];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i2 != length) {
                                break;
                                break;
                            }
                            i2++;
                        } else {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((255 & j2) < 128) {
                                    ((b) objArr[(i2 << 3) + i4]).d();
                                }
                                j2 >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            } else if (i2 != length) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                b2.b();
            }
            this.a.c();
        }
    }

    public final F c() {
        F d2;
        F f2 = this.f4601j;
        G g2 = this.f4602k;
        if (f2 != null) {
            return f2;
        }
        if (g2 != null) {
            C c2 = new C(g2);
            this.f4601j = c2;
            return c2;
        }
        long jS = j.S(this.f4609s);
        long j2 = this.f4598g;
        long j3 = this.f4599h;
        if (j3 != 9205357640488583168L) {
            jS = j3;
        }
        float fD = p003b0.c.d(j2);
        float fE = p003b0.c.e(j2);
        float fD2 = f.d(jS) + fD;
        float fB = f.b(jS) + fE;
        float f3 = this.f4600i;
        if (f3 > 0.0f) {
            long jM = S1.b.m(f3, f3);
            long jM2 = S1.b.m(a.b(jM), a.c(jM));
            d2 = new E(new e(fD, fE, fD2, fB, jM2, jM2, jM2, jM2));
        } else {
            d2 = new D(new d(fD, fE, fD2, fB));
        }
        this.f4601j = d2;
        return d2;
    }

    public final void d() {
        this.f4606o--;
        b();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00bc A[LOOP:0: B:22:0x0086->B:32:0x00bc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x00be A[EDGE_INSN: B:41:0x00be->B:33:0x00be BREAK  A[LOOP:0: B:22:0x0086->B:32:0x00bc], SYNTHETIC] */
    public final void e() {
        F.F f2 = this.p;
        f2.f680c = (b) f2.f679b;
        B b2 = (B) f2.f681d;
        if (b2 != null && b2.h()) {
            B b3 = (B) f2.f682e;
            if (b3 == null) {
                int i2 = p021i.G.a;
                b3 = new B();
                f2.f682e = b3;
            }
            b3.i(b2);
            b2.b();
        }
        f2.a = true;
        O0.b bVar = this.f4593b;
        k kVar = this.f4594c;
        E1.c cVar = this.f4595d;
        c cVar2 = this.a;
        p010e0.b bVar2 = cVar2.f4611b;
        RenderNode renderNode = cVar2.f4612c;
        RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
        try {
            A.F f3 = cVar2.a;
            C0300b c0300b = (C0300b) f3.f23i;
            Canvas canvas = c0300b.a;
            c0300b.a = recordingCanvasBeginRecording;
            n nVar = bVar2.f4586i;
            nVar.n(bVar);
            nVar.o(kVar);
            nVar.f1704b = this;
            nVar.p(cVar2.f4613d);
            nVar.m(c0300b);
            cVar.k(bVar2);
            ((C0300b) f3.f23i).a = canvas;
            renderNode.endRecording();
            f2.a = false;
            b bVar3 = (b) f2.f680c;
            if (bVar3 != null) {
                bVar3.d();
            }
            B b4 = (B) f2.f682e;
            if (b4 == null || !b4.h()) {
                return;
            }
            Object[] objArr = b4.f4886b;
            long[] jArr = b4.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j2 = jArr[i3];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i3 != length) {
                            break;
                            break;
                        }
                        i3++;
                    } else {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = 0; i5 < i4; i5++) {
                            if ((255 & j2) < 128) {
                                ((b) objArr[(i3 << 3) + i5]).d();
                            }
                            j2 >>= 8;
                        }
                        if (i4 != 8) {
                            break;
                        } else if (i3 != length) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
            }
            b4.b();
        } catch (Throwable th) {
            renderNode.endRecording();
            throw th;
        }
    }

    public final void f(float f2) {
        c cVar = this.a;
        if (cVar.f4616g == f2) {
            return;
        }
        cVar.e(f2);
    }

    public final void g(long j2, long j3, float f2) {
        if (p003b0.c.b(this.f4598g, j2) && f.a(this.f4599h, j3) && this.f4600i == f2 && this.f4602k == null) {
            return;
        }
        this.f4601j = null;
        this.f4602k = null;
        this.f4597f = true;
        this.f4604m = false;
        this.f4598g = j2;
        this.f4599h = j3;
        this.f4600i = f2;
        a();
    }
}
