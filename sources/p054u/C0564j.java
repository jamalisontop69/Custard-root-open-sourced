package p054u;

import E1.c;
import F1.k;
import F1.q;
import F1.r;
import F1.s;
import F1.u;
import H1.a;
import K1.j;
import p030l.C0384l;
import p030l.C0386n;
import p039o.U;
import p048s.e;
import p048s.p;
import p050s1.m;
import p053t1.l;

/* JADX INFO: renamed from: u.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0564j extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e f7001i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f7002j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float f7003k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ r f7004l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ U f7005m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ q f7006n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f7007o;
    public final /* synthetic */ float p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ s f7008q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f7009r = 100;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7010s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ u f7011t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0564j(e eVar, int i2, float f2, r rVar, U u2, q qVar, boolean z2, float f3, s sVar, int i3, u uVar) {
        super(1);
        this.f7001i = eVar;
        this.f7002j = i2;
        this.f7003k = f2;
        this.f7004l = rVar;
        this.f7005m = u2;
        this.f7006n = qVar;
        this.f7007o = z2;
        this.p = f3;
        this.f7008q = sVar;
        this.f7010s = i3;
        this.f7011t = uVar;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e6  */
    @Override // E1.c
    public final Object k(Object obj) {
        C0384l c0384l = (C0384l) obj;
        e eVar = this.f7001i;
        int i2 = this.f7002j;
        boolean zA = AbstractC0566l.a(eVar, i2);
        q qVar = this.f7006n;
        int i3 = this.f7010s;
        boolean z2 = this.f7007o;
        if (!zA) {
            float f2 = this.f7003k;
            float fQ = f2 > 0.0f ? j.q(((Number) c0384l.f5272e.getValue()).floatValue(), f2) : j.p(((Number) c0384l.f5272e.getValue()).floatValue(), f2);
            r rVar = this.f7004l;
            float f3 = fQ - rVar.f802h;
            float fA = this.f7005m.a(f3);
            if (AbstractC0566l.a(eVar, i2) || C0565k.q(z2, eVar, i2, i3)) {
                if (C0565k.q(z2, eVar, i2, i3)) {
                    eVar.a.i(i2, i3);
                    qVar.f801h = false;
                    c0384l.a();
                } else if (AbstractC0566l.a(eVar, i2)) {
                    throw new C0563i(a.O(eVar.a(i2)), (C0386n) this.f7011t.f805h);
                }
            } else if (f3 == fA) {
                rVar.f802h += f3;
                float f4 = this.p;
                if (z2) {
                    if (((Number) c0384l.f5272e.getValue()).floatValue() > f4) {
                        c0384l.a();
                    }
                } else if (((Number) c0384l.f5272e.getValue()).floatValue() < (-f4)) {
                    c0384l.a();
                }
                int i4 = this.f7009r;
                s sVar = this.f7008q;
                if (z2) {
                    if (sVar.f803h >= 2) {
                        p pVar = (p) l.q0(eVar.a.g().f6421j);
                        if (i2 - (pVar != null ? pVar.a : 0) > i4) {
                            eVar.a.i(i2 - i4, 0);
                        }
                    }
                } else if (sVar.f803h >= 2 && eVar.b() - i2 > i4) {
                    eVar.a.i(i4 + i2, 0);
                }
                if (C0565k.q(z2, eVar, i2, i3)) {
                    eVar.a.i(i2, i3);
                    qVar.f801h = false;
                    c0384l.a();
                } else if (AbstractC0566l.a(eVar, i2)) {
                    throw new C0563i(a.O(eVar.a(i2)), (C0386n) this.f7011t.f805h);
                }
            } else {
                c0384l.a();
                qVar.f801h = false;
            }
        } else if (C0565k.q(z2, eVar, i2, i3)) {
            eVar.a.i(i2, i3);
            qVar.f801h = false;
            c0384l.a();
        } else if (AbstractC0566l.a(eVar, i2)) {
            throw new C0563i(a.O(eVar.a(i2)), (C0386n) this.f7011t.f805h);
        }
        return m.a;
    }
}
