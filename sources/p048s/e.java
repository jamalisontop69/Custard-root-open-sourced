package p048s;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public final x a;

    public float a(int i2) {
        Object obj;
        x xVar = this.a;
        o oVarG = xVar.g();
        if (oVarG.f6421j.isEmpty()) {
            return 0.0f;
        }
        List list = oVarG.f6421j;
        int size = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i3);
            if (((p) obj).a == i2) {
                break;
            }
            i3++;
        }
        p pVar = (p) obj;
        if (pVar != null) {
            return pVar.f6439m;
        }
        int size2 = list.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size2; i5++) {
            i4 += ((p) list.get(i5)).f6440n;
        }
        return ((i2 - b()) * ((i4 / list.size()) + oVarG.p)) - xVar.f6467d.b();
    }

    public int b() {
        return this.a.f6467d.a();
    }
}
