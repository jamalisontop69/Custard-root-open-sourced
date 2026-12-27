package p045r;

import E1.e;
import F1.k;
import H1.a;
import O0.h;
import O0.j;
import V.b;
import V.f;

/* JADX INFO: renamed from: r.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0487j extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6207i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ f f6208j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0487j() {
        super(2);
        this.f6207i = 0;
        this.f6208j = b.f3030r;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f6207i) {
            case 0:
                return Integer.valueOf(this.f6208j.a(0, ((Number) obj).intValue()));
            default:
                return new h(a.b(0, this.f6208j.a(0, (int) (4294967295L & ((j) obj).a))));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0487j(f fVar) {
        super(2);
        this.f6207i = 1;
        this.f6208j = fVar;
    }
}
