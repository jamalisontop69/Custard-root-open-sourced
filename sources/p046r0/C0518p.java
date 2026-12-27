package p046r0;

import E1.c;
import java.util.Map;

/* JADX INFO: renamed from: r0.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0518p implements I {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f6310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f6311d = null;

    public C0518p(int i2, int i3, Map map) {
        this.a = i2;
        this.f6309b = i3;
        this.f6310c = map;
    }

    @Override // p046r0.I
    public final Map a() {
        return this.f6310c;
    }

    @Override // p046r0.I
    public final c b() {
        return this.f6311d;
    }

    @Override // p046r0.I
    public final void c() {
    }

    @Override // p046r0.I
    public final int d() {
        return this.a;
    }

    @Override // p046r0.I
    public final int e() {
        return this.f6309b;
    }
}
