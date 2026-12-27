package p070z0;

import A0.g;
import A0.p;
import S0.h;
import S1.b;
import p003b0.c;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class e extends i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7889l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7890m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public /* synthetic */ float f7891n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ f f7892o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, d dVar) {
        super(2, dVar);
        this.f7892o = fVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((e) l(Float.valueOf(((Number) obj).floatValue()), (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        e eVar = new e(this.f7892o, dVar);
        eVar.f7891n = ((Number) obj).floatValue();
        return eVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        boolean z2;
        a aVar = a.f7495h;
        int i2 = this.f7890m;
        if (i2 == 0) {
            h.R(obj);
            float f2 = this.f7891n;
            f fVar = this.f7892o;
            E1.e eVar = (E1.e) H1.a.y(fVar.a.f133d, A0.h.f104e);
            if (eVar == null) {
                b.Z("Required value was null.");
                throw null;
            }
            boolean z3 = ((g) fVar.a.f133d.b(p.p)).f99c;
            if (z3) {
                f2 = -f2;
            }
            c cVar = new c(b.v(0.0f, f2));
            this.f7889l = z3;
            this.f7890m = 1;
            obj = eVar.i(cVar, this);
            if (obj == aVar) {
                return aVar;
            }
            z2 = z3;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = this.f7889l;
            h.R(obj);
        }
        long j2 = ((c) obj).a;
        return new Float(z2 ? -c.e(j2) : c.e(j2));
    }
}
