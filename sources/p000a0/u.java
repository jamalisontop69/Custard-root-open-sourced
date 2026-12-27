package p000a0;

import E1.a;
import F1.k;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class u extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f3973i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ t f3974j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(t tVar, int i2) {
        super(0);
        this.f3973i = i2;
        this.f3974j = tVar;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f3973i) {
            case 0:
                this.f3974j.I0();
                break;
            default:
                t tVar = this.f3974j;
                if (tVar.f3044h.f3055t) {
                    d.A(tVar);
                }
                break;
        }
        return m.a;
    }
}
