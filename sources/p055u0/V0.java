package p055u0;

import E1.e;
import J.C0156y0;
import J.D0;
import M1.InterfaceC0190y;
import P1.x;
import S0.h;
import android.view.View;
import konata.app.R;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class V0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7189l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ D0 f7190m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ View f7191n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V0(D0 d2, View view, d dVar) {
        super(2, dVar);
        this.f7190m = d2;
        this.f7191n = view;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((V0) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new V0(this.f7190m, this.f7191n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f7189l;
        m mVar = m.a;
        D0 d2 = this.f7190m;
        View view = this.f7191n;
        try {
            if (i2 == 0) {
                h.R(obj);
                this.f7189l = 1;
                Object objE = x.e(d2.f1771r, new C0156y0(2, null), this);
                if (objE != aVar) {
                    objE = mVar;
                }
                if (objE == aVar) {
                    return aVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                h.R(obj);
            }
            if (e1.b(view) == d2) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
            return mVar;
        } catch (Throwable th) {
            if (e1.b(view) == d2) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
            throw th;
        }
    }
}
