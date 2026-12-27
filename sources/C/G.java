package C;

import p030l.C0388p;

/* JADX INFO: loaded from: classes.dex */
public final class G extends F1.k implements E1.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final G f279j = new G(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final G f280k = new G(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final G f281l = new G(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f282i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G(int i2, int i3) {
        super(i2);
        this.f282i = i3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f282i) {
            case 0:
                long j2 = ((p003b0.c) obj).a;
                return S1.b.H(j2) ? new C0388p(p003b0.c.d(j2), p003b0.c.e(j2)) : M.a;
            case 1:
                C0388p c0388p = (C0388p) obj;
                return new p003b0.c(S1.b.v(c0388p.a, c0388p.f5287b));
            default:
                return p050s1.m.a;
        }
    }
}
