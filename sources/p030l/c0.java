package p030l;

import E1.c;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements InterfaceC0381i {
    public final q0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o0 f5201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f5202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f5203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractC0390s f5204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractC0390s f5205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AbstractC0390s f5206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f5207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AbstractC0390s f5208i;

    public c0(InterfaceC0385m interfaceC0385m, o0 o0Var, Object obj, Object obj2, AbstractC0390s abstractC0390s) {
        this.a = interfaceC0385m.a(o0Var);
        this.f5201b = o0Var;
        this.f5202c = obj2;
        this.f5203d = obj;
        this.f5204e = (AbstractC0390s) o0Var.a.k(obj);
        c cVar = o0Var.a;
        this.f5205f = (AbstractC0390s) cVar.k(obj2);
        this.f5206g = abstractC0390s != null ? AbstractC0377e.g(abstractC0390s) : ((AbstractC0390s) cVar.k(obj)).c();
        this.f5207h = -1L;
    }

    @Override // p030l.InterfaceC0381i
    public final boolean a() {
        return this.a.a();
    }

    @Override // p030l.InterfaceC0381i
    public final Object b() {
        return this.f5202c;
    }

    @Override // p030l.InterfaceC0381i
    public final Object d(long j2) {
        if (c(j2)) {
            return this.f5202c;
        }
        AbstractC0390s abstractC0390sH = this.a.h(j2, this.f5204e, this.f5205f, this.f5206g);
        int iB = abstractC0390sH.b();
        for (int i2 = 0; i2 < iB; i2++) {
            if (!(!Float.isNaN(abstractC0390sH.a(i2)))) {
                throw new IllegalStateException("AnimationVector cannot contain a NaN. " + abstractC0390sH + ". Animation: " + this + ", playTimeNanos: " + j2);
            }
        }
        return this.f5201b.f5286b.k(abstractC0390sH);
    }

    @Override // p030l.InterfaceC0381i
    public final AbstractC0390s e(long j2) {
        if (!c(j2)) {
            return this.a.i(j2, this.f5204e, this.f5205f, this.f5206g);
        }
        AbstractC0390s abstractC0390sD = this.f5208i;
        if (abstractC0390sD == null) {
            abstractC0390sD = this.a.d(this.f5204e, this.f5205f, this.f5206g);
            this.f5208i = abstractC0390sD;
        }
        return abstractC0390sD;
    }

    @Override // p030l.InterfaceC0381i
    public final long f() {
        if (this.f5207h < 0) {
            this.f5207h = this.a.b(this.f5204e, this.f5205f, this.f5206g);
        }
        return this.f5207h;
    }

    @Override // p030l.InterfaceC0381i
    public final o0 g() {
        return this.f5201b;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.f5203d + " -> " + this.f5202c + ",initial velocity: " + this.f5206g + ", duration: " + (f() / 1000000) + " ms,animationSpec: " + this.a;
    }
}
