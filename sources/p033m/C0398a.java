package p033m;

import E1.e;
import M1.InterfaceC0190y;
import S0.h;
import p044q.g;
import p044q.j;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: m.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0398a extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5445l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ j f5446m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ g f5447n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0398a(j jVar, g gVar, d dVar) {
        super(2, dVar);
        this.f5446m = jVar;
        this.f5447n = gVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0398a) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new C0398a(this.f5446m, this.f5447n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5445l;
        if (i2 == 0) {
            h.R(obj);
            this.f5445l = 1;
            if (this.f5446m.a(this.f5447n, this) == aVar) {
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
