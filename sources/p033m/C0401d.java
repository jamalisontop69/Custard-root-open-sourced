package p033m;

import E1.e;
import M1.A;
import M1.InterfaceC0190y;
import M1.Y;
import S0.h;
import p039o.Q;
import p044q.j;
import p044q.k;
import p044q.l;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: m.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0401d extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5468l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5469m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f5470n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Q f5471o;
    public final /* synthetic */ long p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ j f5472q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C0419w f5473r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0401d(Q q2, long j2, j jVar, C0419w c0419w, d dVar) {
        super(2, dVar);
        this.f5471o = q2;
        this.p = j2;
        this.f5472q = jVar;
        this.f5473r = c0419w;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0401d) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        C0401d c0401d = new C0401d(this.f5471o, this.p, this.f5472q, this.f5473r, dVar);
        c0401d.f5470n = obj;
        return c0401d;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008a  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ac A[RETURN] */
    @Override // p068y1.a
    public final Object o(Object obj) {
        Y yP;
        Object objB;
        boolean z2;
        l lVar;
        p044q.m mVar;
        p044q.m mVar2;
        a aVar = a.f7495h;
        int i2 = this.f5469m;
        C0419w c0419w = this.f5473r;
        j jVar = this.f5472q;
        if (i2 != 0) {
            if (i2 == 1) {
                yP = (Y) this.f5470n;
                h.R(obj);
                objB = obj;
            } else if (i2 == 2) {
                z2 = this.f5468l;
                h.R(obj);
                if (z2) {
                    lVar = new l(this.p);
                    mVar = new p044q.m(lVar);
                    this.f5470n = mVar;
                    this.f5469m = 3;
                    if (jVar.a(lVar, this) == aVar) {
                        return aVar;
                    }
                    mVar2 = mVar;
                    this.f5470n = null;
                    this.f5469m = 4;
                    if (jVar.a(mVar2, this) == aVar) {
                        return aVar;
                    }
                }
            } else if (i2 == 3) {
                mVar2 = (p044q.m) this.f5470n;
                h.R(obj);
                this.f5470n = null;
                this.f5469m = 4;
                if (jVar.a(mVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i2 != 4 && i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                h.R(obj);
            }
            c0419w.f5573G = null;
            return m.a;
        }
        h.R(obj);
        yP = A.p((InterfaceC0190y) this.f5470n, null, null, new C0400c(this.f5473r, this.p, this.f5472q, null), 3);
        this.f5470n = yP;
        this.f5469m = 1;
        objB = this.f5471o.b(this);
        if (objB == aVar) {
            return aVar;
        }
        boolean zBooleanValue = ((Boolean) objB).booleanValue();
        if (yP.b()) {
            this.f5470n = null;
            this.f5468l = zBooleanValue;
            this.f5469m = 2;
            if (A.c(yP, this) == aVar) {
                return aVar;
            }
            z2 = zBooleanValue;
            if (z2) {
                lVar = new l(this.p);
                mVar = new p044q.m(lVar);
                this.f5470n = mVar;
                this.f5469m = 3;
                if (jVar.a(lVar, this) == aVar) {
                    return aVar;
                }
                mVar2 = mVar;
                this.f5470n = null;
                this.f5469m = 4;
                if (jVar.a(mVar2, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            l lVar2 = c0419w.f5573G;
            if (lVar2 != null) {
                p044q.i mVar3 = zBooleanValue ? new p044q.m(lVar2) : new k(lVar2);
                this.f5470n = null;
                this.f5469m = 5;
                if (jVar.a(mVar3, this) == aVar) {
                    return aVar;
                }
            }
        }
        c0419w.f5573G = null;
        return m.a;
    }
}
