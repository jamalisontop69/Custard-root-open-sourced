package p054u;

import B.j;
import E1.c;
import F1.k;
import M1.A;

/* JADX INFO: loaded from: classes.dex */
public final class N extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6952i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ P f6953j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ N(P p, int i2) {
        super(1);
        this.f6952i = i2;
        this.f6953j = p;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f6952i) {
            case 0:
                InterfaceC0578y interfaceC0578y = (InterfaceC0578y) this.f6953j.f6959u.b();
                int iA = interfaceC0578y.a();
                int i2 = 0;
                while (i2 < iA) {
                    if (interfaceC0578y.b(i2).equals(obj)) {
                        return Integer.valueOf(i2);
                    }
                    i2++;
                }
                i2 = -1;
                return Integer.valueOf(i2);
            default:
                int iIntValue = ((Number) obj).intValue();
                P p = this.f6953j;
                InterfaceC0578y interfaceC0578y2 = (InterfaceC0578y) p.f6959u.b();
                if (iIntValue >= 0 && iIntValue < interfaceC0578y2.a()) {
                    A.p(p.w0(), null, null, new O(p, iIntValue, null), 3);
                    return Boolean.TRUE;
                }
                StringBuilder sbJ = j.j(iIntValue, "Can't scroll to index ", ", it is out of bounds [0, ");
                sbJ.append(interfaceC0578y2.a());
                sbJ.append(')');
                throw new IllegalArgumentException(sbJ.toString().toString());
        }
    }
}
