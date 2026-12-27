package p033m;

import E1.e;
import M1.InterfaceC0190y;
import p044q.h;
import p044q.j;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: m.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0399b extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5451l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ j f5452m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ h f5453n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0399b(j jVar, h hVar, d dVar) {
        super(2, dVar);
        this.f5452m = jVar;
        this.f5453n = hVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0399b) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new C0399b(this.f5452m, this.f5453n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f5451l;
        if (i2 == 0) {
            S0.h.R(obj);
            this.f5451l = 1;
            if (this.f5452m.a(this.f5453n, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S0.h.R(obj);
        }
        return m.a;
    }
}
