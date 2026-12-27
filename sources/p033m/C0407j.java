package p033m;

import p062w1.d;
import p068y1.c;

/* JADX INFO: renamed from: m.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0407j extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C0410m f5492k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f5493l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f5494m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0410m f5495n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5496o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0407j(C0410m c0410m, d dVar) {
        super(dVar);
        this.f5495n = c0410m;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f5494m = obj;
        this.f5496o |= Integer.MIN_VALUE;
        return this.f5495n.f(0L, null, this);
    }
}
