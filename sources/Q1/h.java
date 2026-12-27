package Q1;

import M1.A;
import P1.C0194c;
import P1.InterfaceC0196e;
import P1.InterfaceC0197f;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements p {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p062w1.i f2553h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2554i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final O1.a f2555j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final InterfaceC0196e f2556k;

    public h(InterfaceC0196e interfaceC0196e, p062w1.i iVar, int i2, O1.a aVar) {
        this.f2553h = iVar;
        this.f2554i = i2;
        this.f2555j = aVar;
        this.f2556k = interfaceC0196e;
    }

    public abstract h a(p062w1.i iVar, int i2, O1.a aVar);

    public InterfaceC0196e b() {
        return null;
    }

    public abstract Object d(InterfaceC0197f interfaceC0197f, p062w1.d dVar);

    public final String f() {
        ArrayList arrayList = new ArrayList(4);
        p062w1.j jVar = p062w1.j.f7487h;
        p062w1.i iVar = this.f2553h;
        if (iVar != jVar) {
            arrayList.add("context=" + iVar);
        }
        int i2 = this.f2554i;
        if (i2 != -3) {
            arrayList.add("capacity=" + i2);
        }
        O1.a aVar = O1.a.f2393h;
        O1.a aVar2 = this.f2555j;
        if (aVar2 != aVar) {
            arrayList.add("onBufferOverflow=" + aVar2);
        }
        return getClass().getSimpleName() + '[' + p053t1.l.o0(arrayList, ", ", null, null, null, 62) + ']';
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // P1.InterfaceC0196e
    public final Object g(InterfaceC0197f interfaceC0197f, p062w1.d dVar) {
        Object objD;
        p050s1.m mVar = p050s1.m.a;
        p065x1.a aVar = p065x1.a.f7495h;
        if (this.f2554i == -3) {
            p062w1.i iVarV = dVar.v();
            Boolean bool = Boolean.FALSE;
            M1.r rVar = M1.r.f2272k;
            p062w1.i iVar = this.f2553h;
            p062w1.i iVarJ = !((Boolean) iVar.u(bool, rVar)).booleanValue() ? iVarV.j(iVar) : A.g(iVarV, iVar, false);
            if (F1.j.a(iVarJ, iVarV)) {
                objD = d(interfaceC0197f, dVar);
                if (objD != aVar) {
                    return mVar;
                }
            } else {
                p062w1.e eVar = p062w1.e.f7485h;
                if (F1.j.a(iVarJ.n(eVar), iVarV.n(eVar))) {
                    p062w1.i iVarV2 = dVar.v();
                    if (!(interfaceC0197f instanceof w ? true : interfaceC0197f instanceof r)) {
                        interfaceC0197f = new C0194c(interfaceC0197f, iVarV2);
                    }
                    objD = c.a(iVarJ, interfaceC0197f, R1.a.k(iVarJ), new g(this, null), dVar);
                    if (objD != aVar) {
                        return mVar;
                    }
                } else {
                    objD = A.d(new e(interfaceC0197f, this, null), dVar);
                    if (objD != aVar) {
                        objD = mVar;
                    }
                    if (objD != aVar) {
                        return mVar;
                    }
                }
            }
        } else {
            objD = A.d(new e(interfaceC0197f, this, null), dVar);
            if (objD != aVar) {
                objD = mVar;
            }
            if (objD != aVar) {
                return mVar;
            }
        }
        return objD;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // Q1.p
    public final InterfaceC0196e k(p062w1.i iVar, int i2, O1.a aVar) {
        p062w1.i iVar2 = this.f2553h;
        p062w1.i iVarJ = iVar.j(iVar2);
        O1.a aVar2 = O1.a.f2393h;
        O1.a aVar3 = this.f2555j;
        int i3 = this.f2554i;
        if (aVar == aVar2) {
            if (i3 != -3) {
                if (i2 == -3) {
                    i2 = i3;
                } else if (i3 != -2) {
                    if (i2 == -2) {
                        i2 = i3;
                    } else {
                        i2 += i3;
                        if (i2 < 0) {
                            i2 = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            aVar = aVar3;
        }
        return (F1.j.a(iVarJ, iVar2) && i2 == i3 && aVar == aVar3) ? this : a(iVarJ, i2, aVar);
    }

    public final String toString() {
        return this.f2556k + " -> " + f();
    }
}
