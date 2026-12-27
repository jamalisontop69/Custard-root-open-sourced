package p054u;

import E1.a;
import F1.k;

/* JADX INFO: loaded from: classes.dex */
public final class M extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6950i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ P f6951j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ M(P p, int i2) {
        super(0);
        this.f6950i = i2;
        this.f6951j = p;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f6950i) {
            case 0:
                P p = this.f6951j;
                return Float.valueOf(p.f6960v.a() - p.f6960v.c());
            case 1:
                return Float.valueOf(this.f6951j.f6960v.b());
            default:
                return Float.valueOf(this.f6951j.f6960v.e());
        }
    }
}
