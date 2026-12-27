package p052t0;

import E1.a;
import F1.j;
import F1.k;
import V.m;
import p045r.E;

/* JADX INFO: renamed from: t0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0530b extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6811i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0531c f6812j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0530b(C0531c c0531c, int i2) {
        super(0);
        this.f6811i = i2;
        this.f6812j = c0531c;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f6811i) {
            case 0:
                this.f6812j.K0();
                break;
            default:
                C0531c c0531c = this.f6812j;
                m mVar = c0531c.f6813u;
                j.c(mVar, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
                ((E) mVar).j(c0531c);
                break;
        }
        return p050s1.m.a;
    }
}
