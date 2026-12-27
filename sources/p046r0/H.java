package p046r0;

import java.util.ArrayList;
import java.util.List;
import p031l0.c;

/* JADX INFO: loaded from: classes.dex */
public interface H {
    default int a(InterfaceC0517o interfaceC0517o, List list, int i2) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = 2;
            arrayList.add(new C0514l((G) list.get(i3), i4, i4, 0));
        }
        return d(new C0519q(interfaceC0517o, interfaceC0517o.getLayoutDirection()), arrayList, c.b(i2, 0, 13)).e();
    }

    default int c(InterfaceC0517o interfaceC0517o, List list, int i2) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = 1;
            arrayList.add(new C0514l((G) list.get(i3), i4, i4, 0));
        }
        return d(new C0519q(interfaceC0517o, interfaceC0517o.getLayoutDirection()), arrayList, c.b(0, i2, 7)).d();
    }

    I d(J j2, List list, long j3);

    default int f(InterfaceC0517o interfaceC0517o, List list, int i2) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(new C0514l((G) list.get(i3), 1, 2, 0));
        }
        return d(new C0519q(interfaceC0517o, interfaceC0517o.getLayoutDirection()), arrayList, c.b(i2, 0, 13)).e();
    }

    default int g(InterfaceC0517o interfaceC0517o, List list, int i2) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(new C0514l((G) list.get(i3), 2, 1, 0));
        }
        return d(new C0519q(interfaceC0517o, interfaceC0517o.getLayoutDirection()), arrayList, c.b(0, i2, 7)).d();
    }
}
