package p055u0;

import E1.a;
import S.j;
import S.k;
import S.l;
import java.util.Map;

/* JADX INFO: renamed from: u0.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0602l0 implements k {
    public final a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f7284b;

    public C0602l0(l lVar, C0604m0 c0604m0) {
        this.a = c0604m0;
        this.f7284b = lVar;
    }

    @Override // S.k
    public final j a(String str, a aVar) {
        return this.f7284b.a(str, aVar);
    }

    @Override // S.k
    public final Object b(String str) {
        return this.f7284b.b(str);
    }

    @Override // S.k
    public final boolean d(Object obj) {
        return this.f7284b.d(obj);
    }

    @Override // S.k
    public final Map e() {
        return this.f7284b.e();
    }
}
