package G;

import J.C0114d;
import J.C0148u0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.io.Serializable;
import java.util.Arrays;
import p054u.InterfaceC0578y;
import p055u0.C0618u;

/* JADX INFO: loaded from: classes.dex */
public final class E0 extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f861i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f862j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f863k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f864l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E0(int i2, int i3, Object obj, Object obj2) {
        super(2);
        this.f861i = i3;
        this.f864l = obj;
        this.f862j = obj2;
        this.f863k = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f861i) {
            case 0:
                ((Number) obj2).intValue();
                int iW = C0114d.W(this.f863k | 1);
                R.a aVar = (R.a) ((E1.e) this.f862j);
                G0.a((C0.K) this.f864l, aVar, (J.r) obj, iW);
                break;
            case 1:
                ((Number) obj2).intValue();
                C0148u0[] c0148u0Arr = (C0148u0[]) this.f864l;
                C0148u0[] c0148u0Arr2 = (C0148u0[]) Arrays.copyOf(c0148u0Arr, c0148u0Arr.length);
                int iW2 = C0114d.W(this.f863k | 1);
                C0114d.b(c0148u0Arr2, (E1.e) this.f862j, (J.r) obj, iW2);
                break;
            case 2:
                ((Number) obj2).intValue();
                int iW3 = C0114d.W(this.f863k | 1);
                C0114d.a((C0148u0) this.f864l, (E1.e) this.f862j, (J.r) obj, iW3);
                break;
            case 3:
                ((Number) obj2).intValue();
                int iW4 = C0114d.W(this.f863k) | 1;
                ((R.a) this.f864l).a(this.f862j, (J.r) obj, iW4);
                break;
            case 4:
                ((Number) obj2).intValue();
                int iW5 = C0114d.W(this.f863k | 1);
                Serializable serializable = (Serializable) this.f862j;
                ((p030l.k0) this.f864l).a(serializable, (J.r) obj, iW5);
                break;
            case 5:
                ((Number) obj2).intValue();
                int iW6 = C0114d.W(this.f863k | 1);
                S1.b.k((V.o) this.f864l, (E1.c) this.f862j, (J.r) obj, iW6);
                break;
            case 6:
                ((Number) obj2).intValue();
                int iW7 = C0114d.W(this.f863k | 1);
                ((p036n.j) this.f864l).a((p036n.c) this.f862j, (J.r) obj, iW7);
                break;
            case 7:
                J.r rVar = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
                    rVar.P();
                } else {
                    ((InterfaceC0578y) this.f864l).d(this.f863k, this.f862j, rVar, 0);
                }
                break;
            case 8:
                ((Number) obj2).intValue();
                int iW8 = C0114d.W(this.f863k | 1);
                AndroidCompositionLocals_androidKt.a((C0618u) this.f864l, (E1.e) this.f862j, (J.r) obj, iW8);
                break;
            default:
                ((Number) obj2).intValue();
                int iW9 = C0114d.W(this.f863k | 1);
                R.a aVar2 = (R.a) ((E1.e) this.f862j);
                p066y.O.b((C.Y) this.f864l, aVar2, (J.r) obj, iW9);
                break;
        }
        return p050s1.m.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E0(int i2, Object obj, InterfaceC0578y interfaceC0578y) {
        super(2);
        this.f861i = 7;
        this.f864l = interfaceC0578y;
        this.f863k = i2;
        this.f862j = obj;
    }
}
