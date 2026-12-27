package p033m;

import E1.f;
import M1.A;
import S0.h;
import p003b0.c;
import p039o.Q;
import p044q.j;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: m.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0418v extends i implements f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5564l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Q f5565m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public /* synthetic */ long f5566n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0419w f5567o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0418v(C0419w c0419w, d dVar) {
        super(3, dVar);
        this.f5567o = c0419w;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        long j2 = ((c) obj2).a;
        C0418v c0418v = new C0418v(this.f5567o, (d) obj3);
        c0418v.f5565m = (Q) obj;
        c0418v.f5566n = j2;
        return c0418v.o(m.a);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        Object objD;
        a aVar = a.f7495h;
        int i2 = this.f5564l;
        m mVar = m.a;
        if (i2 == 0) {
            h.R(obj);
            Q q2 = this.f5565m;
            long j2 = this.f5566n;
            C0419w c0419w = this.f5567o;
            if (c0419w.f5569A) {
                this.f5564l = 1;
                j jVar = c0419w.f5580w;
                if (jVar == null || (objD = A.d(new C0401d(q2, j2, jVar, c0419w, null), this)) != aVar) {
                    objD = mVar;
                }
                if (objD == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h.R(obj);
        }
        return mVar;
    }
}
