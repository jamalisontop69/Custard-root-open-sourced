package K0;

import J.C0114d;
import J.I;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;
import p006c0.AbstractC0313o;
import p006c0.C0305g;
import p006c0.L;
import p006c0.M;
import p006c0.P;

/* JADX INFO: loaded from: classes.dex */
public final class f extends TextPaint {
    public C0305g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public N0.j f2120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public M f2122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AbstractC0313o f2123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public I f2124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p003b0.f f2125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p010e0.e f2126h;

    public final C0305g a() {
        C0305g c0305g = this.a;
        if (c0305g != null) {
            return c0305g;
        }
        C0305g c0305g2 = new C0305g(this);
        this.a = c0305g2;
        return c0305g2;
    }

    public final void b(int i2) {
        if (p006c0.I.n(i2, this.f2121c)) {
            return;
        }
        a().d(i2);
        this.f2121c = i2;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    public final void c(AbstractC0313o abstractC0313o, long j2, float f2) {
        if (abstractC0313o == null) {
            this.f2124f = null;
            this.f2123e = null;
            this.f2125g = null;
            setShader(null);
            return;
        }
        if (abstractC0313o instanceof P) {
            d(K1.j.M(f2, ((P) abstractC0313o).a));
            return;
        }
        if (abstractC0313o instanceof L) {
            if (F1.j.a(this.f2123e, abstractC0313o)) {
                p003b0.f fVar = this.f2125g;
                if (!(fVar == null ? false : p003b0.f.a(fVar.a, j2))) {
                    if (j2 != 9205357640488583168L) {
                        this.f2123e = abstractC0313o;
                        this.f2125g = new p003b0.f(j2);
                        this.f2124f = C0114d.D(new e(0, j2, abstractC0313o));
                    }
                }
            } else {
                if (j2 != 9205357640488583168L) {
                    this.f2123e = abstractC0313o;
                    this.f2125g = new p003b0.f(j2);
                    this.f2124f = C0114d.D(new e(0, j2, abstractC0313o));
                }
            }
            C0305g c0305gA = a();
            I i2 = this.f2124f;
            c0305gA.h(i2 != null ? (Shader) i2.getValue() : null);
            k.c(this, f2);
        }
    }

    public final void d(long j2) {
        if (j2 != 16) {
            setColor(p006c0.I.B(j2));
            this.f2124f = null;
            this.f2123e = null;
            this.f2125g = null;
            setShader(null);
        }
    }

    public final void e(p010e0.e eVar) {
        if (eVar == null || F1.j.a(this.f2126h, eVar)) {
            return;
        }
        this.f2126h = eVar;
        if (eVar.equals(p010e0.g.a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (eVar instanceof p010e0.h) {
            a().l(1);
            p010e0.h hVar = (p010e0.h) eVar;
            a().k(hVar.a);
            a().a.setStrokeMiter(hVar.f4589b);
            a().j(hVar.f4591d);
            a().i(hVar.f4590c);
            a().a.setPathEffect(null);
        }
    }

    public final void f(M m2) {
        if (m2 == null || F1.j.a(this.f2122d, m2)) {
            return;
        }
        this.f2122d = m2;
        if (m2.equals(M.f4411d)) {
            clearShadowLayer();
            return;
        }
        M m3 = this.f2122d;
        float f2 = m3.f4413c;
        if (f2 == 0.0f) {
            f2 = Float.MIN_VALUE;
        }
        setShadowLayer(f2, p003b0.c.d(m3.f4412b), p003b0.c.e(this.f2122d.f4412b), p006c0.I.B(this.f2122d.a));
    }

    public final void g(N0.j jVar) {
        if (jVar == null || F1.j.a(this.f2120b, jVar)) {
            return;
        }
        this.f2120b = jVar;
        int i2 = jVar.a;
        setUnderlineText((i2 | 1) == i2);
        N0.j jVar2 = this.f2120b;
        jVar2.getClass();
        int i3 = jVar2.a;
        setStrikeThruText((i3 | 2) == i3);
    }
}
