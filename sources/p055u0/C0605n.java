package p055u0;

import E1.c;
import F1.k;
import p050s1.m;

/* JADX INFO: renamed from: u0.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0605n extends k implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0605n f7292j = new C0605n(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0605n f7293k = new C0605n(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0605n f7294l = new C0605n(1, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0605n f7295m = new C0605n(1, 3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7296i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0605n(int i2, int i3) {
        super(i2);
        this.f7296i = i3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f7296i) {
            case 0:
                return m.a;
            case 1:
                return Boolean.TRUE;
            case 2:
                return Boolean.FALSE;
            default:
                return Boolean.valueOf(M.l(obj));
        }
    }
}
