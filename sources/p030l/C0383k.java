package p030l;

/* JADX INFO: renamed from: l.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0383k {
    public final C0386n a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5258b;

    public C0383k(int i2, C0386n c0386n) {
        this.a = c0386n;
        this.f5258b = i2;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("AnimationResult(endReason=");
        int i2 = this.f5258b;
        if (i2 != 1) {
            str = i2 != 2 ? "null" : "Finished";
        } else {
            str = "BoundReached";
        }
        sb.append(str);
        sb.append(", endState=");
        sb.append(this.a);
        sb.append(')');
        return sb.toString();
    }
}
