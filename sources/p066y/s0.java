package p066y;

import A.z;
import C0.C0043g;
import F1.j;

/* JADX INFO: loaded from: classes.dex */
public final class s0 {
    public final int a = 100000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z f7803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z f7804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f7806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7807f;

    /* JADX WARN: Code duplicated, block: B:34:0x006d  */
    public final void a(I0.z zVar) {
        z zVar2;
        I0.z zVar3;
        this.f7807f = false;
        z zVar4 = this.f7803b;
        if (zVar.equals(zVar4 != null ? (I0.z) zVar4.f89j : null)) {
            return;
        }
        C0043g c0043g = zVar.a;
        String str = c0043g.a;
        z zVar5 = this.f7803b;
        if (j.a(str, (zVar5 == null || (zVar3 = (I0.z) zVar5.f89j) == null) ? null : zVar3.a.a)) {
            z zVar6 = this.f7803b;
            if (zVar6 == null) {
                return;
            }
            zVar6.f89j = zVar;
            return;
        }
        this.f7803b = new z(this.f7803b, 19, zVar);
        this.f7804c = null;
        int length = c0043g.a.length() + this.f7805d;
        this.f7805d = length;
        if (length > this.a) {
            z zVar7 = this.f7803b;
            if ((zVar7 != null ? (z) zVar7.f88i : null) == null) {
                return;
            }
            while (true) {
                if (zVar7 == null) {
                    zVar2 = null;
                } else {
                    z zVar8 = (z) zVar7.f88i;
                    if (zVar8 != null) {
                        zVar2 = (z) zVar8.f88i;
                    } else {
                        zVar2 = null;
                    }
                }
                if (zVar2 == null) {
                    break;
                } else {
                    zVar7 = (z) zVar7.f88i;
                }
            }
            if (zVar7 == null) {
                return;
            }
            zVar7.f88i = null;
        }
    }
}
