package p054u;

import E1.e;
import F1.k;
import J.C0114d;
import J.r;
import R.a;
import S0.h;
import p050s1.m;

/* JADX INFO: renamed from: u.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0577x extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7043i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f7044j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7045k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f7046l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f7047m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f7048n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0577x(Object obj, int i2, G g2, a aVar, int i3) {
        super(2);
        this.f7044j = obj;
        this.f7045k = i2;
        this.f7047m = g2;
        this.f7048n = aVar;
        this.f7046l = i3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f7043i) {
            case 0:
                ((Number) obj2).intValue();
                int iW = C0114d.W(this.f7046l | 1);
                int i2 = this.f7045k;
                Object obj3 = this.f7048n;
                h.j((InterfaceC0578y) this.f7047m, this.f7044j, i2, obj3, (r) obj, iW);
                break;
            default:
                ((Number) obj2).intValue();
                int iW2 = C0114d.W(this.f7046l | 1);
                int i3 = this.f7045k;
                a aVar = (a) ((e) this.f7048n);
                h.e(this.f7044j, i3, (G) this.f7047m, aVar, (r) obj, iW2);
                break;
        }
        return m.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0577x(InterfaceC0578y interfaceC0578y, Object obj, int i2, Object obj2, int i3) {
        super(2);
        this.f7047m = interfaceC0578y;
        this.f7044j = obj;
        this.f7045k = i2;
        this.f7048n = obj2;
        this.f7046l = i3;
    }
}
