package p054u;

import C.H;
import E1.a;
import E1.e;
import F1.j;
import G.C0081k;
import S.c;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: u.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0576w {
    public final c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f7041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f7042c = new LinkedHashMap();

    public C0576w(c cVar, H h2) {
        this.a = cVar;
        this.f7041b = h2;
    }

    public final e a(Object obj, int i2, Object obj2) {
        e aVar;
        LinkedHashMap linkedHashMap = this.f7042c;
        C0575v c0575v = (C0575v) linkedHashMap.get(obj);
        if (c0575v != null && c0575v.f7038c == i2 && j.a(c0575v.f7037b, obj2)) {
            e eVar = c0575v.f7039d;
            if (eVar != null) {
                return eVar;
            }
            aVar = new R.a(1403994769, new C0081k(c0575v.f7040e, 8, c0575v), true);
            c0575v.f7039d = aVar;
        } else {
            C0575v c0575v2 = new C0575v(this, i2, obj, obj2);
            linkedHashMap.put(obj, c0575v2);
            aVar = c0575v2.f7039d;
            if (aVar == null) {
                R.a aVar2 = new R.a(1403994769, new C0081k(this, 8, c0575v2), true);
                c0575v2.f7039d = aVar2;
                return aVar2;
            }
        }
        return aVar;
    }

    public final Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        C0575v c0575v = (C0575v) this.f7042c.get(obj);
        if (c0575v != null) {
            return c0575v.f7037b;
        }
        InterfaceC0578y interfaceC0578y = (InterfaceC0578y) this.f7041b.b();
        int iC = interfaceC0578y.c(obj);
        if (iC != -1) {
            return interfaceC0578y.e(iC);
        }
        return null;
    }
}
