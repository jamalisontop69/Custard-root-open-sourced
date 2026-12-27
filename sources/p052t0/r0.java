package p052t0;

import J.C0114d;
import J.InterfaceC0116e;
import java.util.ArrayList;
import p055u0.C0618u;

/* JADX INFO: loaded from: classes.dex */
public final class r0 implements InterfaceC0116e {
    public final Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f6871b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6872c;

    public r0(Object obj) {
        this.a = obj;
        this.f6872c = obj;
    }

    @Override // J.InterfaceC0116e
    public final void a(int i2, Object obj) {
        ((D) this.f6872c).y(i2, (D) obj);
    }

    @Override // J.InterfaceC0116e
    public final void b() {
        ArrayList arrayList = this.f6871b;
        if (!arrayList.isEmpty()) {
            this.f6872c = arrayList.remove(arrayList.size() - 1);
        } else {
            C0114d.V("empty stack");
            throw null;
        }
    }

    @Override // J.InterfaceC0116e
    public final /* bridge */ /* synthetic */ void c(int i2, Object obj) {
    }

    @Override // J.InterfaceC0116e
    public final void clear() {
        this.f6871b.clear();
        this.f6872c = this.a;
        ((D) this.a).M();
    }

    @Override // J.InterfaceC0116e
    public final void d() {
        f0 f0Var = ((D) this.a).p;
        if (f0Var != null) {
            ((C0618u) f0Var).w();
        }
    }

    @Override // J.InterfaceC0116e
    public final void e(int i2, int i3, int i4) {
        ((D) this.f6872c).I(i2, i3, i4);
    }

    @Override // J.InterfaceC0116e
    public final Object f() {
        return this.f6872c;
    }

    @Override // J.InterfaceC0116e
    public final void g(int i2, int i3) {
        ((D) this.f6872c).N(i2, i3);
    }

    @Override // J.InterfaceC0116e
    public final void h(Object obj) {
        this.f6871b.add(this.f6872c);
        this.f6872c = obj;
    }
}
