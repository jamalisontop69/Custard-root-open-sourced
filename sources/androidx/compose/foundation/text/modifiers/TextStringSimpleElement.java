package androidx.compose.foundation.text.modifiers;

import B.m;
import C0.K;
import F1.j;
import H0.e;
import V.n;
import p006c0.InterfaceC0317t;
import p030l.AbstractC0382j;
import p031l0.c;
import p052t0.AbstractC0534f;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
public final class TextStringSimpleElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K f4133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f4134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4137g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4138h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final InterfaceC0317t f4139i;

    public TextStringSimpleElement(String str, K k2, e eVar, int i2, boolean z2, int i3, int i4, InterfaceC0317t interfaceC0317t) {
        this.f4132b = str;
        this.f4133c = k2;
        this.f4134d = eVar;
        this.f4135e = i2;
        this.f4136f = z2;
        this.f4137g = i3;
        this.f4138h = i4;
        this.f4139i = interfaceC0317t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStringSimpleElement)) {
            return false;
        }
        TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) obj;
        return j.a(this.f4139i, textStringSimpleElement.f4139i) && j.a(this.f4132b, textStringSimpleElement.f4132b) && j.a(this.f4133c, textStringSimpleElement.f4133c) && j.a(this.f4134d, textStringSimpleElement.f4134d) && c.t(this.f4135e, textStringSimpleElement.f4135e) && this.f4136f == textStringSimpleElement.f4136f && this.f4137g == textStringSimpleElement.f4137g && this.f4138h == textStringSimpleElement.f4138h;
    }

    public final int hashCode() {
        int iD = (((B.j.d(AbstractC0382j.a(this.f4135e, (this.f4134d.hashCode() + ((this.f4133c.hashCode() + (this.f4132b.hashCode() * 31)) * 31)) * 31, 31), 31, this.f4136f) + this.f4137g) * 31) + this.f4138h) * 31;
        InterfaceC0317t interfaceC0317t = this.f4139i;
        return iD + (interfaceC0317t != null ? interfaceC0317t.hashCode() : 0);
    }

    @Override // p052t0.Q
    public final n j() {
        m mVar = new m();
        mVar.f252u = this.f4132b;
        mVar.f253v = this.f4133c;
        mVar.f254w = this.f4134d;
        mVar.f255x = this.f4135e;
        mVar.f256y = this.f4136f;
        mVar.f257z = this.f4137g;
        mVar.f248A = this.f4138h;
        mVar.f249B = this.f4139i;
        return mVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    @Override // p052t0.Q
    public final void k(n nVar) {
        boolean z2;
        boolean z3;
        m mVar = (m) nVar;
        InterfaceC0317t interfaceC0317t = mVar.f249B;
        InterfaceC0317t interfaceC0317t2 = this.f4139i;
        boolean z4 = true;
        boolean z5 = !j.a(interfaceC0317t2, interfaceC0317t);
        mVar.f249B = interfaceC0317t2;
        K k2 = this.f4133c;
        if (z5) {
            z2 = true;
        } else {
            K k3 = mVar.f253v;
            if (k2 == k3) {
                k2.getClass();
            } else if (!k2.a.b(k3.a)) {
                z2 = true;
            }
            z2 = false;
        }
        String str = mVar.f252u;
        String str2 = this.f4132b;
        if (j.a(str, str2)) {
            z3 = false;
        } else {
            mVar.f252u = str2;
            mVar.f251F = null;
            z3 = true;
        }
        boolean z6 = !mVar.f253v.c(k2);
        mVar.f253v = k2;
        int i2 = mVar.f248A;
        int i3 = this.f4138h;
        if (i2 != i3) {
            mVar.f248A = i3;
            z6 = true;
        }
        int i4 = mVar.f257z;
        int i5 = this.f4137g;
        if (i4 != i5) {
            mVar.f257z = i5;
            z6 = true;
        }
        boolean z7 = mVar.f256y;
        boolean z8 = this.f4136f;
        if (z7 != z8) {
            mVar.f256y = z8;
            z6 = true;
        }
        e eVar = mVar.f254w;
        e eVar2 = this.f4134d;
        if (!j.a(eVar, eVar2)) {
            mVar.f254w = eVar2;
            z6 = true;
        }
        int i6 = mVar.f255x;
        int i7 = this.f4135e;
        if (c.t(i6, i7)) {
            z4 = z6;
        } else {
            mVar.f255x = i7;
        }
        if (z3 || z4) {
            B.e eVarI0 = mVar.I0();
            String str3 = mVar.f252u;
            K k4 = mVar.f253v;
            e eVar3 = mVar.f254w;
            int i8 = mVar.f255x;
            boolean z9 = mVar.f256y;
            int i9 = mVar.f257z;
            int i10 = mVar.f248A;
            eVarI0.a = str3;
            eVarI0.f206b = k4;
            eVarI0.f207c = eVar3;
            eVarI0.f208d = i8;
            eVarI0.f209e = z9;
            eVarI0.f210f = i9;
            eVarI0.f211g = i10;
            eVarI0.f214j = null;
            eVarI0.f218n = null;
            eVarI0.f219o = null;
            eVarI0.f220q = -1;
            eVarI0.f221r = -1;
            eVarI0.p = c.p(0, 0, 0, 0);
            eVarI0.f216l = K1.j.d(0, 0);
            eVarI0.f215k = false;
        }
        if (mVar.f3055t) {
            if (z3 || (z2 && mVar.E != null)) {
                AbstractC0534f.o(mVar);
            }
            if (z3 || z4) {
                AbstractC0534f.n(mVar);
                AbstractC0534f.m(mVar);
            }
            if (z2) {
                AbstractC0534f.m(mVar);
            }
        }
    }
}
