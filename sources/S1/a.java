package S1;

import A0.k;
import C.C0023l;
import C.C0034x;
import F1.j;
import F1.u;
import G.C0075h;
import G.C0081k;
import J.AbstractC0146t0;
import J.B;
import J.C0114d;
import J.C0132m;
import J.C0152w0;
import J.InterfaceC0116e;
import J.InterfaceC0119f0;
import J.InterfaceC0142r0;
import J.Z;
import J.r;
import L1.i;
import M1.AbstractC0167a;
import S0.h;
import V1.D;
import V1.H;
import V1.I;
import V1.K;
import V1.N;
import X1.d;
import X1.g;
import Y1.C0240i;
import Y1.L;
import Y1.T;
import Y1.U;
import Y1.e1;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.graphics.Movie;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC0293t;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import konata.app.R;
import p002b.A;
import p002b.C;
import p003b0.e;
import p006c0.C0310l;
import p006c0.P;
import p031l0.c;
import p033m.C0416t;
import p033m.O;
import p036n.o;
import p036n.p;
import p037n0.C0426d;
import p037n0.F;
import p037n0.q;
import p037n0.s;
import p037n0.z;
import p039o.C0453m;
import p039o.M;
import p045r.AbstractC0492o;
import p045r.InterfaceC0485h;
import p045r.J;
import p046r0.C0513k;
import p048s.x;
import p050s1.f;
import p050s1.m;
import p052t0.AbstractC0534f;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.C0547t;
import p052t0.InterfaceC0538j;
import p052t0.Y;
import p053t1.l;
import p053t1.n;
import p053t1.t;
import p054u.C0560f;
import p054u.C0562h;
import p054u.InterfaceC0578y;
import p054u.Q;
import p054u.S;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Bundle C(Context context, String str, Bundle bundle) {
        Context applicationContext = context.getApplicationContext();
        h.a = applicationContext;
        try {
            switch (str.hashCode()) {
                case -1422950858:
                    if (str.equals("action")) {
                        j.b(applicationContext);
                        return m(applicationContext, bundle);
                    }
                    return x("unknown bridge method '" + str + "'");
                case -1185169592:
                    if (str.equals("set_script")) {
                        j.b(applicationContext);
                        return N(applicationContext, bundle);
                    }
                    return x("unknown bridge method '" + str + "'");
                case -905788641:
                    if (str.equals("set_qs")) {
                        j.b(applicationContext);
                        return M(bundle);
                    }
                    return x("unknown bridge method '" + str + "'");
                case -892481550:
                    if (!str.equals("status")) {
                        return x("unknown bridge method '" + str + "'");
                    }
                    SimpleDateFormat simpleDateFormat = D.a;
                    j.b(applicationContext);
                    return D.j(applicationContext);
                case -469299400:
                    if (str.equals("run_tweak")) {
                        j.b(applicationContext);
                        return J(applicationContext, bundle);
                    }
                    return x("unknown bridge method '" + str + "'");
                case 3327407:
                    if (!str.equals("logs")) {
                        return x("unknown bridge method '" + str + "'");
                    }
                    SimpleDateFormat simpleDateFormat2 = D.a;
                    j.b(applicationContext);
                    return D.j(applicationContext);
                case 546749333:
                    if (str.equals("launch_app")) {
                        j.b(applicationContext);
                        return E(bundle);
                    }
                    return x("unknown bridge method '" + str + "'");
                case 933106639:
                    if (str.equals("set_tweak")) {
                        j.b(applicationContext);
                        return Q(applicationContext, bundle);
                    }
                    return x("unknown bridge method '" + str + "'");
                case 1973874547:
                    if (str.equals("set_setting")) {
                        j.b(applicationContext);
                        return O(applicationContext, bundle);
                    }
                    return x("unknown bridge method '" + str + "'");
                default:
                    return x("unknown bridge method '" + str + "'");
            }
        } catch (Throwable th) {
            SimpleDateFormat simpleDateFormat3 = D.a;
            String message = th.getMessage();
            if (message == null) {
                message = th.getClass().getSimpleName();
            }
            D.e("bridge error: ".concat(message));
            String message2 = th.getMessage();
            if (message2 == null) {
                message2 = "bridge error";
            }
            return x(message2);
        }
    }

    public static final boolean D(e eVar) {
        float fB = p003b0.a.b(eVar.f4372e);
        long j2 = eVar.f4372e;
        if (fB == p003b0.a.c(j2)) {
            float fB2 = p003b0.a.b(j2);
            long j3 = eVar.f4373f;
            if (fB2 == p003b0.a.b(j3) && p003b0.a.b(j2) == p003b0.a.c(j3)) {
                float fB3 = p003b0.a.b(j2);
                long j4 = eVar.f4374g;
                if (fB3 == p003b0.a.b(j4) && p003b0.a.b(j2) == p003b0.a.c(j4)) {
                    float fB4 = p003b0.a.b(j2);
                    long j5 = eVar.f4375h;
                    if (fB4 == p003b0.a.b(j5) && p003b0.a.b(j2) == p003b0.a.c(j5)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    public static Bundle E(Bundle bundle) {
        String str;
        String str2;
        String str3;
        String string;
        String strW = W(bundle.getString("package"));
        if (strW == null) {
            return x("invalid package name");
        }
        String string2 = bundle.getString("activity");
        String strW2 = string2 != null ? W(string2) : null;
        String string3 = bundle.getString("category");
        String strW3 = string3 != null ? W(string3) : null;
        String string4 = bundle.getString("label");
        if (string4 == null || (string = i.r0(string4).toString()) == null) {
            str = strW;
        } else {
            String strQ0 = i.q0(string, 60);
            str = strQ0.length() > 0 ? strQ0 : null;
            if (str == null) {
                str = strW;
            }
        }
        if (strW2 != null) {
            if (j.a(strW3, "com.oculus.intent.category.VR")) {
                str3 = " -c " + strW3;
            } else {
                str3 = "";
            }
            str2 = "am start --user 0 -a android.intent.action.MAIN" + str3 + " -n '" + strW + "/" + strW2 + "'";
        } else {
            str2 = "monkey -p '" + strW + "' -c android.intent.category.LAUNCHER 1";
        }
        f fVarK = h.K(str2 + " 2>&1 || monkey -p '" + strW + "' -c android.intent.category.LAUNCHER 1 2>&1");
        boolean zBooleanValue = ((Boolean) fVarK.f6499h).booleanValue();
        String str4 = (String) fVarK.f6500i;
        if (!zBooleanValue || i.a0(str4, "Error:", true) || i.a0(str4, "Exception", true) || i.a0(str4, "monkey aborted", true)) {
            SimpleDateFormat simpleDateFormat = D.a;
            D.e("launch " + strW + " failed: " + i.q0(i.r0(str4).toString(), 120));
            return x("could not open ".concat(str));
        }
        SimpleDateFormat simpleDateFormat2 = D.a;
        D.e("launched " + str + " (" + strW + ")");
        return G("opening ".concat(str));
    }

    public static List F(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        j.d(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static Bundle G(String str) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("ok", true);
        bundle.putString("message", str);
        return bundle;
    }

    public static final void H(float[] fArr, float[] fArr2, int i2, float[] fArr3) {
        if (i2 == 0) {
            b.X("At least one point must be provided");
            throw null;
        }
        int i3 = 2 >= i2 ? i2 - 1 : 2;
        int i4 = i3 + 1;
        float[][] fArr4 = new float[i4][];
        for (int i5 = 0; i5 < i4; i5++) {
            fArr4[i5] = new float[i2];
        }
        for (int i6 = 0; i6 < i2; i6++) {
            fArr4[0][i6] = 1.0f;
            for (int i7 = 1; i7 < i4; i7++) {
                fArr4[i7][i6] = fArr4[i7 - 1][i6] * fArr[i6];
            }
        }
        float[][] fArr5 = new float[i4][];
        for (int i8 = 0; i8 < i4; i8++) {
            fArr5[i8] = new float[i2];
        }
        float[][] fArr6 = new float[i4][];
        for (int i9 = 0; i9 < i4; i9++) {
            fArr6[i9] = new float[i4];
        }
        int i10 = 0;
        while (i10 < i4) {
            float[] fArr7 = fArr5[i10];
            float[] fArr8 = fArr4[i10];
            j.e(fArr8, "<this>");
            j.e(fArr7, "destination");
            System.arraycopy(fArr8, 0, fArr7, 0, i2);
            for (int i11 = 0; i11 < i10; i11++) {
                float[] fArr9 = fArr5[i11];
                float fV = v(fArr7, fArr9);
                for (int i12 = 0; i12 < i2; i12++) {
                    fArr7[i12] = fArr7[i12] - (fArr9[i12] * fV);
                }
            }
            float fSqrt = (float) Math.sqrt(v(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f2 = 1.0f / fSqrt;
            for (int i13 = 0; i13 < i2; i13++) {
                fArr7[i13] = fArr7[i13] * f2;
            }
            float[] fArr10 = fArr6[i10];
            int i14 = 0;
            while (i14 < i4) {
                fArr10[i14] = i14 < i10 ? 0.0f : v(fArr7, fArr4[i14]);
                i14++;
            }
            i10++;
        }
        for (int i15 = i3; -1 < i15; i15--) {
            float fV2 = v(fArr5[i15], fArr2);
            float[] fArr11 = fArr6[i15];
            int i16 = i15 + 1;
            if (i16 <= i3) {
                int i17 = i3;
                while (true) {
                    fV2 -= fArr11[i17] * fArr3[i17];
                    if (i17 != i16) {
                        i17--;
                    }
                }
            }
            fArr3[i15] = fV2 / fArr11[i15];
        }
    }

    public static p023i1.b I(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j2;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i2 = byteBufferDuplicate.getShort() & 65535;
        if (i2 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                j2 = -1;
                break;
            }
            int i4 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j2 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i4) {
                break;
            }
            i3++;
        }
        if (j2 != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j2 - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j3 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i5 = 0; i5 < j3; i5++) {
                int i6 = byteBufferDuplicate.getInt();
                long j4 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i6 || 1701669481 == i6) {
                    byteBufferDuplicate.position((int) (j4 + j2));
                    p023i1.b bVar = new p023i1.b();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    bVar.f4982b = byteBufferDuplicate;
                    bVar.a = iPosition;
                    int i7 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    bVar.f4983c = i7;
                    bVar.f4984d = bVar.f4982b.getShort(i7);
                    return bVar;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static Bundle J(Context context, Bundle bundle) {
        Object next;
        String string = bundle.getString("id");
        if (string == null) {
            return x("missing tweak id");
        }
        Iterator it = N.f3102b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!j.a(((I) next).a, string));
        I i2 = (I) next;
        if (i2 == null) {
            return x("unknown tweak '" + string + "'");
        }
        K k2 = K.f3095i;
        K k3 = i2.f3087f;
        String str = i2.f3083b;
        if (k3 != k2) {
            return x("'" + str + "' is a toggle, not an action");
        }
        SimpleDateFormat simpleDateFormat = D.a;
        D.e("run " + str);
        if (h.I(context, i2)) {
            return G(str + " finished");
        }
        return x(str + " failed - is root active?");
    }

    public static void K(Context context) {
        final Context applicationContext = context.getApplicationContext();
        Thread thread = new Thread(new Runnable() { // from class: V1.F

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final /* synthetic */ boolean f3075i = true;

            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                Context context2 = applicationContext;
                boolean z2 = this.f3075i;
                Thread.sleep(350L);
                try {
                    SimpleDateFormat simpleDateFormat = D.a;
                    F1.j.b(context2);
                    D.g(context2, z2);
                } catch (Throwable th) {
                    S0.h.t(th);
                }
            }
        });
        thread.setDaemon(true);
        thread.start();
    }

    public static void L(EditorInfo editorInfo, CharSequence charSequence) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            p014f1.a.a(editorInfo, charSequence);
            return;
        }
        charSequence.getClass();
        if (i2 >= 30) {
            p014f1.a.a(editorInfo, charSequence);
            return;
        }
        int i3 = editorInfo.initialSelStart;
        int i4 = editorInfo.initialSelEnd;
        int i5 = i3 > i4 ? i4 : i3;
        if (i3 <= i4) {
            i3 = i4;
        }
        int length = charSequence.length();
        if (i5 < 0 || i3 > length) {
            P(editorInfo, null, 0, 0);
            return;
        }
        int i6 = editorInfo.inputType & 4095;
        if (i6 == 129 || i6 == 225 || i6 == 18) {
            P(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            P(editorInfo, charSequence, i5, i3);
            return;
        }
        int i7 = i3 - i5;
        int i8 = i7 > 1024 ? 0 : i7;
        int i9 = 2048 - i8;
        int iMin = Math.min(charSequence.length() - i3, i9 - Math.min(i5, (int) (((double) i9) * 0.8d)));
        int iMin2 = Math.min(i5, i9 - iMin);
        int i10 = i5 - iMin2;
        if (Character.isLowSurrogate(charSequence.charAt(i10))) {
            i10++;
            iMin2--;
        }
        if (Character.isHighSurrogate(charSequence.charAt((i3 + iMin) - 1))) {
            iMin--;
        }
        int i11 = iMin2 + i8;
        P(editorInfo, i8 != i7 ? TextUtils.concat(charSequence.subSequence(i10, i10 + iMin2), charSequence.subSequence(i3, iMin + i3)) : charSequence.subSequence(i10, i11 + iMin + i10), iMin2, i11);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:48:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:54:0x0117  */
    /* JADX WARN: Code duplicated, block: B:56:0x0152  */
    /* JADX WARN: Code duplicated, block: B:59:0x015b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0162 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0165  */
    /* JADX WARN: Code duplicated, block: B:66:0x016d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0174  */
    /* JADX WARN: Code duplicated, block: B:70:0x0191  */
    /* JADX WARN: Code duplicated, block: B:73:0x0198 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x019b  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:80:0x01aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:86:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c2  */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x0117, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x0174, please report this as an issue */
    public static Bundle M(Bundle bundle) {
        String string;
        String str;
        String str2;
        String strValueOf;
        boolean zBooleanValue;
        String str3;
        String strConcat;
        String string2 = bundle.getString("key");
        if (string2 == null || (string = i.r0(string2).toString()) == null) {
            return x("missing control key");
        }
        boolean z2 = bundle.getBoolean("on", false);
        int i2 = bundle.getInt("value", -1);
        int iT = K1.j.t(bundle.getInt("max", 15), 1, 30);
        switch (string) {
            case "volume":
                if (i2 < 0) {
                    return x("missing volume value");
                }
            case "dnd":
                str = z2 ? "cmd notification set_dnd on >/dev/null 2>&1 || settings put global zen_mode 1" : "cmd notification set_dnd off >/dev/null 2>&1 || settings put global zen_mode 0";
                str2 = "Do not disturb";
                SimpleDateFormat simpleDateFormat = D.a;
                if (i2 >= 0) {
                    strValueOf = String.valueOf(i2);
                } else if (z2) {
                    strValueOf = "on";
                } else {
                    strValueOf = "off";
                }
                D.e("set " + string + " -> " + strValueOf);
                f fVarK = h.K(str);
                zBooleanValue = ((Boolean) fVarK.f6499h).booleanValue();
                str3 = (String) fVarK.f6500i;
                if (!zBooleanValue) {
                    D.e(string + " control failed: " + i.q0(i.r0(str3).toString(), 100));
                    return x("could not change " + str2 + " - is root active?");
                }
                switch (string) {
                    case "volume":
                        strConcat = B.j.f("Volume set to ", K1.j.t(i2, 0, iT));
                        break;
                    case "dnd":
                        if (z2) {
                        }
                    case "wifi":
                        if (z2) {
                        }
                    case "brightness":
                        strConcat = "Brightness set to " + ((K1.j.t(i2, 0, 255) * 100) / 255) + "%";
                        break;
                    case "bluetooth":
                        if (z2) {
                        }
                    default:
                        strConcat = str2.concat(" updated");
                        break;
                }
                return G(strConcat);
            case "wifi":
                str = z2 ? "svc wifi enable" : "svc wifi disable";
                str2 = "Wi-Fi";
                SimpleDateFormat simpleDateFormat2 = D.a;
                if (i2 >= 0) {
                    strValueOf = String.valueOf(i2);
                } else if (z2) {
                    strValueOf = "on";
                } else {
                    strValueOf = "off";
                }
                D.e("set " + string + " -> " + strValueOf);
                f fVarK2 = h.K(str);
                zBooleanValue = ((Boolean) fVarK2.f6499h).booleanValue();
                str3 = (String) fVarK2.f6500i;
                if (!zBooleanValue) {
                    D.e(string + " control failed: " + i.q0(i.r0(str3).toString(), 100));
                    return x("could not change " + str2 + " - is root active?");
                }
                switch (string) {
                    case -810883302:
                        if (!string.equals("volume")) {
                            strConcat = B.j.f("Volume set to ", K1.j.t(i2, 0, iT));
                        } else {
                            strConcat = str2.concat(" updated");
                        }
                        break;
                    case 99610:
                        if (!string.equals("dnd")) {
                            strConcat = str2.concat(" updated");
                        }
                        break;
                    case 3649301:
                        if (!string.equals("wifi")) {
                            strConcat = str2.concat(" updated");
                        }
                        break;
                    case 648162385:
                        if (!string.equals("brightness")) {
                            strConcat = "Brightness set to " + ((K1.j.t(i2, 0, 255) * 100) / 255) + "%";
                        } else {
                            strConcat = str2.concat(" updated");
                        }
                        break;
                    case 1968882350:
                        if (!string.equals("bluetooth")) {
                            strConcat = str2.concat(" updated");
                        }
                        break;
                    default:
                        strConcat = str2.concat(" updated");
                        break;
                }
                return G(strConcat);
            case "brightness":
                if (i2 < 0) {
                    return x("missing brightness value");
                }
            case "bluetooth":
                str = z2 ? "svc bluetooth enable" : "svc bluetooth disable";
                str2 = "Bluetooth";
                SimpleDateFormat simpleDateFormat3 = D.a;
                if (i2 >= 0) {
                    strValueOf = String.valueOf(i2);
                } else if (z2) {
                    strValueOf = "on";
                } else {
                    strValueOf = "off";
                }
                D.e("set " + string + " -> " + strValueOf);
                f fVarK3 = h.K(str);
                zBooleanValue = ((Boolean) fVarK3.f6499h).booleanValue();
                str3 = (String) fVarK3.f6500i;
                if (!zBooleanValue) {
                    D.e(string + " control failed: " + i.q0(i.r0(str3).toString(), 100));
                    return x("could not change " + str2 + " - is root active?");
                }
                switch (string) {
                    case -810883302:
                        if (!string.equals("volume")) {
                            strConcat = B.j.f("Volume set to ", K1.j.t(i2, 0, iT));
                        } else {
                            strConcat = str2.concat(" updated");
                        }
                        break;
                    case 99610:
                        if (!string.equals("dnd")) {
                            strConcat = str2.concat(" updated");
                        }
                        break;
                    case 3649301:
                        if (!string.equals("wifi")) {
                            strConcat = str2.concat(" updated");
                        }
                        break;
                    case 648162385:
                        if (!string.equals("brightness")) {
                            strConcat = "Brightness set to " + ((K1.j.t(i2, 0, 255) * 100) / 255) + "%";
                        } else {
                            strConcat = str2.concat(" updated");
                        }
                        break;
                    case 1968882350:
                        if (!string.equals("bluetooth")) {
                            strConcat = str2.concat(" updated");
                        }
                        break;
                    default:
                        strConcat = str2.concat(" updated");
                        break;
                }
                return G(strConcat);
            default:
                if (string.equals("volume")) {
                    if (i2 < 0) {
                        return x("missing volume value");
                    }
                    str = "cmd media_session volume --stream 3 --set " + K1.j.t(i2, 0, iT) + " >/dev/null 2>&1";
                    str2 = "Volume";
                    SimpleDateFormat simpleDateFormat4 = D.a;
                    if (i2 >= 0) {
                        strValueOf = String.valueOf(i2);
                    } else if (z2) {
                        strValueOf = "on";
                    } else {
                        strValueOf = "off";
                    }
                    D.e("set " + string + " -> " + strValueOf);
                    f fVarK4 = h.K(str);
                    zBooleanValue = ((Boolean) fVarK4.f6499h).booleanValue();
                    str3 = (String) fVarK4.f6500i;
                    if (!zBooleanValue) {
                        D.e(string + " control failed: " + i.q0(i.r0(str3).toString(), 100));
                        return x("could not change " + str2 + " - is root active?");
                    }
                    switch (string) {
                        case -810883302:
                            if (!string.equals("volume")) {
                                strConcat = str2.concat(" updated");
                            } else {
                                strConcat = B.j.f("Volume set to ", K1.j.t(i2, 0, iT));
                            }
                            break;
                        case 99610:
                            if (!string.equals("dnd")) {
                                strConcat = str2.concat(" updated");
                            }
                            break;
                        case 3649301:
                            if (!string.equals("wifi")) {
                                strConcat = str2.concat(" updated");
                            }
                            break;
                        case 648162385:
                            if (!string.equals("brightness")) {
                                strConcat = str2.concat(" updated");
                            } else {
                                strConcat = "Brightness set to " + ((K1.j.t(i2, 0, 255) * 100) / 255) + "%";
                            }
                            break;
                        case 1968882350:
                            if (!string.equals("bluetooth")) {
                                strConcat = str2.concat(" updated");
                            }
                            break;
                        default:
                            strConcat = str2.concat(" updated");
                            break;
                    }
                    return G(strConcat);
                }
                return x("unknown control '" + string + "'");
        }
    }

    public static Bundle N(final Context context, Bundle bundle) {
        final String string;
        String string2 = bundle.getString("id");
        if (string2 == null || (string = i.r0(string2).toString()) == null) {
            return x("missing script id");
        }
        final boolean z2 = bundle.getBoolean("on", false);
        try {
            g gVar = g.a;
            g.b(context);
        } catch (Throwable th) {
            h.t(th);
        }
        g gVar2 = g.a;
        d dVarA = g.a(string);
        if (dVarA == null) {
            return x("unknown script '" + string + "'");
        }
        g.c(new E1.a() { // from class: X1.e
            @Override // E1.a
            public final Object b() {
                g gVar3 = g.a;
                d dVarA2 = g.a(string);
                if (dVarA2 != null) {
                    String str = dVarA2.a;
                    j.e(str, "id");
                    String str2 = dVarA2.f3296b;
                    j.e(str2, "name");
                    String str3 = dVarA2.f3298d;
                    j.e(str3, "target");
                    String str4 = dVarA2.f3300f;
                    j.e(str4, "fileName");
                    d dVar = new d(str, str2, dVarA2.f3297c, str3, z2, str4);
                    Context context2 = context;
                    j.e(context2, "context");
                    g.c(new f(dVar, 0));
                    u uVar = new u();
                    g.c(new f(uVar, 1));
                    String str5 = (String) uVar.f805h;
                    if (str5 != null) {
                        try {
                            K1.j.V(new File(context2.getFilesDir(), "scripts.json"), str5);
                        } catch (Throwable th2) {
                            h.t(th2);
                        }
                    }
                }
                return m.a;
            }
        });
        SimpleDateFormat simpleDateFormat = D.a;
        String str = z2 ? "on" : "off";
        StringBuilder sb = new StringBuilder("script ");
        String str2 = dVarA.f3296b;
        sb.append(str2);
        sb.append(" ");
        sb.append(str);
        D.e(sb.toString());
        return G(str2 + " " + (z2 ? "enabled" : "disabled"));
    }

    /* JADX WARN: Code duplicated, block: B:41:0x011b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0120  */
    /* JADX WARN: Code duplicated, block: B:46:0x0126  */
    /* JADX WARN: Code duplicated, block: B:50:0x0130  */
    /* JADX WARN: Code duplicated, block: B:53:0x0137  */
    /* JADX WARN: Code duplicated, block: B:54:0x013a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0141  */
    /* JADX WARN: Code duplicated, block: B:60:0x0147  */
    /* JADX WARN: Code duplicated, block: B:61:0x0149  */
    /* JADX WARN: Code duplicated, block: B:64:0x0164  */
    /* JADX WARN: Code duplicated, block: B:65:0x0166  */
    public static Bundle O(Context context, Bundle bundle) {
        Object obj;
        H hA;
        int iHashCode;
        String str;
        String str2;
        String string = bundle.getString("key");
        if (string == null && (string = bundle.getString("id")) == null && (string = bundle.getString("arg")) == null) {
            return x("missing setting key");
        }
        boolean z2 = bundle.getBoolean("on", bundle.getBoolean("value", false));
        if (string.equals("auto_shell_on_root")) {
            SimpleDateFormat simpleDateFormat = D.a;
            f fVarI = D.i(context, z2, false, false, false);
            boolean zBooleanValue = ((Boolean) fVarI.f6499h).booleanValue();
            String str3 = (String) fVarI.f6500i;
            if (!zBooleanValue) {
                D.e("auto shell on root toggle failed: " + str3);
                return x(str3);
            }
            K(context);
            return G("auto shell on root " + (z2 ? "enabled" : "disabled") + " - reloading");
        }
        H hM = b.M(context);
        int iHashCode2 = string.hashCode();
        if (iHashCode2 == 537686856) {
            obj = "root_on_boot";
            if (string.equals("auto_open_manager")) {
                hA = H.a(hM, false, z2, false, false, 0, null, false, 253);
                hA.b(context);
                iHashCode = string.hashCode();
                if (iHashCode != 537686856) {
                    if (iHashCode != 1419828981) {
                        if (iHashCode == 1564413528) {
                            string = "keep screen on";
                        }
                    } else if (string.equals(obj)) {
                        string = "root on boot";
                    }
                } else if (string.equals("auto_open_manager")) {
                    string = "open manager when rooted";
                }
                SimpleDateFormat simpleDateFormat2 = D.a;
                if (z2) {
                    str = "enabled";
                } else {
                    str = r5;
                }
                D.e(string + " " + str);
                if (z2) {
                    str2 = "enabled";
                } else {
                    str2 = "disabled";
                }
                return G(string + " " + str2);
            }
            return x("unknown setting '" + string + "'");
        }
        if (iHashCode2 == 1419828981) {
            obj = "root_on_boot";
            if (string.equals(obj)) {
                hA = H.a(hM, z2, false, false, false, 0, null, false, 254);
                hA.b(context);
                iHashCode = string.hashCode();
                if (iHashCode != 537686856) {
                    if (iHashCode != 1419828981) {
                        if (iHashCode == 1564413528) {
                            string = "keep screen on";
                        }
                    } else if (string.equals(obj)) {
                        string = "root on boot";
                    }
                } else if (string.equals("auto_open_manager")) {
                    string = "open manager when rooted";
                }
                SimpleDateFormat simpleDateFormat3 = D.a;
                if (z2) {
                    str = "enabled";
                } else {
                    str = r5;
                }
                D.e(string + " " + str);
                if (z2) {
                    str2 = "enabled";
                } else {
                    str2 = "disabled";
                }
                return G(string + " " + str2);
            }
            return x("unknown setting '" + string + "'");
        }
        if (iHashCode2 == 1564413528 && string.equals("keep_screen_on")) {
            obj = "root_on_boot";
            hA = H.a(hM, false, false, z2, false, 0, null, false, 251);
            hA.b(context);
            iHashCode = string.hashCode();
            if (iHashCode != 537686856) {
                if (iHashCode != 1419828981) {
                    if (iHashCode == 1564413528 && string.equals("keep_screen_on")) {
                        string = "keep screen on";
                    }
                } else if (string.equals(obj)) {
                    string = "root on boot";
                }
            } else if (string.equals("auto_open_manager")) {
                string = "open manager when rooted";
            }
            SimpleDateFormat simpleDateFormat4 = D.a;
            if (z2) {
                str = "enabled";
            } else {
                str = r5;
            }
            D.e(string + " " + str);
            if (z2) {
                str2 = "enabled";
            } else {
                str2 = "disabled";
            }
            return G(string + " " + str2);
        }
        return x("unknown setting '" + string + "'");
    }

    public static void P(EditorInfo editorInfo, CharSequence charSequence, int i2, int i3) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i2);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i3);
    }

    public static Bundle Q(Context context, Bundle bundle) {
        Object next;
        String string = bundle.getString("id");
        if (string == null) {
            return x("missing tweak id");
        }
        boolean z2 = bundle.getBoolean("on", false);
        Iterator it = N.f3102b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!j.a(((I) next).a, string));
        I i2 = (I) next;
        if (i2 == null) {
            return x("unknown tweak '" + string + "'");
        }
        K k2 = K.f3094h;
        K k3 = i2.f3087f;
        String str = i2.f3083b;
        if (k3 != k2) {
            return x("'" + str + "' is an action, not a toggle");
        }
        SimpleDateFormat simpleDateFormat = D.a;
        D.e("set " + str + " -> " + (z2 ? "on" : "off"));
        if (!h.M(context, i2, z2)) {
            return x("could not change " + str + " - is root active?");
        }
        return G(str + " " + (z2 ? "enabled" : "disabled"));
    }

    public static void R(Context context) {
        NotificationManager notificationManager;
        j.e(context, "context");
        if ((Build.VERSION.SDK_INT < 33 || context.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) && (notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class)) != null) {
            notificationManager.createNotificationChannel(new NotificationChannel("tir_welcome", "tiramisu", 3));
            Notification.Builder builder = new Notification.Builder(context, "tir_welcome");
            builder.setSmallIcon(R.drawable.ic_notification).setContentTitle("Welcome to tiramisu").setContentText("root is live. everything is ready.").setAutoCancel(true);
            notificationManager.notify(1, builder.build());
        }
    }

    public static boolean S(Context context, String str, E1.e eVar) {
        Object objT;
        String str2;
        j.e(context, "context");
        h.a = context.getApplicationContext();
        W1.b bVar = W1.b.a;
        if (str == null) {
            try {
                Context applicationContext = context.getApplicationContext();
                j.d(applicationContext, "getApplicationContext(...)");
                objT = bVar.f(applicationContext);
            } catch (Throwable th) {
                objT = h.t(th);
            }
            if (objT instanceof p050s1.h) {
                objT = null;
            }
            str2 = (String) objT;
        } else {
            str2 = str;
        }
        try {
            File file = new File(context.getFilesDir(), "bootanim-staging");
            file.mkdirs();
            File file2 = new File(file, "meta-horizonos.glb");
            File file3 = new File(file, "StartupSoundOverlay.apk");
            File file4 = new File(file, "bootanimation.sh");
            File file5 = new File(file, "bootanim_on");
            InputStream inputStreamOpen = context.getAssets().open("bootanim/tiramisu.glb");
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    j.b(inputStreamOpen);
                    c.o(inputStreamOpen, fileOutputStream);
                    H1.a.n(fileOutputStream, null);
                    H1.a.n(inputStreamOpen, null);
                    InputStream inputStreamOpen2 = context.getAssets().open("bootanim/sound.apk");
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                        try {
                            j.b(inputStreamOpen2);
                            c.o(inputStreamOpen2, fileOutputStream2);
                            H1.a.n(fileOutputStream2, null);
                            H1.a.n(inputStreamOpen2, null);
                            InputStream inputStreamOpen3 = context.getAssets().open("scripts/bootanimation.sh");
                            try {
                                FileOutputStream fileOutputStream3 = new FileOutputStream(file4);
                                try {
                                    j.b(inputStreamOpen3);
                                    c.o(inputStreamOpen3, fileOutputStream3);
                                    H1.a.n(fileOutputStream3, null);
                                    H1.a.n(inputStreamOpen3, null);
                                    K1.j.V(file5, "1");
                                    if (str2 != null) {
                                        bVar.l(context, str2, "mkdir -p /data/local/tmp/.tiramisu", 15);
                                        String absolutePath = file2.getAbsolutePath();
                                        j.d(absolutePath, "getAbsolutePath(...)");
                                        f fVar = new f(bVar.j(context, str2, absolutePath, "/data/local/tmp/meta-horizonos.glb"), "animation");
                                        String absolutePath2 = file3.getAbsolutePath();
                                        j.d(absolutePath2, "getAbsolutePath(...)");
                                        f fVar2 = new f(bVar.j(context, str2, absolutePath2, "/data/local/tmp/StartupSoundOverlay.apk"), "sound overlay");
                                        String absolutePath3 = file4.getAbsolutePath();
                                        j.d(absolutePath3, "getAbsolutePath(...)");
                                        f fVar3 = new f(bVar.j(context, str2, absolutePath3, "/data/local/tmp/bootanimation.sh"), "mount script");
                                        String absolutePath4 = file5.getAbsolutePath();
                                        j.d(absolutePath4, "getAbsolutePath(...)");
                                        List listA0 = p053t1.m.a0(fVar, fVar2, fVar3, new f(bVar.j(context, str2, absolutePath4, "/data/local/tmp/.tiramisu/bootanim_on"), "enable flag"));
                                        ArrayList arrayList = new ArrayList();
                                        for (Object obj : listA0) {
                                            if (((W1.a) ((f) obj).f6499h).a != 0) {
                                                arrayList.add(obj);
                                            }
                                        }
                                        ArrayList arrayList2 = new ArrayList(n.d0(arrayList));
                                        Iterator it = arrayList.iterator();
                                        while (it.hasNext()) {
                                            arrayList2.add((String) ((f) it.next()).f6500i);
                                        }
                                        if (!arrayList2.isEmpty()) {
                                            eVar.i("WARN", "boot animation staging failed: " + l.o0(arrayList2, null, null, null, null, 63));
                                            return false;
                                        }
                                        eVar.i("EXEC", "boot animation staged");
                                    } else {
                                        f fVarK = h.K("mkdir -p /data/local/tmp/.tiramisu && cp '" + file2.getAbsolutePath() + "' /data/local/tmp/meta-horizonos.glb && cp '" + file3.getAbsolutePath() + "' /data/local/tmp/StartupSoundOverlay.apk && cp '" + file4.getAbsolutePath() + "' /data/local/tmp/bootanimation.sh && cp '" + file5.getAbsolutePath() + "' /data/local/tmp/.tiramisu/bootanim_on && chmod 644 /data/local/tmp/meta-horizonos.glb /data/local/tmp/StartupSoundOverlay.apk /data/local/tmp/bootanimation.sh /data/local/tmp/.tiramisu/bootanim_on && echo STAGED");
                                        boolean zBooleanValue = ((Boolean) fVarK.f6499h).booleanValue();
                                        String str3 = (String) fVarK.f6500i;
                                        if (!zBooleanValue || !i.a0(str3, "STAGED", false)) {
                                            eVar.i("WARN", "boot animation staging skipped: ".concat(i.q0(i.r0(str3).toString(), 120)));
                                            return false;
                                        }
                                        eVar.i("EXEC", "boot animation staged");
                                    }
                                    return true;
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        H1.a.n(fileOutputStream3, th2);
                                        throw th3;
                                    }
                                }
                            } catch (Throwable th4) {
                                try {
                                    throw th4;
                                } catch (Throwable th5) {
                                    H1.a.n(inputStreamOpen3, th4);
                                    throw th5;
                                }
                            }
                        } catch (Throwable th6) {
                            try {
                                throw th6;
                            } catch (Throwable th7) {
                                H1.a.n(fileOutputStream2, th6);
                                throw th7;
                            }
                        }
                    } catch (Throwable th8) {
                        try {
                            throw th8;
                        } catch (Throwable th9) {
                            H1.a.n(inputStreamOpen2, th8);
                            throw th9;
                        }
                    }
                } catch (Throwable th10) {
                    try {
                        throw th10;
                    } catch (Throwable th11) {
                        H1.a.n(fileOutputStream, th10);
                        throw th11;
                    }
                }
            } catch (Throwable th12) {
                try {
                    throw th12;
                } catch (Throwable th13) {
                    H1.a.n(inputStreamOpen, th12);
                    throw th13;
                }
            }
        } catch (Throwable th14) {
            eVar.i("WARN", "boot animation staging skipped: " + th14.getMessage());
            return false;
        }
    }

    public static void T(E1.e eVar, AbstractC0167a abstractC0167a, AbstractC0167a abstractC0167a2) {
        try {
            R1.a.h(p056u1.c.e(p056u1.c.d(eVar, abstractC0167a, abstractC0167a2)), m.a, null);
        } catch (Throwable th) {
            abstractC0167a2.d(h.t(th));
            throw th;
        }
    }

    public static void U(int i2, Object[] objArr) {
        j.e(objArr, "array");
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
    }

    public static final void V() {
        throw new IllegalStateException("Size is unspecified");
    }

    public static String W(String str) {
        String string;
        if (str == null || (string = i.r0(str).toString()) == null || string.length() <= 0) {
            return null;
        }
        Pattern patternCompile = Pattern.compile("[A-Za-z0-9_.$/]+");
        j.d(patternCompile, "compile(...)");
        if (patternCompile.matcher(string).matches()) {
            return string;
        }
        return null;
    }

    public static final double X(long j2) {
        return ((j2 >>> 11) * ((double) 2048)) + (j2 & 2047);
    }

    public static final void a(boolean z2, E1.a aVar, r rVar, int i2) {
        int i3;
        int i4 = 0;
        rVar.W(-361453782);
        if ((i2 & 6) == 0) {
            i3 = (rVar.h(z2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.g(aVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && rVar.A()) {
            rVar.P();
        } else {
            InterfaceC0119f0 interfaceC0119f0P = C0114d.P(aVar, rVar);
            rVar.V(-971159753);
            Object objK = rVar.K();
            Z z3 = C0132m.a;
            if (objK == z3) {
                objK = new p005c.c(z2, interfaceC0119f0P);
                rVar.e0(objK);
            }
            p005c.c cVar = (p005c.c) objK;
            rVar.r(false);
            rVar.V(-971159481);
            boolean zG = rVar.g(cVar) | rVar.h(z2);
            Object objK2 = rVar.K();
            if (zG || objK2 == z3) {
                objK2 = new p005c.a(i4, cVar, z2);
                rVar.e0(objK2);
            }
            rVar.r(false);
            C0114d.g((E1.a) objK2, rVar);
            B b2 = p005c.f.a;
            rVar.V(-2068013981);
            C c2 = (C) rVar.l(p005c.f.a);
            rVar.V(1680121597);
            if (c2 == null) {
                View view = (View) rVar.l(AndroidCompositionLocals_androidKt.f4212f);
                j.e(view, "<this>");
                c2 = (C) K1.i.X(K1.i.Z(K1.i.Y(view, p002b.D.f4304k), p002b.D.f4305l));
            }
            rVar.r(false);
            if (c2 == null) {
                Object baseContext = (Context) rVar.l(AndroidCompositionLocals_androidKt.f4208b);
                while (true) {
                    if (!(baseContext instanceof ContextWrapper)) {
                        baseContext = null;
                        break;
                    } else if (baseContext instanceof C) {
                        break;
                    } else {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    }
                }
                c2 = (C) baseContext;
            }
            rVar.r(false);
            if (c2 == null) {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner".toString());
            }
            A a = c2.a();
            InterfaceC0293t interfaceC0293t = (InterfaceC0293t) rVar.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            rVar.V(-971159120);
            boolean zG2 = rVar.g(a) | rVar.g(interfaceC0293t) | rVar.g(cVar);
            Object objK3 = rVar.K();
            if (zG2 || objK3 == z3) {
                objK3 = new R0.f(a, interfaceC0293t, cVar, 5);
                rVar.e0(objK3);
            }
            rVar.r(false);
            C0114d.d(interfaceC0293t, a, (E1.c) objK3, rVar);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new p005c.b(z2, aVar, i2);
        }
    }

    public static final C0416t b(float f2, long j2) {
        return new C0416t(f2, new P(j2));
    }

    public static final void c(o oVar, E1.a aVar, V.o oVar2, C0034x c0034x, r rVar, int i2) {
        int i3;
        V.o oVar3;
        rVar.W(645832757);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.i(aVar) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if ((i2 & 3072) == 0) {
            i4 |= rVar.i(c0034x) ? 2048 : 1024;
        }
        if ((i4 & 1171) == 1170 && rVar.A()) {
            rVar.P();
            oVar3 = oVar2;
        } else {
            V.l lVar = V.l.f3043b;
            p036n.n nVar = (p036n.n) oVar.a.getValue();
            if (!(nVar instanceof p036n.m)) {
                C0152w0 c0152w0T = rVar.t();
                if (c0152w0T != null) {
                    c0152w0T.f2029d = new p036n.a(oVar, aVar, lVar, c0034x, i2, 0);
                    return;
                }
                return;
            }
            boolean zG = rVar.g(nVar);
            Object objK = rVar.K();
            if (zG || objK == C0132m.a) {
                objK = new p036n.h(H1.a.N(((p036n.m) nVar).a));
                rVar.e0(objK);
            }
            p.c((p036n.h) objK, aVar, lVar, c0034x, rVar, i4 & 8176);
            oVar3 = lVar;
        }
        C0152w0 c0152w0T2 = rVar.t();
        if (c0152w0T2 != null) {
            c0152w0T2.f2029d = new p036n.a(oVar, aVar, oVar3, c0034x, i2, 1);
        }
    }

    public static final void d(o oVar, E1.a aVar, C0034x c0034x, V.o oVar2, boolean z2, R.a aVar2, r rVar, int i2) {
        int i3;
        V.o oVar3;
        rVar.W(-84584070);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.i(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.i(c0034x) ? 256 : 128;
        }
        int i4 = i3 | 3072;
        if ((i2 & 24576) == 0) {
            i4 |= rVar.h(z2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= rVar.i(aVar2) ? 131072 : 65536;
        }
        if ((74899 & i4) == 74898 && rVar.A()) {
            rVar.P();
            oVar3 = oVar2;
        } else {
            V.l lVar = V.l.f3043b;
            V.o oVarA = z2 ? z.a(lVar, p036n.g.a, new p036n.e(oVar, null)) : lVar;
            p046r0.H hE = AbstractC0492o.e(V.b.f3021h, true);
            int i5 = rVar.f1964P;
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            V.o oVarD = V.a.d(rVar, oVarA);
            InterfaceC0538j.f6850e.getClass();
            C0542n c0542n = C0537i.f6845b;
            if (!(rVar.a instanceof InterfaceC0116e)) {
                C0114d.H();
                throw null;
            }
            rVar.Y();
            if (rVar.f1963O) {
                rVar.m(c0542n);
            } else {
                rVar.h0();
            }
            C0114d.T(C0537i.f6848e, rVar, hE);
            C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
            C0536h c0536h = C0537i.f6849f;
            if (rVar.f1963O || !j.a(rVar.K(), Integer.valueOf(i5))) {
                B.j.m(i5, rVar, i5, c0536h);
            }
            C0114d.T(C0537i.f6846c, rVar, oVarD);
            aVar2.i(rVar, Integer.valueOf((i4 >> 15) & 14));
            c(oVar, aVar, null, c0034x, rVar, (i4 & 126) | ((i4 << 3) & 7168));
            rVar.r(true);
            oVar3 = lVar;
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new p036n.b(oVar, aVar, c0034x, oVar3, z2, aVar2, i2);
        }
    }

    public static final void e(V.o oVar, r rVar, int i2) {
        int i3;
        rVar.W(-1060086022);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g("tiramisu.gif") ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.g(oVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && rVar.A()) {
            rVar.P();
        } else {
            Context context = (Context) rVar.l(AndroidCompositionLocals_androidKt.f4208b);
            rVar.U(-1828692218);
            Object objK = rVar.K();
            Z z2 = C0132m.a;
            if (objK == z2) {
                try {
                    InputStream inputStreamOpen = context.getAssets().open("tiramisu.gif");
                    try {
                        Movie movieDecodeStream = Movie.decodeStream(inputStreamOpen);
                        H1.a.n(inputStreamOpen, null);
                        objK = movieDecodeStream;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            H1.a.n(inputStreamOpen, th);
                            throw th2;
                        }
                    }
                } catch (Throwable unused) {
                    objK = null;
                }
                rVar.e0(objK);
            }
            Movie movie = (Movie) objK;
            rVar.r(false);
            if (movie == null) {
                C0152w0 c0152w0T = rVar.t();
                if (c0152w0T != null) {
                    c0152w0T.f2029d = new T(oVar, i2, 0);
                    return;
                }
                return;
            }
            rVar.U(-1828688606);
            boolean zI = rVar.i(movie);
            Object objK2 = rVar.K();
            if (zI || objK2 == z2) {
                objK2 = new W1.d(movie, 4);
                rVar.e0(objK2);
            }
            rVar.r(false);
            androidx.compose.ui.viewinterop.a.b((E1.c) objK2, oVar, null, rVar, i3 & 112);
        }
        C0152w0 c0152w0T2 = rVar.t();
        if (c0152w0T2 != null) {
            c0152w0T2.f2029d = new T(oVar, i2, 1);
        }
    }

    public static final long f(int i2) {
        if (i2 > 0) {
            return i2;
        }
        throw new IllegalArgumentException("The span value should be higher than 0".toString());
    }

    public static final void g(p016g0.b bVar, V.o oVar, V.c cVar, p046r0.K k2, float f2, C0310l c0310l, r rVar, int i2) {
        int i3;
        V.c cVar2;
        float f3;
        p046r0.K k3;
        C0310l c0310l2;
        rVar.W(1142754848);
        if ((i2 & 6) == 0) {
            i3 = (rVar.i(bVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.g("Tiramisu") ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.g(oVar) ? 256 : 128;
        }
        int i4 = i3 | 1797120;
        if ((599187 & i4) == 599186 && rVar.A()) {
            rVar.P();
            cVar2 = cVar;
            k3 = k2;
            f3 = f2;
            c0310l2 = c0310l;
        } else {
            cVar2 = V.b.f3025l;
            p046r0.K k4 = C0513k.a;
            rVar.U(1040258775);
            V.l lVar = V.l.f3043b;
            boolean z2 = (i4 & 112) == 32;
            Object objK = rVar.K();
            if (z2 || objK == C0132m.a) {
                objK = new k();
                rVar.e0(objK);
            }
            V.o oVarA = A0.j.a(lVar, false, (E1.c) objK);
            rVar.r(false);
            V.o oVarS = s(oVar.g(oVarA));
            f3 = 1.0f;
            V.o oVarD = androidx.compose.ui.draw.a.d(1.0f, 2, cVar2, oVarS, null, bVar, k4);
            p033m.N n2 = p033m.N.a;
            int i5 = rVar.f1964P;
            V.o oVarD2 = V.a.d(rVar, oVarD);
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            InterfaceC0538j.f6850e.getClass();
            C0542n c0542n = C0537i.f6845b;
            if (!(rVar.a instanceof InterfaceC0116e)) {
                C0114d.H();
                throw null;
            }
            rVar.Y();
            if (rVar.f1963O) {
                rVar.m(c0542n);
            } else {
                rVar.h0();
            }
            C0114d.T(C0537i.f6848e, rVar, n2);
            C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
            C0114d.T(C0537i.f6846c, rVar, oVarD2);
            C0536h c0536h = C0537i.f6849f;
            if (rVar.f1963O || !j.a(rVar.K(), Integer.valueOf(i5))) {
                B.j.m(i5, rVar, i5, c0536h);
            }
            rVar.r(true);
            k3 = k4;
            c0310l2 = null;
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new O(f3, i2, cVar2, oVar, c0310l2, bVar, k3);
        }
    }

    public static final void h(V.o oVar, x xVar, J j2, boolean z2, InterfaceC0485h interfaceC0485h, V.e eVar, C0453m c0453m, boolean z3, E1.c cVar, r rVar, int i2) {
        int i3;
        V.o oVar2;
        boolean z4;
        boolean z5;
        V.e eVar2;
        J j3;
        C0453m c0453mW;
        V.o oVar3;
        J j4;
        boolean z6;
        V.e eVar3;
        C0453m c0453m2;
        boolean z7;
        rVar.W(-740714857);
        int i4 = i2 | 6;
        if ((i2 & 48) == 0) {
            i4 |= rVar.g(xVar) ? 32 : 16;
        }
        int i5 = i4 | 3456;
        if ((i2 & 24576) == 0) {
            i5 |= rVar.g(interfaceC0485h) ? 16384 : 8192;
        }
        int i6 = 196608 | i5;
        if ((1572864 & i2) == 0) {
            i6 = 720896 | i5;
        }
        int i7 = 12582912 | i6;
        if ((100663296 & i2) == 0) {
            i7 |= rVar.i(cVar) ? 67108864 : 33554432;
        }
        if ((38347923 & i7) == 38347922 && rVar.A()) {
            rVar.P();
            oVar3 = oVar;
            j4 = j2;
            z6 = z2;
            eVar3 = eVar;
            c0453m2 = c0453m;
            z7 = z3;
        } else {
            rVar.R();
            if ((i2 & 1) == 0 || rVar.z()) {
                V.l lVar = V.l.f3043b;
                float f2 = 0;
                J j5 = new J(f2, f2, f2, f2);
                i3 = i7 & (-3670017);
                oVar2 = lVar;
                z4 = true;
                z5 = false;
                eVar2 = V.b.f3031s;
                j3 = j5;
                c0453mW = h.w(rVar);
            } else {
                rVar.P();
                i3 = i7 & (-3670017);
                oVar2 = oVar;
                j3 = j2;
                z5 = z2;
                eVar2 = eVar;
                c0453mW = c0453m;
                z4 = z3;
            }
            rVar.s();
            b.r(oVar2, xVar, j3, z5, c0453mW, z4, 0, eVar2, interfaceC0485h, null, null, cVar, rVar, (i3 & 14) | 24576 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 3670016) | ((i3 << 9) & 234881024) | ((i3 << 15) & 1879048192), (i3 >> 18) & 896);
            oVar3 = oVar2;
            j4 = j3;
            z6 = z5;
            eVar3 = eVar2;
            c0453m2 = c0453mW;
            z7 = z4;
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new p048s.b(oVar3, xVar, j4, z6, interfaceC0485h, eVar3, c0453m2, z7, cVar, i2);
        }
    }

    public static final void i(R.a aVar, r rVar, int i2) {
        int i3;
        int i4 = 1;
        rVar.W(674185128);
        if ((i2 & 6) == 0) {
            i3 = (rVar.i(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            AbstractC0146t0 abstractC0146t0 = S.m.a;
            S.k kVar = (S.k) rVar.l(abstractC0146t0);
            Object[] objArr = {kVar};
            S s2 = S.f6967i;
            Q q2 = new Q(kVar, i4);
            A.z zVar = S.o.a;
            A.z zVar2 = new A.z(s2, 8, q2);
            boolean zI = rVar.i(kVar);
            Object objK = rVar.K();
            if (zI || objK == C0132m.a) {
                objK = new Y(kVar, i4);
                rVar.e0(objK);
            }
            Object obj = (p054u.T) c.O(objArr, zVar2, (E1.a) objK, rVar, 0, 4);
            C0114d.a(abstractC0146t0.a(obj), R.f.b(1863926504, new C0081k(obj, 10, aVar), rVar), rVar, 56);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0075h(i2, 7, aVar);
        }
    }

    public static final void j(E1.a aVar, r rVar, int i2) {
        int i3;
        j.e(aVar, "onDone");
        rVar.W(908367157);
        if ((i2 & 6) == 0) {
            i3 = (rVar.i(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            m mVar = m.a;
            rVar.U(560479434);
            boolean z2 = (i3 & 14) == 4;
            Object objK = rVar.K();
            if (z2 || objK == C0132m.a) {
                objK = new U(aVar, null);
                rVar.e0(objK);
            }
            rVar.r(false);
            C0114d.e((E1.e) objK, rVar, mVar);
            e1.a(androidx.compose.foundation.layout.d.f4069c, L.a, rVar, 54);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0240i(i2, 1, aVar);
        }
    }

    public static final int k(int i2, L.d dVar) {
        int i3 = dVar.f2163j - 1;
        int i4 = 0;
        while (i4 < i3) {
            int i5 = ((i3 - i4) / 2) + i4;
            Object[] objArr = dVar.f2161h;
            int i6 = ((C0562h) objArr[i5]).a;
            if (i6 != i2) {
                if (i6 < i2) {
                    i4 = i5 + 1;
                    if (i2 < ((C0562h) objArr[i4]).a) {
                    }
                } else {
                    i3 = i5 - 1;
                }
            }
            return i5;
        }
        return i4;
    }

    public static final boolean l(Y.d dVar, long j2) {
        if (!dVar.f3044h.f3055t) {
            return false;
        }
        C0547t c0547t = (C0547t) AbstractC0534f.t(dVar).D.f1997c;
        if (!c0547t.Q0().f3055t) {
            return false;
        }
        long j3 = c0547t.f6276j;
        long jM = c0547t.m(0L);
        float fD = p003b0.c.d(jM);
        float fE = p003b0.c.e(jM);
        float f2 = ((int) (j3 >> 32)) + fD;
        float f3 = ((int) (j3 & 4294967295L)) + fE;
        float fD2 = p003b0.c.d(j2);
        if (fD > fD2 || fD2 > f2) {
            return false;
        }
        float fE2 = p003b0.c.e(j2);
        return fE <= fE2 && fE2 <= f3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:59:0x012b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0141  */
    /* JADX WARN: Code duplicated, block: B:63:0x0155  */
    /* JADX WARN: Code duplicated, block: B:64:0x015b  */
    /* JADX WARN: Code restructure failed: missing block: B:117:?, code lost:
    
        return x(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:?, code lost:
    
        return G(r9 + " - reloading");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b1, code lost:
    
        if (r2.equals("mount_systemux") == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x016c, code lost:
    
        if (r2.equals("remount_systemux") == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0170, code lost:
    
        r9 = V1.D.a;
        r9 = V1.D.i(r8, true, false, false, r2.equals("remount_systemux"));
        r0 = ((java.lang.Boolean) r9.f6499h).booleanValue();
        r9 = (java.lang.String) r9.f6500i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0186, code lost:
    
        if (r0 != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0188, code lost:
    
        V1.D.e("remount failed: " + r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x019f, code lost:
    
        K(r8);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:59:0x012b, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.os.Bundle m(android.content.Context r8, android.os.Bundle r9) {
        /*
            Method dump skipped, instruction units count: 730
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: S1.a.m(android.content.Context, android.os.Bundle):android.os.Bundle");
    }

    public static final void n(p040o0.b bVar, s sVar) {
        if (q.a(sVar)) {
            p020h1.q qVar = bVar.a;
            p040o0.a[] aVarArr = (p040o0.a[]) qVar.f4861e;
            p053t1.k.a0(aVarArr, 0, aVarArr.length);
            qVar.f4860d = 0;
            p020h1.q qVar2 = bVar.f6102b;
            p040o0.a[] aVarArr2 = (p040o0.a[]) qVar2.f4861e;
            p053t1.k.a0(aVarArr2, 0, aVarArr2.length);
            qVar2.f4860d = 0;
            bVar.f6103c = 0L;
        }
        boolean zC = q.c(sVar);
        long j2 = sVar.f5716b;
        if (!zC) {
            List list = sVar.f5725k;
            if (list == null) {
                list = t.f6911h;
            }
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0426d c0426d = (C0426d) list.get(i2);
                long j3 = c0426d.a;
                long j4 = c0426d.f5689c;
                bVar.a.a(p003b0.c.d(j4), j3);
                bVar.f6102b.a(p003b0.c.e(j4), j3);
            }
            long j5 = sVar.f5726l;
            bVar.a.a(p003b0.c.d(j5), j2);
            bVar.f6102b.a(p003b0.c.e(j5), j2);
        }
        if (q.c(sVar) && j2 - bVar.f6103c > 40) {
            p020h1.q qVar3 = bVar.a;
            p040o0.a[] aVarArr3 = (p040o0.a[]) qVar3.f4861e;
            p053t1.k.a0(aVarArr3, 0, aVarArr3.length);
            qVar3.f4860d = 0;
            p020h1.q qVar4 = bVar.f6102b;
            p040o0.a[] aVarArr4 = (p040o0.a[]) qVar4.f4861e;
            p053t1.k.a0(aVarArr4, 0, aVarArr4.length);
            qVar4.f4860d = 0;
            bVar.f6103c = 0L;
        }
        bVar.f6103c = j2;
    }

    public static void o(Throwable th, Throwable th2) {
        j.e(th, "<this>");
        j.e(th2, "exception");
        if (th != th2) {
            Integer num = B1.a.a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = A1.a.a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[LOOP:0: B:27:0x006b->B:31:0x0078, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0055 A[EDGE_INSN: B:35:0x0055->B:23:0x0055 BREAK  A[LOOP:0: B:27:0x006b->B:31:0x0078], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005f -> B:26:0x0062). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.lang.Object p(p037n0.D r7, p062w1.d r8) {
        /*
            boolean r0 = r8 instanceof p039o.L
            if (r0 == 0) goto L13
            r0 = r8
            o.L r0 = (p039o.L) r0
            int r1 = r0.f5864m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5864m = r1
            goto L18
        L13:
            o.L r0 = new o.L
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f5863l
            x1.a r1 = p065x1.a.f7495h
            int r2 = r0.f5864m
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            n0.D r7 = r0.f5862k
            S0.h.R(r8)
            goto L62
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            S0.h.R(r8)
            n0.F r8 = r7.f5673l
            n0.i r8 = r8.f5684z
            java.util.List r8 = r8.a
            int r2 = r8.size()
            r5 = r4
        L40:
            if (r5 >= r2) goto L51
            java.lang.Object r6 = r8.get(r5)
            n0.s r6 = (p037n0.s) r6
            boolean r6 = r6.f5718d
            if (r6 == 0) goto L4e
            r8 = r3
            goto L52
        L4e:
            int r5 = r5 + 1
            goto L40
        L51:
            r8 = r4
        L52:
            r8 = r8 ^ r3
            if (r8 != 0) goto L7b
        L55:
            n0.j r8 = p037n0.j.f5708j
            r0.f5862k = r7
            r0.f5864m = r3
            java.lang.Object r8 = r7.a(r8, r0)
            if (r8 != r1) goto L62
            return r1
        L62:
            n0.i r8 = (p037n0.i) r8
            java.util.List r8 = r8.a
            int r2 = r8.size()
            r5 = r4
        L6b:
            if (r5 >= r2) goto L7b
            java.lang.Object r6 = r8.get(r5)
            n0.s r6 = (p037n0.s) r6
            boolean r6 = r6.f5718d
            if (r6 == 0) goto L78
            goto L55
        L78:
            int r5 = r5 + 1
            goto L6b
        L7b:
            s1.m r7 = p050s1.m.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: S1.a.p(n0.D, w1.d):java.lang.Object");
    }

    public static final Object q(F f2, E1.e eVar, p062w1.d dVar) {
        Object objI0 = f2.I0(new M(dVar.v(), eVar, null), dVar);
        return objI0 == p065x1.a.f7495h ? objI0 : m.a;
    }

    public static final V.o r(V.o oVar, p006c0.N n2) {
        return androidx.compose.ui.graphics.a.b(oVar, 0.0f, 0.0f, n2, true, 124927);
    }

    public static final V.o s(V.o oVar) {
        return androidx.compose.ui.graphics.a.b(oVar, 0.0f, 0.0f, null, true, 126975);
    }

    public static final InterfaceC0119f0 t(p044q.j jVar, r rVar, int i2) {
        Object objK = rVar.K();
        Z z2 = C0132m.a;
        if (objK == z2) {
            objK = C0114d.M(Boolean.FALSE, Z.f1892m);
            rVar.e0(objK);
        }
        InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) objK;
        boolean z3 = (((i2 & 14) ^ 6) > 4 && rVar.g(jVar)) || (i2 & 6) == 4;
        Object objK2 = rVar.K();
        if (z3 || objK2 == z2) {
            objK2 = new p044q.f(jVar, interfaceC0119f0, null);
            rVar.e0(objK2);
        }
        C0114d.e((E1.e) objK2, rVar, jVar);
        return interfaceC0119f0;
    }

    public static p020h1.s u(Context context) {
        ProviderInfo providerInfo;
        p001a1.b bVar;
        ApplicationInfo applicationInfo;
        PackageManager packageManager = context.getPackageManager();
        h.q(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            bVar = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArr = packageManager.getPackageInfo(str2, 64).signatures;
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArr) {
                    arrayList.add(signature.toByteArray());
                }
                bVar = new p001a1.b(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e2) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e2);
                bVar = null;
            }
        }
        if (bVar == null) {
            return null;
        }
        return new p020h1.s(new p020h1.r(context, bVar));
    }

    public static final float v(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f2 = 0.0f;
        for (int i2 = 0; i2 < length; i2++) {
            f2 += fArr[i2] * fArr2[i2];
        }
        return f2;
    }

    public static final boolean w(int i2, int i3) {
        return i2 == i3;
    }

    public static Bundle x(String str) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("ok", false);
        bundle.putString("error", str);
        bundle.putString("message", str);
        return bundle;
    }

    public static final int y(int i2, Object obj, InterfaceC0578y interfaceC0578y) {
        int iC;
        return (obj == null || interfaceC0578y.a() == 0 || (i2 < interfaceC0578y.a() && obj.equals(interfaceC0578y.b(i2))) || (iC = interfaceC0578y.c(obj)) == -1) ? i2 : iC;
    }

    public abstract C0023l A();

    public Object B(int i2) {
        Object objK;
        C0562h c0562hF = A().f(i2);
        int i3 = i2 - c0562hF.a;
        E1.c key = ((p054u.r) c0562hF.f6998c).getKey();
        return (key == null || (objK = key.k(Integer.valueOf(i3))) == null) ? new C0560f(i2) : objK;
    }

    public Object z(int i2) {
        C0562h c0562hF = A().f(i2);
        return ((p054u.r) c0562hF.f6998c).a().k(Integer.valueOf(i2 - c0562hF.a));
    }
}
