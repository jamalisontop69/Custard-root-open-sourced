package p027k;

import E1.c;
import F1.k;
import K1.j;
import p046r0.O;
import p046r0.P;
import p050s1.m;

/* JADX INFO: renamed from: k.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0364j extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ P[] f5064i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0365k f5065j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f5066k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f5067l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0364j(P[] pArr, C0365k c0365k, int i2, int i3) {
        super(1);
        this.f5064i = pArr;
        this.f5065j = c0365k;
        this.f5066k = i2;
        this.f5067l = i3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        O o2 = (O) obj;
        for (P p : this.f5064i) {
            if (p != null) {
                long jA = this.f5065j.a.f5075b.a(j.d(p.f6274h, p.f6275i), j.d(this.f5066k, this.f5067l), O0.k.f2388h);
                O.d(o2, p, (int) (jA >> 32), (int) (jA & 4294967295L));
            }
        }
        return m.a;
    }
}
