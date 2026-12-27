package H0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements q {
    public final int a;

    public b(int i2) {
        this.a = i2;
    }

    @Override // H0.q
    public final l a(l lVar) {
        int i2 = this.a;
        return (i2 == 0 || i2 == Integer.MAX_VALUE) ? lVar : new l(K1.j.t(lVar.f1438h + i2, 1, 1000));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.a == ((b) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return B.j.i(new StringBuilder("AndroidFontResolveInterceptor(fontWeightAdjustment="), this.a, ')');
    }
}
