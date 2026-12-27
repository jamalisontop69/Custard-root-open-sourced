package C0;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {
    public static final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f591b = 0;

    static {
        O0.n[] nVarArr = O0.m.f2391b;
        a = O0.m.f2392c;
    }

    public static final u a(u uVar, int i2, int i3, long j2, N0.o oVar, w wVar, N0.g gVar, int i4, int i5, N0.p pVar) {
        long j3;
        int i6 = i2;
        int i7 = i3;
        N0.o oVar2 = oVar;
        w wVar2 = wVar;
        N0.g gVar2 = gVar;
        int i8 = i4;
        int i9 = i5;
        N0.p pVar2 = pVar;
        if (N0.i.a(i2, Integer.MIN_VALUE) || N0.i.a(i2, uVar.a)) {
            if (!p031l0.c.J(j2)) {
                j3 = j2;
                if (O0.m.a(j3, uVar.f584c)) {
                }
            } else {
                j3 = j2;
            }
            if ((oVar2 == null || oVar2.equals(uVar.f585d)) && ((N0.k.a(i7, Integer.MIN_VALUE) || N0.k.a(i7, uVar.f583b)) && ((wVar2 == null || wVar2.equals(uVar.f586e)) && ((gVar2 == null || gVar2.equals(uVar.f587f)) && ((i8 == 0 || i8 == uVar.f588g) && ((N0.d.a(i9, Integer.MIN_VALUE) || N0.d.a(i9, uVar.f589h)) && (pVar2 == null || pVar2.equals(uVar.f590i)))))))) {
                return uVar;
            }
        } else {
            j3 = j2;
        }
        long j4 = p031l0.c.J(j2) ? uVar.f584c : j3;
        if (oVar2 == null) {
            oVar2 = uVar.f585d;
        }
        if (N0.i.a(i2, Integer.MIN_VALUE)) {
            i6 = uVar.a;
        }
        if (N0.k.a(i7, Integer.MIN_VALUE)) {
            i7 = uVar.f583b;
        }
        w wVar3 = uVar.f586e;
        if (wVar3 != null && wVar2 == null) {
            wVar2 = wVar3;
        }
        if (gVar2 == null) {
            gVar2 = uVar.f587f;
        }
        if (i8 == 0) {
            i8 = uVar.f588g;
        }
        if (N0.d.a(i9, Integer.MIN_VALUE)) {
            i9 = uVar.f589h;
        }
        if (pVar2 == null) {
            pVar2 = uVar.f590i;
        }
        return new u(i6, i7, j4, oVar2, wVar2, gVar2, i8, i9, pVar2);
    }
}
