package p030l;

import E1.c;
import J.W0;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements W0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h0 f5218h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f5219i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f5220j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ e0 f5221k;

    public d0(e0 e0Var, h0 h0Var, c cVar, c cVar2) {
        this.f5221k = e0Var;
        this.f5218h = h0Var;
        this.f5219i = cVar;
        this.f5220j = cVar2;
    }

    public final void a(f0 f0Var) {
        Object objK = this.f5220j.k(f0Var.c());
        boolean zG = this.f5221k.f5230c.g();
        h0 h0Var = this.f5218h;
        if (zG) {
            h0Var.f(this.f5220j.k(f0Var.a()), objK, (C) this.f5219i.k(f0Var));
        } else {
            h0Var.g(objK, (C) this.f5219i.k(f0Var));
        }
    }

    @Override // J.W0
    public final Object getValue() {
        a(this.f5221k.f5230c.f());
        return this.f5218h.f5249o.getValue();
    }
}
