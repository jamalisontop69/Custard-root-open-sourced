package androidx.compose.foundation.layout;

import E1.e;
import F1.j;
import V.n;
import p030l.AbstractC0382j;
import p045r.b0;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class WrapContentElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f4065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f4066e;

    public WrapContentElement(int i2, boolean z2, e eVar, Object obj) {
        this.f4063b = i2;
        this.f4064c = z2;
        this.f4065d = eVar;
        this.f4066e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WrapContentElement.class != obj.getClass()) {
            return false;
        }
        WrapContentElement wrapContentElement = (WrapContentElement) obj;
        return this.f4063b == wrapContentElement.f4063b && this.f4064c == wrapContentElement.f4064c && j.a(this.f4066e, wrapContentElement.f4066e);
    }

    public final int hashCode() {
        return this.f4066e.hashCode() + B.j.d(AbstractC0382j.c(this.f4063b) * 31, 31, this.f4064c);
    }

    @Override // p052t0.Q
    public final n j() {
        b0 b0Var = new b0();
        b0Var.f6198u = this.f4063b;
        b0Var.f6199v = this.f4064c;
        b0Var.f6200w = this.f4065d;
        return b0Var;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        b0 b0Var = (b0) nVar;
        b0Var.f6198u = this.f4063b;
        b0Var.f6199v = this.f4064c;
        b0Var.f6200w = this.f4065d;
    }
}
