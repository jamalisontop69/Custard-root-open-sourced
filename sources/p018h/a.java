package p018h;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f4643l = new HashMap();

    @Override // p018h.f
    public final c a(Object obj) {
        return (c) this.f4643l.get(obj);
    }

    @Override // p018h.f
    public final Object b(Object obj) {
        Object objB = super.b(obj);
        this.f4643l.remove(obj);
        return objB;
    }
}
