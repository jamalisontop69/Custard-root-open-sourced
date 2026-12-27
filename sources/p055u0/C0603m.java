package p055u0;

import R0.k;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import p007c1.AbstractC0319b;
import p009d1.h;
import p052t0.D;

/* JADX INFO: renamed from: u0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0603m extends AbstractC0319b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0618u f7285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D f7286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0618u f7287f;

    public C0603m(C0618u c0618u, D d2, C0618u c0618u2) {
        this.f7285d = c0618u;
        this.f7286e = d2;
        this.f7287f = c0618u2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    @Override // p007c1.AbstractC0319b
    public final void b(View view, h hVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        AccessibilityNodeInfo accessibilityNodeInfo = hVar.a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        C0618u c0618u = this.f7285d;
        if (c0618u.f7398t.r()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        }
        D d2 = this.f7286e;
        D dT = d2.t();
        while (true) {
            if (dT == null) {
                dT = null;
                break;
            } else if (dT.D.f(8)) {
                break;
            } else {
                dT = dT.t();
            }
        }
        Integer numValueOf = dT != null ? Integer.valueOf(dT.f6652i) : null;
        if (numValueOf != null) {
            if (numValueOf.intValue() == c0618u.getSemanticsOwner().a().f136g) {
                numValueOf = -1;
            }
        } else {
            numValueOf = -1;
        }
        int iIntValue = numValueOf.intValue();
        hVar.f4578b = iIntValue;
        C0618u c0618u2 = this.f7287f;
        accessibilityNodeInfo.setParent(c0618u2, iIntValue);
        int i2 = d2.f6652i;
        G g2 = c0618u.f7398t;
        int iE = g2.f7090C.e(i2);
        if (iE != -1) {
            k kVarW = M.w(c0618u.getAndroidViewsHandler$ui_release(), iE);
            if (kVarW != null) {
                accessibilityNodeInfo.setTraversalBefore(kVarW);
            } else {
                accessibilityNodeInfo.setTraversalBefore(c0618u2, iE);
            }
            C0618u.a(c0618u, i2, accessibilityNodeInfo, g2.E);
        }
        int iE2 = g2.D.e(i2);
        if (iE2 != -1) {
            k kVarW2 = M.w(c0618u.getAndroidViewsHandler$ui_release(), iE2);
            if (kVarW2 != null) {
                accessibilityNodeInfo.setTraversalAfter(kVarW2);
            } else {
                accessibilityNodeInfo.setTraversalAfter(c0618u2, iE2);
            }
            C0618u.a(c0618u, i2, accessibilityNodeInfo, g2.f7091F);
        }
    }
}
