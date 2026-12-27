package p065x1;

import E1.e;
import F1.j;
import F1.x;
import S0.h;
import p062w1.d;
import p068y1.g;

/* JADX INFO: loaded from: classes.dex */
public final class b extends g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7499i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ e f7500j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f7501k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar, Object obj, d dVar) {
        super(dVar);
        this.f7500j = eVar;
        this.f7501k = obj;
        j.c(dVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        int i2 = this.f7499i;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f7499i = 2;
            h.R(obj);
            return obj;
        }
        this.f7499i = 1;
        h.R(obj);
        e eVar = this.f7500j;
        j.c(eVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
        x.d(2, eVar);
        return eVar.i(this.f7501k, this);
    }
}
