package V;

/* JADX INFO: loaded from: classes.dex */
public final class h extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final h f3038i = new h(2);

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        String str = (String) obj;
        m mVar = (m) obj2;
        if (str.length() == 0) {
            return mVar.toString();
        }
        return str + ", " + mVar;
    }
}
