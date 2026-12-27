package p039o;

import E1.e;
import S0.h;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: o.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0438e0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5962l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f5963m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ e f5964n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0469u0 f5965o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0438e0(J j2, C0469u0 c0469u0, d dVar) {
        super(2, dVar);
        this.f5964n = j2;
        this.f5965o = c0469u0;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0438e0) l((C0463r0) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        C0438e0 c0438e0 = new C0438e0((J) this.f5964n, this.f5965o, dVar);
        c0438e0.f5963m = obj;
        return c0438e0;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5962l;
        if (i2 == 0) {
            h.R(obj);
            C0436d0 c0436d0 = new C0436d0((C0463r0) this.f5963m, 0, this.f5965o);
            this.f5962l = 1;
            if (this.f5964n.i(c0436d0, this) == aVar) {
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
