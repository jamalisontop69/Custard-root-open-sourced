package O0;

/* JADX INFO: loaded from: classes.dex */
public interface b {
    float E();

    default long H(float f2) {
        return l0(b0(f2));
    }

    default float W(int i2) {
        return i2 / g();
    }

    default float Z(long j2) {
        if (!n.a(m.b(j2), 4294967296L)) {
            throw new IllegalStateException("Only Sp can convert to Px");
        }
        float[] fArr = P0.b.a;
        if (E() < 1.03f) {
            return E() * m.c(j2);
        }
        P0.a aVarA = P0.b.a(E());
        if (aVarA != null) {
            return aVarA.a(m.c(j2));
        }
        return E() * m.c(j2);
    }

    default float b0(float f2) {
        return f2 / g();
    }

    default long f0(long j2) {
        if (j2 != 9205357640488583168L) {
            return S1.b.y(t0(Float.intBitsToFloat((int) (j2 >> 32))), t0(Float.intBitsToFloat((int) (j2 & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    float g();

    default float j(long j2) {
        if (n.a(m.b(j2), 4294967296L)) {
            return t0(Z(j2));
        }
        throw new IllegalStateException("Only Sp can convert to Px".toString());
    }

    default long l0(float f2) {
        float[] fArr = P0.b.a;
        if (!(E() >= 1.03f)) {
            return p031l0.c.M(f2 / E(), 4294967296L);
        }
        P0.a aVarA = P0.b.a(E());
        return p031l0.c.M(aVarA != null ? aVarA.b(f2) : f2 / E(), 4294967296L);
    }

    default long o0(long j2) {
        if (j2 != 9205357640488583168L) {
            return K1.j.b(b0(p003b0.f.d(j2)), b0(p003b0.f.b(j2)));
        }
        return 9205357640488583168L;
    }

    default int q(float f2) {
        float fT0 = t0(f2);
        if (Float.isInfinite(fT0)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fT0);
    }

    default float t0(float f2) {
        return g() * f2;
    }
}
