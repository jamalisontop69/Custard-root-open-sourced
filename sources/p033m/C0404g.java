package p033m;

import E1.e;
import M1.A;
import M1.InterfaceC0190y;
import S0.h;
import p044q.g;
import p044q.j;
import p050s1.m;
import p062w1.d;
import p068y1.i;

/* JADX INFO: renamed from: m.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0404g extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0419w f5486l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0404g(C0419w c0419w, d dVar) {
        super(2, dVar);
        this.f5486l = c0419w;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        C0404g c0404g = (C0404g) l((InterfaceC0190y) obj, (d) obj2);
        m mVar = m.a;
        c0404g.o(mVar);
        return mVar;
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new C0404g(this.f5486l, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        h.R(obj);
        C0419w c0419w = this.f5486l;
        if (c0419w.f5574H == null) {
            g gVar = new g();
            j jVar = c0419w.f5580w;
            if (jVar != null) {
                A.p(c0419w.w0(), null, null, new C0398a(jVar, gVar, null), 3);
            }
            c0419w.f5574H = gVar;
        }
        return m.a;
    }
}
