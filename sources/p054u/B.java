package p054u;

import E1.c;
import O0.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p046r0.G;
import p046r0.I;
import p046r0.J;
import p046r0.Z;

/* JADX INFO: loaded from: classes.dex */
public final class B implements J {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0576w f6932h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Z f6933i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final InterfaceC0578y f6934j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f6935k = new HashMap();

    public B(C0576w c0576w, Z z2) {
        this.f6932h = c0576w;
        this.f6933i = z2;
        this.f6934j = (InterfaceC0578y) c0576w.f7041b.b();
    }

    @Override // O0.b
    public final float E() {
        return this.f6933i.E();
    }

    @Override // O0.b
    public final long H(float f2) {
        return this.f6933i.H(f2);
    }

    @Override // O0.b
    public final float W(int i2) {
        return this.f6933i.W(i2);
    }

    @Override // p046r0.InterfaceC0517o
    public final boolean Y() {
        return this.f6933i.Y();
    }

    @Override // O0.b
    public final float Z(long j2) {
        return this.f6933i.Z(j2);
    }

    public final List a(long j2, int i2) {
        HashMap map = this.f6935k;
        List list = (List) map.get(Integer.valueOf(i2));
        if (list != null) {
            return list;
        }
        InterfaceC0578y interfaceC0578y = this.f6934j;
        Object objB = interfaceC0578y.b(i2);
        List listH0 = this.f6933i.h0(objB, this.f6932h.a(objB, i2, interfaceC0578y.e(i2)));
        int size = listH0.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(((G) listH0.get(i3)).e(j2));
        }
        map.put(Integer.valueOf(i2), arrayList);
        return arrayList;
    }

    @Override // O0.b
    public final float b0(float f2) {
        return this.f6933i.b0(f2);
    }

    @Override // p046r0.J
    public final I d0(int i2, int i3, Map map, c cVar) {
        return this.f6933i.d0(i2, i3, map, cVar);
    }

    @Override // O0.b
    public final long f0(long j2) {
        return this.f6933i.f0(j2);
    }

    @Override // O0.b
    public final float g() {
        return this.f6933i.g();
    }

    @Override // p046r0.InterfaceC0517o
    public final k getLayoutDirection() {
        return this.f6933i.getLayoutDirection();
    }

    @Override // O0.b
    public final float j(long j2) {
        return this.f6933i.j(j2);
    }

    @Override // O0.b
    public final long l0(float f2) {
        return this.f6933i.l0(f2);
    }

    @Override // O0.b
    public final long o0(long j2) {
        return this.f6933i.o0(j2);
    }

    @Override // O0.b
    public final int q(float f2) {
        return this.f6933i.q(f2);
    }

    @Override // O0.b
    public final float t0(float f2) {
        return this.f6933i.t0(f2);
    }

    @Override // p046r0.J
    public final I x(int i2, int i3, Map map, c cVar) {
        return this.f6933i.x(i2, i3, map, cVar);
    }
}
