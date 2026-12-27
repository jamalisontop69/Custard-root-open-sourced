package F1;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class k implements g, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f799h;

    public k(int i2) {
        this.f799h = i2;
    }

    @Override // F1.g
    public final int j() {
        return this.f799h;
    }

    public final String toString() {
        v.a.getClass();
        String strA = w.a(this);
        j.d(strA, "renderLambdaToString(...)");
        return strA;
    }
}
