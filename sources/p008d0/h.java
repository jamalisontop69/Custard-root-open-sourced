package p008d0;

import p021i.j;
import p021i.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static final q a;

    static {
        q qVar = d.f4508c;
        int i2 = qVar.f4506c;
        e eVar = new e(qVar, qVar, 1);
        l lVar = d.f4524t;
        int i3 = lVar.f4506c << 6;
        int i4 = qVar.f4506c;
        int i5 = i3 | i4;
        g gVar = new g(qVar, lVar, 0);
        int i6 = (i4 << 6) | lVar.f4506c;
        g gVar2 = new g(lVar, qVar, 0);
        q qVar2 = j.a;
        q qVar3 = new q();
        qVar3.i(i2 | (i2 << 6), eVar);
        qVar3.i(i5, gVar);
        qVar3.i(i6, gVar2);
        a = qVar3;
    }
}
