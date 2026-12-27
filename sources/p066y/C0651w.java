package p066y;

import C.Y;
import E1.c;
import F1.k;
import H1.a;
import I0.t;
import I0.z;
import p000a0.i;
import p000a0.p;
import p050s1.m;
import p055u0.C0600k0;
import p055u0.I0;

/* JADX INFO: renamed from: y.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0651w extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ T f7833i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p f7834j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f7835k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f7836l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Y f7837m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ t f7838n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0651w(T t2, p pVar, boolean z2, boolean z3, Y y2, t tVar) {
        super(1);
        this.f7833i = t2;
        this.f7834j = pVar;
        this.f7835k = z2;
        this.f7836l = z3;
        this.f7837m = y2;
        this.f7838n = tVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        I0 i2;
        long j2 = ((p003b0.c) obj).a;
        boolean z2 = !this.f7835k;
        T t2 = this.f7833i;
        if (!t2.b()) {
            this.f7834j.a(i.f3947m);
        } else if (z2 && (i2 = t2.f7552c) != null) {
            ((C0600k0) i2).b();
        }
        if (t2.b() && this.f7836l) {
            if (t2.a() != H.f7524i) {
                r0 r0VarD = t2.d();
                if (r0VarD != null) {
                    int iB = this.f7838n.b(r0VarD.b(j2, true));
                    t2.f7568t.k(z.a((z) t2.f7553d.f88i, null, a.c(iB, iB), 5));
                    if (t2.a.a.a.length() > 0) {
                        t2.f7560k.setValue(H.f7525j);
                    }
                }
            } else {
                this.f7837m.g(new p003b0.c(j2));
            }
        }
        return m.a;
    }
}
