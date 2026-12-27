package M1;

/* JADX INFO: renamed from: M1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0171e implements n0 {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2239b;

    public /* synthetic */ C0171e(Object obj, int i2) {
        this.a = i2;
        this.f2239b = obj;
    }

    public final void a(Throwable th) {
        switch (this.a) {
            case 0:
                ((E1.c) this.f2239b).k(th);
                break;
            default:
                ((H) this.f2239b).a();
                break;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "CancelHandler.UserSupplied[" + ((E1.c) this.f2239b).getClass().getSimpleName() + '@' + A.h(this) + ']';
            default:
                return "DisposeOnCancel[" + ((H) this.f2239b) + ']';
        }
    }
}
