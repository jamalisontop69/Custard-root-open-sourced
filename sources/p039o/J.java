package p039o;

import E1.c;
import E1.e;
import F1.u;
import O1.g;
import S0.h;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class J extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public u f5852l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5853m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f5854n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ u f5855o;
    public final /* synthetic */ C0454m0 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(u uVar, C0454m0 c0454m0, d dVar) {
        super(2, dVar);
        this.f5855o = uVar;
        this.p = c0454m0;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((J) l((c) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        J j2 = new J(this.f5855o, this.p, dVar);
        j2.f5854n = obj;
        return j2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0041 -> B:25:0x0053). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x004d -> B:24:0x0050). Please report as a decompilation issue!!! */
    @Override // p068y1.a
    public final Object o(Object obj) {
        c cVar;
        u uVar;
        Object obj2;
        AbstractC0470v abstractC0470v;
        a aVar = a.f7495h;
        int i2 = this.f5853m;
        if (i2 == 0) {
            h.R(obj);
            cVar = (c) this.f5854n;
            uVar = this.f5855o;
            obj2 = uVar.f805h;
            if (!(obj2 instanceof C0468u) || (obj2 instanceof r)) {
                return m.a;
            }
            abstractC0470v = null;
            C0464s c0464s = obj2 instanceof C0464s ? (C0464s) obj2 : null;
            if (c0464s != null) {
                cVar.k(c0464s);
            }
            g gVar = this.p.f6013A;
            if (gVar != null) {
                this.f5854n = cVar;
                this.f5852l = uVar;
                this.f5853m = 1;
                obj = gVar.c(this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            uVar.f805h = abstractC0470v;
            uVar = this.f5855o;
            obj2 = uVar.f805h;
            if (obj2 instanceof C0468u) {
            }
            return m.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        uVar = this.f5852l;
        cVar = (c) this.f5854n;
        h.R(obj);
        abstractC0470v = (AbstractC0470v) obj;
        uVar.f805h = abstractC0470v;
        uVar = this.f5855o;
        obj2 = uVar.f805h;
        if (obj2 instanceof C0468u) {
        }
        return m.a;
    }
}
