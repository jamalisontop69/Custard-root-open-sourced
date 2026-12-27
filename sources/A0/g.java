package A0;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public final E1.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E1.a f98b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f99c;

    public g(E1.a aVar, E1.a aVar2, boolean z2) {
        this.a = aVar;
        this.f98b = aVar2;
        this.f99c = z2;
    }

    public final String toString() {
        return "ScrollAxisRange(value=" + ((Number) this.a.b()).floatValue() + ", maxValue=" + ((Number) this.f98b.b()).floatValue() + ", reverseScrolling=" + this.f99c + ')';
    }
}
