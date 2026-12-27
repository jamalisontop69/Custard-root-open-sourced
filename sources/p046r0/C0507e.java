package p046r0;

import E1.c;
import O0.k;
import S1.b;
import java.util.Map;
import p052t0.C0552y;

/* JADX INFO: renamed from: r0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0507e implements J, InterfaceC0517o {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0552y f6299h;

    public C0507e(C0552y c0552y) {
        this.f6299h = c0552y;
    }

    @Override // O0.b
    public final float E() {
        return this.f6299h.E();
    }

    @Override // O0.b
    public final long H(float f2) {
        return this.f6299h.H(f2);
    }

    @Override // O0.b
    public final float W(int i2) {
        return this.f6299h.W(i2);
    }

    @Override // p046r0.InterfaceC0517o
    public final boolean Y() {
        return false;
    }

    @Override // O0.b
    public final float Z(long j2) {
        return this.f6299h.Z(j2);
    }

    @Override // O0.b
    public final float b0(float f2) {
        return f2 / this.f6299h.g();
    }

    @Override // p046r0.J
    public final I d0(int i2, int i3, Map map, c cVar) {
        if ((i2 & (-16777216)) == 0 && ((-16777216) & i3) == 0) {
            return new C0506d(i2, i3, map, cVar, this, 0);
        }
        b.Y("Size(" + i2 + " x " + i3 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    @Override // O0.b
    public final long f0(long j2) {
        return this.f6299h.f0(j2);
    }

    @Override // O0.b
    public final float g() {
        return this.f6299h.g();
    }

    @Override // p046r0.InterfaceC0517o
    public final k getLayoutDirection() {
        return this.f6299h.f6803s.f6668z;
    }

    @Override // O0.b
    public final float j(long j2) {
        return this.f6299h.j(j2);
    }

    @Override // O0.b
    public final long l0(float f2) {
        return this.f6299h.l0(f2);
    }

    @Override // O0.b
    public final long o0(long j2) {
        return this.f6299h.o0(j2);
    }

    @Override // O0.b
    public final int q(float f2) {
        return this.f6299h.q(f2);
    }

    @Override // O0.b
    public final float t0(float f2) {
        return this.f6299h.g() * f2;
    }

    @Override // p046r0.J
    public final I x(int i2, int i3, Map map, c cVar) {
        return this.f6299h.d0(i2, i3, map, cVar);
    }
}
