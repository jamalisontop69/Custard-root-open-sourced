package C;

/* JADX INFO: renamed from: C.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0013b extends F1.k implements E1.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f354i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0025n f355j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0013b(InterfaceC0025n interfaceC0025n, int i2) {
        super(0);
        this.f354i = i2;
        this.f355j = interfaceC0025n;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f354i) {
            case 0:
                break;
        }
        return Boolean.valueOf(S1.b.H(this.f355j.a()));
    }
}
