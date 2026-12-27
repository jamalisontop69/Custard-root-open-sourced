package G;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: G.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0073g implements p046r0.H {
    public final /* synthetic */ float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f1114b;

    public C0073g() {
        float f2 = AbstractC0085m.f1178c;
        float f3 = AbstractC0085m.f1179d;
        this.a = f2;
        this.f1114b = f3;
    }

    public static final void b(ArrayList arrayList, F1.s sVar, p046r0.J j2, float f2, ArrayList arrayList2, ArrayList arrayList3, F1.s sVar2, ArrayList arrayList4, F1.s sVar3, F1.s sVar4) {
        if (!arrayList.isEmpty()) {
            sVar.f803h = j2.q(f2) + sVar.f803h;
        }
        arrayList.add(0, p053t1.l.w0(arrayList2));
        arrayList3.add(Integer.valueOf(sVar2.f803h));
        arrayList4.add(Integer.valueOf(sVar.f803h));
        sVar.f803h += sVar2.f803h;
        sVar3.f803h = Math.max(sVar3.f803h, sVar4.f803h);
        arrayList2.clear();
        sVar4.f803h = 0;
        sVar2.f803h = 0;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x005c  */
    @Override // p046r0.H
    public final p046r0.I d(p046r0.J j2, List list, long j3) {
        F1.s sVar;
        p046r0.P p;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        F1.s sVar2 = new F1.s();
        F1.s sVar3 = new F1.s();
        ArrayList arrayList4 = new ArrayList();
        F1.s sVar4 = new F1.s();
        F1.s sVar5 = new F1.s();
        int size = list.size();
        int i2 = 0;
        while (true) {
            int i3 = i2;
            if (i3 >= size) {
                break;
            }
            p046r0.P pE = ((p046r0.G) list.get(i3)).e(j3);
            boolean zIsEmpty = arrayList4.isEmpty();
            F1.s sVar6 = sVar2;
            float f2 = this.a;
            if (zIsEmpty) {
                sVar = sVar4;
                p = pE;
            } else {
                if (j2.q(f2) + sVar4.f803h + pE.f6274h <= O0.a.h(j3)) {
                    sVar = sVar4;
                    p = pE;
                } else {
                    ArrayList arrayList5 = arrayList;
                    p = pE;
                    sVar = sVar4;
                    b(arrayList5, sVar3, j2, this.f1114b, arrayList4, arrayList2, sVar5, arrayList3, sVar6, sVar);
                }
            }
            F1.s sVar7 = sVar;
            if (!arrayList4.isEmpty()) {
                sVar7.f803h = j2.q(f2) + sVar7.f803h;
            }
            ArrayList arrayList6 = arrayList4;
            arrayList6.add(p);
            sVar7.f803h += p.f6274h;
            sVar5 = sVar5;
            sVar5.f803h = Math.max(sVar5.f803h, p.f6275i);
            i2 = i3 + 1;
            arrayList4 = arrayList6;
            sVar4 = sVar7;
            arrayList = arrayList;
            sVar2 = sVar6;
            size = size;
            sVar3 = sVar3;
        }
        ArrayList arrayList7 = arrayList4;
        F1.s sVar8 = sVar3;
        ArrayList arrayList8 = arrayList;
        F1.s sVar9 = sVar2;
        F1.s sVar10 = sVar4;
        if (!arrayList7.isEmpty()) {
            b(arrayList8, sVar8, j2, this.f1114b, arrayList7, arrayList2, sVar5, arrayList3, sVar9, sVar10);
        }
        int iMax = Math.max(sVar9.f803h, O0.a.j(j3));
        return j2.x(iMax, Math.max(sVar8.f803h, O0.a.i(j3)), p053t1.u.f6912h, new C0071f(arrayList8, j2, this.a, iMax, arrayList3));
    }
}
