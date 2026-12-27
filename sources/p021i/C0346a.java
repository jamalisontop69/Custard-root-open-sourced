package p021i;

import java.util.AbstractSet;
import java.util.Iterator;

/* JADX INFO: renamed from: i.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0346a extends AbstractSet {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0351f f4897h;

    public C0346a(C0351f c0351f) {
        this.f4897h = c0351f;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C0349d(this.f4897h);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f4897h.f4893j;
    }
}
