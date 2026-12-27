package L1;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements K1.g {
    public final CharSequence a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final E1.e f2182d;

    public c(CharSequence charSequence, int i2, int i3, E1.e eVar) {
        F1.j.e(charSequence, "input");
        this.a = charSequence;
        this.f2180b = i2;
        this.f2181c = i3;
        this.f2182d = eVar;
    }

    @Override // K1.g
    public final Iterator iterator() {
        return new b(this);
    }
}
