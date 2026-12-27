package p030l;

import J.C0114d;
import J.C0135n0;
import J.W0;
import J.Z;

/* JADX INFO: loaded from: classes.dex */
public final class H implements W0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f5109h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f5110i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final o0 f5111j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0135n0 f5112k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public c0 f5113l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5114m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5115n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f5116o;
    public final /* synthetic */ K p;

    public H(K k2, Number number, Number number2, o0 o0Var, InterfaceC0385m interfaceC0385m) {
        this.p = k2;
        this.f5109h = number;
        this.f5110i = number2;
        this.f5111j = o0Var;
        this.f5112k = C0114d.M(number, Z.f1892m);
        this.f5113l = new c0(interfaceC0385m, o0Var, this.f5109h, this.f5110i, null);
    }

    @Override // J.W0
    public final Object getValue() {
        return this.f5112k.getValue();
    }
}
