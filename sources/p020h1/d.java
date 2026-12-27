package p020h1;

import H0.a;
import I0.n;
import R1.t;
import S0.h;
import S1.b;
import android.os.Build;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class d extends b {
    public final /* synthetic */ e a;

    public d(e eVar) {
        this.a = eVar;
    }

    @Override // S1.b
    public final void N(Throwable th) {
        this.a.a.e(th);
    }

    @Override // S1.b
    public final void O(p001a1.b bVar) {
        e eVar = this.a;
        eVar.f4836c = bVar;
        p001a1.b bVar2 = eVar.f4836c;
        i iVar = eVar.a;
        a aVar = iVar.f4846g;
        c cVar = iVar.f4848i;
        Set<int[]> setA = Build.VERSION.SDK_INT >= 34 ? n.a() : h.y();
        n nVar = new n();
        nVar.a = aVar;
        nVar.f1704b = bVar2;
        nVar.f1705c = cVar;
        if (!setA.isEmpty()) {
            for (int[] iArr : setA) {
                String str = new String(iArr, 0, iArr.length);
                nVar.k(str, 0, str.length(), 1, true, new t(str, 1));
            }
        }
        eVar.f4835b = nVar;
        eVar.a.f();
    }
}
