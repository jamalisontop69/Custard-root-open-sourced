package H0;

import p030l.AbstractC0382j;

/* JADX INFO: loaded from: classes.dex */
public final class s {
    public final r a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f1443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1446e;

    public s(r rVar, l lVar, int i2, int i3, Object obj) {
        this.a = rVar;
        this.f1443b = lVar;
        this.f1444c = i2;
        this.f1445d = i3;
        this.f1446e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return F1.j.a(this.a, sVar.a) && F1.j.a(this.f1443b, sVar.f1443b) && j.a(this.f1444c, sVar.f1444c) && k.a(this.f1445d, sVar.f1445d) && F1.j.a(this.f1446e, sVar.f1446e);
    }

    public final int hashCode() {
        r rVar = this.a;
        int iA = AbstractC0382j.a(this.f1445d, AbstractC0382j.a(this.f1444c, (((rVar == null ? 0 : rVar.hashCode()) * 31) + this.f1443b.f1438h) * 31, 31), 31);
        Object obj = this.f1446e;
        return iA + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TypefaceRequest(fontFamily=");
        sb.append(this.a);
        sb.append(", fontWeight=");
        sb.append(this.f1443b);
        sb.append(", fontStyle=");
        int i2 = this.f1444c;
        if (j.a(i2, 0)) {
            str = "Normal";
        } else {
            str = j.a(i2, 1) ? "Italic" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", fontSynthesis=");
        sb.append((Object) k.b(this.f1445d));
        sb.append(", resourceLoaderCacheKey=");
        sb.append(this.f1446e);
        sb.append(')');
        return sb.toString();
    }
}
