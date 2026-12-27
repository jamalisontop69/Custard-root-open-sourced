package p033m;

import E1.e;
import S0.h;
import p037n0.F;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: m.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0409l extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5505l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f5506m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0410m f5507n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0409l(C0410m c0410m, d dVar) {
        super(2, dVar);
        this.f5507n = c0410m;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0409l) l((F) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        C0409l c0409l = new C0409l(this.f5507n, dVar);
        c0409l.f5506m = obj;
        return c0409l;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5505l;
        if (i2 == 0) {
            h.R(obj);
            F f2 = (F) this.f5506m;
            C0408k c0408k = new C0408k(this.f5507n, null);
            this.f5505l = 1;
            if (S1.a.q(f2, c0408k, this) == aVar) {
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
