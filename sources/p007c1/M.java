package p007c1;

import X0.c;
import android.os.Build;
import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class M {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final P f4475b;
    public final P a;

    static {
        f4475b = (Build.VERSION.SDK_INT >= 30 ? new F() : new E()).b().a.a().a.b().a.c();
    }

    public M(P p) {
        this.a = p;
    }

    public P a() {
        return this.a;
    }

    public P b() {
        return this.a;
    }

    public P c() {
        return this.a;
    }

    public void d(View view) {
    }

    public C0322e e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M)) {
            return false;
        }
        M m2 = (M) obj;
        return n() == m2.n() && m() == m2.m() && Objects.equals(k(), m2.k()) && Objects.equals(i(), m2.i()) && Objects.equals(e(), m2.e());
    }

    public c f(int i2) {
        return c.f3277e;
    }

    public c g(int i2) {
        if ((i2 & 8) == 0) {
            return c.f3277e;
        }
        throw new IllegalArgumentException("Unable to query the maximum insets for IME");
    }

    public c h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(n()), Boolean.valueOf(m()), k(), i(), e());
    }

    public c i() {
        return c.f3277e;
    }

    public c j() {
        return k();
    }

    public c k() {
        return c.f3277e;
    }

    public c l() {
        return k();
    }

    public boolean m() {
        return false;
    }

    public boolean n() {
        return false;
    }

    public boolean o(int i2) {
        return true;
    }

    public void p(c[] cVarArr) {
    }

    public void q(P p) {
    }
}
