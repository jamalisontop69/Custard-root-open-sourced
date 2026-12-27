package p055u0;

import A0.g;
import java.util.List;
import p052t0.g0;

/* JADX INFO: loaded from: classes.dex */
public final class F0 implements g0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7081h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f7082i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Float f7083j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Float f7084k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public g f7085l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g f7086m = null;

    public F0(int i2, List list) {
        this.f7081h = i2;
        this.f7082i = list;
    }

    @Override // p052t0.g0
    public final boolean k() {
        return this.f7082i.contains(this);
    }
}
