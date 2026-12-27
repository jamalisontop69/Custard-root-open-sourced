package p033m;

import A.I;
import O0.b;
import O0.k;
import V.l;
import V.o;
import android.view.View;
import android.widget.Magnifier;
import p003b0.c;
import p003b0.d;
import p003b0.f;
import p006c0.D;
import p006c0.N;
import p039o.C0465s0;
import p039o.C0469u0;
import p050s1.m;
import p052t0.F;
import p065x1.a;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements Q, h0, N {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e0 f5478i = new e0(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e0 f5479j = new e0(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e0 f5480k = new e0(2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f5481h;

    public /* synthetic */ e0(int i2) {
        this.f5481h = i2;
    }

    @Override // p033m.Q
    public void a(F f2) {
        f2.a();
    }

    @Override // p033m.h0
    public long b(long j2, int i2, I i3) {
        i3.getClass();
        C0469u0 c0469u0 = (C0469u0) i3.f37j;
        return new c(C0469u0.a(c0469u0, c0469u0.f6069h, j2, c0469u0.f6068g)).a;
    }

    @Override // p006c0.N
    public p006c0.F c(long j2, k kVar, b bVar) {
        switch (this.f5481h) {
            case 4:
                float fQ = bVar.q(AbstractC0421y.a);
                return new D(new d(0.0f, -fQ, f.d(j2), f.b(j2) + fQ));
            default:
                float fQ2 = bVar.q(AbstractC0421y.a);
                return new D(new d(-fQ2, 0.0f, f.d(j2) + fQ2, f.b(j2)));
        }
    }

    @Override // p033m.h0
    public o d() {
        return l.f3043b;
    }

    @Override // p033m.h0
    public boolean e() {
        return false;
    }

    @Override // p033m.h0
    public Object f(long j2, C0465s0 c0465s0, p062w1.d dVar) {
        C0465s0 c0465s1 = new C0465s0(c0465s0.f6058o, dVar);
        c0465s1.f6057n = j2;
        m mVar = m.a;
        Object objO = c0465s1.o(mVar);
        return objO == a.f7495h ? objO : mVar;
    }

    public A.F g(View view, boolean z2, long j2, float f2, float f3, boolean z3, b bVar, float f4) {
        if (z2) {
            return new A.F(new Magnifier(view), 24);
        }
        long jF0 = bVar.f0(j2);
        float fT0 = bVar.t0(f2);
        float fT1 = bVar.t0(f3);
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (jF0 != 9205357640488583168L) {
            builder.setSize(H1.a.O(f.d(jF0)), H1.a.O(f.b(jF0)));
        }
        if (!Float.isNaN(fT0)) {
            builder.setCornerRadius(fT0);
        }
        if (!Float.isNaN(fT1)) {
            builder.setElevation(fT1);
        }
        if (!Float.isNaN(f4)) {
            builder.setInitialZoom(f4);
        }
        builder.setClippingEnabled(z3);
        return new A.F(builder.build(), 24);
    }

    public boolean h() {
        return true;
    }
}
