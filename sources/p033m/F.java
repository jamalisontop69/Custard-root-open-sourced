package p033m;

import E1.e;
import M1.H;
import M1.InterfaceC0190y;
import S0.h;
import p044q.j;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class F extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5393l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ j f5394m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p044q.i f5395n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ H f5396o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(j jVar, p044q.i iVar, H h2, d dVar) {
        super(2, dVar);
        this.f5394m = jVar;
        this.f5395n = iVar;
        this.f5396o = h2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((F) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new F(this.f5394m, this.f5395n, this.f5396o, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5393l;
        if (i2 == 0) {
            h.R(obj);
            this.f5393l = 1;
            if (this.f5394m.a(this.f5395n, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h.R(obj);
        }
        H h2 = this.f5396o;
        if (h2 != null) {
            h2.a();
        }
        return m.a;
    }
}
