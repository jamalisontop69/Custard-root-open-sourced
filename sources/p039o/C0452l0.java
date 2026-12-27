package p039o;

import E1.e;
import S0.h;
import p003b0.c;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: o.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0452l0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6009l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ long f6010m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0454m0 f6011n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0452l0(C0454m0 c0454m0, d dVar) {
        super(2, dVar);
        this.f6011n = c0454m0;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        long j2 = ((c) obj).a;
        C0452l0 c0452l0 = new C0452l0(this.f6011n, (d) obj2);
        c0452l0.f6010m = j2;
        return c0452l0.o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        C0452l0 c0452l0 = new C0452l0(this.f6011n, dVar);
        c0452l0.f6010m = ((c) obj).a;
        return c0452l0;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f6009l;
        if (i2 == 0) {
            h.R(obj);
            long j2 = this.f6010m;
            C0469u0 c0469u0 = this.f6011n.f6020J;
            this.f6009l = 1;
            obj = androidx.compose.foundation.gestures.a.a(c0469u0, j2, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h.R(obj);
        }
        return obj;
    }
}
