package p034m0;

import A.y;
import E1.a;
import M1.InterfaceC0190y;
import O0.o;
import S0.h;
import p052t0.AbstractC0534f;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f5595b = new y(this, 22);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC0190y f5596c;

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(long j2, long j3, p062w1.d dVar) {
        b bVar;
        long j4;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i2 = bVar.f5591m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.f5591m = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, dVar);
            }
        } else {
            bVar = new b(this, dVar);
        }
        b bVar2 = bVar;
        Object objG0 = bVar2.f5589k;
        p065x1.a aVar = p065x1.a.f7495h;
        int i3 = bVar2.f5591m;
        if (i3 == 0) {
            h.R(objG0);
            g gVar = this.a;
            g gVar2 = null;
            if (gVar != null && gVar.f3055t) {
                gVar2 = (g) AbstractC0534f.k(gVar);
            }
            g gVar3 = gVar2;
            if (gVar3 != null) {
                bVar2.f5591m = 1;
                objG0 = gVar3.g0(j2, j3, bVar2);
                if (objG0 == aVar) {
                    return aVar;
                }
            } else {
                j4 = 0;
            }
            return new o(j4);
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        h.R(objG0);
        j4 = ((o) objG0).a;
        return new o(j4);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j2, p062w1.d dVar) {
        c cVar;
        long j3;
        if (dVar instanceof c) {
            cVar = (c) dVar;
            int i2 = cVar.f5594m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.f5594m = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(this, dVar);
            }
        } else {
            cVar = new c(this, dVar);
        }
        Object objM = cVar.f5592k;
        p065x1.a aVar = p065x1.a.f7495h;
        int i3 = cVar.f5594m;
        if (i3 == 0) {
            h.R(objM);
            g gVar = this.a;
            g gVar2 = null;
            if (gVar != null && gVar.f3055t) {
                gVar2 = (g) AbstractC0534f.k(gVar);
            }
            if (gVar2 != null) {
                cVar.f5594m = 1;
                objM = gVar2.m(j2, cVar);
                if (objM == aVar) {
                    return aVar;
                }
            } else {
                j3 = 0;
            }
            return new o(j3);
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        h.R(objM);
        j3 = ((o) objM).a;
        return new o(j3);
    }

    public final InterfaceC0190y c() {
        InterfaceC0190y interfaceC0190y = (InterfaceC0190y) this.f5595b.b();
        if (interfaceC0190y != null) {
            return interfaceC0190y;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }
}
