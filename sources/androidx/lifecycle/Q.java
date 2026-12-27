package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public interface Q {
    default O a(F1.e eVar, p032l1.c cVar) {
        return d(p031l0.c.x(eVar), cVar);
    }

    default O b(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    O d(Class cls, p032l1.c cVar);
}
