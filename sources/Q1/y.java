package Q1;

import P1.I;

/* JADX INFO: loaded from: classes.dex */
public final class y extends P1.w implements I {
    @Override // P1.I
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.f2526o;
            F1.j.b(objArr);
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.p + ((long) ((int) ((q() + ((long) this.f2528r)) - this.p)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    public final void x(int i2) {
        synchronized (this) {
            Object[] objArr = this.f2526o;
            F1.j.b(objArr);
            e(Integer.valueOf(((Number) objArr[((int) ((this.p + ((long) ((int) ((q() + ((long) this.f2528r)) - this.p)))) - 1)) & (objArr.length - 1)]).intValue() + i2));
        }
    }
}
