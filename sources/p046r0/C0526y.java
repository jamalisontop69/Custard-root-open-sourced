package p046r0;

import E1.c;
import E1.e;
import O0.k;
import S1.b;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p052t0.D;

/* JADX INFO: renamed from: r0.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0526y implements Z {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k f6329h = k.f2389i;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f6330i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f6331j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ D f6332k;

    public C0526y(D d2) {
        this.f6332k = d2;
    }

    @Override // O0.b
    public final float E() {
        return this.f6331j;
    }

    @Override // p046r0.InterfaceC0517o
    public final boolean Y() {
        int i2 = this.f6332k.f6251h.E.f6725c;
        return i2 == 4 || i2 == 2;
    }

    @Override // p046r0.J
    public final I d0(int i2, int i3, Map map, c cVar) {
        if ((i2 & (-16777216)) == 0 && ((-16777216) & i3) == 0) {
            return new C0525x(i2, i3, map, this, this.f6332k, cVar);
        }
        b.Y("Size(" + i2 + " x " + i3 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    @Override // O0.b
    public final float g() {
        return this.f6330i;
    }

    @Override // p046r0.InterfaceC0517o
    public final k getLayoutDirection() {
        return this.f6329h;
    }

    @Override // p046r0.Z
    public final List h0(Object obj, e eVar) {
        D d2 = this.f6332k;
        d2.e();
        D d3 = d2.f6251h;
        int i2 = d3.E.f6725c;
        Object obj2 = null;
        if (!(i2 == 1 || i2 == 3 || i2 == 2 || i2 == 4)) {
            b.Y("subcompose can only be used inside the measure or layout blocks");
            throw null;
        }
        HashMap map = d2.f6257n;
        Object objJ = map.get(obj);
        if (objJ == null) {
            objJ = (D) d2.f6259q.remove(obj);
            if (objJ != null) {
                int i3 = d2.f6264v;
                if (i3 <= 0) {
                    b.Y("Check failed.");
                    throw null;
                }
                d2.f6264v = i3 - 1;
            } else {
                objJ = d2.j(obj);
                if (objJ == null) {
                    int i4 = d2.f6254k;
                    D d4 = new D(2, 0, true);
                    d3.f6661s = true;
                    d3.y(i4, d4);
                    d3.f6661s = false;
                    objJ = d4;
                }
            }
            map.put(obj, objJ);
        }
        D d5 = (D) objJ;
        List listQ = d3.q();
        int i5 = d2.f6254k;
        if (i5 >= 0 && i5 < listQ.size()) {
            obj2 = listQ.get(i5);
        }
        if (obj2 != d5) {
            int iIndexOf = d3.q().indexOf(d5);
            int i6 = d2.f6254k;
            if (iIndexOf < i6) {
                throw new IllegalArgumentException(("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.").toString());
            }
            if (i6 != iIndexOf) {
                d3.f6661s = true;
                d3.I(iIndexOf, i6, 1);
                d3.f6661s = false;
            }
        }
        d2.f6254k++;
        d2.h(d5, obj, eVar);
        return (i2 == 1 || i2 == 3) ? d5.n() : d5.m();
    }
}
