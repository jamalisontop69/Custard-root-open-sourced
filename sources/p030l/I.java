package p030l;

import E1.e;
import S0.h;
import p050s1.m;
import p062w1.d;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class I extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ float f5117l;

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((I) l(Float.valueOf(((Number) obj).floatValue()), (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        I i2 = new I(2, dVar);
        i2.f5117l = ((Number) obj).floatValue();
        return i2;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        h.R(obj);
        return Boolean.valueOf(this.f5117l > 0.0f);
    }
}
