package F1;

/* JADX INFO: loaded from: classes.dex */
public final class l extends m implements J1.d, E1.c {
    public l(String str, String str2) {
        super(b.f788h, A0.s.class, str, str2, 1);
    }

    @Override // F1.c
    public final J1.a a() {
        v.a.getClass();
        return this;
    }

    public final void e() {
        if (this.f800n) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        J1.a aVarD = d();
        if (aVarD == this) {
            throw new D1.a("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        ((l) ((J1.d) aVarD)).e();
    }

    @Override // E1.c
    public final Object k(Object obj) {
        e();
        throw null;
    }
}
