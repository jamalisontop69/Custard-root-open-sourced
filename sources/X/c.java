package X;

import A0.f;
import A0.h;
import A0.m;
import A0.p;
import C0.C0043g;
import C0.G;
import C0.H;
import F.t;
import O1.j;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.lifecycle.InterfaceC0279e;
import androidx.lifecycle.InterfaceC0293t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p000a0.e;
import p021i.C0352g;
import p021i.q;
import p021i.r;
import p052t0.AbstractC0534f;
import p052t0.D;
import p052t0.Z;
import p055u0.C0618u;
import p055u0.G0;
import p055u0.M;
import p064x0.d;
import p064x0.i;

/* JADX INFO: loaded from: classes.dex */
public final class c implements InterfaceC0279e, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0618u f3261h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final E1.a f3262i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d f3263j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q f3264k = new q();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final r f3265l = new r();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f3266m = 100;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3267n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3268o = true;
    public final C0352g p = new C0352g();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final O1.c f3269q = j.a(1, 6, null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Handler f3270r = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public q f3271s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f3272t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final q f3273u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public G0 f3274v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f3275w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final t f3276x;

    public c(C0618u c0618u, e eVar) {
        this.f3261h = c0618u;
        this.f3262i = eVar;
        q qVar = p021i.j.a;
        F1.j.c(qVar, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f3271s = qVar;
        this.f3273u = new q();
        m mVarA = c0618u.getSemanticsOwner().a();
        F1.j.c(qVar, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f3274v = new G0(mVarA, qVar);
        this.f3276x = new t(this, 3);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0060 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0069 A[Catch: all -> 0x0076, TryCatch #1 {all -> 0x0076, blocks: (B:24:0x0054, B:27:0x0061, B:29:0x0069, B:31:0x0072, B:34:0x007a, B:36:0x007e, B:37:0x0087, B:23:0x004a), top: B:45:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 A[Catch: all -> 0x0076, TryCatch #1 {all -> 0x0076, blocks: (B:24:0x0054, B:27:0x0061, B:29:0x0069, B:31:0x0072, B:34:0x007a, B:36:0x007e, B:37:0x0087, B:23:0x004a), top: B:45:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:36:0x007e A[Catch: all -> 0x0076, TryCatch #1 {all -> 0x0076, blocks: (B:24:0x0054, B:27:0x0061, B:29:0x0069, B:31:0x0072, B:34:0x007a, B:36:0x007e, B:37:0x0087, B:23:0x004a), top: B:45:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0098 -> B:24:0x0054). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(p062w1.d r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof X.b
            if (r0 == 0) goto L13
            r0 = r9
            X.b r0 = (X.b) r0
            int r1 = r0.f3260o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f3260o = r1
            goto L18
        L13:
            X.b r0 = new X.b
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f3258m
            x1.a r1 = p065x1.a.f7495h
            int r2 = r0.f3260o
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L47
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            O1.b r8 = r0.f3257l
            X.c r2 = r0.f3256k
            S0.h.R(r9)     // Catch: java.lang.Throwable -> L31
            r7 = r2
            r2 = r8
            r8 = r7
            goto L54
        L31:
            r8 = move-exception
            goto La3
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3c:
            O1.b r8 = r0.f3257l
            X.c r2 = r0.f3256k
            S0.h.R(r9)     // Catch: java.lang.Throwable -> L31
            r7 = r2
            r2 = r8
            r8 = r7
            goto L61
        L47:
            S0.h.R(r9)
            O1.c r9 = r8.f3269q     // Catch: java.lang.Throwable -> L76
            r9.getClass()     // Catch: java.lang.Throwable -> L76
            O1.b r2 = new O1.b     // Catch: java.lang.Throwable -> L76
            r2.<init>(r9)     // Catch: java.lang.Throwable -> L76
        L54:
            r0.f3256k = r8     // Catch: java.lang.Throwable -> L76
            r0.f3257l = r2     // Catch: java.lang.Throwable -> L76
            r0.f3260o = r4     // Catch: java.lang.Throwable -> L76
            java.lang.Object r9 = r2.b(r0)     // Catch: java.lang.Throwable -> L76
            if (r9 != r1) goto L61
            return r1
        L61:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L76
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L76
            if (r9 == 0) goto L9b
            r2.c()     // Catch: java.lang.Throwable -> L76
            boolean r9 = r8.g()     // Catch: java.lang.Throwable -> L76
            if (r9 == 0) goto L7a
            r8.h()     // Catch: java.lang.Throwable -> L76
            goto L7a
        L76:
            r9 = move-exception
            r2 = r8
            r8 = r9
            goto La3
        L7a:
            boolean r9 = r8.f3275w     // Catch: java.lang.Throwable -> L76
            if (r9 != 0) goto L87
            r8.f3275w = r4     // Catch: java.lang.Throwable -> L76
            android.os.Handler r9 = r8.f3270r     // Catch: java.lang.Throwable -> L76
            F.t r5 = r8.f3276x     // Catch: java.lang.Throwable -> L76
            r9.post(r5)     // Catch: java.lang.Throwable -> L76
        L87:
            i.g r9 = r8.p     // Catch: java.lang.Throwable -> L76
            r9.clear()     // Catch: java.lang.Throwable -> L76
            long r5 = r8.f3266m     // Catch: java.lang.Throwable -> L76
            r0.f3256k = r8     // Catch: java.lang.Throwable -> L76
            r0.f3257l = r2     // Catch: java.lang.Throwable -> L76
            r0.f3260o = r3     // Catch: java.lang.Throwable -> L76
            java.lang.Object r9 = M1.A.e(r5, r0)     // Catch: java.lang.Throwable -> L76
            if (r9 != r1) goto L54
            return r1
        L9b:
            i.g r8 = r8.p
            r8.clear()
            s1.m r8 = p050s1.m.a
            return r8
        La3:
            i.g r9 = r2.p
            r9.clear()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.c.a(w1.d):java.lang.Object");
    }

    @Override // androidx.lifecycle.InterfaceC0279e
    public final void c(InterfaceC0293t interfaceC0293t) {
        l(this.f3261h.getSemanticsOwner().a());
        h();
        this.f3263j = null;
    }

    @Override // androidx.lifecycle.InterfaceC0279e
    public final void d(InterfaceC0293t interfaceC0293t) {
        this.f3263j = (d) this.f3262i.b();
        k(this.f3261h.getSemanticsOwner().a());
        h();
    }

    public final q e() {
        if (this.f3268o) {
            this.f3268o = false;
            this.f3271s = M.n(this.f3261h.getSemanticsOwner());
            this.f3272t = System.currentTimeMillis();
        }
        return this.f3271s;
    }

    public final boolean g() {
        return this.f3263j != null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0066 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0068 A[LOOP:0: B:10:0x002a->B:20:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x0072 A[EDGE_INSN: B:68:0x0072->B:22:0x0072 BREAK  A[LOOP:0: B:10:0x002a->B:20:0x0068], SYNTHETIC] */
    public final void h() {
        String str;
        String str2;
        String str3;
        d dVar = this.f3263j;
        if (dVar == null) {
            return;
        }
        q qVar = this.f3264k;
        int i2 = qVar.f4930e;
        String str4 = "TREAT_AS_VIEW_TREE_APPEARED";
        String str5 = "TREAT_AS_VIEW_TREE_APPEARING";
        char c2 = 7;
        int i3 = 0;
        View view = dVar.f7494b;
        ContentCaptureSession contentCaptureSession = dVar.a;
        if (i2 != 0) {
            ArrayList arrayList = new ArrayList();
            Object[] objArr = qVar.f4928c;
            long[] jArr = qVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j2 = jArr[i4];
                    str = str4;
                    str3 = str5;
                    if ((((~j2) << c2) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i4 != length) {
                            break;
                            break;
                        }
                        i4++;
                        str4 = str;
                        str5 = str3;
                        c2 = 7;
                    } else {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        for (int i6 = 0; i6 < i5; i6++) {
                            if ((j2 & 255) < 128) {
                                arrayList.add((i) objArr[(i4 << 3) + i6]);
                            }
                            j2 >>= 8;
                        }
                        if (i5 != 8) {
                            break;
                        }
                        if (i4 != length) {
                            break;
                        }
                        i4++;
                        str4 = str;
                        str5 = str3;
                        c2 = 7;
                    }
                }
            } else {
                str = "TREAT_AS_VIEW_TREE_APPEARED";
                str3 = "TREAT_AS_VIEW_TREE_APPEARING";
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                arrayList2.add(((i) arrayList.get(i7)).a);
            }
            if (Build.VERSION.SDK_INT >= 34) {
                p064x0.c.a(contentCaptureSession, arrayList2);
                str2 = str3;
            } else {
                ViewStructure viewStructureB = p064x0.b.b(contentCaptureSession, view);
                str2 = str3;
                p064x0.a.a(viewStructureB).putBoolean(str2, true);
                p064x0.b.d(contentCaptureSession, viewStructureB);
                for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                    p064x0.b.d(contentCaptureSession, (ViewStructure) arrayList2.get(i8));
                }
                ViewStructure viewStructureB2 = p064x0.b.b(contentCaptureSession, view);
                p064x0.a.a(viewStructureB2).putBoolean(str, true);
                p064x0.b.d(contentCaptureSession, viewStructureB2);
            }
            qVar.a();
        } else {
            str = "TREAT_AS_VIEW_TREE_APPEARED";
            str2 = "TREAT_AS_VIEW_TREE_APPEARING";
        }
        r rVar = this.f3265l;
        if (rVar.f4934d != 0) {
            ArrayList arrayList3 = new ArrayList();
            int[] iArr = rVar.f4932b;
            long[] jArr2 = rVar.a;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i9 = 0;
                while (true) {
                    long j3 = jArr2[i9];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i10 = 8 - ((~(i9 - length2)) >>> 31);
                        for (int i11 = 0; i11 < i10; i11++) {
                            if ((j3 & 255) < 128) {
                                arrayList3.add(Integer.valueOf(iArr[(i9 << 3) + i11]));
                            }
                            j3 >>= 8;
                        }
                        if (i10 != 8) {
                            break;
                        }
                    }
                    if (i9 == length2) {
                        break;
                    } else {
                        i9++;
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int size2 = arrayList3.size();
            for (int i12 = 0; i12 < size2; i12++) {
                arrayList4.add(Long.valueOf(((Number) arrayList3.get(i12)).intValue()));
            }
            long[] jArr3 = new long[arrayList4.size()];
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                jArr3[i3] = ((Number) it.next()).longValue();
                i3++;
            }
            if (Build.VERSION.SDK_INT >= 34) {
                p064x0.b.f(contentCaptureSession, p064x0.e.a(view), jArr3);
            } else {
                ViewStructure viewStructureB3 = p064x0.b.b(contentCaptureSession, view);
                p064x0.a.a(viewStructureB3).putBoolean(str2, true);
                p064x0.b.d(contentCaptureSession, viewStructureB3);
                p064x0.b.f(contentCaptureSession, p064x0.e.a(view), jArr3);
                ViewStructure viewStructureB4 = p064x0.b.b(contentCaptureSession, view);
                p064x0.a.a(viewStructureB4).putBoolean(str, true);
                p064x0.b.d(contentCaptureSession, viewStructureB4);
            }
            rVar.b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0091 A[LOOP:1: B:14:0x0044->B:29:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x0094 A[EDGE_INSN: B:48:0x0094->B:30:0x0094 BREAK  A[LOOP:1: B:14:0x0044->B:29:0x0091], SYNTHETIC] */
    public final void i(m mVar, G0 g2) {
        List listH = m.h(mVar, true, 4);
        int size = listH.size();
        for (int i2 = 0; i2 < size; i2++) {
            m mVar2 = (m) listH.get(i2);
            if (e().b(mVar2.f136g) && !g2.f7121b.c(mVar2.f136g)) {
                k(mVar2);
            }
        }
        q qVar = this.f3273u;
        int[] iArr = qVar.f4927b;
        long[] jArr = qVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j2 = jArr[i3];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j2) < 128) {
                            int i6 = iArr[(i3 << 3) + i5];
                            if (!e().b(i6)) {
                                q qVar2 = this.f3264k;
                                if (qVar2.c(i6)) {
                                    qVar2.h(i6);
                                } else {
                                    this.f3265l.a(i6);
                                }
                            }
                        }
                        j2 >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        List listH2 = m.h(mVar, true, 4);
        int size2 = listH2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            m mVar3 = (m) listH2.get(i7);
            if (e().b(mVar3.f136g)) {
                int i8 = mVar3.f136g;
                if (qVar.b(i8)) {
                    Object objF = qVar.f(i8);
                    if (objF == null) {
                        S1.b.Z("node not present in pruned tree before this change");
                        throw null;
                    }
                    i(mVar3, (G0) objF);
                } else {
                    continue;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a5 A[LOOP:1: B:18:0x0058->B:36:0x00a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a0 A[EDGE_INSN: B:53:0x00a0->B:34:0x00a0 BREAK  A[LOOP:1: B:18:0x0058->B:36:0x00a5], SYNTHETIC] */
    public final void j(m mVar, G0 g2) {
        r rVar = new r();
        List listH = m.h(mVar, true, 4);
        int size = listH.size();
        int i2 = 0;
        while (true) {
            O1.c cVar = this.f3269q;
            p050s1.m mVar2 = p050s1.m.a;
            C0352g c0352g = this.p;
            D d2 = mVar.f132c;
            if (i2 >= size) {
                r rVar2 = g2.f7121b;
                int[] iArr = rVar2.f4932b;
                long[] jArr = rVar2.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            int i4 = 8;
                            int i5 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i6 = 0; i6 < i5; i6++) {
                                if ((j2 & 255) < 128) {
                                    if (!rVar.c(iArr[(i3 << 3) + i6])) {
                                        if (c0352g.add(d2)) {
                                            cVar.y(mVar2);
                                            return;
                                        }
                                        return;
                                    }
                                    i4 = 8;
                                }
                                j2 >>= i4;
                            }
                            if (i5 != i4) {
                                break;
                            } else if (i3 != length) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                List listH2 = m.h(mVar, true, 4);
                int size2 = listH2.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    m mVar3 = (m) listH2.get(i7);
                    if (e().b(mVar3.f136g)) {
                        Object objF = this.f3273u.f(mVar3.f136g);
                        if (objF == null) {
                            S1.b.Z("node not present in pruned tree before this change");
                            throw null;
                        }
                        j(mVar3, (G0) objF);
                    }
                }
                return;
            }
            m mVar4 = (m) listH.get(i2);
            if (e().b(mVar4.f136g)) {
                r rVar3 = g2.f7121b;
                int i8 = mVar4.f136g;
                if (!rVar3.c(i8)) {
                    if (c0352g.add(d2)) {
                        cVar.y(mVar2);
                        return;
                    }
                    return;
                }
                rVar.a(i8);
            }
            i2++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0093 A[PHI: r8
  0x0093: PHI (r8v6 android.view.autofill.AutofillId) = (r8v5 android.view.autofill.AutofillId), (r8v51 android.view.autofill.AutofillId) binds: [B:33:0x0080, B:35:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:63:0x0102  */
    /* JADX WARN: Code duplicated, block: B:66:0x0107  */
    /* JADX WARN: Code duplicated, block: B:69:0x0116  */
    /* JADX WARN: Code duplicated, block: B:77:0x012c  */
    /* JADX WARN: Code duplicated, block: B:85:0x015e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0161  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void k(m mVar) {
        E1.c cVar;
        int iNumberOfTrailingZeros;
        ViewStructure viewStructureC;
        i iVar;
        A0.t tVar;
        A0.i iVar2;
        Bundle bundleA;
        Object obj;
        String str;
        Object obj2;
        List list;
        Object obj3;
        C0043g c0043g;
        Object obj4;
        List list2;
        Object obj5;
        f fVar;
        H hP;
        m mVarJ;
        p003b0.d dVarD;
        Z zC;
        Z z2;
        String strY;
        E1.c cVar2;
        if (g()) {
            A0.i iVar3 = mVar.f133d;
            Boolean bool = (Boolean) H1.a.y(iVar3, p.f175w);
            int i2 = this.f3267n;
            int i3 = 1;
            i iVar4 = null;
            iVar4 = null;
            iVar4 = null;
            LinkedHashMap linkedHashMap = iVar3.f125h;
            if (i2 == 1 && F1.j.a(bool, Boolean.TRUE)) {
                Object obj6 = linkedHashMap.get(h.f110k);
                if (obj6 == null) {
                    obj6 = null;
                }
                A0.a aVar = (A0.a) obj6;
                if (aVar != null && (cVar2 = (E1.c) aVar.f90b) != null) {
                }
            } else if (this.f3267n == 2 && F1.j.a(bool, Boolean.FALSE)) {
                Object obj7 = linkedHashMap.get(h.f110k);
                if (obj7 == null) {
                    obj7 = null;
                }
                A0.a aVar2 = (A0.a) obj7;
                if (aVar2 != null && (cVar = (E1.c) aVar2.f90b) != null) {
                }
            }
            d dVar = this.f3263j;
            int i4 = mVar.f136g;
            if (dVar != null) {
                AutofillId autofillIdA = p064x0.e.a(this.f3261h);
                m mVarJ2 = mVar.j();
                ContentCaptureSession contentCaptureSession = dVar.a;
                if (mVarJ2 != null) {
                    autofillIdA = p064x0.b.a(contentCaptureSession, p064x0.e.a(dVar.f7494b), mVarJ2.f136g);
                    if (autofillIdA != null) {
                        viewStructureC = p064x0.b.c(contentCaptureSession, autofillIdA, i4);
                        iVar = new i(viewStructureC);
                        tVar = p.f152C;
                        iVar2 = mVar.f133d;
                        if (!iVar2.f125h.containsKey(tVar)) {
                            bundleA = p064x0.h.a(viewStructureC);
                            if (bundleA != null) {
                                bundleA.putLong("android.view.contentcapture.EventTimestamp", this.f3272t);
                            }
                            A0.t tVar2 = p.f172t;
                            LinkedHashMap linkedHashMap2 = iVar2.f125h;
                            obj = linkedHashMap2.get(tVar2);
                            if (obj == null) {
                                obj = null;
                            }
                            str = (String) obj;
                            if (str != null) {
                                viewStructureC.setId(i4, null, null, str);
                            }
                            obj2 = linkedHashMap2.get(p.f173u);
                            if (obj2 == null) {
                                obj2 = null;
                            }
                            list = (List) obj2;
                            if (list != null) {
                                p064x0.h.b(viewStructureC, "android.widget.TextView");
                                p064x0.h.e(viewStructureC, p031l0.c.u(list, "\n"));
                            }
                            obj3 = linkedHashMap2.get(p.f176x);
                            if (obj3 == null) {
                                obj3 = null;
                            }
                            c0043g = (C0043g) obj3;
                            if (c0043g != null) {
                                p064x0.h.b(viewStructureC, "android.widget.EditText");
                                p064x0.h.e(viewStructureC, c0043g);
                            }
                            obj4 = linkedHashMap2.get(p.a);
                            if (obj4 == null) {
                                obj4 = null;
                            }
                            list2 = (List) obj4;
                            if (list2 != null) {
                                p064x0.h.c(viewStructureC, p031l0.c.u(list2, "\n"));
                            }
                            obj5 = linkedHashMap2.get(p.f171s);
                            if (obj5 == null) {
                                obj5 = null;
                            }
                            fVar = (f) obj5;
                            if (fVar != null && (strY = M.y(fVar.a)) != null) {
                                p064x0.h.b(viewStructureC, strY);
                            }
                            hP = M.p(iVar2);
                            if (hP != null) {
                                G g2 = hP.a;
                                float fC = O0.m.c(g2.f506b.a.f488b);
                                O0.b bVar = g2.f511g;
                                p064x0.h.f(viewStructureC, bVar.E() * bVar.g() * fC, 0, 0, 0);
                            }
                            mVarJ = mVar.j();
                            dVarD = p003b0.d.f4365e;
                            if (mVarJ != null && (zC = mVar.c()) != null) {
                                z2 = zC.Q0().f3055t ? zC : null;
                                if (z2 != null) {
                                    dVarD = AbstractC0534f.r(mVarJ.a, 8).d(z2, true);
                                }
                            }
                            p064x0.h.d(viewStructureC, (int) dVarD.a, (int) dVarD.f4366b, 0, 0, (int) dVarD.d(), (int) dVarD.c());
                            iVar4 = iVar;
                        }
                    }
                } else {
                    viewStructureC = p064x0.b.c(contentCaptureSession, autofillIdA, i4);
                    iVar = new i(viewStructureC);
                    tVar = p.f152C;
                    iVar2 = mVar.f133d;
                    if (!iVar2.f125h.containsKey(tVar)) {
                        bundleA = p064x0.h.a(viewStructureC);
                        if (bundleA != null) {
                            bundleA.putLong("android.view.contentcapture.EventTimestamp", this.f3272t);
                        }
                        A0.t tVar3 = p.f172t;
                        LinkedHashMap linkedHashMap3 = iVar2.f125h;
                        obj = linkedHashMap3.get(tVar3);
                        if (obj == null) {
                            obj = null;
                        }
                        str = (String) obj;
                        if (str != null) {
                            viewStructureC.setId(i4, null, null, str);
                        }
                        obj2 = linkedHashMap3.get(p.f173u);
                        if (obj2 == null) {
                            obj2 = null;
                        }
                        list = (List) obj2;
                        if (list != null) {
                            p064x0.h.b(viewStructureC, "android.widget.TextView");
                            p064x0.h.e(viewStructureC, p031l0.c.u(list, "\n"));
                        }
                        obj3 = linkedHashMap3.get(p.f176x);
                        if (obj3 == null) {
                            obj3 = null;
                        }
                        c0043g = (C0043g) obj3;
                        if (c0043g != null) {
                            p064x0.h.b(viewStructureC, "android.widget.EditText");
                            p064x0.h.e(viewStructureC, c0043g);
                        }
                        obj4 = linkedHashMap3.get(p.a);
                        if (obj4 == null) {
                            obj4 = null;
                        }
                        list2 = (List) obj4;
                        if (list2 != null) {
                            p064x0.h.c(viewStructureC, p031l0.c.u(list2, "\n"));
                        }
                        obj5 = linkedHashMap3.get(p.f171s);
                        if (obj5 == null) {
                            obj5 = null;
                        }
                        fVar = (f) obj5;
                        if (fVar != null) {
                            p064x0.h.b(viewStructureC, strY);
                        }
                        hP = M.p(iVar2);
                        if (hP != null) {
                            G g3 = hP.a;
                            float fC2 = O0.m.c(g3.f506b.a.f488b);
                            O0.b bVar2 = g3.f511g;
                            p064x0.h.f(viewStructureC, bVar2.E() * bVar2.g() * fC2, 0, 0, 0);
                        }
                        mVarJ = mVar.j();
                        dVarD = p003b0.d.f4365e;
                        if (mVarJ != null) {
                            if (zC.Q0().f3055t) {
                            }
                            if (z2 != null) {
                                dVarD = AbstractC0534f.r(mVarJ.a, 8).d(z2, true);
                            }
                        }
                        p064x0.h.d(viewStructureC, (int) dVarD.a, (int) dVarD.f4366b, 0, 0, (int) dVarD.d(), (int) dVarD.c());
                        iVar4 = iVar;
                    }
                }
            }
            if (iVar4 != null) {
                r rVar = this.f3265l;
                if (rVar.c(i4)) {
                    int iHashCode = Integer.hashCode(i4) * (-862048943);
                    int i5 = iHashCode ^ (iHashCode << 16);
                    int i6 = i5 & 127;
                    int i7 = rVar.f4933c;
                    int i8 = (i5 >>> 7) & i7;
                    int i9 = 0;
                    loop0: while (true) {
                        long[] jArr = rVar.a;
                        int i10 = i8 >> 3;
                        int i11 = (i8 & 7) << 3;
                        long j2 = (((-i11) >> 63) & (jArr[i10 + i3] << (64 - i11))) | (jArr[i10] >>> i11);
                        long j3 = (((long) i6) * 72340172838076673L) ^ j2;
                        for (long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                            iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i8) & i7;
                            if (rVar.f4932b[iNumberOfTrailingZeros] == i4) {
                                break loop0;
                            }
                        }
                        if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                            iNumberOfTrailingZeros = -1;
                            break;
                        } else {
                            i9 += 8;
                            i8 = (i8 + i9) & i7;
                            i3 = 1;
                        }
                    }
                    if (iNumberOfTrailingZeros >= 0) {
                        rVar.f(iNumberOfTrailingZeros);
                    }
                } else {
                    this.f3264k.i(i4, iVar4);
                }
            }
            List listH = m.h(mVar, true, 4);
            int size = listH.size();
            for (int i12 = 0; i12 < size; i12++) {
                k((m) listH.get(i12));
            }
        }
    }

    public final void l(m mVar) {
        if (g()) {
            int i2 = mVar.f136g;
            q qVar = this.f3264k;
            if (qVar.c(i2)) {
                qVar.h(i2);
            } else {
                this.f3265l.a(i2);
            }
            List listH = m.h(mVar, true, 4);
            int size = listH.size();
            for (int i3 = 0; i3 < size; i3++) {
                l((m) listH.get(i3));
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f3270r.removeCallbacks(this.f3276x);
        this.f3263j = null;
    }
}
