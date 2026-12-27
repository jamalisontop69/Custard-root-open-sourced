package p066y;

import E1.e;
import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import S0.h;
import p044q.j;
import p044q.k;
import p044q.l;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f7690l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7691m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f7692n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f7693o;
    public final /* synthetic */ j p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(InterfaceC0119f0 interfaceC0119f0, long j2, j jVar, d dVar) {
        super(2, dVar);
        this.f7692n = interfaceC0119f0;
        this.f7693o = j2;
        this.p = jVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((h0) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new h0(this.f7692n, this.f7693o, this.p, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    /* JADX WARN: Code duplicated, block: B:23:0x005d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    @Override // p068y1.a
    public final Object o(Object obj) {
        InterfaceC0119f0 interfaceC0119f0;
        l lVar;
        l lVar2;
        a aVar = a.f7495h;
        int i2 = this.f7691m;
        j jVar = this.p;
        InterfaceC0119f0 interfaceC0119f1 = this.f7692n;
        if (i2 != 0) {
            if (i2 == 1) {
                interfaceC0119f0 = (InterfaceC0119f0) this.f7690l;
                h.R(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lVar2 = (l) this.f7690l;
                h.R(obj);
            }
            lVar = lVar2;
            interfaceC0119f1.setValue(lVar);
            return m.a;
        }
        h.R(obj);
        l lVar3 = (l) interfaceC0119f1.getValue();
        if (lVar3 != null) {
            k kVar = new k(lVar3);
            if (jVar != null) {
                this.f7690l = interfaceC0119f1;
                this.f7691m = 1;
                if (jVar.a(kVar, this) == aVar) {
                    return aVar;
                }
            }
            interfaceC0119f0 = interfaceC0119f1;
        } else {
            lVar = new l(this.f7693o);
            if (jVar != null) {
                this.f7690l = lVar;
                this.f7691m = 2;
                if (jVar.a(lVar, this) == aVar) {
                    return aVar;
                }
                lVar2 = lVar;
                lVar = lVar2;
            }
        }
        interfaceC0119f1.setValue(lVar);
        return m.a;
        interfaceC0119f0.setValue(null);
        lVar = new l(this.f7693o);
        if (jVar != null) {
            this.f7690l = lVar;
            this.f7691m = 2;
            if (jVar.a(lVar, this) == aVar) {
                return aVar;
            }
            lVar2 = lVar;
            lVar = lVar2;
        }
        interfaceC0119f1.setValue(lVar);
        return m.a;
    }
}
