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

/* JADX INFO: renamed from: m.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0405h extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0419w f5487l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0405h(C0419w c0419w, d dVar) {
        super(2, dVar);
        this.f5487l = c0419w;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        C0405h c0405h = (C0405h) l((InterfaceC0190y) obj, (d) obj2);
        m mVar = m.a;
        c0405h.o(mVar);
        return mVar;
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new C0405h(this.f5487l, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        h.R(obj);
        C0419w c0419w = this.f5487l;
        g gVar = c0419w.f5574H;
        if (gVar != null) {
            p044q.h hVar = new p044q.h(gVar);
            j jVar = c0419w.f5580w;
            if (jVar != null) {
                A.p(c0419w.w0(), null, null, new C0399b(jVar, hVar, null), 3);
            }
            c0419w.f5574H = null;
        }
        return m.a;
    }
}
