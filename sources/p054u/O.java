package p054u;

import E1.e;
import M1.InterfaceC0190y;
import S0.h;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class O extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6954l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ P f6955m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f6956n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(P p, int i2, d dVar) {
        super(2, dVar);
        this.f6955m = p;
        this.f6956n = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((O) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new O(this.f6955m, this.f6956n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f6954l;
        if (i2 == 0) {
            h.R(obj);
            L l2 = this.f6955m.f6960v;
            this.f6954l = 1;
            if (l2.f(this.f6956n, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h.R(obj);
        }
        return m.a;
    }
}
