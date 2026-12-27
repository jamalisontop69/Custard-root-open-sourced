package p055u0;

import E1.a;
import F1.j;
import F1.k;
import p000a0.i;
import p000a0.p;
import p041o1.e;
import p050s1.m;
import p066y.T;

/* JADX INFO: renamed from: u0.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0604m0 extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7288i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f7289j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f7290k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f7291l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0604m0(T t2, p pVar, boolean z2) {
        super(0);
        this.f7290k = t2;
        this.f7291l = pVar;
        this.f7289j = z2;
    }

    @Override // E1.a
    public final Object b() {
        I0 i2;
        switch (this.f7288i) {
            case 0:
                if (this.f7289j) {
                    e eVar = (e) this.f7290k;
                    eVar.getClass();
                    String str = (String) this.f7291l;
                    j.e(str, "key");
                    eVar.a.b(str);
                }
                return m.a;
            default:
                boolean z2 = !this.f7289j;
                T t2 = (T) this.f7290k;
                if (!t2.b()) {
                    ((p) this.f7291l).a(i.f3947m);
                } else if (z2 && (i2 = t2.f7552c) != null) {
                    ((C0600k0) i2).b();
                }
                return Boolean.TRUE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0604m0(boolean z2, e eVar, String str) {
        super(0);
        this.f7289j = z2;
        this.f7290k = eVar;
        this.f7291l = str;
    }
}
