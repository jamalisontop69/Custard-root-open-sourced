package p046r0;

import E1.c;
import O0.k;
import S1.b;
import java.util.Map;

/* JADX INFO: renamed from: r0.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0519q implements J, InterfaceC0517o {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k f6312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0517o f6313i;

    public C0519q(InterfaceC0517o interfaceC0517o, k kVar) {
        this.f6312h = kVar;
        this.f6313i = interfaceC0517o;
    }

    @Override // O0.b
    public final float E() {
        return this.f6313i.E();
    }

    @Override // O0.b
    public final long H(float f2) {
        return this.f6313i.H(f2);
    }

    @Override // O0.b
    public final float W(int i2) {
        return this.f6313i.W(i2);
    }

    @Override // p046r0.InterfaceC0517o
    public final boolean Y() {
        return this.f6313i.Y();
    }

    @Override // O0.b
    public final float Z(long j2) {
        return this.f6313i.Z(j2);
    }

    @Override // O0.b
    public final float b0(float f2) {
        return this.f6313i.b0(f2);
    }

    @Override // p046r0.J
    public final I d0(int i2, int i3, Map map, c cVar) {
        if (i2 < 0) {
            i2 = 0;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        if ((i2 & (-16777216)) == 0 && ((-16777216) & i3) == 0) {
            return new C0518p(i2, i3, map);
        }
        b.Y("Size(" + i2 + " x " + i3 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    @Override // O0.b
    public final long f0(long j2) {
        return this.f6313i.f0(j2);
    }

    @Override // O0.b
    public final float g() {
        return this.f6313i.g();
    }

    @Override // p046r0.InterfaceC0517o
    public final k getLayoutDirection() {
        return this.f6312h;
    }

    @Override // O0.b
    public final float j(long j2) {
        return this.f6313i.j(j2);
    }

    @Override // O0.b
    public final long l0(float f2) {
        return this.f6313i.l0(f2);
    }

    @Override // O0.b
    public final long o0(long j2) {
        return this.f6313i.o0(j2);
    }

    @Override // O0.b
    public final int q(float f2) {
        return this.f6313i.q(f2);
    }

    @Override // O0.b
    public final float t0(float f2) {
        return this.f6313i.t0(f2);
    }
}
