package R0;

import java.util.HashMap;
import p052t0.D;
import p052t0.f0;
import p055u0.C0603m;
import p055u0.C0618u;

/* JADX INFO: loaded from: classes.dex */
public final class c extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2613i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ k f2614j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ D f2615k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(k kVar, D d2, int i2) {
        super(1);
        this.f2613i = i2;
        this.f2614j = kVar;
        this.f2615k = d2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f2613i) {
            case 0:
                f0 f0Var = (f0) obj;
                C0618u c0618u = f0Var instanceof C0618u ? (C0618u) f0Var : null;
                k kVar = this.f2614j;
                if (c0618u != null) {
                    HashMap<k, D> holderToLayoutNode = c0618u.getAndroidViewsHandler$ui_release().getHolderToLayoutNode();
                    D d2 = this.f2615k;
                    holderToLayoutNode.put(kVar, d2);
                    c0618u.getAndroidViewsHandler$ui_release().addView(kVar);
                    c0618u.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().put(d2, kVar);
                    kVar.setImportantForAccessibility(1);
                    p007c1.r.a(kVar, new C0603m(c0618u, d2, c0618u));
                }
                if (kVar.getView().getParent() != kVar) {
                    kVar.addView(kVar.getView());
                }
                break;
            case 1:
                l.d(this.f2614j, this.f2615k);
                break;
            default:
                k kVar2 = this.f2614j;
                l.d(kVar2, this.f2615k);
                ((C0618u) kVar2.f2641j).f7344B = true;
                break;
        }
        return p050s1.m.a;
    }
}
