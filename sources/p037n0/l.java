package p037n0;

import E1.c;
import F1.j;
import F1.k;
import F1.u;
import java.util.List;
import p052t0.o0;
import p052t0.p0;
import p053t1.m;
import p054u.J;
import p054u.Y;

/* JADX INFO: loaded from: classes.dex */
public final class l extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5710i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ u f5711j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(u uVar, int i2) {
        super(1);
        this.f5710i = i2;
        this.f5711j = uVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f5710i) {
            case 0:
                m mVar = (m) obj;
                u uVar = this.f5711j;
                Object obj2 = uVar.f805h;
                if (obj2 == null && mVar.f5714w) {
                    uVar.f805h = mVar;
                } else if (obj2 != null && mVar.f5713v && mVar.f5714w) {
                    uVar.f805h = mVar;
                }
                return Boolean.TRUE;
            case 1:
                m mVar2 = (m) obj;
                o0 o0Var = o0.f6859h;
                if (!mVar2.f5714w) {
                    return o0Var;
                }
                this.f5711j.f805h = mVar2;
                return mVar2.f5713v ? o0.f6860i : o0Var;
            case 2:
                m mVar3 = (m) obj;
                if (mVar3.f5713v && mVar3.f5714w) {
                    this.f5711j.f805h = mVar3;
                }
                return Boolean.TRUE;
            default:
                p0 p0Var = (p0) obj;
                j.c(p0Var, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode");
                J j2 = ((Y) p0Var).f6982u;
                u uVar2 = this.f5711j;
                List listB0 = (List) uVar2.f805h;
                if (listB0 != null) {
                    listB0.add(j2);
                } else {
                    listB0 = m.b0(j2);
                }
                uVar2.f805h = listB0;
                return o0.f6860i;
        }
    }
}
