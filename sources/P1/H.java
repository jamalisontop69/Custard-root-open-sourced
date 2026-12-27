package P1;

/* JADX INFO: loaded from: classes.dex */
public final class H implements B {
    public final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2453b;

    public H(long j2, long j3) {
        this.a = j2;
        this.f2453b = j3;
        if (j2 < 0) {
            throw new IllegalArgumentException(("stopTimeout(" + j2 + " ms) cannot be negative").toString());
        }
        if (j3 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("replayExpiration(" + j3 + " ms) cannot be negative").toString());
    }

    @Override // P1.B
    public final InterfaceC0196e a(Q1.y yVar) {
        F f2 = new F(this, null);
        int i2 = AbstractC0203l.a;
        return x.c(new A.z(new Q1.n(f2, yVar, p062w1.j.f7487h, -2, O1.a.f2393h), 6, new G(2, null)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof H) {
            H h2 = (H) obj;
            if (this.a == h2.a && this.f2453b == h2.f2453b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2453b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        p056u1.b bVar = new p056u1.b(2);
        long j2 = this.a;
        if (j2 > 0) {
            bVar.add("stopTimeout=" + j2 + "ms");
        }
        long j3 = this.f2453b;
        if (j3 < Long.MAX_VALUE) {
            bVar.add("replayExpiration=" + j3 + "ms");
        }
        bVar.f();
        bVar.f7444j = true;
        if (bVar.f7443i <= 0) {
            bVar = p056u1.b.f7441k;
        }
        return "SharingStarted.WhileSubscribed(" + p053t1.l.o0(bVar, null, null, null, null, 63) + ')';
    }
}
