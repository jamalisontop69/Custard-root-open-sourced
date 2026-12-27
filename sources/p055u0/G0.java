package p055u0;

import A0.i;
import A0.m;
import java.util.List;
import p021i.k;
import p021i.q;
import p021i.r;

/* JADX INFO: loaded from: classes.dex */
public final class G0 {
    public final i a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f7121b;

    public G0(m mVar, q qVar) {
        this.a = mVar.f133d;
        int[] iArr = k.a;
        this.f7121b = new r();
        List listH = m.h(mVar, true, 4);
        int size = listH.size();
        for (int i2 = 0; i2 < size; i2++) {
            m mVar2 = (m) listH.get(i2);
            if (qVar.b(mVar2.f136g)) {
                this.f7121b.a(mVar2.f136g);
            }
        }
    }
}
