package A;

import Y1.AbstractC0264u0;
import java.util.function.IntConsumer;

/* JADX INFO: renamed from: A.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0008i implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f75h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f76i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f77j;

    public /* synthetic */ RunnableC0008i(int i2, int i3, Object obj) {
        this.f75h = i3;
        this.f77j = obj;
        this.f76i = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p050s1.f fVar;
        switch (this.f75h) {
            case 0:
                ((IntConsumer) this.f77j).accept(this.f76i);
                break;
            default:
                String str = (String) this.f77j;
                final int i2 = this.f76i;
                final long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    fVar = S0.h.K(str);
                } catch (Throwable th) {
                    Boolean bool = Boolean.FALSE;
                    String message = th.getMessage();
                    if (message == null) {
                        message = "command failed";
                    }
                    fVar = new p050s1.f(bool, message);
                }
                final boolean zBooleanValue = ((Boolean) fVar.f6499h).booleanValue();
                final String str2 = (String) fVar.f6500i;
                if (i2 == AbstractC0264u0.f3815f) {
                    AbstractC0264u0.d(new E1.a() { // from class: Y1.t0
                        @Override // E1.a
                        public final Object b() {
                            int i3 = i2;
                            String str3 = str2;
                            boolean z2 = zBooleanValue;
                            long j2 = jCurrentTimeMillis;
                            if (i3 == AbstractC0264u0.f3815f) {
                                for (String str4 : L1.i.i0(str3)) {
                                    if (!L1.i.g0(str4)) {
                                        T.q qVar = AbstractC0264u0.f3811b;
                                        qVar.add(new p050s1.f(1, str4));
                                        if (qVar.size() > 1200) {
                                            qVar.g(0, 400);
                                        }
                                    }
                                }
                                String str5 = z2 ? "exit 0 (" + ((System.currentTimeMillis() - j2) / ((long) 1000)) + "s)" : "exit 1";
                                T.q qVar2 = AbstractC0264u0.f3811b;
                                qVar2.add(new p050s1.f(2, str5));
                                if (qVar2.size() > 1200) {
                                    qVar2.g(0, 400);
                                }
                                AbstractC0264u0.c(false);
                            }
                            return p050s1.m.a;
                        }
                    });
                    break;
                }
                break;
        }
    }
}
