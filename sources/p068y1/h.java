package p068y1;

import F1.g;
import F1.j;
import F1.v;
import F1.w;
import p062w1.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends g implements g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f7858i;

    public h(d dVar) {
        super(dVar);
        this.f7858i = 2;
    }

    @Override // F1.g
    public final int j() {
        return this.f7858i;
    }

    @Override // p068y1.a
    public final String toString() {
        if (this.f7853h != null) {
            return super.toString();
        }
        v.a.getClass();
        String strA = w.a(this);
        j.d(strA, "renderLambdaToString(...)");
        return strA;
    }
}
