package p019h0;

import F1.j;
import S1.b;
import android.graphics.Path;
import java.util.List;
import p006c0.AbstractC0313o;
import p006c0.C0307i;
import p006c0.C0308j;
import p006c0.I;
import p010e0.h;
import p050s1.d;
import p053t1.t;

/* JADX INFO: renamed from: h0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0343h extends C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractC0313o f4758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4759c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f4760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f4762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AbstractC0313o f4763g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4764h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4765i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f4766j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f4767k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f4768l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f4769m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4770n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4771o;
    public boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public h f4772q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0307i f4773r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C0307i f4774s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final d f4775t;

    public C0343h() {
        int i2 = G.a;
        this.f4760d = t.f6911h;
        this.f4761e = 1.0f;
        this.f4764h = 0;
        this.f4765i = 0;
        this.f4766j = 4.0f;
        this.f4768l = 1.0f;
        this.f4770n = true;
        this.f4771o = true;
        C0307i c0307iH = I.h();
        this.f4773r = c0307iH;
        this.f4774s = c0307iH;
        this.f4775t = b.J(C0342g.f4755j);
    }

    @Override // p019h0.C
    public final void a(p010e0.d dVar) {
        if (this.f4770n) {
            AbstractC0337b.d(this.f4760d, this.f4773r);
            e();
        } else if (this.p) {
            e();
        }
        this.f4770n = false;
        this.p = false;
        AbstractC0313o abstractC0313o = this.f4758b;
        if (abstractC0313o != null) {
            p010e0.d.n(dVar, this.f4774s, abstractC0313o, this.f4759c, null, 56);
        }
        AbstractC0313o abstractC0313o2 = this.f4763g;
        if (abstractC0313o2 != null) {
            h hVar = this.f4772q;
            if (this.f4771o || hVar == null) {
                hVar = new h(this.f4762f, this.f4766j, this.f4764h, this.f4765i, 16);
                this.f4772q = hVar;
                this.f4771o = false;
            }
            p010e0.d.n(dVar, this.f4774s, abstractC0313o2, this.f4761e, hVar, 48);
        }
    }

    public final void e() {
        Path path;
        float f2 = this.f4767k;
        C0307i c0307i = this.f4773r;
        if (f2 == 0.0f && this.f4768l == 1.0f) {
            this.f4774s = c0307i;
            return;
        }
        if (j.a(this.f4774s, c0307i)) {
            this.f4774s = I.h();
        } else {
            int i2 = this.f4774s.a.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
            this.f4774s.a.rewind();
            this.f4774s.f(i2);
        }
        d dVar = this.f4775t;
        C0308j c0308j = (C0308j) dVar.getValue();
        if (c0307i != null) {
            c0308j.getClass();
            path = c0307i.a;
        } else {
            path = null;
        }
        c0308j.a.setPath(path, false);
        float length = ((C0308j) dVar.getValue()).a.getLength();
        float f3 = this.f4767k;
        float f4 = this.f4769m;
        float f5 = ((f3 + f4) % 1.0f) * length;
        float f6 = ((this.f4768l + f4) % 1.0f) * length;
        if (f5 <= f6) {
            ((C0308j) dVar.getValue()).a(f5, f6, this.f4774s);
        } else {
            ((C0308j) dVar.getValue()).a(f5, length, this.f4774s);
            ((C0308j) dVar.getValue()).a(0.0f, f6, this.f4774s);
        }
    }

    public final String toString() {
        return this.f4773r.toString();
    }
}
