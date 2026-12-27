package p037n0;

import C.C0023l;
import E1.c;
import F1.j;
import V.m;

/* JADX INFO: loaded from: classes.dex */
public final class v implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f5740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y f5741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0023l f5743e;

    public v() {
        C0023l c0023l = new C0023l();
        c0023l.f404j = this;
        c0023l.f402h = 1;
        this.f5743e = c0023l;
    }

    public final c j() {
        c cVar = this.f5740b;
        if (cVar != null) {
            return cVar;
        }
        j.h("onTouchEvent");
        throw null;
    }
}
