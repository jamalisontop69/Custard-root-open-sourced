package p030l;

import E1.c;
import F1.j;
import J.C0114d;
import J.C0135n0;
import J.Z;
import p050s1.m;
import p062w1.d;
import p065x1.a;

/* JADX INFO: renamed from: l.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0376d {
    public final o0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0386n f5210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0135n0 f5211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0135n0 f5212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Q f5213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AbstractC0390s f5214g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AbstractC0390s f5215h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AbstractC0390s f5216i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AbstractC0390s f5217j;

    public C0376d(Object obj, o0 o0Var, Object obj2) {
        this.a = o0Var;
        this.f5209b = obj2;
        C0386n c0386n = new C0386n(o0Var, obj, null, 60);
        this.f5210c = c0386n;
        Boolean bool = Boolean.FALSE;
        Z z2 = Z.f1892m;
        this.f5211d = C0114d.M(bool, z2);
        this.f5212e = C0114d.M(obj, z2);
        this.f5213f = new Q();
        new U(obj2);
        AbstractC0390s abstractC0390s = c0386n.f5280j;
        boolean z3 = abstractC0390s instanceof C0387o;
        AbstractC0390s abstractC0390s2 = z3 ? AbstractC0377e.f5225e : abstractC0390s instanceof C0388p ? AbstractC0377e.f5226f : abstractC0390s instanceof C0389q ? AbstractC0377e.f5227g : AbstractC0377e.f5228h;
        this.f5214g = abstractC0390s2;
        AbstractC0390s abstractC0390s3 = z3 ? AbstractC0377e.a : abstractC0390s instanceof C0388p ? AbstractC0377e.f5222b : abstractC0390s instanceof C0389q ? AbstractC0377e.f5223c : AbstractC0377e.f5224d;
        this.f5215h = abstractC0390s3;
        this.f5216i = abstractC0390s2;
        this.f5217j = abstractC0390s3;
    }

    public static final Object a(C0376d c0376d, Object obj) {
        AbstractC0390s abstractC0390s = c0376d.f5214g;
        AbstractC0390s abstractC0390s2 = c0376d.f5216i;
        boolean zA = j.a(abstractC0390s2, abstractC0390s);
        AbstractC0390s abstractC0390s3 = c0376d.f5217j;
        if (zA && j.a(abstractC0390s3, c0376d.f5215h)) {
            return obj;
        }
        o0 o0Var = c0376d.a;
        AbstractC0390s abstractC0390s4 = (AbstractC0390s) o0Var.a.k(obj);
        int iB = abstractC0390s4.b();
        boolean z2 = false;
        for (int i2 = 0; i2 < iB; i2++) {
            if (abstractC0390s4.a(i2) < abstractC0390s2.a(i2) || abstractC0390s4.a(i2) > abstractC0390s3.a(i2)) {
                abstractC0390s4.e(K1.j.s(abstractC0390s4.a(i2), abstractC0390s2.a(i2), abstractC0390s3.a(i2)), i2);
                z2 = true;
            }
        }
        return z2 ? o0Var.f5286b.k(abstractC0390s4) : obj;
    }

    public static final void b(C0376d c0376d) {
        C0386n c0386n = c0376d.f5210c;
        c0386n.f5280j.d();
        c0386n.f5281k = Long.MIN_VALUE;
        c0376d.f5211d.setValue(Boolean.FALSE);
    }

    public static Object c(C0376d c0376d, Object obj, InterfaceC0385m interfaceC0385m, c cVar, d dVar, int i2) {
        Object objK = c0376d.a.f5286b.k(c0376d.f5210c.f5280j);
        c cVar2 = (i2 & 8) != 0 ? null : cVar;
        Object objD = c0376d.d();
        o0 o0Var = c0376d.a;
        return Q.a(c0376d.f5213f, new C0374b(c0376d, objK, new c0(interfaceC0385m, o0Var, objD, obj, (AbstractC0390s) o0Var.a.k(objK)), c0376d.f5210c.f5281k, cVar2, null), dVar);
    }

    public final Object d() {
        return this.f5210c.f5279i.getValue();
    }

    public final Object e(Object obj, d dVar) {
        Object objA = Q.a(this.f5213f, new C0375c(this, obj, null), dVar);
        return objA == a.f7495h ? objA : m.a;
    }

    public /* synthetic */ C0376d(Object obj, o0 o0Var, Object obj2, int i2) {
        this(obj, o0Var, (i2 & 4) != 0 ? null : obj2);
    }
}
