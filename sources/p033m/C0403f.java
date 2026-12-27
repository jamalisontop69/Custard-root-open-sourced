package p033m;

import E1.e;
import M1.InterfaceC0190y;
import S0.h;
import p044q.j;
import p044q.l;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: m.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0403f extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5482l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0419w f5483m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ l f5484n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0403f(C0419w c0419w, l lVar, d dVar) {
        super(2, dVar);
        this.f5483m = c0419w;
        this.f5484n = lVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0403f) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new C0403f(this.f5483m, this.f5484n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5482l;
        if (i2 == 0) {
            h.R(obj);
            j jVar = this.f5483m.f5580w;
            if (jVar != null) {
                p044q.m mVar = new p044q.m(this.f5484n);
                this.f5482l = 1;
                if (jVar.a(mVar, this) == aVar) {
                    return aVar;
                }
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
