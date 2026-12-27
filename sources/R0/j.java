package R0;

/* JADX INFO: loaded from: classes.dex */
public final class j extends F1.k implements E1.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2634i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ k f2635j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(s sVar, int i2) {
        super(0);
        this.f2634i = i2;
        this.f2635j = sVar;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f2634i) {
            case 0:
                this.f2635j.getLayoutNode().z();
                break;
            default:
                k kVar = this.f2635j;
                if (kVar.f2643l && kVar.isAttachedToWindow() && kVar.getView().getParent() == kVar) {
                    ((s) kVar).getSnapshotObserver().a(kVar, b.f2608j, kVar.getUpdate());
                }
                break;
        }
        return p050s1.m.a;
    }
}
