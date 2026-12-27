package p054u;

import F1.j;
import V.n;
import androidx.compose.foundation.lazy.layout.a;
import java.util.ArrayList;
import p052t0.F;
import p052t0.InterfaceC0543o;

/* JADX INFO: renamed from: u.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0572s extends n implements InterfaceC0543o {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public a f7035u;

    @Override // V.n
    public final void A0() {
        this.f7035u.getClass();
    }

    @Override // V.n
    public final void B0() {
        this.f7035u.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0572s) && j.a(this.f7035u, ((C0572s) obj).f7035u);
    }

    @Override // p052t0.InterfaceC0543o
    public final void f(F f2) {
        ArrayList arrayList = this.f7035u.f4087h;
        if (arrayList.size() <= 0) {
            f2.a();
        } else {
            B.j.o(arrayList.get(0));
            throw null;
        }
    }

    public final int hashCode() {
        return this.f7035u.hashCode();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsNode(animator=" + this.f7035u + ')';
    }
}
