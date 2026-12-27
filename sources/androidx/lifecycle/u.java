package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class u {
    public EnumC0289o a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f4285b;

    public final void a(InterfaceC0293t interfaceC0293t, EnumC0288n enumC0288n) {
        EnumC0289o enumC0289oA = enumC0288n.a();
        EnumC0289o enumC0289o = this.a;
        F1.j.e(enumC0289o, "state1");
        if (enumC0289oA.compareTo(enumC0289o) < 0) {
            enumC0289o = enumC0289oA;
        }
        this.a = enumC0289o;
        this.f4285b.f(interfaceC0293t, enumC0288n);
        this.a = enumC0289oA;
    }
}
