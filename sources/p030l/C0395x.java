package p030l;

import A.F;
import E1.c;
import F1.j;
import p001a1.b;
import p027k.AbstractC0356b;
import p027k.K;
import p027k.L;
import p027k.M;

/* JADX INFO: renamed from: l.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0395x implements InterfaceC0381i {
    public final b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o0 f5344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f5345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC0390s f5346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractC0390s f5347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractC0390s f5348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f5349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f5350h;

    public C0395x(C0396y c0396y, o0 o0Var, Object obj, AbstractC0390s abstractC0390s) {
        b bVar = new b(c0396y.a);
        this.a = bVar;
        this.f5344b = o0Var;
        this.f5345c = obj;
        AbstractC0390s abstractC0390s2 = (AbstractC0390s) o0Var.a.k(obj);
        this.f5346d = abstractC0390s2;
        this.f5347e = AbstractC0377e.g(abstractC0390s);
        if (((AbstractC0390s) bVar.f3979l) == null) {
            bVar.f3979l = abstractC0390s2.c();
        }
        AbstractC0390s abstractC0390s3 = (AbstractC0390s) bVar.f3979l;
        String str = "targetVector";
        if (abstractC0390s3 == null) {
            j.h("targetVector");
            throw null;
        }
        int iB = abstractC0390s3.b();
        int i2 = 0;
        while (i2 < iB) {
            AbstractC0390s abstractC0390s4 = (AbstractC0390s) bVar.f3979l;
            if (abstractC0390s4 == null) {
                j.h(str);
                throw null;
            }
            float fA = abstractC0390s2.a(i2);
            float fA2 = abstractC0390s.a(i2);
            L l2 = (L) ((F) bVar.f3976i).f23i;
            double dB = l2.b(fA2);
            double d2 = M.a;
            float f2 = l2.a * l2.f5021b;
            abstractC0390s4.e((Math.signum(fA2) * ((float) (Math.exp((d2 / (d2 - 1.0d)) * dB) * ((double) f2)))) + fA, i2);
            i2++;
            abstractC0390s2 = abstractC0390s2;
            str = str;
        }
        String str2 = str;
        AbstractC0390s abstractC0390s5 = (AbstractC0390s) bVar.f3979l;
        if (abstractC0390s5 == null) {
            j.h(str2);
            throw null;
        }
        this.f5349g = o0Var.f5286b.k(abstractC0390s5);
        b bVar2 = this.a;
        AbstractC0390s abstractC0390s6 = this.f5346d;
        if (((AbstractC0390s) bVar2.f3978k) == null) {
            bVar2.f3978k = abstractC0390s6.c();
        }
        AbstractC0390s abstractC0390s7 = (AbstractC0390s) bVar2.f3978k;
        if (abstractC0390s7 == null) {
            j.h("velocityVector");
            throw null;
        }
        int iB2 = abstractC0390s7.b();
        long jMax = 0;
        for (int i3 = 0; i3 < iB2; i3++) {
            abstractC0390s6.getClass();
            jMax = Math.max(jMax, ((long) (Math.exp(((L) ((F) bVar2.f3976i).f23i).b(abstractC0390s.a(i3)) / (((double) M.a) - 1.0d)) * 1000.0d)) * 1000000);
        }
        this.f5350h = jMax;
        AbstractC0390s abstractC0390sG = AbstractC0377e.g(this.a.c(jMax, this.f5346d, abstractC0390s));
        this.f5348f = abstractC0390sG;
        int iB3 = abstractC0390sG.b();
        for (int i4 = 0; i4 < iB3; i4++) {
            AbstractC0390s abstractC0390s8 = this.f5348f;
            float fA3 = abstractC0390s8.a(i4);
            this.a.getClass();
            this.a.getClass();
            abstractC0390s8.e(K1.j.s(fA3, -0.0f, 0.0f), i4);
        }
    }

    @Override // p030l.InterfaceC0381i
    public final boolean a() {
        return false;
    }

    @Override // p030l.InterfaceC0381i
    public final Object b() {
        return this.f5349g;
    }

    @Override // p030l.InterfaceC0381i
    public final Object d(long j2) {
        if (c(j2)) {
            return this.f5349g;
        }
        c cVar = this.f5344b.f5286b;
        b bVar = this.a;
        AbstractC0390s abstractC0390s = (AbstractC0390s) bVar.f3977j;
        AbstractC0390s abstractC0390s2 = this.f5346d;
        if (abstractC0390s == null) {
            bVar.f3977j = abstractC0390s2.c();
        }
        AbstractC0390s abstractC0390s3 = (AbstractC0390s) bVar.f3977j;
        String str = "valueVector";
        if (abstractC0390s3 == null) {
            j.h("valueVector");
            throw null;
        }
        int iB = abstractC0390s3.b();
        int i2 = 0;
        while (i2 < iB) {
            AbstractC0390s abstractC0390s4 = (AbstractC0390s) bVar.f3977j;
            if (abstractC0390s4 == null) {
                j.h(str);
                throw null;
            }
            float fA = abstractC0390s2.a(i2);
            long j3 = j2 / 1000000;
            K kA = ((L) ((F) bVar.f3976i).f23i).a(this.f5347e.a(i2));
            String str2 = str;
            long j4 = kA.f5020c;
            abstractC0390s4.e((Math.signum(kA.a) * kA.f5019b * AbstractC0356b.a(j4 > 0 ? j3 / j4 : 1.0f).a) + fA, i2);
            i2++;
            str = str2;
        }
        String str3 = str;
        AbstractC0390s abstractC0390s5 = (AbstractC0390s) bVar.f3977j;
        if (abstractC0390s5 != null) {
            return cVar.k(abstractC0390s5);
        }
        j.h(str3);
        throw null;
    }

    @Override // p030l.InterfaceC0381i
    public final AbstractC0390s e(long j2) {
        if (c(j2)) {
            return this.f5348f;
        }
        return this.a.c(j2, this.f5346d, this.f5347e);
    }

    @Override // p030l.InterfaceC0381i
    public final long f() {
        return this.f5350h;
    }

    @Override // p030l.InterfaceC0381i
    public final o0 g() {
        return this.f5344b;
    }
}
