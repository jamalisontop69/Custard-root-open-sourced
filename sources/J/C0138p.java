package J;

/* JADX INFO: renamed from: J.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0138p {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1938b;

    public /* synthetic */ C0138p(Object obj, int i2) {
        this.a = i2;
        this.f1938b = obj;
    }

    public final void a() {
        switch (this.a) {
            case 0:
                ((r) this.f1938b).f1988z--;
                break;
            default:
                ((T.s) this.f1938b).f2912j--;
                break;
        }
    }

    public final void b() {
        switch (this.a) {
            case 0:
                ((r) this.f1938b).f1988z++;
                break;
            default:
                ((T.s) this.f1938b).f2912j++;
                break;
        }
    }
}
