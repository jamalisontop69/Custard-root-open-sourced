package Q1;

import M1.A;
import P1.InterfaceC0196e;
import P1.InterfaceC0197f;

/* JADX INFO: loaded from: classes.dex */
public final class n extends h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final E1.f f2575l;

    public n(E1.f fVar, InterfaceC0196e interfaceC0196e, p062w1.i iVar, int i2, O1.a aVar) {
        super(interfaceC0196e, iVar, i2, aVar);
        this.f2575l = fVar;
    }

    @Override // Q1.h
    public final h a(p062w1.i iVar, int i2, O1.a aVar) {
        return new n(this.f2575l, this.f2556k, iVar, i2, aVar);
    }

    @Override // Q1.h
    public final Object d(InterfaceC0197f interfaceC0197f, p062w1.d dVar) {
        Object objD = A.d(new m(this, interfaceC0197f, null), dVar);
        return objD == p065x1.a.f7495h ? objD : p050s1.m.a;
    }
}
