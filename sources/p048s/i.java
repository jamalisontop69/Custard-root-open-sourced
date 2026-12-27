package p048s;

import E1.e;
import F1.k;
import J.C0114d;
import J.r;
import p050s1.m;
import p051t.g;
import p054u.InterfaceC0578y;

/* JADX INFO: loaded from: classes.dex */
public final class i extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6365i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f6366j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f6367k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f6368l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0578y f6369m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(InterfaceC0578y interfaceC0578y, int i2, Object obj, int i3, int i4) {
        super(2);
        this.f6365i = i4;
        this.f6369m = interfaceC0578y;
        this.f6366j = i2;
        this.f6367k = obj;
        this.f6368l = i3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        int i2 = this.f6365i;
        r rVar = (r) obj;
        ((Number) obj2).intValue();
        switch (i2) {
            case 0:
                int iW = C0114d.W(this.f6368l | 1);
                ((j) this.f6369m).d(this.f6366j, this.f6367k, rVar, iW);
                break;
            default:
                int iW2 = C0114d.W(this.f6368l | 1);
                ((g) this.f6369m).d(this.f6366j, this.f6367k, rVar, iW2);
                break;
        }
        return m.a;
    }
}
