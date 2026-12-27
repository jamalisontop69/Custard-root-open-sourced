package p027k;

import E1.c;
import F1.k;
import H1.a;
import O0.h;
import p006c0.AbstractC0313o;
import p010e0.d;
import p010e0.e;
import p046r0.O;
import p046r0.P;
import p050s1.m;
import p052t0.F;

/* JADX INFO: loaded from: classes.dex */
public final class D extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4995i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f4996j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f4997k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f4998l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f4999m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D(Object obj, long j2, long j3, Object obj2, int i2) {
        super(1);
        this.f4995i = i2;
        this.f4998l = obj;
        this.f4996j = j2;
        this.f4997k = j3;
        this.f4999m = obj2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f4995i) {
            case 0:
                O o2 = (O) obj;
                long j2 = this.f4996j;
                long j3 = this.f4997k;
                o2.getClass();
                long jB = a.b(((int) (j2 >> 32)) + ((int) (j3 >> 32)), ((int) (j2 & 4294967295L)) + ((int) (j3 & 4294967295L)));
                P p = (P) this.f4998l;
                O.a(o2, p);
                p.c0(h.c(jB, p.f6278l), 0.0f, (c) this.f4999m);
                break;
            default:
                F f2 = (F) obj;
                f2.a();
                d.s0(f2, (AbstractC0313o) this.f4998l, this.f4996j, this.f4997k, 0.0f, (e) this.f4999m, 104);
                break;
        }
        return m.a;
    }
}
