package p052t0;

import S1.b;
import p000a0.k;

/* JADX INFO: renamed from: t0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0535g implements k {
    public static final C0535g a = new C0535g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f6832b;

    @Override // p000a0.k
    public final boolean a() {
        Boolean bool = f6832b;
        if (bool != null) {
            return bool.booleanValue();
        }
        b.Z("canFocus is read before it is written");
        throw null;
    }

    @Override // p000a0.k
    public final void b(boolean z2) {
        f6832b = Boolean.valueOf(z2);
    }
}
