package p055u0;

import O0.m;
import O0.n;
import android.os.Parcel;
import p031l0.c;

/* JADX INFO: renamed from: u0.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0598j0 {
    public Parcel a;

    public long a() {
        long j2;
        Parcel parcel = this.a;
        byte b2 = parcel.readByte();
        if (b2 == 1) {
            j2 = 4294967296L;
        } else {
            j2 = b2 == 2 ? 8589934592L : 0L;
        }
        if (!n.a(j2, 0L)) {
            return c.M(parcel.readFloat(), j2);
        }
        n[] nVarArr = m.f2391b;
        return m.f2392c;
    }

    public void b(byte b2) {
        this.a.writeByte(b2);
    }

    public void c(float f2) {
        this.a.writeFloat(f2);
    }

    public void d(long j2) {
        long jB = m.b(j2);
        byte b2 = 0;
        if (!n.a(jB, 0L)) {
            if (n.a(jB, 4294967296L)) {
                b2 = 1;
            } else if (n.a(jB, 8589934592L)) {
                b2 = 2;
            }
        }
        b(b2);
        if (n.a(m.b(j2), 0L)) {
            return;
        }
        c(m.c(j2));
    }
}
