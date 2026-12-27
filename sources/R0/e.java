package R0;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import p046r0.H;
import p046r0.I;
import p046r0.InterfaceC0517o;
import p046r0.J;
import p052t0.D;
import p053t1.u;

/* JADX INFO: loaded from: classes.dex */
public final class e implements H {
    public final /* synthetic */ k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D f2618b;

    public e(s sVar, D d2) {
        this.a = sVar;
        this.f2618b = d2;
    }

    @Override // p046r0.H
    public final int a(InterfaceC0517o interfaceC0517o, List list, int i2) {
        k kVar = this.a;
        ViewGroup.LayoutParams layoutParams = kVar.getLayoutParams();
        F1.j.b(layoutParams);
        kVar.measure(k.e(kVar, 0, i2, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return kVar.getMeasuredHeight();
    }

    @Override // p046r0.H
    public final int c(InterfaceC0517o interfaceC0517o, List list, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        k kVar = this.a;
        ViewGroup.LayoutParams layoutParams = kVar.getLayoutParams();
        F1.j.b(layoutParams);
        kVar.measure(iMakeMeasureSpec, k.e(kVar, 0, i2, layoutParams.height));
        return kVar.getMeasuredWidth();
    }

    @Override // p046r0.H
    public final I d(J j2, List list, long j3) {
        k kVar = this.a;
        int childCount = kVar.getChildCount();
        u uVar = u.f6912h;
        if (childCount == 0) {
            return j2.x(O0.a.j(j3), O0.a.i(j3), uVar, b.f2609k);
        }
        if (O0.a.j(j3) != 0) {
            kVar.getChildAt(0).setMinimumWidth(O0.a.j(j3));
        }
        if (O0.a.i(j3) != 0) {
            kVar.getChildAt(0).setMinimumHeight(O0.a.i(j3));
        }
        int iJ = O0.a.j(j3);
        int iH = O0.a.h(j3);
        ViewGroup.LayoutParams layoutParams = kVar.getLayoutParams();
        F1.j.b(layoutParams);
        int iE = k.e(kVar, iJ, iH, layoutParams.width);
        int i2 = O0.a.i(j3);
        int iG = O0.a.g(j3);
        ViewGroup.LayoutParams layoutParams2 = kVar.getLayoutParams();
        F1.j.b(layoutParams2);
        kVar.measure(iE, k.e(kVar, i2, iG, layoutParams2.height));
        return j2.x(kVar.getMeasuredWidth(), kVar.getMeasuredHeight(), uVar, new c(kVar, this.f2618b, 1));
    }

    @Override // p046r0.H
    public final int f(InterfaceC0517o interfaceC0517o, List list, int i2) {
        k kVar = this.a;
        ViewGroup.LayoutParams layoutParams = kVar.getLayoutParams();
        F1.j.b(layoutParams);
        kVar.measure(k.e(kVar, 0, i2, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return kVar.getMeasuredHeight();
    }

    @Override // p046r0.H
    public final int g(InterfaceC0517o interfaceC0517o, List list, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        k kVar = this.a;
        ViewGroup.LayoutParams layoutParams = kVar.getLayoutParams();
        F1.j.b(layoutParams);
        kVar.measure(iMakeMeasureSpec, k.e(kVar, 0, i2, layoutParams.height));
        return kVar.getMeasuredWidth();
    }
}
