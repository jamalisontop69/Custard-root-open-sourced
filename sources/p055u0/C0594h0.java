package p055u0;

import E1.e;
import G.C0075h;
import J.C0114d;
import J.C0135n0;
import J.C0152w0;
import J.Z;
import J.r;
import android.content.Context;

/* JADX INFO: renamed from: u0.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0594h0 extends AbstractC0579a {
    public final C0135n0 p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f7256q;

    public C0594h0(Context context) {
        super(context, null, 0);
        this.p = C0114d.M(null, Z.f1892m);
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }

    @Override // p055u0.AbstractC0579a
    public final void a(int i2, r rVar) {
        int i3;
        rVar.W(420213850);
        if ((i2 & 6) == 0) {
            i3 = (rVar.i(this) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            e eVar = (e) this.p.getValue();
            if (eVar == null) {
                rVar.U(358373017);
            } else {
                rVar.U(150107752);
                eVar.i(rVar, 0);
            }
            rVar.r(false);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0075h(i2, 8, this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return C0594h0.class.getName();
    }

    @Override // p055u0.AbstractC0579a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f7256q;
    }

    public final void setContent(e eVar) {
        this.f7256q = true;
        this.p.setValue(eVar);
        if (isAttachedToWindow()) {
            if (this.f7212k == null && !isAttachedToWindow()) {
                throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.".toString());
            }
            c();
        }
    }
}
