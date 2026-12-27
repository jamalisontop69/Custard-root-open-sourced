package p039o;

import E1.a;
import K1.j;
import M1.AbstractC0189x;
import M1.C0173g;
import M1.InterfaceC0172f;
import p030l.AbstractC0382j;
import p057v.e;

/* JADX INFO: renamed from: o.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0443h {
    public final a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0172f f5973b;

    public C0443h(e eVar, C0173g c0173g) {
        this.a = eVar;
        this.f5973b = c0173g;
    }

    public final String toString() {
        InterfaceC0172f interfaceC0172f = this.f5973b;
        AbstractC0382j.b(interfaceC0172f.v().n(AbstractC0189x.f2283i));
        StringBuilder sb = new StringBuilder("Request@");
        int iHashCode = hashCode();
        j.n(16);
        String string = Integer.toString(iHashCode, 16);
        F1.j.d(string, "toString(this, checkRadix(radix))");
        sb.append(string);
        sb.append("(currentBounds()=");
        sb.append(this.a.b());
        sb.append(", continuation=");
        sb.append(interfaceC0172f);
        sb.append(')');
        return sb.toString();
    }
}
