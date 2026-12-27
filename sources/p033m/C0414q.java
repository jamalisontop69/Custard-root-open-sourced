package p033m;

import A0.e;
import A0.i;
import A0.p;
import A0.s;
import A0.t;
import E1.c;
import F1.k;
import J1.d;
import p050s1.m;
import p052t0.F;

/* JADX INFO: renamed from: m.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0414q extends k implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0414q f5541j = new C0414q(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0414q f5542k = new C0414q(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0414q f5543l = new C0414q(1, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0414q f5544m = new C0414q(1, 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C0414q f5545n = new C0414q(1, 4);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5546i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0414q(int i2, int i3) {
        super(i2);
        this.f5546i = i3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        m mVar = m.a;
        switch (this.f5546i) {
            case 0:
                ((F) obj).a();
                return mVar;
            case 1:
                return mVar;
            case 2:
                ((Number) obj).longValue();
                return mVar;
            case 3:
                e eVar = e.f95d;
                d[] dVarArr = s.a;
                t tVar = p.f156c;
                d dVar = s.a[1];
                tVar.a((i) obj, eVar);
                return mVar;
            default:
                return new n0(((Number) obj).intValue());
        }
    }
}
