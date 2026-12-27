package p065x1;

import E1.e;
import F1.j;
import F1.x;
import S0.h;
import p062w1.d;
import p062w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p068y1.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7502k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ e f7503l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f7504m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, i iVar, e eVar, Object obj) {
        super(dVar, iVar);
        this.f7503l = eVar;
        this.f7504m = obj;
        j.c(dVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        int i2 = this.f7502k;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f7502k = 2;
            h.R(obj);
            return obj;
        }
        this.f7502k = 1;
        h.R(obj);
        e eVar = this.f7503l;
        j.c(eVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
        x.d(2, eVar);
        return eVar.i(this.f7504m, this);
    }
}
