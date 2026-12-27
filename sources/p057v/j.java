package p057v;

import E1.a;
import android.graphics.Rect;
import android.view.View;
import p050s1.m;
import p052t0.AbstractC0534f;
import p052t0.InterfaceC0540l;
import p052t0.Z;
import p062w1.d;

/* JADX INFO: loaded from: classes.dex */
public final class j implements a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0540l f7468h;

    public j(InterfaceC0540l interfaceC0540l) {
        this.f7468h = interfaceC0540l;
    }

    @Override // p057v.a
    public final Object e0(Z z2, a aVar, d dVar) {
        View viewV = AbstractC0534f.v(this.f7468h);
        long jM = z2.m(0L);
        p003b0.d dVar2 = (p003b0.d) aVar.b();
        p003b0.d dVarI = dVar2 != null ? dVar2.i(jM) : null;
        if (dVarI != null) {
            viewV.requestRectangleOnScreen(new Rect((int) dVarI.a, (int) dVarI.f4366b, (int) dVarI.f4367c, (int) dVarI.f4368d), false);
        }
        return m.a;
    }
}
