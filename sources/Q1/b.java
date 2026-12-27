package Q1;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d[] f2538h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2539i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2540j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public y f2541k;

    public final d b() {
        d dVarD;
        y yVar;
        synchronized (this) {
            try {
                d[] dVarArrF = this.f2538h;
                if (dVarArrF == null) {
                    dVarArrF = f();
                    this.f2538h = dVarArrF;
                } else if (this.f2539i >= dVarArrF.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(dVarArrF, dVarArrF.length * 2);
                    F1.j.d(objArrCopyOf, "copyOf(...)");
                    this.f2538h = (d[]) objArrCopyOf;
                    dVarArrF = (d[]) objArrCopyOf;
                }
                int i2 = this.f2540j;
                do {
                    dVarD = dVarArrF[i2];
                    if (dVarD == null) {
                        dVarD = d();
                        dVarArrF[i2] = dVarD;
                    }
                    i2++;
                    if (i2 >= dVarArrF.length) {
                        i2 = 0;
                    }
                } while (!dVarD.a(this));
                this.f2540j = i2;
                this.f2539i++;
                yVar = this.f2541k;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (yVar != null) {
            yVar.x(1);
        }
        return dVarD;
    }

    public abstract d d();

    public abstract d[] f();

    public final void h(d dVar) {
        y yVar;
        int i2;
        p062w1.d[] dVarArrB;
        synchronized (this) {
            try {
                int i3 = this.f2539i - 1;
                this.f2539i = i3;
                yVar = this.f2541k;
                if (i3 == 0) {
                    this.f2540j = 0;
                }
                F1.j.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                dVarArrB = dVar.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (p062w1.d dVar2 : dVarArrB) {
            if (dVar2 != null) {
                dVar2.d(p050s1.m.a);
            }
        }
        if (yVar != null) {
            yVar.x(-1);
        }
    }

    public final y i() {
        y yVar;
        synchronized (this) {
            yVar = this.f2541k;
            if (yVar == null) {
                int i2 = this.f2539i;
                yVar = new y(1, Integer.MAX_VALUE, O1.a.f2394i);
                yVar.e(Integer.valueOf(i2));
                this.f2541k = yVar;
            }
        }
        return yVar;
    }
}
