package F;

import C0.C0043g;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Trace;
import android.view.MotionEvent;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.EnumC0288n;
import java.io.File;
import java.nio.MappedByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p055u0.C0618u;
import p055u0.G0;
import p055u0.H0;
import t1ramisu.app.root.BootRootService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f742h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f743i;

    public /* synthetic */ t(Object obj, int i2) {
        this.f742h = i2;
        this.f743i = obj;
    }

    /* JADX WARN: Code duplicated, block: B:316:0x058a  */
    /* JADX WARN: Code duplicated, block: B:362:0x062a A[Catch: all -> 0x0635, TryCatch #13 {all -> 0x0635, blocks: (B:360:0x0624, B:362:0x062a, B:366:0x0639), top: B:484:0x0624 }] */
    /* JADX WARN: Code duplicated, block: B:369:0x0643 A[Catch: all -> 0x0649, TRY_LEAVE, TryCatch #23 {all -> 0x0649, blocks: (B:367:0x063d, B:369:0x0643), top: B:503:0x063d }] */
    /* JADX WARN: Code duplicated, block: B:374:0x064f  */
    /* JADX WARN: Code duplicated, block: B:377:0x0664  */
    /* JADX WARN: Code duplicated, block: B:378:0x0665 A[Catch: all -> 0x0673, TRY_LEAVE, TryCatch #12 {all -> 0x0673, blocks: (B:375:0x0660, B:378:0x0665), top: B:482:0x0660 }] */
    /* JADX WARN: Code duplicated, block: B:386:0x0681  */
    /* JADX WARN: Code duplicated, block: B:388:0x0687  */
    /* JADX WARN: Code duplicated, block: B:390:0x0691  */
    /* JADX WARN: Code duplicated, block: B:391:0x0694  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        Boolean boolValueOf;
        String str;
        String str2;
        boolean zB;
        String message;
        String strConcat;
        String str3;
        int i2;
        Context context;
        String strConcat2;
        String str4;
        String str5;
        int i3;
        p021i.q qVar;
        int[] iArr;
        long[] jArr;
        int i4;
        p021i.q qVar2;
        int[] iArr2;
        long[] jArr2;
        switch (this.f742h) {
            case 0:
                u.setRippleState$lambda$2((u) this.f743i);
                return;
            case 1:
                I0.C c2 = (I0.C) this.f743i;
                Boolean bool = null;
                c2.f1662n = null;
                L.d dVar = c2.f1661m;
                int i5 = dVar.f2163j;
                if (i5 > 0) {
                    Object[] objArr = dVar.f2161h;
                    Boolean bool2 = null;
                    boolValueOf = null;
                    int i6 = 0;
                    do {
                        I0.B b2 = (I0.B) objArr[i6];
                        int iOrdinal = b2.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal == 1) {
                                bool2 = Boolean.FALSE;
                            } else if ((iOrdinal == 2 || iOrdinal == 3) && !F1.j.a(bool2, Boolean.FALSE)) {
                                boolValueOf = Boolean.valueOf(b2 == I0.B.f1647j);
                            }
                            i6++;
                        } else {
                            bool2 = Boolean.TRUE;
                        }
                        boolValueOf = bool2;
                        i6++;
                    } while (i6 < i5);
                    bool = bool2;
                } else {
                    boolValueOf = null;
                }
                dVar.g();
                boolean zA = F1.j.a(bool, Boolean.TRUE);
                I0.n nVar = c2.f1650b;
                if (zA) {
                    ((InputMethodManager) ((p050s1.d) nVar.f1704b).getValue()).restartInput((View) nVar.a);
                }
                if (boolValueOf != null) {
                    if (boolValueOf.booleanValue()) {
                        ((A.F) ((A.F) nVar.f1705c).f23i).C();
                    } else {
                        ((A.F) ((A.F) nVar.f1705c).f23i).s();
                    }
                }
                if (F1.j.a(bool, Boolean.FALSE)) {
                    ((InputMethodManager) ((p050s1.d) nVar.f1704b).getValue()).restartInput((View) nVar.a);
                    return;
                }
                return;
            case 2:
                W1.o oVar = W1.o.f3236j;
                W1.o oVar2 = W1.o.f3237k;
                W1.o oVar3 = W1.o.f3235i;
                BootRootService bootRootService = (BootRootService) this.f743i;
                boolean z2 = BootRootService.f6927l;
                String strA = "";
                bootRootService.getClass();
                String str6 = "root on boot";
                String str7 = "OK";
                W1.r rVar = W1.r.f3242o;
                try {
                    rVar.a.setValue(oVar3);
                    try {
                        rVar.E(null);
                        str = "";
                        try {
                            rVar.w("EXEC", "boot root service started");
                            W1.b bVar = W1.b.a;
                            File fileA = W1.b.a(bootRootService);
                            if (fileA != null) {
                                str2 = "error: ";
                                if (fileA.isFile()) {
                                    try {
                                        if ((bootRootService.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0) && !bootRootService.g()) {
                                            bootRootService.c(true);
                                            Thread.sleep(2500L);
                                        }
                                        bVar.k(bootRootService, 60, "start-server");
                                        bootRootService.f("root on boot", "waiting for wireless adb");
                                        strA = bootRootService.a(new W1.d(rVar, 2));
                                        if (strA == null) {
                                            strA = str;
                                        }
                                        try {
                                            if (strA.length() == 0) {
                                                str4 = "wireless adb did not come up in 3 min";
                                                try {
                                                    if (strA.length() > 0) {
                                                        bootRootService.d(20, strA, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null");
                                                    }
                                                } catch (Throwable th) {
                                                    S0.h.t(th);
                                                }
                                                if (rVar.r() == oVar3) {
                                                    rVar.a.setValue(oVar2);
                                                    rVar.D("wireless adb did not come up in 3 min");
                                                }
                                                str5 = "boot root: wireless adb did not come up in 3 min";
                                            } else {
                                                rVar.w("INFO", "adb connected: " + ((Object) strA));
                                                String str8 = "root is live (uid 0)";
                                                String str9 = "root active";
                                                if (bootRootService.e(strA)) {
                                                    try {
                                                        if (strA.length() > 0) {
                                                            bootRootService.d(20, strA, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null");
                                                        }
                                                    } catch (Throwable th2) {
                                                        S0.h.t(th2);
                                                    }
                                                    rVar.a.setValue(oVar);
                                                    rVar.f3245d.setValue("uid=0 - full caps - SELinux re-enforced - root lives until reboot");
                                                    rVar.G();
                                                    int i7 = 1;
                                                    V1.y.a(true);
                                                    try {
                                                        Context context2 = S0.h.a;
                                                        if (context2 != null) {
                                                            new Thread(new V1.A(context2, i7)).start();
                                                            break;
                                                        }
                                                    } catch (Throwable th3) {
                                                        S0.h.t(th3);
                                                    }
                                                    try {
                                                        S1.a.R(bootRootService);
                                                    } catch (Throwable th4) {
                                                        S0.h.t(th4);
                                                    }
                                                    strConcat2 = "boot root: root is live (uid 0)";
                                                } else {
                                                    str7 = "OK";
                                                    try {
                                                        String string = L1.i.r0(bootRootService.d(20, strA, "cat /proc/sys/kernel/random/boot_id 2>/dev/null")).toString();
                                                        String string2 = L1.i.r0(bootRootService.d(20, strA, "cat /data/local/tmp/.tiramisu/boot-mark 2>/dev/null")).toString();
                                                        if (string.length() <= 0 || !string.equals(string2)) {
                                                            bootRootService.d(20, strA, "cmd power set-fixed-performance-mode-enabled true 2>/dev/null");
                                                            bootRootService.f("rooting", "staging payloads and starting the engine");
                                                            rVar.w("INFO", "boot flow starting (main engine, then alternate chain if needed)");
                                                            zB = rVar.B(bootRootService, strA);
                                                            if (zB) {
                                                                str8 = "root is live (uid 0)";
                                                            } else {
                                                                try {
                                                                    str6 = "no root this boot";
                                                                    String strQ = rVar.q();
                                                                    if (strQ == null) {
                                                                        strQ = L1.i.r0(bootRootService.d(20, strA, "tail -n 3 /data/local/tmp/.tiramisu/run-out.txt 2>/dev/null")).toString();
                                                                        if (strQ.length() == 0) {
                                                                            strQ = "the root stage exited before su";
                                                                        }
                                                                    } else {
                                                                        if (!(!L1.i.g0(strQ))) {
                                                                            strQ = null;
                                                                        }
                                                                        if (strQ == null) {
                                                                            strQ = L1.i.r0(bootRootService.d(20, strA, "tail -n 3 /data/local/tmp/.tiramisu/run-out.txt 2>/dev/null")).toString();
                                                                            if (strQ.length() == 0) {
                                                                                strQ = "the root stage exited before su";
                                                                            }
                                                                        }
                                                                    }
                                                                    str8 = strQ;
                                                                    str9 = "no root this boot";
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    message = th.getMessage();
                                                                    if (message == null) {
                                                                        message = th.getClass().getSimpleName();
                                                                    }
                                                                    strConcat = str2.concat(message);
                                                                    try {
                                                                        if (strA.length() > 0) {
                                                                            bootRootService.d(20, strA, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null");
                                                                        }
                                                                    } catch (Throwable th6) {
                                                                        S0.h.t(th6);
                                                                    }
                                                                    if (zB) {
                                                                        rVar.a.setValue(oVar);
                                                                        rVar.f3245d.setValue("uid=0 - full caps - SELinux re-enforced - root lives until reboot");
                                                                        rVar.G();
                                                                        i2 = 1;
                                                                        V1.y.a(true);
                                                                        try {
                                                                            context = S0.h.a;
                                                                            if (context == null) {
                                                                                new Thread(new V1.A(context, i2)).start();
                                                                                break;
                                                                            }
                                                                        } catch (Throwable th7) {
                                                                            S0.h.t(th7);
                                                                        }
                                                                        try {
                                                                            S1.a.R(bootRootService);
                                                                        } catch (Throwable th8) {
                                                                            S0.h.t(th8);
                                                                        }
                                                                    } else if (rVar.r() == oVar3) {
                                                                        rVar.a.setValue(oVar2);
                                                                        rVar.D(strConcat);
                                                                    }
                                                                    if (zB) {
                                                                        str3 = str7;
                                                                    } else {
                                                                        str3 = "ERR";
                                                                    }
                                                                    rVar.w(str3, "boot root: " + strConcat);
                                                                    bootRootService.f(str6, strConcat);
                                                                }
                                                            }
                                                            try {
                                                                if (strA.length() > 0) {
                                                                    bootRootService.d(20, strA, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null");
                                                                }
                                                            } catch (Throwable th9) {
                                                                S0.h.t(th9);
                                                            }
                                                            if (zB) {
                                                                rVar.a.setValue(oVar);
                                                                rVar.f3245d.setValue("uid=0 - full caps - SELinux re-enforced - root lives until reboot");
                                                                rVar.G();
                                                                int i8 = 1;
                                                                V1.y.a(true);
                                                                try {
                                                                    Context context3 = S0.h.a;
                                                                    if (context3 != null) {
                                                                        new Thread(new V1.A(context3, i8)).start();
                                                                        break;
                                                                    }
                                                                } catch (Throwable th10) {
                                                                    S0.h.t(th10);
                                                                }
                                                                try {
                                                                    S1.a.R(bootRootService);
                                                                } catch (Throwable th11) {
                                                                    S0.h.t(th11);
                                                                }
                                                            } else if (rVar.r() == oVar3) {
                                                                rVar.a.setValue(oVar2);
                                                                rVar.D(str8);
                                                            }
                                                            str7 = zB ? str7 : "ERR";
                                                            strConcat2 = "boot root: ".concat(str8);
                                                        } else {
                                                            str4 = "this boot already spent its run";
                                                            try {
                                                                if (strA.length() > 0) {
                                                                    bootRootService.d(20, strA, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null");
                                                                }
                                                            } catch (Throwable th12) {
                                                                S0.h.t(th12);
                                                            }
                                                            if (rVar.r() == oVar3) {
                                                                rVar.a.setValue(oVar2);
                                                                rVar.D("this boot already spent its run");
                                                            }
                                                            str5 = "boot root: this boot already spent its run";
                                                        }
                                                    } catch (Throwable th13) {
                                                        th = th13;
                                                        zB = false;
                                                    }
                                                    try {
                                                        message = th.getMessage();
                                                        if (message == null) {
                                                            message = th.getClass().getSimpleName();
                                                        }
                                                        strConcat = str2.concat(message);
                                                        if (strA.length() > 0) {
                                                            bootRootService.d(20, strA, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null");
                                                        }
                                                        if (zB) {
                                                            rVar.a.setValue(oVar);
                                                            rVar.f3245d.setValue("uid=0 - full caps - SELinux re-enforced - root lives until reboot");
                                                            rVar.G();
                                                            i2 = 1;
                                                            V1.y.a(true);
                                                            context = S0.h.a;
                                                            if (context == null) {
                                                                new Thread(new V1.A(context, i2)).start();
                                                                break;
                                                            }
                                                            S1.a.R(bootRootService);
                                                        } else if (rVar.r() == oVar3) {
                                                            rVar.a.setValue(oVar2);
                                                            rVar.D(strConcat);
                                                        }
                                                        if (zB) {
                                                            str3 = str7;
                                                        } else {
                                                            str3 = "ERR";
                                                        }
                                                        rVar.w(str3, "boot root: " + strConcat);
                                                        bootRootService.f(str6, strConcat);
                                                    } finally {
                                                        try {
                                                            if (strA.length() > 0) {
                                                                bootRootService.d(20, strA, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null");
                                                            }
                                                            break;
                                                        } catch (Throwable th14) {
                                                            S0.h.t(th14);
                                                        }
                                                        if (zB) {
                                                            rVar.a.setValue(oVar);
                                                            rVar.f3245d.setValue("uid=0 - full caps - SELinux re-enforced - root lives until reboot");
                                                            rVar.G();
                                                            int i9 = 1;
                                                            V1.y.a(true);
                                                            try {
                                                                Context context4 = S0.h.a;
                                                                if (context4 != null) {
                                                                    new Thread(new V1.A(context4, i9)).start();
                                                                    break;
                                                                }
                                                            } catch (Throwable th15) {
                                                                S0.h.t(th15);
                                                            }
                                                            try {
                                                                S1.a.R(bootRootService);
                                                            } catch (Throwable th16) {
                                                                S0.h.t(th16);
                                                            }
                                                            break;
                                                        } else if (rVar.r() == oVar3) {
                                                            rVar.a.setValue(oVar2);
                                                            rVar.D("did not start");
                                                        }
                                                        rVar.w(zB ? str7 : "ERR", "boot root: did not start");
                                                        bootRootService.f(str6, "did not start");
                                                        BootRootService.f6927l = false;
                                                        bootRootService.stopSelf();
                                                    }
                                                }
                                                rVar.w(str7, strConcat2);
                                                bootRootService.f(str9, str8);
                                            }
                                            rVar.w("ERR", str5);
                                            bootRootService.f("root on boot", str4);
                                        } catch (Throwable th17) {
                                            th = th17;
                                            str7 = "OK";
                                        }
                                    } catch (Throwable th18) {
                                        th = th18;
                                        strA = str;
                                        zB = false;
                                        message = th.getMessage();
                                        if (message == null) {
                                            message = th.getClass().getSimpleName();
                                        }
                                        strConcat = str2.concat(message);
                                        if (strA.length() > 0) {
                                            bootRootService.d(20, strA, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null");
                                            break;
                                        }
                                        if (zB) {
                                            rVar.a.setValue(oVar);
                                            rVar.f3245d.setValue("uid=0 - full caps - SELinux re-enforced - root lives until reboot");
                                            rVar.G();
                                            i2 = 1;
                                            V1.y.a(true);
                                            context = S0.h.a;
                                            if (context == null) {
                                                new Thread(new V1.A(context, i2)).start();
                                                break;
                                            }
                                            S1.a.R(bootRootService);
                                            break;
                                        } else if (rVar.r() == oVar3) {
                                            rVar.a.setValue(oVar2);
                                            rVar.D(strConcat);
                                        }
                                        if (zB) {
                                            str3 = str7;
                                        } else {
                                            str3 = "ERR";
                                        }
                                        rVar.w(str3, "boot root: " + strConcat);
                                        bootRootService.f(str6, strConcat);
                                        return;
                                    }
                                    break;
                                }
                                return;
                            }
                            if (rVar.r() == oVar3) {
                                rVar.a.setValue(oVar2);
                                rVar.D("adb client missing from the apk");
                            }
                            rVar.w("ERR", "boot root: adb client missing from the apk");
                            bootRootService.f("root on boot", "adb client missing from the apk");
                        } catch (Throwable th19) {
                            th = th19;
                            str2 = "error: ";
                            strA = str;
                            zB = false;
                            message = th.getMessage();
                            if (message == null) {
                                message = th.getClass().getSimpleName();
                            }
                            strConcat = str2.concat(message);
                            if (strA.length() > 0) {
                                bootRootService.d(20, strA, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null");
                                break;
                            }
                            if (zB) {
                                rVar.a.setValue(oVar);
                                rVar.f3245d.setValue("uid=0 - full caps - SELinux re-enforced - root lives until reboot");
                                rVar.G();
                                i2 = 1;
                                V1.y.a(true);
                                context = S0.h.a;
                                if (context == null) {
                                    new Thread(new V1.A(context, i2)).start();
                                    break;
                                }
                                S1.a.R(bootRootService);
                                break;
                            } else if (rVar.r() == oVar3) {
                                rVar.a.setValue(oVar2);
                                rVar.D(strConcat);
                            }
                            if (zB) {
                                str3 = str7;
                            } else {
                                str3 = "ERR";
                            }
                            rVar.w(str3, "boot root: " + strConcat);
                            bootRootService.f(str6, strConcat);
                            return;
                        }
                    } catch (Throwable th20) {
                        th = th20;
                        str7 = "OK";
                        str2 = "error: ";
                    }
                } catch (Throwable th21) {
                    th = th21;
                    str = "";
                }
                return;
            case 3:
                X.c cVar = (X.c) this.f743i;
                if (cVar.g()) {
                    C0618u c0618u = cVar.f3261h;
                    c0618u.t(true);
                    cVar.j(c0618u.getSemanticsOwner().a(), cVar.f3274v);
                    cVar.i(c0618u.getSemanticsOwner().a(), cVar.f3274v);
                    p021i.q qVarE = cVar.e();
                    int[] iArr3 = qVarE.f4927b;
                    long[] jArr3 = qVarE.a;
                    int length = jArr3.length - 2;
                    p021i.q qVar3 = cVar.f3273u;
                    long j2 = 128;
                    long j3 = 255;
                    int i10 = 8;
                    if (length >= 0) {
                        int i11 = 0;
                        while (true) {
                            long j4 = jArr3[i11];
                            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i12 = 8 - ((~(i11 - length)) >>> 31);
                                int i13 = 0;
                                while (i13 < i12) {
                                    if ((j4 & j3) < j2) {
                                        int i14 = iArr3[(i11 << 3) + i13];
                                        G0 g2 = (G0) qVar3.f(i14);
                                        H0 h2 = (H0) qVarE.f(i14);
                                        A0.m mVar = h2 != null ? h2.a : null;
                                        if (mVar == null) {
                                            S1.b.Z("no value for specified key");
                                            throw null;
                                        }
                                        int i15 = mVar.f136g;
                                        A0.i iVar = mVar.f133d;
                                        if (g2 == null) {
                                            Iterator it = iVar.iterator();
                                            while (it.hasNext()) {
                                                Object key = ((Map.Entry) it.next()).getKey();
                                                A0.t tVar = A0.p.f173u;
                                                if (F1.j.a(key, tVar)) {
                                                    Object obj = iVar.f125h.get(tVar);
                                                    if (obj == null) {
                                                        obj = null;
                                                    }
                                                    List list = (List) obj;
                                                    String strValueOf = String.valueOf(list != null ? (C0043g) p053t1.l.l0(list) : null);
                                                    p064x0.d dVar2 = cVar.f3263j;
                                                    if (dVar2 != null) {
                                                        AutofillId autofillIdA = p064x0.e.a(dVar2.f7494b);
                                                        ContentCaptureSession contentCaptureSession = dVar2.a;
                                                        AutofillId autofillIdA2 = p064x0.b.a(contentCaptureSession, autofillIdA, i15);
                                                        if (autofillIdA2 == null) {
                                                            S1.b.Z("Invalid content capture ID");
                                                            throw null;
                                                        }
                                                        p064x0.b.e(contentCaptureSession, autofillIdA2, strValueOf);
                                                    }
                                                    qVarE = qVarE;
                                                    iArr3 = iArr3;
                                                    jArr3 = jArr3;
                                                }
                                            }
                                            qVar2 = qVarE;
                                            iArr2 = iArr3;
                                            jArr2 = jArr3;
                                        } else {
                                            qVar2 = qVarE;
                                            iArr2 = iArr3;
                                            jArr2 = jArr3;
                                            Iterator it2 = iVar.iterator();
                                            while (it2.hasNext()) {
                                                A0.t tVar2 = (A0.t) ((Map.Entry) it2.next()).getKey();
                                                A0.t tVar3 = A0.p.f173u;
                                                if (F1.j.a(tVar2, tVar3)) {
                                                    List list2 = (List) H1.a.y(g2.a, tVar3);
                                                    C0043g c0043g = list2 != null ? (C0043g) p053t1.l.l0(list2) : null;
                                                    Object obj2 = iVar.f125h.get(tVar3);
                                                    if (obj2 == null) {
                                                        obj2 = null;
                                                    }
                                                    List list3 = (List) obj2;
                                                    C0043g c0043g2 = list3 != null ? (C0043g) p053t1.l.l0(list3) : null;
                                                    if (F1.j.a(c0043g, c0043g2)) {
                                                        continue;
                                                    } else {
                                                        String strValueOf2 = String.valueOf(c0043g2);
                                                        p064x0.d dVar3 = cVar.f3263j;
                                                        if (dVar3 != null) {
                                                            AutofillId autofillIdA3 = p064x0.e.a(dVar3.f7494b);
                                                            ContentCaptureSession contentCaptureSession2 = dVar3.a;
                                                            AutofillId autofillIdA4 = p064x0.b.a(contentCaptureSession2, autofillIdA3, i15);
                                                            if (autofillIdA4 == null) {
                                                                S1.b.Z("Invalid content capture ID");
                                                                throw null;
                                                            }
                                                            p064x0.b.e(contentCaptureSession2, autofillIdA4, strValueOf2);
                                                        }
                                                        g2 = g2;
                                                        iVar = iVar;
                                                        it2 = it2;
                                                    }
                                                }
                                            }
                                        }
                                        i10 = 8;
                                    } else {
                                        qVar2 = qVarE;
                                        iArr2 = iArr3;
                                        jArr2 = jArr3;
                                    }
                                    j4 >>= i10;
                                    i13++;
                                    qVarE = qVar2;
                                    iArr3 = iArr2;
                                    jArr3 = jArr2;
                                    j2 = 128;
                                    j3 = 255;
                                }
                                qVar = qVarE;
                                iArr = iArr3;
                                jArr = jArr3;
                                i4 = 1;
                                if (i12 == i10) {
                                }
                            } else {
                                qVar = qVarE;
                                iArr = iArr3;
                                jArr = jArr3;
                                i4 = 1;
                            }
                            if (i11 != length) {
                                i11 += i4;
                                qVarE = qVar;
                                iArr3 = iArr;
                                jArr3 = jArr;
                                i10 = 8;
                                j2 = 128;
                                j3 = 255;
                            }
                        }
                    }
                    qVar3.a();
                    p021i.q qVarE2 = cVar.e();
                    int[] iArr4 = qVarE2.f4927b;
                    Object[] objArr2 = qVarE2.f4928c;
                    long[] jArr4 = qVarE2.a;
                    int length2 = jArr4.length - 2;
                    if (length2 >= 0) {
                        int i16 = 0;
                        while (true) {
                            long j5 = jArr4[i16];
                            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i17 = 8 - ((~(i16 - length2)) >>> 31);
                                for (int i18 = 0; i18 < i17; i18++) {
                                    if ((j5 & 255) < 128) {
                                        int i19 = (i16 << 3) + i18;
                                        qVar3.i(iArr4[i19], new G0(((H0) objArr2[i19]).a, cVar.e()));
                                    }
                                    j5 >>= 8;
                                }
                                i3 = 1;
                                if (i17 == 8) {
                                }
                            } else {
                                i3 = 1;
                            }
                            if (i16 != length2) {
                                i16 += i3;
                            }
                        }
                    }
                    cVar.f3274v = new G0(c0618u.getSemanticsOwner().a(), cVar.e());
                    cVar.f3275w = false;
                    return;
                }
                return;
            case 4:
                androidx.lifecycle.B b3 = (androidx.lifecycle.B) this.f743i;
                F1.j.e(b3, "this$0");
                int i20 = b3.f4236i;
                androidx.lifecycle.v vVar = b3.f4240m;
                if (i20 == 0) {
                    b3.f4237j = true;
                    vVar.d(EnumC0288n.ON_PAUSE);
                }
                if (b3.f4235h == 0 && b3.f4237j) {
                    vVar.d(EnumC0288n.ON_STOP);
                    b3.f4238k = true;
                    return;
                }
                return;
            case 5:
                p002b.i iVar2 = (p002b.i) this.f743i;
                F1.j.e(iVar2, "this$0");
                Runnable runnable = iVar2.f4316i;
                if (runnable != null) {
                    runnable.run();
                    iVar2.f4316i = null;
                    return;
                }
                return;
            case 6:
                p002b.l lVar = (p002b.l) this.f743i;
                F1.j.e(lVar, "this$0");
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e2) {
                    if (!F1.j.a(e2.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e2;
                    }
                    return;
                } catch (NullPointerException e3) {
                    if (!F1.j.a(e3.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e3;
                    }
                    return;
                }
            case 7:
                S0.x.d((S0.x) this.f743i);
                return;
            case 8:
                View view = (View) this.f743i;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 9:
                p020h1.r rVar2 = (p020h1.r) this.f743i;
                synchronized (rVar2.f4868k) {
                    try {
                        if (rVar2.f4872o == null) {
                            return;
                        }
                        try {
                            p001a1.c cVarC = rVar2.c();
                            int i21 = cVarC.f3983e;
                            if (i21 == 2) {
                                synchronized (rVar2.f4868k) {
                                }
                            }
                            if (i21 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i21 + ")");
                            }
                            try {
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                H0.a aVar = rVar2.f4867j;
                                Context context5 = rVar2.f4865h;
                                aVar.getClass();
                                Typeface typefaceA = X0.f.a(context5, new p001a1.c[]{cVarC});
                                MappedByteBuffer mappedByteBufferC = S0.h.C(rVar2.f4865h, cVarC.a);
                                if (mappedByteBufferC == null || typefaceA == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    p001a1.b bVar2 = new p001a1.b(typefaceA, S1.a.I(mappedByteBufferC));
                                    Trace.endSection();
                                    Trace.endSection();
                                    synchronized (rVar2.f4868k) {
                                        try {
                                            S1.b bVar3 = rVar2.f4872o;
                                            if (bVar3 != null) {
                                                bVar3.O(bVar2);
                                            }
                                        } catch (Throwable th22) {
                                            throw th22;
                                        }
                                        break;
                                    }
                                    rVar2.a();
                                    return;
                                } catch (Throwable th23) {
                                    Trace.endSection();
                                    throw th23;
                                }
                            } catch (Throwable th24) {
                                Trace.endSection();
                                throw th24;
                            }
                            break;
                        } catch (Throwable th25) {
                            synchronized (rVar2.f4868k) {
                                try {
                                    S1.b bVar4 = rVar2.f4872o;
                                    if (bVar4 != null) {
                                        bVar4.N(th25);
                                    }
                                    rVar2.a();
                                    return;
                                } catch (Throwable th26) {
                                    throw th26;
                                }
                            }
                        }
                    } catch (Throwable th27) {
                        throw th27;
                    }
                }
            case 10:
                C0618u c0618u2 = (C0618u) this.f743i;
                c0618u2.f7343A0 = false;
                MotionEvent motionEvent = c0618u2.f7401u0;
                F1.j.b(motionEvent);
                if (motionEvent.getActionMasked() != 10) {
                    throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.".toString());
                }
                c0618u2.G(motionEvent);
                return;
            default:
                p055u0.G g3 = (p055u0.G) this.f743i;
                Trace.beginSection("measureAndLayout");
                try {
                    g3.f7099d.t(true);
                    Trace.endSection();
                    Trace.beginSection("checkForSemanticsChanges");
                    try {
                        g3.g();
                        Trace.endSection();
                        g3.f7095J = false;
                        return;
                    } catch (Throwable th28) {
                        Trace.endSection();
                        throw th28;
                    }
                } catch (Throwable th29) {
                    Trace.endSection();
                    throw th29;
                }
        }
    }
}
