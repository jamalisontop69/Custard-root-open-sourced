package M1;

/* JADX INFO: loaded from: classes.dex */
public final class I implements S {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f2212h;

    public I(boolean z2) {
        this.f2212h = z2;
    }

    @Override // M1.S
    public final boolean b() {
        return this.f2212h;
    }

    @Override // M1.S
    public final k0 c() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.f2212h ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
