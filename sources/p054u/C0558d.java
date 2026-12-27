package p054u;

import S0.h;
import V.m;
import p056u1.c;
import p062w1.d;
import p062w1.k;
import p065x1.a;

/* JADX INFO: renamed from: u.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0558d implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f6995c;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(d dVar) {
        C0557c c0557c;
        d dVar2;
        if (dVar instanceof C0557c) {
            c0557c = (C0557c) dVar;
            int i2 = c0557c.f6993n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0557c.f6993n = i2 - Integer.MIN_VALUE;
            } else {
                c0557c = new C0557c(this, dVar);
            }
        } else {
            c0557c = new C0557c(this, dVar);
        }
        Object obj = c0557c.f6991l;
        a aVar = a.f7495h;
        int i3 = c0557c.f6993n;
        p050s1.m mVar = p050s1.m.a;
        if (i3 == 0) {
            h.R(obj);
            if (!this.f6994b) {
                k kVar = this.f6995c;
                c0557c.getClass();
                c0557c.f6990k = kVar;
                c0557c.f6993n = 1;
                k kVar2 = new k(a.f7496i, c.e(c0557c));
                this.f6995c = kVar2;
                if (kVar2.a() == aVar) {
                    return aVar;
                }
                dVar2 = kVar;
            }
            return mVar;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        dVar2 = c0557c.f6990k;
        h.R(obj);
        if (dVar2 != null) {
            dVar2.d(mVar);
        }
        return mVar;
    }
}
