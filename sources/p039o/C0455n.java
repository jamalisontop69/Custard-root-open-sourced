package p039o;

import E1.e;
import S0.h;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: o.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0455n extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6030l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f6031m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0461q f6032n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ e f6033o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0455n(C0461q c0461q, e eVar, d dVar) {
        super(2, dVar);
        this.f6032n = c0461q;
        this.f6033o = eVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0455n) l((U) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        C0455n c0455n = new C0455n(this.f6032n, this.f6033o, dVar);
        c0455n.f6031m = obj;
        return c0455n;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f6030l;
        C0461q c0461q = this.f6032n;
        try {
            if (i2 == 0) {
                h.R(obj);
                U u2 = (U) this.f6031m;
                c0461q.f6045d.setValue(Boolean.TRUE);
                e eVar = this.f6033o;
                this.f6030l = 1;
                if (eVar.i(u2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                h.R(obj);
            }
            c0461q.f6045d.setValue(Boolean.FALSE);
            return m.a;
        } catch (Throwable th) {
            c0461q.f6045d.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
