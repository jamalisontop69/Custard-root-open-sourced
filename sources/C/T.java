package C;

import android.os.Bundle;
import androidx.lifecycle.EnumC0289o;
import java.util.List;
import java.util.Map;
import p002b.C0297d;
import p052t0.C0542n;
import p052t0.q0;

/* JADX INFO: loaded from: classes.dex */
public final class T {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f312d;

    public T(p021i.m mVar, A.z zVar) {
        this.a = 2;
        this.f311c = mVar;
        this.f312d = zVar;
    }

    public static final void a(T t2) {
        ((p021i.y) t2.f311c).a();
        int i2 = 0;
        t2.f310b = false;
        L.d dVar = (L.d) t2.f312d;
        int i3 = dVar.f2163j;
        if (i3 > 0) {
            Object[] objArr = dVar.f2161h;
            do {
                ((E1.a) objArr[i2]).b();
                i2++;
            } while (i2 < i3);
        }
        dVar.g();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[LOOP:0: B:5:0x000f->B:19:0x0060, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0063 A[SYNTHETIC] */
    public static final void b(T t2) {
        p021i.y yVar = (p021i.y) t2.f311c;
        Object[] objArr = yVar.f4961b;
        long[] jArr = yVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j2 = jArr[i2];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j2) < 128) {
                            p000a0.t tVar = (p000a0.t) objArr[(i2 << 3) + i4];
                            tVar.getClass();
                            p000a0.s sVar = (p000a0.s) ((p021i.y) p000a0.d.F(tVar).f311c).e(tVar);
                            if (sVar == null) {
                                S1.b.Z("committing a node that was not updated in the current transaction");
                                throw null;
                            }
                            tVar.f3972w = sVar;
                        }
                        j2 >>= 8;
                    }
                    if (i3 == 8) {
                        if (i2 != length) {
                            i2++;
                        }
                    }
                } else if (i2 != length) {
                    i2++;
                }
            }
        }
        yVar.a();
        t2.f310b = false;
        ((L.d) t2.f312d).g();
    }

    public boolean c(long j2) {
        Object obj;
        List list = (List) ((A.z) this.f312d).f88i;
        int size = list.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i2);
            if (p037n0.r.a(((p037n0.u) obj).a, j2)) {
                break;
            }
            i2++;
        }
        p037n0.u uVar = (p037n0.u) obj;
        if (uVar != null) {
            return uVar.f5736h;
        }
        return false;
    }

    public void d(p052t0.D d2) {
        if (!d2.E()) {
            S1.b.Y("DepthSortedSet.add called on an unattached node");
            throw null;
        }
        if (this.f310b) {
            p050s1.d dVar = (p050s1.d) this.f311c;
            Integer num = (Integer) ((Map) dVar.getValue()).get(d2);
            if (num == null) {
                ((Map) dVar.getValue()).put(d2, Integer.valueOf(d2.f6660r));
            } else {
                if (num.intValue() != d2.f6660r) {
                    S1.b.Y("invalid node depth");
                    throw null;
                }
            }
        }
        ((q0) this.f312d).add(d2);
    }

    public boolean e(p052t0.D d2) {
        boolean zContains = ((q0) this.f312d).contains(d2);
        if (!this.f310b || zContains == ((Map) ((p050s1.d) this.f311c).getValue()).containsKey(d2)) {
            return zContains;
        }
        S1.b.Y("inconsistency in TreeSet");
        throw null;
    }

    public int f() {
        C0026o c0026o = (C0026o) this.f312d;
        int i2 = c0026o.f407b;
        int i3 = c0026o.f408c;
        if (i2 < i3) {
            return 2;
        }
        return i2 > i3 ? 1 : 3;
    }

    public void g() {
        p041o1.f fVar = (p041o1.f) this.f311c;
        androidx.lifecycle.v vVarC = fVar.c();
        if (vVarC.f4287c != EnumC0289o.f4280i) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
        }
        vVarC.a(new p041o1.b(fVar));
        p041o1.e eVar = (p041o1.e) this.f312d;
        eVar.getClass();
        if (!(!eVar.f6106b)) {
            throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
        }
        vVarC.a(new C0297d(eVar, 2));
        eVar.f6106b = true;
        this.f310b = true;
    }

    public void h(Bundle bundle) {
        if (!this.f310b) {
            g();
        }
        androidx.lifecycle.v vVarC = ((p041o1.f) this.f311c).c();
        if (!(!(vVarC.f4287c.compareTo(EnumC0289o.f4282k) >= 0))) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + vVarC.f4287c).toString());
        }
        p041o1.e eVar = (p041o1.e) this.f312d;
        if (!eVar.f6106b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
        }
        if (!(!eVar.f6108d)) {
            throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
        }
        eVar.f6107c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        eVar.f6108d = true;
    }

    public void i(Bundle bundle) {
        F1.j.e(bundle, "outBundle");
        p041o1.e eVar = (p041o1.e) this.f312d;
        eVar.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = eVar.f6107c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        p018h.f fVar = eVar.a;
        fVar.getClass();
        p018h.d dVar = new p018h.d(fVar);
        fVar.f4656j.put(dVar, Boolean.FALSE);
        while (dVar.hasNext()) {
            Map.Entry entry = (Map.Entry) dVar.next();
            bundle2.putBundle((String) entry.getKey(), ((p041o1.d) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public boolean j(p052t0.D d2) {
        if (!d2.E()) {
            S1.b.Y("DepthSortedSet.remove called on an unattached node");
            throw null;
        }
        boolean zRemove = ((q0) this.f312d).remove(d2);
        if (this.f310b) {
            if (!F1.j.a((Integer) ((Map) ((p050s1.d) this.f311c).getValue()).remove(d2), zRemove ? Integer.valueOf(d2.f6660r) : null)) {
                S1.b.Y("invalid node depth");
                throw null;
            }
        }
        return zRemove;
    }

    public String toString() {
        String str;
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SingleSelectionLayout(isStartHandle=");
                sb.append(this.f310b);
                sb.append(", crossed=");
                int iF = f();
                if (iF == 1) {
                    str = "CROSSED";
                } else if (iF != 2) {
                    str = iF != 3 ? "null" : "COLLAPSED";
                } else {
                    str = "NOT_CROSSED";
                }
                sb.append(str);
                sb.append(", info=\n\t");
                sb.append((C0026o) this.f312d);
                sb.append(')');
                return sb.toString();
            case 4:
                return ((q0) this.f312d).toString();
            default:
                return super.toString();
        }
    }

    public T(p041o1.f fVar) {
        this.a = 3;
        this.f311c = fVar;
        this.f312d = new p041o1.e();
    }

    public T(int i2) {
        this.a = i2;
        switch (i2) {
            case 4:
                this.f310b = false;
                this.f311c = S1.b.J(C0542n.f6855j);
                this.f312d = new q0(new p052t0.d0(1));
                break;
            default:
                long[] jArr = p021i.E.a;
                this.f311c = new p021i.y();
                this.f312d = new L.d(new E1.a[16]);
                break;
        }
    }

    public T(boolean z2, C0028q c0028q, C0026o c0026o) {
        this.a = 0;
        this.f310b = z2;
        this.f311c = c0028q;
        this.f312d = c0026o;
    }
}
