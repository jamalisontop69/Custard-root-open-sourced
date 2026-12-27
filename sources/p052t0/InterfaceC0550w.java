package p052t0;

import p031l0.c;
import p046r0.C0514l;
import p046r0.C0519q;
import p046r0.G;
import p046r0.I;
import p046r0.InterfaceC0517o;
import p046r0.J;

/* JADX INFO: renamed from: t0.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0550w extends InterfaceC0540l {
    default int b(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        return d(new C0519q(interfaceC0517o, interfaceC0517o.getLayoutDirection()), new C0514l(g2, 1, 2, 2), c.b(i2, 0, 13)).e();
    }

    I d(J j2, G g2, long j3);

    default int e(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        return d(new C0519q(interfaceC0517o, interfaceC0517o.getLayoutDirection()), new C0514l(g2, 2, 2, 2), c.b(i2, 0, 13)).e();
    }

    default int h(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        return d(new C0519q(interfaceC0517o, interfaceC0517o.getLayoutDirection()), new C0514l(g2, 1, 1, 2), c.b(0, i2, 7)).d();
    }

    default int i(InterfaceC0517o interfaceC0517o, G g2, int i2) {
        return d(new C0519q(interfaceC0517o, interfaceC0517o.getLayoutDirection()), new C0514l(g2, 2, 1, 2), c.b(0, i2, 7)).d();
    }
}
