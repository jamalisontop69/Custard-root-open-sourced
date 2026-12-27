package C;

import J.C0114d;
import p055u0.AbstractC0596i0;

/* JADX INFO: renamed from: C.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0012a extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f346i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f347j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f348k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f349l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f350m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0012a(Object obj, Object obj2, Object obj3, int i2, int i3) {
        super(2);
        this.f346i = i3;
        this.f348k = obj;
        this.f349l = obj2;
        this.f350m = obj3;
        this.f347j = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f346i) {
            case 0:
                ((Number) obj2).intValue();
                int iW = C0114d.W(this.f347j | 1);
                InterfaceC0025n interfaceC0025n = (InterfaceC0025n) this.f348k;
                R.a aVar = (R.a) ((E1.e) this.f350m);
                K1.j.c(interfaceC0025n, (V.c) this.f349l, aVar, (J.r) obj, iW);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iW2 = C0114d.W(this.f347j) | 1;
                Object obj3 = this.f349l;
                Object obj4 = this.f350m;
                ((R.a) this.f348k).c(obj3, obj4, (J.r) obj, iW2);
                break;
            case 2:
                ((Number) obj2).intValue();
                int iW3 = C0114d.W(this.f347j | 1);
                E1.c cVar = (E1.c) this.f350m;
                androidx.compose.ui.viewinterop.a.b((E1.c) this.f348k, (V.o) this.f349l, cVar, (J.r) obj, iW3);
                break;
            case 3:
                ((Number) obj2).intValue();
                int iW4 = C0114d.W(this.f347j | 1);
                S.h hVar = (S.h) this.f348k;
                R.a aVar2 = (R.a) ((E1.e) this.f350m);
                hVar.f(this.f349l, aVar2, (J.r) obj, iW4);
                break;
            case 4:
                ((Number) obj2).intValue();
                int iW5 = C0114d.W(this.f347j | 1);
                E1.a aVar3 = (E1.a) this.f348k;
                R.a aVar4 = (R.a) ((E1.e) this.f350m);
                S0.h.c(aVar3, (S0.v) this.f349l, aVar4, (J.r) obj, iW5);
                break;
            case 5:
                ((Number) obj2).intValue();
                int iW6 = C0114d.W(this.f347j | 1);
                p036n.c cVar2 = (p036n.c) this.f348k;
                R.a aVar5 = (R.a) ((E1.f) this.f350m);
                p036n.p.a(cVar2, (V.o) this.f349l, aVar5, (J.r) obj, iW6);
                break;
            case 6:
                ((Number) obj2).intValue();
                int iW7 = C0114d.W(this.f347j | 1);
                E1.e eVar = (E1.e) this.f350m;
                p046r0.V.c((p046r0.Y) this.f348k, (V.o) this.f349l, eVar, (J.r) obj, iW7);
                break;
            case 7:
                ((Number) obj2).intValue();
                int iW8 = C0114d.W(this.f347j | 1);
                p054u.T t2 = (p054u.T) this.f348k;
                R.a aVar6 = (R.a) ((E1.e) this.f350m);
                t2.f(this.f349l, aVar6, (J.r) obj, iW8);
                break;
            case 8:
                ((Number) obj2).intValue();
                int iW9 = C0114d.W(this.f347j | 1);
                p055u0.Z z2 = (p055u0.Z) this.f349l;
                E1.e eVar2 = (E1.e) this.f350m;
                AbstractC0596i0.a((p052t0.f0) this.f348k, z2, eVar2, (J.r) obj, iW9);
                break;
            default:
                ((Number) obj2).intValue();
                int iW10 = C0114d.W(this.f347j | 1);
                V.o oVar = (V.o) this.f348k;
                R.a aVar7 = (R.a) ((E1.e) this.f350m);
                p066y.O.d(oVar, (Y) this.f349l, aVar7, (J.r) obj, iW10);
                break;
        }
        return p050s1.m.a;
    }
}
