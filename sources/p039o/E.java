package p039o;

import A.F;
import E1.a;
import F1.k;
import J.X0;
import O0.b;
import O1.g;
import p030l.C0396y;
import p033m.h0;
import p050s1.m;
import p052t0.AbstractC0534f;
import p055u0.AbstractC0596i0;

/* JADX INFO: loaded from: classes.dex */
public final class E extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5819i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0454m0 f5820j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E(C0454m0 c0454m0, int i2) {
        super(0);
        this.f5819i = i2;
        this.f5820j = c0454m0;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    @Override // E1.a
    public final Object b() {
        boolean z2;
        switch (this.f5819i) {
            case 0:
                g gVar = this.f5820j.f6013A;
                if (gVar != null) {
                    gVar.y(r.a);
                }
                return m.a;
            case 1:
                C0469u0 c0469u0 = this.f5820j.f6020J;
                if (!c0469u0.a.b()) {
                    h0 h0Var = c0469u0.f6063b;
                    z2 = h0Var != null ? h0Var.e() : false;
                }
                return Boolean.valueOf(!z2);
            default:
                X0 x2 = AbstractC0596i0.f7264f;
                C0454m0 c0454m0 = this.f5820j;
                c0454m0.f6019I.a = new C0396y(new F((b) AbstractC0534f.i(c0454m0, x2)));
                return m.a;
        }
    }
}
