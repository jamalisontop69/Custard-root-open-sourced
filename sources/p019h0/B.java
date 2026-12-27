package p019h0;

/* JADX INFO: loaded from: classes.dex */
public abstract class B {
    public final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4659b;

    public B(int i2, boolean z2, boolean z3) {
        z2 = (i2 & 1) != 0 ? false : z2;
        z3 = (i2 & 2) != 0 ? false : z3;
        this.a = z2;
        this.f4659b = z3;
    }
}
