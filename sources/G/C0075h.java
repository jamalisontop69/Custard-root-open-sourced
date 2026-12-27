package G;

import C.C0023l;
import J.C0114d;
import p045r.AbstractC0492o;
import p054u.C0562h;
import p055u0.C0594h0;

/* JADX INFO: renamed from: G.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0075h extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1122i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1123j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f1124k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0075h(int i2, int i3, Object obj) {
        super(2);
        this.f1122i = i3;
        this.f1124k = obj;
        this.f1123j = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f1122i) {
            case 0:
                ((Number) obj2).intValue();
                int iW = C0114d.W(this.f1123j | 1);
                AbstractC0085m.b((R.a) ((E1.e) this.f1124k), (J.r) obj, iW);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iW2 = C0114d.W(this.f1123j | 1);
                ((S0.u) this.f1124k).a(iW2, (J.r) obj);
                break;
            case 2:
                ((Number) obj2).intValue();
                int iW3 = C0114d.W(this.f1123j | 1);
                ((S0.z) this.f1124k).a(iW3, (J.r) obj);
                break;
            case 3:
                ((Number) obj2).intValue();
                int iW4 = C0114d.W(this.f1123j | 1);
                ((p030l.K) this.f1124k).a(iW4, (J.r) obj);
                break;
            case 4:
                ((Number) obj2).intValue();
                int iW5 = C0114d.W(this.f1123j | 1);
                AbstractC0492o.a((V.o) this.f1124k, (J.r) obj, iW5);
                break;
            case 5:
                J.r rVar = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
                    rVar.P();
                } else {
                    p048s.j jVar = (p048s.j) this.f1124k;
                    C0023l c0023l = jVar.f6370b.a;
                    int i2 = this.f1123j;
                    C0562h c0562hF = c0023l.f(i2);
                    int i3 = i2 - c0562hF.a;
                    ((p048s.g) c0562hF.f6998c).f6364c.f(jVar.f6371c, Integer.valueOf(i3), rVar, 0);
                }
                break;
            case 6:
                J.r rVar2 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.A()) {
                    rVar2.P();
                } else {
                    C0023l c0023l2 = ((p051t.g) this.f1124k).f6519b.f6517b;
                    int i4 = this.f1123j;
                    C0562h c0562hF2 = c0023l2.f(i4);
                    ((p051t.e) c0562hF2.f6998c).f6516d.f(p051t.h.a, Integer.valueOf(i4 - c0562hF2.a), rVar2, 6);
                }
                break;
            case 7:
                ((Number) obj2).intValue();
                int iW6 = C0114d.W(this.f1123j | 1);
                S1.a.i((R.a) ((E1.f) this.f1124k), (J.r) obj, iW6);
                break;
            case 8:
                ((Number) obj2).intValue();
                int iW7 = C0114d.W(this.f1123j | 1);
                ((C0594h0) this.f1124k).a(iW7, (J.r) obj);
                break;
            default:
                ((Number) obj2).intValue();
                int iW8 = C0114d.W(this.f1123j | 1);
                p066y.O.e((C.Y) this.f1124k, (J.r) obj, iW8);
                break;
        }
        return p050s1.m.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0075h(R.a aVar, int i2) {
        super(2);
        this.f1122i = 0;
        float f2 = AbstractC0085m.f1178c;
        float f3 = AbstractC0085m.f1179d;
        this.f1124k = aVar;
        this.f1123j = i2;
    }
}
