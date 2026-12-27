package J;

/* JADX INFO: renamed from: J.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0130l extends IllegalStateException {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f1922h;

    public C0130l(String str) {
        this.f1922h = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f1922h;
    }
}
