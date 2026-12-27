package V;

/* JADX INFO: loaded from: classes.dex */
public interface m extends o {
    @Override // V.o
    default Object a(Object obj, E1.e eVar) {
        return eVar.i(obj, this);
    }

    @Override // V.o
    default boolean c(E1.c cVar) {
        return ((Boolean) cVar.k(this)).booleanValue();
    }
}
