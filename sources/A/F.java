package A;

import A.F;
import C.Y;
import J.C0114d;
import J.C0135n0;
import J.V0;
import J.W0;
import P1.C0192a;
import P1.InterfaceC0196e;
import P1.InterfaceC0197f;
import S1.a;
import S1.b;
import android.R;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Magnifier;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p006c0.C0300b;
import p006c0.InterfaceC0315q;
import p007c1.C0326i;
import p027k.Q;
import p030l.AbstractC0390s;
import p030l.C0392u;
import p030l.InterfaceC0391t;
import p030l.s0;
import p055u0.C0618u;
import p066y.T;
import p066y.Z;

/* JADX INFO: loaded from: classes.dex */
public class F implements InterfaceC0196e, p020h1.h, InterfaceC0391t, s0, p038n1.e, p066y.K {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f22h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f23i;

    /* JADX WARN: Code duplicated, block: B:153:0x0280  */
    /* JADX WARN: Code duplicated, block: B:205:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:207:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:209:0x0401  */
    /* JADX WARN: Code duplicated, block: B:211:0x0408  */
    /* JADX WARN: Code duplicated, block: B:215:0x0415  */
    /* JADX WARN: Code duplicated, block: B:361:0x0429 A[ADDED_TO_REGION, EDGE_INSN: B:361:0x0429->B:219:0x0429 BREAK  A[LOOP:4: B:24:0x0053->B:363:0x0053], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x015b, code lost:
    
        r6 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList x(A.F r38, java.lang.String r39) {
        /*
            Method dump skipped, instruction units count: 1796
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: A.F.x(A.F, java.lang.String):java.util.ArrayList");
    }

    public void A(Object obj) {
        boolean zG;
        p021i.y yVar = (p021i.y) this.f23i;
        long[] jArr = yVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j2) < 128) {
                        int i5 = (i2 << 3) + i4;
                        Object obj2 = yVar.f4961b[i5];
                        Object obj3 = yVar.f4962c[i5];
                        if (obj3 instanceof p021i.B) {
                            F1.j.c(obj3, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScope$lambda$3>");
                            p021i.B b2 = (p021i.B) obj3;
                            b2.j(obj);
                            zG = b2.g();
                        } else {
                            zG = obj3 == obj;
                        }
                        if (zG) {
                            yVar.h(i5);
                        }
                    }
                    j2 >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    public void B(float f2, float f3, long j2) {
        InterfaceC0315q interfaceC0315qD = ((I0.n) this.f23i).d();
        interfaceC0315qD.q(p003b0.c.d(j2), p003b0.c.e(j2));
        interfaceC0315qD.j(f2, f3);
        interfaceC0315qD.q(-p003b0.c.d(j2), -p003b0.c.e(j2));
    }

    public void C() {
        View viewFindViewById;
        View view = (View) this.f23i;
        if (view == null) {
            return;
        }
        if (view.isInEditMode() || view.onCheckIsTextEditor()) {
            view.requestFocus();
            viewFindViewById = view;
        } else {
            viewFindViewById = view.getRootView().findFocus();
        }
        if (viewFindViewById == null) {
            viewFindViewById = view.getRootView().findViewById(R.id.content);
        }
        if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
            return;
        }
        viewFindViewById.post(new F.t(viewFindViewById, 8));
    }

    public int D() {
        int iIntValue;
        List list = (List) this.f23i;
        if (!(list.size() > 0)) {
            C0114d.w("Set is empty");
            throw null;
        }
        int iIntValue2 = ((Number) list.get(0)).intValue();
        while ((!list.isEmpty()) && ((Number) list.get(0)).intValue() == iIntValue2) {
            list.set(0, p053t1.l.p0(list));
            list.remove(list.size() - 1);
            int size = list.size();
            int size2 = list.size() >>> 1;
            int i2 = 0;
            while (i2 < size2) {
                int iIntValue3 = ((Number) list.get(i2)).intValue();
                int i3 = (i2 + 1) * 2;
                int i4 = i3 - 1;
                int iIntValue4 = ((Number) list.get(i4)).intValue();
                if (i3 < size && (iIntValue = ((Number) list.get(i3)).intValue()) > iIntValue4) {
                    if (iIntValue <= iIntValue3) {
                        break;
                    }
                    list.set(i2, Integer.valueOf(iIntValue));
                    list.set(i3, Integer.valueOf(iIntValue3));
                    i2 = i3;
                } else {
                    if (iIntValue4 <= iIntValue3) {
                        break;
                    }
                    list.set(i2, Integer.valueOf(iIntValue4));
                    list.set(i4, Integer.valueOf(iIntValue3));
                    i2 = i4;
                }
            }
        }
        return iIntValue2;
    }

    public void E(float f2, float f3) {
        ((I0.n) this.f23i).d().q(f2, f3);
    }

    public void F(long j2, long j3, float f2) {
        boolean zIsNaN = Float.isNaN(f2);
        Magnifier magnifier = (Magnifier) this.f23i;
        if (!zIsNaN) {
            magnifier.setZoom(f2);
        }
        if (S1.b.H(j3)) {
            magnifier.show(p003b0.c.d(j2), p003b0.c.e(j2), p003b0.c.d(j3), p003b0.c.e(j3));
        } else {
            magnifier.show(p003b0.c.d(j2), p003b0.c.e(j2));
        }
    }

    public void G(I0.z zVar, long j2, boolean z2, C.r rVar) {
        ((Y) this.f23i).r(C0.J.b(Y.c((Y) this.f23i, zVar, j2, z2, false, rVar, false)) ? p066y.H.f7525j : p066y.H.f7524i);
    }

    @Override // p030l.s0, p030l.q0
    public boolean a() {
        ((p001a1.b) this.f23i).getClass();
        return false;
    }

    @Override // p030l.q0
    public long b(AbstractC0390s abstractC0390s, AbstractC0390s abstractC0390s2, AbstractC0390s abstractC0390s3) {
        return ((p001a1.b) this.f23i).b(abstractC0390s, abstractC0390s2, abstractC0390s3);
    }

    @Override // p030l.q0
    public AbstractC0390s d(AbstractC0390s abstractC0390s, AbstractC0390s abstractC0390s2, AbstractC0390s abstractC0390s3) {
        return ((p001a1.b) this.f23i).d(abstractC0390s, abstractC0390s2, abstractC0390s3);
    }

    @Override // p038n1.e
    public void f(int i2, Serializable serializable) {
        String str;
        switch (i2) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i2 == 6 || i2 == 7 || i2 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f23i).setResultCode(i2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // P1.InterfaceC0196e
    public Object g(InterfaceC0197f interfaceC0197f, p062w1.d dVar) throws Throwable {
        C0192a c0192a;
        Q1.t tVar;
        if (dVar instanceof C0192a) {
            c0192a = (C0192a) dVar;
            int i2 = c0192a.f2466n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0192a.f2466n = i2 - Integer.MIN_VALUE;
            } else {
                c0192a = new C0192a(this, dVar);
            }
        } else {
            c0192a = new C0192a(this, dVar);
        }
        Object obj = c0192a.f2464l;
        p065x1.a aVar = p065x1.a.f7495h;
        int i3 = c0192a.f2466n;
        p050s1.m mVar = p050s1.m.a;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tVar = c0192a.f2463k;
            try {
                S0.h.R(obj);
                tVar.p();
                return mVar;
            } catch (Throwable th) {
                th = th;
                tVar.p();
                throw th;
            }
        }
        S0.h.R(obj);
        p062w1.i iVar = c0192a.f7855i;
        F1.j.b(iVar);
        Q1.t tVar2 = new Q1.t(interfaceC0197f, iVar);
        try {
            c0192a.f2463k = tVar2;
            c0192a.f2466n = 1;
            try {
                Object objI = ((E1.e) this.f23i).i(tVar2, c0192a);
                if (objI != aVar) {
                    objI = mVar;
                }
                if (objI == aVar) {
                    return aVar;
                }
                tVar = tVar2;
                tVar.p();
                return mVar;
            } catch (Throwable th2) {
                th = th2;
                tVar = tVar2;
                tVar.p();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // p030l.InterfaceC0391t
    public p030l.D get(int i2) {
        switch (this.f22h) {
            case 21:
                return (p030l.E) this.f23i;
            default:
                return (p030l.D) this.f23i;
        }
    }

    @Override // p030l.q0
    public AbstractC0390s h(long j2, AbstractC0390s abstractC0390s, AbstractC0390s abstractC0390s2, AbstractC0390s abstractC0390s3) {
        return ((p001a1.b) this.f23i).h(j2, abstractC0390s, abstractC0390s2, abstractC0390s3);
    }

    @Override // p030l.q0
    public AbstractC0390s i(long j2, AbstractC0390s abstractC0390s, AbstractC0390s abstractC0390s2, AbstractC0390s abstractC0390s3) {
        return ((p001a1.b) this.f23i).i(j2, abstractC0390s, abstractC0390s2, abstractC0390s3);
    }

    @Override // p038n1.e
    public void j() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // p020h1.h
    public void m(final S1.b bVar) {
        final ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new p020h1.a("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new Runnable() { // from class: h1.k
            @Override // java.lang.Runnable
            public final void run() {
                F f2 = this.f4851h;
                b bVar2 = bVar;
                ThreadPoolExecutor threadPoolExecutor2 = threadPoolExecutor;
                f2.getClass();
                try {
                    s sVarU = a.u((Context) f2.f23i);
                    if (sVarU == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    r rVar = (r) sVarU.a;
                    synchronized (rVar.f4868k) {
                        rVar.f4870m = threadPoolExecutor2;
                    }
                    sVarU.a.m(new l(bVar2, threadPoolExecutor2));
                } catch (Throwable th) {
                    bVar2.N(th);
                    threadPoolExecutor2.shutdown();
                }
            }
        });
    }

    @Override // p066y.K
    public int n(KeyEvent keyEvent) {
        int i2 = 0;
        if (keyEvent.isShiftPressed() && keyEvent.isCtrlPressed()) {
            long jP = S1.b.p(keyEvent.getKeyCode());
            if (p031l0.a.a(jP, Z.f7596i)) {
                i2 = 35;
            } else if (p031l0.a.a(jP, Z.f7597j)) {
                i2 = 36;
            } else if (p031l0.a.a(jP, Z.f7598k)) {
                i2 = 38;
            } else if (p031l0.a.a(jP, Z.f7599l)) {
                i2 = 37;
            }
        } else if (keyEvent.isCtrlPressed()) {
            long jP2 = S1.b.p(keyEvent.getKeyCode());
            if (p031l0.a.a(jP2, Z.f7596i)) {
                i2 = 4;
            } else if (p031l0.a.a(jP2, Z.f7597j)) {
                i2 = 3;
            } else if (p031l0.a.a(jP2, Z.f7598k)) {
                i2 = 6;
            } else if (p031l0.a.a(jP2, Z.f7599l)) {
                i2 = 5;
            } else if (p031l0.a.a(jP2, Z.f7590c)) {
                i2 = 20;
            } else if (p031l0.a.a(jP2, Z.f7606t)) {
                i2 = 23;
            } else if (p031l0.a.a(jP2, Z.f7605s)) {
                i2 = 22;
            } else if (p031l0.a.a(jP2, Z.f7595h)) {
                i2 = 43;
            }
        } else if (keyEvent.isShiftPressed()) {
            long jP3 = S1.b.p(keyEvent.getKeyCode());
            if (p031l0.a.a(jP3, Z.f7602o)) {
                i2 = 41;
            } else if (p031l0.a.a(jP3, Z.p)) {
                i2 = 42;
            }
        } else if (keyEvent.isAltPressed()) {
            long jP4 = S1.b.p(keyEvent.getKeyCode());
            if (p031l0.a.a(jP4, Z.f7605s)) {
                i2 = 24;
            } else if (p031l0.a.a(jP4, Z.f7606t)) {
                i2 = 25;
            }
        }
        return i2 == 0 ? ((p066y.K) this.f23i).n(keyEvent) : i2;
    }

    public void p(int i2) {
        List list = (List) this.f23i;
        if ((!list.isEmpty()) && (((Number) list.get(0)).intValue() == i2 || ((Number) list.get(list.size() - 1)).intValue() == i2)) {
            return;
        }
        int size = list.size();
        list.add(Integer.valueOf(i2));
        while (size > 0) {
            int i3 = ((size + 1) >>> 1) - 1;
            int iIntValue = ((Number) list.get(i3)).intValue();
            if (i2 <= iIntValue) {
                break;
            }
            list.set(size, Integer.valueOf(iIntValue));
            size = i3;
        }
        list.set(size, Integer.valueOf(i2));
    }

    public void q(Object obj, Object obj2) {
        p021i.y yVar = (p021i.y) this.f23i;
        int iD = yVar.d(obj);
        boolean z2 = iD < 0;
        Object obj3 = z2 ? null : yVar.f4962c[iD];
        if (obj3 != null) {
            if (obj3 instanceof p021i.B) {
                ((p021i.B) obj3).a(obj2);
            } else if (obj3 != obj2) {
                p021i.B b2 = new p021i.B();
                b2.a(obj3);
                b2.a(obj2);
                obj2 = b2;
            }
            obj2 = obj3;
        }
        if (!z2) {
            yVar.f4962c[iD] = obj2;
            return;
        }
        int i2 = ~iD;
        yVar.f4961b[i2] = obj;
        yVar.f4962c[i2] = obj2;
    }

    public W0 r() {
        p020h1.i iVarA = p020h1.i.a();
        if (iVarA.b() == 1) {
            return new K0.l(true);
        }
        C0135n0 c0135n0M = C0114d.M(Boolean.FALSE, J.Z.f1892m);
        K0.h hVar = new K0.h(c0135n0M, this);
        iVarA.a.writeLock().lock();
        try {
            if (iVarA.f4842c == 1 || iVarA.f4842c == 2) {
                iVarA.f4843d.post(new p020h1.g(Arrays.asList(hVar), iVarA.f4842c, null));
            } else {
                iVarA.f4841b.add(hVar);
            }
            return c0135n0M;
        } finally {
            iVarA.a.writeLock().unlock();
        }
    }

    public void s() {
        View view = (View) this.f23i;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public void t(float f2, float f3, float f4, float f5) {
        I0.n nVar = (I0.n) this.f23i;
        InterfaceC0315q interfaceC0315qD = nVar.d();
        long jY = S1.b.y(p003b0.f.d(nVar.h()) - (f4 + f2), p003b0.f.b(nVar.h()) - (f5 + f3));
        if (p003b0.f.d(jY) < 0.0f || p003b0.f.b(jY) < 0.0f) {
            throw new IllegalArgumentException("Width and height must be greater than or equal to zero");
        }
        nVar.p(jY);
        interfaceC0315qD.q(f2, f3);
    }

    public boolean u(long j2, C.r rVar) {
        T t2;
        Y y2 = (Y) this.f23i;
        if (!y2.j() || y2.l().a.a.length() == 0 || (t2 = y2.f327d) == null || t2.d() == null) {
            return false;
        }
        G(y2.l(), j2, false, rVar);
        return true;
    }

    public void v() {
    }

    public boolean w(long j2, C.r rVar) {
        T t2;
        Y y2 = (Y) this.f23i;
        if (!y2.j() || y2.l().a.a.length() == 0 || (t2 = y2.f327d) == null || t2.d() == null) {
            return false;
        }
        p000a0.p pVar = y2.f333j;
        if (pVar != null) {
            pVar.a(p000a0.i.f3947m);
        }
        y2.f336m = j2;
        y2.f340r = -1;
        y2.h(true);
        G(y2.l(), y2.f336m, true, rVar);
        return true;
    }

    public C.T y(z zVar, p037n0.x xVar) {
        Object obj;
        boolean z2;
        long j2;
        long j3;
        int i2;
        List list = (List) zVar.f88i;
        p021i.m mVar = new p021i.m(list.size());
        int size = list.size();
        int i3 = 0;
        while (i3 < size) {
            p037n0.u uVar = (p037n0.u) list.get(i3);
            long j4 = uVar.a;
            p021i.m mVar2 = (p021i.m) this.f23i;
            int iB = p024j.a.b(mVar2.f4916i, mVar2.f4918k, j4);
            Object obj2 = p021i.n.a;
            if (iB < 0 || (obj = mVar2.f4917j[iB]) == obj2) {
                obj = null;
            }
            p037n0.t tVar = (p037n0.t) obj;
            if (tVar == null) {
                j2 = uVar.f5730b;
                j3 = uVar.f5732d;
                z2 = false;
            } else {
                long jF = ((C0618u) xVar).F(tVar.f5728b);
                long j5 = tVar.a;
                z2 = tVar.f5729c;
                j2 = j5;
                j3 = jF;
            }
            long j6 = uVar.f5739k;
            ArrayList arrayList = (ArrayList) uVar.f5737i;
            long j7 = uVar.a;
            mVar.b(j7, new p037n0.s(j7, uVar.f5730b, uVar.f5732d, uVar.f5733e, uVar.f5734f, j2, j3, z2, uVar.f5735g, arrayList, uVar.f5738j, j6));
            long j8 = uVar.a;
            boolean z3 = uVar.f5733e;
            if (z3) {
                i2 = i3;
                mVar2.b(j8, new p037n0.t(uVar.f5730b, uVar.f5731c, z3));
            } else {
                i2 = i3;
                int iB2 = p024j.a.b(mVar2.f4916i, mVar2.f4918k, j8);
                if (iB2 >= 0) {
                    Object[] objArr = mVar2.f4917j;
                    if (objArr[iB2] != obj2) {
                        objArr[iB2] = obj2;
                        mVar2.f4915h = true;
                    }
                }
            }
            i3 = i2 + 1;
        }
        return new C.T(mVar, zVar);
    }

    public boolean z(Object obj, Object obj2) {
        p021i.y yVar = (p021i.y) this.f23i;
        Object objE = yVar.e(obj);
        if (objE == null) {
            return false;
        }
        if (!(objE instanceof p021i.B)) {
            if (!objE.equals(obj2)) {
                return false;
            }
            yVar.g(obj);
            return true;
        }
        p021i.B b2 = (p021i.B) objE;
        boolean zJ = b2.j(obj2);
        if (zJ && b2.g()) {
            yVar.g(obj);
        }
        return zJ;
    }

    public /* synthetic */ F(Object obj, int i2) {
        this.f22h = i2;
        this.f23i = obj;
    }

    public F(int i2) {
        boolean z2 = false;
        this.f22h = i2;
        switch (i2) {
            case 4:
                this.f23i = new ArrayList();
                break;
            case 7:
                this.f23i = new SparseArray(10);
                break;
            case 8:
                long[] jArr = p021i.E.a;
                this.f23i = new p021i.y();
                break;
            case 11:
                this.f23i = new LinkedHashMap();
                break;
            case 12:
                this.f23i = new C0300b();
                break;
            case 13:
                this.f23i = new CopyOnWriteArrayList();
                new HashMap();
                break;
            case 25:
                this.f23i = new p021i.m(10);
                break;
            default:
                this.f23i = new H0.a(2, z2);
                break;
        }
    }

    public F(O0.b bVar) {
        this.f22h = 19;
        this.f23i = new p027k.L(Q.a, bVar);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0029 A[PHI: r11
  0x0029: PHI (r11v1 int) = (r11v0 int), (r11v6 int), (r11v7 int) binds: [B:5:0x001a, B:10:0x0023, B:12:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0032  */
    public F(int[] iArr, float[] fArr, float[][] fArr2) {
        this.f22h = 20;
        int length = fArr.length - 1;
        C0392u[][] c0392uArr = new C0392u[length][];
        int i2 = 1;
        int i3 = 1;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            int i6 = 3;
            if (i5 == 0) {
                i3 = i6;
            } else if (i5 == 1) {
                i2 = 1;
                i3 = i2;
            } else {
                if (i5 != 2) {
                    if (i5 != 3) {
                        i6 = 4;
                        if (i5 != 4) {
                            i6 = 5;
                            if (i5 == 5) {
                                i3 = i6;
                            }
                        } else {
                            i3 = i6;
                        }
                    } else {
                        if (i2 != 1) {
                            i2 = 1;
                        }
                        i3 = i2;
                    }
                }
                i2 = 2;
                i3 = i2;
            }
            float[] fArr3 = fArr2[i4];
            int length2 = (fArr3.length % 2) + (fArr3.length / 2);
            C0392u[] c0392uArr2 = new C0392u[length2];
            int i7 = 0;
            while (i7 < length2) {
                int i8 = i7 * 2;
                float f2 = fArr[i4];
                int i9 = i4 + 1;
                float f3 = fArr[i9];
                float[] fArr4 = fArr2[i4];
                float f4 = fArr4[i8];
                int i10 = i8 + 1;
                float f5 = fArr4[i10];
                float[] fArr5 = fArr2[i9];
                int i11 = i7;
                c0392uArr2[i11] = new C0392u(i3, f2, f3, f4, f5, fArr5[i8], fArr5[i10]);
                i7 = i11 + 1;
            }
            c0392uArr[i4] = c0392uArr2;
        }
        this.f23i = c0392uArr;
    }

    public F(View view) {
        this.f22h = 15;
        if (Build.VERSION.SDK_INT >= 30) {
            C0326i c0326i = new C0326i(view, 14);
            c0326i.f4485j = view;
            this.f23i = c0326i;
            return;
        }
        this.f23i = new F(view, 14);
    }

    public F(Context context) {
        this.f22h = 18;
        this.f23i = context.getApplicationContext();
    }

    public F(float f2, float f3, AbstractC0390s abstractC0390s) {
        InterfaceC0391t f4;
        this.f22h = 23;
        if (abstractC0390s != null) {
            f4 = new V0(f2, f3, abstractC0390s);
        } else {
            f4 = new F(f2, f3);
        }
        this.f23i = new p001a1.b(f4);
    }

    public F(float f2, float f3) {
        this.f22h = 21;
        this.f23i = new p030l.E(f2, f3, 0.01f);
    }
}
