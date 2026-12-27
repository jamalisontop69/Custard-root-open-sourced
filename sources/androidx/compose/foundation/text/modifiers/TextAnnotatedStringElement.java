package androidx.compose.foundation.text.modifiers;

import B.i;
import C0.C0043g;
import C0.K;
import E1.c;
import F1.j;
import H0.e;
import V.n;
import java.util.List;
import p006c0.InterfaceC0317t;
import p030l.AbstractC0382j;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
public final class TextAnnotatedStringElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0043g f4120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K f4121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f4122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f4123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4127i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final InterfaceC0317t f4130l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f4128j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f4129k = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final c f4131m = null;

    public TextAnnotatedStringElement(C0043g c0043g, K k2, e eVar, c cVar, int i2, boolean z2, int i3, int i4, InterfaceC0317t interfaceC0317t) {
        this.f4120b = c0043g;
        this.f4121c = k2;
        this.f4122d = eVar;
        this.f4123e = cVar;
        this.f4124f = i2;
        this.f4125g = z2;
        this.f4126h = i3;
        this.f4127i = i4;
        this.f4130l = interfaceC0317t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextAnnotatedStringElement)) {
            return false;
        }
        TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) obj;
        return j.a(this.f4130l, textAnnotatedStringElement.f4130l) && j.a(this.f4120b, textAnnotatedStringElement.f4120b) && j.a(this.f4121c, textAnnotatedStringElement.f4121c) && j.a(this.f4128j, textAnnotatedStringElement.f4128j) && j.a(this.f4122d, textAnnotatedStringElement.f4122d) && this.f4123e == textAnnotatedStringElement.f4123e && this.f4131m == textAnnotatedStringElement.f4131m && p031l0.c.t(this.f4124f, textAnnotatedStringElement.f4124f) && this.f4125g == textAnnotatedStringElement.f4125g && this.f4126h == textAnnotatedStringElement.f4126h && this.f4127i == textAnnotatedStringElement.f4127i && this.f4129k == textAnnotatedStringElement.f4129k && j.a(null, null);
    }

    public final int hashCode() {
        int iHashCode = (this.f4122d.hashCode() + ((this.f4121c.hashCode() + (this.f4120b.hashCode() * 31)) * 31)) * 31;
        c cVar = this.f4123e;
        int iD = (((B.j.d(AbstractC0382j.a(this.f4124f, (iHashCode + (cVar != null ? cVar.hashCode() : 0)) * 31, 31), 31, this.f4125g) + this.f4126h) * 31) + this.f4127i) * 31;
        List list = this.f4128j;
        int iHashCode2 = (iD + (list != null ? list.hashCode() : 0)) * 31;
        c cVar2 = this.f4129k;
        int iHashCode3 = (iHashCode2 + (cVar2 != null ? cVar2.hashCode() : 0)) * 961;
        InterfaceC0317t interfaceC0317t = this.f4130l;
        int iHashCode4 = (iHashCode3 + (interfaceC0317t != null ? interfaceC0317t.hashCode() : 0)) * 31;
        c cVar3 = this.f4131m;
        return iHashCode4 + (cVar3 != null ? cVar3.hashCode() : 0);
    }

    @Override // p052t0.Q
    public final n j() {
        c cVar = this.f4129k;
        c cVar2 = this.f4131m;
        C0043g c0043g = this.f4120b;
        K k2 = this.f4121c;
        e eVar = this.f4122d;
        c cVar3 = this.f4123e;
        int i2 = this.f4124f;
        boolean z2 = this.f4125g;
        int i3 = this.f4126h;
        int i4 = this.f4127i;
        List list = this.f4128j;
        InterfaceC0317t interfaceC0317t = this.f4130l;
        i iVar = new i();
        iVar.f237u = c0043g;
        iVar.f238v = k2;
        iVar.f239w = eVar;
        iVar.f240x = cVar3;
        iVar.f241y = i2;
        iVar.f242z = z2;
        iVar.f229A = i3;
        iVar.f230B = i4;
        iVar.f231C = list;
        iVar.D = cVar;
        iVar.E = interfaceC0317t;
        iVar.f232F = cVar2;
        return iVar;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        i iVar = (i) nVar;
        InterfaceC0317t interfaceC0317t = iVar.E;
        InterfaceC0317t interfaceC0317t2 = this.f4130l;
        boolean z2 = true;
        boolean z3 = !j.a(interfaceC0317t2, interfaceC0317t);
        iVar.E = interfaceC0317t2;
        if (!z3) {
            K k2 = iVar.f238v;
            K k3 = this.f4121c;
            if (k3 == k2) {
                k3.getClass();
            } else if (k3.a.b(k2.a)) {
            }
            z2 = false;
        }
        iVar.I0(z2, iVar.N0(this.f4120b), iVar.M0(this.f4121c, this.f4127i, this.f4126h, this.f4125g, this.f4122d, this.f4124f), iVar.L0(this.f4123e, this.f4131m));
    }
}
