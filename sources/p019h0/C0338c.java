package p019h0;

import A.F;
import A.I;
import E1.c;
import I0.n;
import java.util.ArrayList;
import java.util.List;
import p006c0.AbstractC0313o;
import p006c0.B;
import p006c0.C0307i;
import p006c0.C0316s;
import p006c0.P;
import p010e0.d;
import p053t1.t;

/* JADX INFO: renamed from: h0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0338c extends C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f4708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f4709c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4710d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f4711e = C0316s.f4449g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f4712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0307i f4714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f4715i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final I f4716j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f4717k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f4718l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f4719m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f4720n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f4721o;
    public float p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f4722q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f4723r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4724s;

    public C0338c() {
        int i2 = G.a;
        this.f4712f = t.f6911h;
        this.f4713g = true;
        this.f4716j = new I(this, 15);
        this.f4717k = "";
        this.f4721o = 1.0f;
        this.p = 1.0f;
        this.f4724s = true;
    }

    @Override // p019h0.C
    public final void a(d dVar) {
        if (this.f4724s) {
            float[] fArrA = this.f4708b;
            if (fArrA == null) {
                fArrA = B.a();
                this.f4708b = fArrA;
            } else {
                B.d(fArrA);
            }
            B.h(fArrA, this.f4722q + this.f4719m, this.f4723r + this.f4720n, 0.0f);
            B.e(fArrA, this.f4718l);
            B.f(fArrA, this.f4721o, this.p, 1.0f);
            B.h(fArrA, -this.f4719m, -this.f4720n, 0.0f);
            this.f4724s = false;
        }
        if (this.f4713g) {
            if (!this.f4712f.isEmpty()) {
                C0307i c0307iH = this.f4714h;
                if (c0307iH == null) {
                    c0307iH = p006c0.I.h();
                    this.f4714h = c0307iH;
                }
                AbstractC0337b.d(this.f4712f, c0307iH);
            }
            this.f4713g = false;
        }
        n nVarB = dVar.B();
        long jH = nVarB.h();
        nVarB.d().k();
        try {
            F f2 = (F) nVarB.a;
            float[] fArr = this.f4708b;
            if (fArr != null) {
                ((n) f2.f23i).d().h(fArr);
            }
            C0307i c0307i = this.f4714h;
            if ((!this.f4712f.isEmpty()) && c0307i != null) {
                ((n) f2.f23i).d().g(c0307i, 1);
            }
            ArrayList arrayList = this.f4709c;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((C) arrayList.get(i2)).a(dVar);
            }
        } finally {
            nVarB.d().c();
            nVarB.p(jH);
        }
    }

    @Override // p019h0.C
    public final c b() {
        return this.f4715i;
    }

    @Override // p019h0.C
    public final void d(I i2) {
        this.f4715i = i2;
    }

    public final void e(int i2, C c2) {
        ArrayList arrayList = this.f4709c;
        if (i2 < arrayList.size()) {
            arrayList.set(i2, c2);
        } else {
            arrayList.add(c2);
        }
        g(c2);
        c2.d(this.f4716j);
        c();
    }

    public final void f(long j2) {
        if (this.f4710d && j2 != 16) {
            long j3 = this.f4711e;
            if (j3 == 16) {
                this.f4711e = j2;
                return;
            }
            int i2 = G.a;
            if (C0316s.h(j3) == C0316s.h(j2) && C0316s.g(j3) == C0316s.g(j2) && C0316s.e(j3) == C0316s.e(j2)) {
                return;
            }
            this.f4710d = false;
            this.f4711e = C0316s.f4449g;
        }
    }

    public final void g(C c2) {
        if (!(c2 instanceof C0343h)) {
            if (c2 instanceof C0338c) {
                C0338c c0338c = (C0338c) c2;
                if (c0338c.f4710d && this.f4710d) {
                    f(c0338c.f4711e);
                    return;
                } else {
                    this.f4710d = false;
                    this.f4711e = C0316s.f4449g;
                    return;
                }
            }
            return;
        }
        C0343h c0343h = (C0343h) c2;
        AbstractC0313o abstractC0313o = c0343h.f4758b;
        if (this.f4710d && abstractC0313o != null) {
            if (abstractC0313o instanceof P) {
                f(((P) abstractC0313o).a);
            } else {
                this.f4710d = false;
                this.f4711e = C0316s.f4449g;
            }
        }
        AbstractC0313o abstractC0313o2 = c0343h.f4763g;
        if (this.f4710d && abstractC0313o2 != null) {
            if (abstractC0313o2 instanceof P) {
                f(((P) abstractC0313o2).a);
            } else {
                this.f4710d = false;
                this.f4711e = C0316s.f4449g;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.f4717k);
        ArrayList arrayList = this.f4709c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C c2 = (C) arrayList.get(i2);
            sb.append("\t");
            sb.append(c2.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
