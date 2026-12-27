package S0;

import A.F;
import C.C0012a;
import C.H;
import C.S;
import C.d0;
import G.AbstractC0098y;
import G.C0096w;
import G.E0;
import G.G0;
import G.L;
import G.y0;
import J.AbstractC0146t0;
import J.C0114d;
import J.C0129k0;
import J.C0132m;
import J.C0135n0;
import J.C0136o;
import J.C0152w0;
import J.InterfaceC0116e;
import J.InterfaceC0119f0;
import J.InterfaceC0142r0;
import J.W0;
import J.Z;
import M1.C0183q;
import M1.InterfaceC0190y;
import V1.C0216h;
import V1.D;
import V1.I;
import V1.M;
import Y1.AbstractC0264u0;
import Y1.C0227b0;
import Y1.C0246l;
import Y1.C0254p;
import Y1.C0267w;
import Y1.Q;
import Y1.T;
import Y1.b1;
import Y1.c1;
import Y1.e1;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import konata.app.R;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p006c0.AbstractC0313o;
import p006c0.C0304f;
import p006c0.C0314p;
import p006c0.C0316s;
import p006c0.P;
import p019h0.AbstractC0337b;
import p019h0.C0339d;
import p019h0.C0340e;
import p019h0.C0341f;
import p019h0.G;
import p019h0.J;
import p030l.AbstractC0377e;
import p030l.C0396y;
import p033m.AbstractC0421y;
import p033m.C0410m;
import p033m.e0;
import p033m.f0;
import p033m.g0;
import p033m.h0;
import p033m.n0;
import p039o.C0453m;
import p039o.InterfaceC0456n0;
import p039o.N;
import p045r.AbstractC0488k;
import p045r.AbstractC0492o;
import p045r.AbstractC0497u;
import p045r.C0479b;
import p045r.C0484g;
import p045r.C0487j;
import p045r.C0499w;
import p045r.C0500x;
import p045r.InterfaceC0483f;
import p045r.InterfaceC0485h;
import p045r.O;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;
import p053t1.C0554a;
import p054u.C0567m;
import p054u.C0577x;
import p054u.InterfaceC0578y;
import p055u0.AbstractC0596i0;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static volatile Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile String f2782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static long f2783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Method f2784d;

    public static boolean A() {
        try {
            if (f2784d == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f2784d == null) {
                f2783c = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f2784d = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f2784d.invoke(null, Long.valueOf(f2783c))).booleanValue();
        } catch (Exception e2) {
            if (!(e2 instanceof InvocationTargetException)) {
                Log.v("Trace", "Unable to call isTagEnabled via reflection", e2);
                return false;
            }
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static final boolean B(String str) {
        if (L1.i.g0(str)) {
            return false;
        }
        if (L1.i.a0(str, "Events injected", true)) {
            return true;
        }
        return (!L1.i.a0(str, "Starting:", true) || L1.i.a0(str, "Error:", true) || L1.i.a0(str, "Exception", true)) ? false : true;
    }

    public static MappedByteBuffer C(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static final int D(p051t.o oVar, N n2) {
        return (int) (n2 == N.f5872h ? oVar.f6586q & 4294967295L : oVar.f6586q >> 32);
    }

    public static final void E(Context context) {
        F1.j.e(context, "context");
        new Thread(new V1.A(context.getApplicationContext(), 0)).start();
    }

    public static p050s1.f H(Context context, String str) {
        Object objT;
        String str2;
        CharSequence charSequenceSubSequence;
        String str3;
        W1.b bVar = W1.b.a;
        f2782b = null;
        Context applicationContext = context.getApplicationContext();
        try {
            F1.j.b(applicationContext);
            objT = bVar.f(applicationContext);
        } catch (Throwable th) {
            objT = t(th);
        }
        if (objT instanceof p050s1.h) {
            objT = null;
        }
        String str4 = (String) objT;
        if (str4 != null) {
            byte[] bytes = str.getBytes(L1.a.a);
            F1.j.d(bytes, "getBytes(...)");
            String str5 = "f=/data/local/tmp/.tcmd.$$; printf '%s' '" + Base64.encodeToString(bytes, 2) + "' | base64 -d > \"$f\" || { echo __TIRAMISU_RC=126; rm -f \"$f\"; exit 126; }; if command -v su >/dev/null 2>&1; then su -c \"sh '$f'\"; elif [ -x /data/adb/ksu/bin/su ]; then /data/adb/ksu/bin/su -c \"sh '$f'\"; elif [ -x /data/local/tmp/su ]; then /data/local/tmp/su -c \"sh '$f'\"; elif [ -x /system/bin/su ]; then /system/bin/su -c \"sh '$f'\"; elif [ -x /system/xbin/su ]; then /system/xbin/su -c \"sh '$f'\"; else echo 'su not found' >&2; rc=127; fi; rc=${rc:-$?}; rm -f \"$f\"; echo \"__TIRAMISU_RC=$rc\"; exit \"$rc\"";
            F1.j.b(applicationContext);
            W1.a aVarL = bVar.l(applicationContext, str4, str5, 30);
            Pattern patternCompile = Pattern.compile("__TIRAMISU_RC=(-?\\d+)");
            F1.j.d(patternCompile, "compile(...)");
            String str6 = aVarL.f3205b;
            F1.j.e(str6, "input");
            Matcher matcher = patternCompile.matcher(str6);
            F1.j.d(matcher, "matcher(...)");
            L1.e eVarG = p031l0.c.g(matcher, 0, str6);
            Integer numY = (eVarG == null || (str3 = (String) ((L1.d) eVarG.a()).get(1)) == null) ? null : L1.p.Y(str3);
            String str7 = aVarL.f3205b;
            Pattern patternCompile2 = Pattern.compile("\\s*__TIRAMISU_RC=-?\\d+\\s*$");
            F1.j.d(patternCompile2, "compile(...)");
            F1.j.e(str7, "input");
            String strReplaceAll = patternCompile2.matcher(str7).replaceAll("");
            F1.j.d(strReplaceAll, "replaceAll(...)");
            char[] cArr = {'\r', '\n'};
            int length = strReplaceAll.length() - 1;
            if (length < 0) {
                charSequenceSubSequence = "";
                break;
            }
            while (true) {
                int i2 = length - 1;
                char cCharAt = strReplaceAll.charAt(length);
                int i3 = 0;
                while (true) {
                    if (i3 >= 2) {
                        i3 = -1;
                        break;
                    }
                    if (cCharAt == cArr[i3]) {
                        break;
                    }
                    i3++;
                }
                if (i3 < 0) {
                    charSequenceSubSequence = strReplaceAll.subSequence(0, length + 1);
                    break;
                }
                if (i2 < 0) {
                    charSequenceSubSequence = "";
                    break;
                }
                length = i2;
            }
            String string = charSequenceSubSequence.toString();
            if (numY != null && numY.intValue() == 0) {
                return new p050s1.f(Boolean.TRUE, string);
            }
            if (aVarL.a == -9 || (numY == null && L1.i.g0(aVarL.f3205b))) {
                str2 = "root adb command timed out";
            } else if (numY != null) {
                str2 = "adb su exited " + numY + (L1.i.g0(string) ^ true ? ": ".concat(L1.i.q0(L1.i.r0(string).toString(), 160)) : "");
            } else {
                str2 = "adb root failed (exit " + aVarL.a + ")" + (L1.i.g0(string) ^ true ? ": ".concat(L1.i.q0(L1.i.r0(string).toString(), 160)) : "");
            }
        } else {
            str2 = "adb not connected";
        }
        p050s1.f fVarU = u(str);
        boolean zBooleanValue = ((Boolean) fVarU.f6499h).booleanValue();
        String str8 = (String) fVarU.f6500i;
        if (zBooleanValue) {
            f2782b = null;
            return new p050s1.f(Boolean.TRUE, str8);
        }
        String string2 = L1.i.r0(str8).toString();
        String str9 = string2.length() > 0 ? string2 : null;
        if (str9 == null) {
            str9 = "local su unavailable or failed";
        }
        List listA0 = p053t1.m.a0(str2, str9);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA0) {
            if (!L1.i.g0((String) obj)) {
                arrayList.add(obj);
            }
        }
        f2782b = L1.i.q0(p053t1.l.o0(arrayList, " / ", null, null, null, 62), 240);
        Boolean bool = Boolean.FALSE;
        if (!L1.i.g0(str8)) {
            str2 = str8;
        }
        return new p050s1.f(bool, str2);
    }

    public static boolean I(Context context, I i2) {
        String str;
        F1.j.e(i2, "tweak");
        Context applicationContext = context.getApplicationContext();
        a = applicationContext;
        try {
            F1.j.b(applicationContext);
            v(applicationContext);
        } catch (Throwable th) {
            t(th);
        }
        boolean zJ = J(i2.f3090i);
        if (!zJ && ((str = f2782b) == null || L1.i.g0(str))) {
            f2782b = i2.f3083b + " failed - is root active?";
        }
        return zJ;
    }

    public static boolean J(String str) {
        F1.j.e(str, "cmd");
        if (a != null) {
            return ((Boolean) K(str).f6499h).booleanValue();
        }
        f2782b = "app context not initialized";
        return false;
    }

    public static p050s1.f K(String str) {
        F1.j.e(str, "cmd");
        Context context = a;
        if (context == null) {
            return new p050s1.f(Boolean.FALSE, "");
        }
        try {
            p050s1.f fVarH = H(context, str);
            Boolean bool = (Boolean) fVarH.f6499h;
            boolean zBooleanValue = bool.booleanValue();
            String str2 = (String) fVarH.f6500i;
            if (zBooleanValue) {
                V1.y.a(true);
            } else if (((Boolean) V1.y.f3175b.getValue()).booleanValue()) {
                String str3 = f2782b;
                if (((Boolean) H(context, "id").f6499h).booleanValue()) {
                    f2782b = str3;
                } else {
                    V1.y.a(false);
                }
            } else {
                V1.y.a(false);
            }
            return new p050s1.f(bool, str2);
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = th.getClass().getSimpleName();
            }
            f2782b = message;
            return new p050s1.f(Boolean.FALSE, "");
        }
    }

    public static final V.o L(V.o oVar, InterfaceC0456n0 interfaceC0456n0, N n2, boolean z2, boolean z3, C0453m c0453m, p044q.j jVar, J.r rVar) {
        h0 h0Var;
        Context context = (Context) rVar.l(AndroidCompositionLocals_androidKt.f4208b);
        f0 f0Var = (f0) rVar.l(g0.a);
        if (f0Var != null) {
            rVar.U(1586021609);
            boolean zG = rVar.g(context) | rVar.g(f0Var);
            Object objK = rVar.K();
            if (zG || objK == C0132m.a) {
                objK = new C0410m(context, f0Var);
                rVar.e0(objK);
            }
            rVar.r(false);
            h0Var = (C0410m) objK;
        } else {
            rVar.U(1586120933);
            rVar.r(false);
            h0Var = e0.f5479j;
        }
        N n3 = N.f5872h;
        V.o oVarG = oVar.g(n2 == n3 ? AbstractC0421y.f5586c : AbstractC0421y.f5585b).g(h0Var.d());
        boolean z4 = !z3;
        if (((O0.k) rVar.l(AbstractC0596i0.f7270l)) == O0.k.f2389i && n2 != n3) {
            z4 = z3;
        }
        return androidx.compose.foundation.gestures.a.b(oVarG, interfaceC0456n0, n2, h0Var, z2, z4, c0453m, jVar, null);
    }

    public static boolean M(Context context, I i2, boolean z2) {
        F1.j.e(i2, "tweak");
        Context applicationContext = context.getApplicationContext();
        a = applicationContext;
        try {
            F1.j.b(applicationContext);
            v(applicationContext);
        } catch (Throwable th) {
            t(th);
        }
        boolean zJ = J(z2 ? i2.f3088g : i2.f3089h);
        if (zJ) {
            F1.j.b(applicationContext);
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("tiramisu_tweaks", 0);
            F1.j.d(sharedPreferences, "getSharedPreferences(...)");
            sharedPreferences.edit().putBoolean(i2.a, z2).putBoolean("_applied_" + i2.a, z2).apply();
            SimpleDateFormat simpleDateFormat = D.a;
            D.e(i2.f3083b + " " + (z2 ? "enabled" : "disabled"));
        } else {
            String str = f2782b;
            if (str == null || L1.i.g0(str)) {
                String str2 = z2 ? "enable" : "disable";
                f2782b = "could not " + str2 + " " + i2.f3083b;
            }
        }
        return zJ;
    }

    public static Set P(Object... objArr) {
        int length = objArr.length;
        if (length == 0) {
            return p053t1.v.f6913h;
        }
        if (length != 1) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(p053t1.x.b0(objArr.length));
            p053t1.k.f0(objArr, linkedHashSet);
            return linkedHashSet;
        }
        Set setSingleton = Collections.singleton(objArr[0]);
        F1.j.d(setSingleton, "singleton(...)");
        return setSingleton;
    }

    public static final long Q(float f2, long j2) {
        return S1.b.m(Math.max(0.0f, p003b0.a.b(j2) - f2), Math.max(0.0f, p003b0.a.c(j2) - f2));
    }

    public static final void R(Object obj) {
        if (obj instanceof p050s1.h) {
            throw ((p050s1.h) obj).f6501h;
        }
    }

    public static final String S(float f2) {
        if (Float.isNaN(f2)) {
            return "NaN";
        }
        if (Float.isInfinite(f2)) {
            return f2 < 0.0f ? "-Infinity" : "Infinity";
        }
        int iMax = Math.max(1, 0);
        float fPow = (float) Math.pow(10.0f, iMax);
        float f3 = f2 * fPow;
        int i2 = (int) f3;
        if (f3 - i2 >= 0.5f) {
            i2++;
        }
        float f4 = i2 / fPow;
        return iMax > 0 ? String.valueOf(f4) : String.valueOf((int) f4);
    }

    public static final void a(final Q q2, final String str, final String str2, final boolean z2, final E1.a aVar, final E1.a aVar2, final E1.c cVar, final R.a aVar3, J.r rVar, final int i2) {
        int i3;
        F1.j.e(q2, "dest");
        F1.j.e(str, "title");
        F1.j.e(aVar, "onBack");
        F1.j.e(aVar2, "onConfig");
        F1.j.e(cVar, "onSelect");
        rVar.W(-1198257256);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(q2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.g(str2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar.h(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= rVar.i(aVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= rVar.i(aVar2) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= rVar.i(cVar) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= rVar.i(aVar3) ? 8388608 : 4194304;
        }
        if ((i3 & 4793491) == 4793490 && rVar.A()) {
            rVar.P();
        } else {
            p000a0.h hVar = (p000a0.h) rVar.l(AbstractC0596i0.f7265g);
            rVar.U(-257289301);
            boolean zI = rVar.i(hVar);
            Object objK = rVar.K();
            if (zI || objK == C0132m.a) {
                objK = new Y1.r(hVar, null);
                rVar.e0(objK);
            }
            rVar.r(false);
            C0114d.e((E1.e) objK, rVar, q2);
            e1.a(androidx.compose.foundation.layout.d.f4069c, R.f.b(-937545513, new C0267w(1, aVar, aVar2, cVar, aVar3, q2, str, str2, z2), rVar), rVar, 54);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new E1.e() { // from class: Y1.o
                @Override // E1.e
                public final Object i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iW = C0114d.W(i2 | 1);
                    R.a aVar4 = (R.a) aVar3;
                    S0.h.a(q2, str, str2, z2, aVar, aVar2, cVar, aVar4, (J.r) obj, iW);
                    return p050s1.m.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0328  */
    /* JADX WARN: Code duplicated, block: B:171:0x0458  */
    /* JADX WARN: Code duplicated, block: B:172:0x045d  */
    /* JADX WARN: Code duplicated, block: B:175:0x046d  */
    /* JADX WARN: Code duplicated, block: B:177:0x0470  */
    /* JADX WARN: Code duplicated, block: B:178:0x0473  */
    /* JADX WARN: Code duplicated, block: B:179:0x0476  */
    /* JADX WARN: Code duplicated, block: B:182:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:183:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:188:0x04d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:189:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:190:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:196:0x04fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:197:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:198:0x0504  */
    /* JADX WARN: Code duplicated, block: B:201:0x0514  */
    /* JADX WARN: Code duplicated, block: B:202:0x0517  */
    /* JADX WARN: Code duplicated, block: B:25:0x0085  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e2  */
    public static final void b(int i2, J.r rVar) throws XmlPullParserException, IOException {
        TypedValue typedValue;
        boolean z2;
        p016g0.b aVar;
        TypedArray typedArray;
        boolean z3;
        long jC;
        int i3;
        int i4;
        char c2;
        int i5;
        TypedArray typedArrayObtainStyledAttributes;
        int i6;
        TypedArray typedArrayObtainStyledAttributes2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        Shader shader;
        AbstractC0313o p;
        int i13;
        Shader shader2;
        AbstractC0313o p2;
        int i14;
        TypedArray typedArrayObtainStyledAttributes3;
        ColorStateList colorStateListA;
        int i15 = 1;
        rVar.W(1941713577);
        if (i2 == 0 && rVar.A()) {
            rVar.P();
        } else {
            Context context = (Context) rVar.l(AndroidCompositionLocals_androidKt.f4208b);
            rVar.l(AndroidCompositionLocals_androidKt.a);
            Resources resources = context.getResources();
            p067y0.d dVar = (p067y0.d) rVar.l(AndroidCompositionLocals_androidKt.f4210d);
            synchronized (dVar) {
                typedValue = (TypedValue) dVar.a.f(R.drawable.ic_tiramisu_logo);
                if (typedValue == null) {
                    typedValue = new TypedValue();
                    resources.getValue(R.drawable.ic_tiramisu_logo, typedValue, true);
                    p021i.q qVar = dVar.a;
                    int iD = qVar.d(R.drawable.ic_tiramisu_logo);
                    Object[] objArr = qVar.f4928c;
                    Object obj = objArr[iD];
                    qVar.f4927b[iD] = R.drawable.ic_tiramisu_logo;
                    objArr[iD] = typedValue;
                }
            }
            CharSequence charSequence = typedValue.string;
            if (charSequence == null) {
                z2 = false;
            } else {
                if (charSequence instanceof String ? ((String) charSequence).endsWith(".xml") : L1.i.k0(charSequence, charSequence.length() - 4, ".xml", 0, 4, false)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                rVar.U(-803040357);
                Resources.Theme theme = context.getTheme();
                int i16 = typedValue.changingConfigurations;
                p067y0.c cVar = (p067y0.c) rVar.l(AndroidCompositionLocals_androidKt.f4209c);
                p067y0.b bVar = new p067y0.b(theme);
                WeakReference weakReference = (WeakReference) cVar.a.get(bVar);
                p067y0.a aVar2 = weakReference != null ? (p067y0.a) weakReference.get() : null;
                if (aVar2 == null) {
                    XmlResourceParser xml = resources.getXml(R.drawable.ic_tiramisu_logo);
                    int next = xml.next();
                    while (next != 2 && next != 1) {
                        next = xml.next();
                    }
                    if (next != 2) {
                        throw new XmlPullParserException("No start tag found");
                    }
                    if (!F1.j.a(xml.getName(), "vector")) {
                        throw new IllegalArgumentException("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
                    }
                    AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                    p022i0.a aVar3 = new p022i0.a(xml);
                    int[] iArr = p022i0.b.a;
                    TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr) : theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr, 0, 0);
                    aVar3.c(typedArrayObtainAttributes.getChangingConfigurations());
                    if (W0.b.a(xml, "autoMirrored")) {
                        typedArray = typedArrayObtainAttributes;
                        z3 = typedArray.getBoolean(5, false);
                    } else {
                        z3 = false;
                        typedArray = typedArrayObtainAttributes;
                    }
                    aVar3.c(typedArray.getChangingConfigurations());
                    float fB = aVar3.b(typedArray, "viewportWidth", 7, 0.0f);
                    float fB2 = aVar3.b(typedArray, "viewportHeight", 8, 0.0f);
                    if (fB <= 0.0f) {
                        throw new XmlPullParserException(typedArray.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
                    }
                    if (fB2 <= 0.0f) {
                        throw new XmlPullParserException(typedArray.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
                    }
                    int i17 = 3;
                    float dimension = typedArray.getDimension(3, 0.0f);
                    aVar3.c(typedArray.getChangingConfigurations());
                    float dimension2 = typedArray.getDimension(2, 0.0f);
                    aVar3.c(typedArray.getChangingConfigurations());
                    if (typedArray.hasValue(1)) {
                        TypedValue typedValue2 = new TypedValue();
                        typedArray.getValue(1, typedValue2);
                        if (typedValue2.type == 2) {
                            jC = C0316s.f4449g;
                        } else {
                            if (W0.b.a(xml, "tint")) {
                                TypedValue typedValue3 = new TypedValue();
                                typedArray.getValue(1, typedValue3);
                                int i18 = typedValue3.type;
                                if (i18 == 2) {
                                    throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue3);
                                }
                                if (i18 < 28 || i18 > 31) {
                                    Resources resources2 = typedArray.getResources();
                                    int resourceId = typedArray.getResourceId(1, 0);
                                    ThreadLocal threadLocal = W0.c.a;
                                    try {
                                        colorStateListA = W0.c.a(resources2, resources2.getXml(resourceId), theme);
                                    } catch (Exception e2) {
                                        Log.e("CSLCompat", "Failed to inflate ColorStateList.", e2);
                                        colorStateListA = null;
                                    }
                                } else {
                                    colorStateListA = ColorStateList.valueOf(typedValue3.data);
                                }
                            } else {
                                colorStateListA = null;
                            }
                            aVar3.c(typedArray.getChangingConfigurations());
                            jC = colorStateListA != null ? p006c0.I.c(colorStateListA.getDefaultColor()) : C0316s.f4449g;
                        }
                    } else {
                        jC = C0316s.f4449g;
                    }
                    long j2 = jC;
                    int i19 = typedArray.getInt(6, -1);
                    aVar3.c(typedArray.getChangingConfigurations());
                    if (i19 == -1) {
                        i3 = 5;
                    } else if (i19 == 3) {
                        i3 = 3;
                    } else if (i19 == 5) {
                        i3 = 5;
                    } else if (i19 != 9) {
                        switch (i19) {
                            case 14:
                                i3 = 13;
                                break;
                            case 15:
                                i3 = 14;
                                break;
                            case 16:
                                i3 = 12;
                                break;
                            default:
                                i3 = 5;
                                break;
                        }
                    } else {
                        i3 = 9;
                    }
                    float f2 = dimension / resources.getDisplayMetrics().density;
                    float f3 = dimension2 / resources.getDisplayMetrics().density;
                    typedArray.recycle();
                    C0340e c0340e = new C0340e(null, f2, f3, fB, fB2, j2, i3, z3, 1);
                    int i20 = 0;
                    while (xml.getEventType() != i15 && (xml.getDepth() >= i15 || xml.getEventType() != i17)) {
                        XmlPullParser xmlPullParser = aVar3.a;
                        int eventType = xmlPullParser.getEventType();
                        if (eventType == 2) {
                            Resources resources3 = resources;
                            i16 = i16;
                            xml = xml;
                            C0340e c0340e2 = c0340e;
                            cVar = cVar;
                            bVar = bVar;
                            String name = xmlPullParser.getName();
                            if (name != null) {
                                int iHashCode = name.hashCode();
                                List listX = p053t1.t.f6911h;
                                F f4 = aVar3.f4978c;
                                if (iHashCode != -1649314686) {
                                    if (iHashCode == 3433509) {
                                        c0340e = c0340e2;
                                        resources = resources3;
                                        if (name.equals("path")) {
                                            int[] iArr2 = p022i0.b.f4980c;
                                            if (theme == null) {
                                                typedArrayObtainStyledAttributes2 = resources.obtainAttributes(attributeSetAsAttributeSet, iArr2);
                                                i6 = 0;
                                            } else {
                                                i6 = 0;
                                                typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr2, 0, 0);
                                            }
                                            aVar3.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                            if (!W0.b.a(xmlPullParser, "pathData")) {
                                                throw new IllegalArgumentException("No path data available");
                                            }
                                            String string = typedArrayObtainStyledAttributes2.getString(i6);
                                            aVar3.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                            String str = string == null ? "" : string;
                                            String string2 = typedArrayObtainStyledAttributes2.getString(2);
                                            aVar3.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                            if (string2 == null) {
                                                int i21 = G.a;
                                            } else {
                                                listX = F.x(f4, string2);
                                            }
                                            List list = listX;
                                            O.m mVarA = aVar3.a(typedArrayObtainStyledAttributes2, theme, "fillColor", 1);
                                            float fB3 = aVar3.b(typedArrayObtainStyledAttributes2, "fillAlpha", 12, 1.0f);
                                            int i22 = !W0.b.a(aVar3.a, "strokeLineCap") ? -1 : typedArrayObtainStyledAttributes2.getInt(8, -1);
                                            aVar3.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                            if (i22 != 0) {
                                                if (i22 != 1) {
                                                    i7 = 2;
                                                    if (i22 == 2) {
                                                        i8 = 2;
                                                    }
                                                } else {
                                                    i7 = 2;
                                                    i8 = 1;
                                                }
                                                if (W0.b.a(aVar3.a, "strokeLineJoin")) {
                                                    c2 = '\t';
                                                    i9 = typedArrayObtainStyledAttributes2.getInt(9, -1);
                                                } else {
                                                    i9 = -1;
                                                    c2 = '\t';
                                                }
                                                aVar3.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                                if (i9 != 0) {
                                                    i10 = 0;
                                                } else if (i9 != 1) {
                                                    i10 = i7;
                                                } else {
                                                    i10 = 1;
                                                }
                                                float fB4 = aVar3.b(typedArrayObtainStyledAttributes2, "strokeMiterLimit", 10, 1.0f);
                                                i17 = 3;
                                                O.m mVarA2 = aVar3.a(typedArrayObtainStyledAttributes2, theme, "strokeColor", 3);
                                                float fB5 = aVar3.b(typedArrayObtainStyledAttributes2, "strokeAlpha", 11, 1.0f);
                                                float fB6 = aVar3.b(typedArrayObtainStyledAttributes2, "strokeWidth", 4, 1.0f);
                                                float fB7 = aVar3.b(typedArrayObtainStyledAttributes2, "trimPathEnd", 6, 1.0f);
                                                float fB8 = aVar3.b(typedArrayObtainStyledAttributes2, "trimPathOffset", 7, 0.0f);
                                                float fB9 = aVar3.b(typedArrayObtainStyledAttributes2, "trimPathStart", 5, 0.0f);
                                                if (W0.b.a(aVar3.a, "fillType")) {
                                                    i11 = typedArrayObtainStyledAttributes2.getInt(13, 0);
                                                } else {
                                                    i11 = 0;
                                                }
                                                aVar3.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                                typedArrayObtainStyledAttributes2.recycle();
                                                i12 = mVarA.a;
                                                shader = (Shader) mVarA.f2368b;
                                                if (shader == null && i12 == 0) {
                                                    p = null;
                                                } else if (shader != null) {
                                                    p = new C0314p(shader);
                                                } else {
                                                    p = new P(p006c0.I.c(i12));
                                                }
                                                i13 = mVarA2.a;
                                                shader2 = (Shader) mVarA2.f2368b;
                                                if (shader2 == null && i13 == 0) {
                                                    p2 = null;
                                                } else if (shader2 != null) {
                                                    p2 = new C0314p(shader2);
                                                } else {
                                                    p2 = new P(p006c0.I.c(i13));
                                                }
                                                if (i11 == 0) {
                                                    i14 = 0;
                                                } else {
                                                    i14 = 1;
                                                }
                                                c0340e.c();
                                                ArrayList arrayList = c0340e.f4741i;
                                                ((C0339d) arrayList.get(arrayList.size() - 1)).f4733j.add(new J(str, list, i14, p, fB3, p2, fB5, fB6, i8, i10, fB4, fB9, fB7, fB8));
                                            } else {
                                                i7 = 2;
                                            }
                                            i8 = 0;
                                            if (W0.b.a(aVar3.a, "strokeLineJoin")) {
                                                i9 = -1;
                                                c2 = '\t';
                                            } else {
                                                c2 = '\t';
                                                i9 = typedArrayObtainStyledAttributes2.getInt(9, -1);
                                            }
                                            aVar3.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                            if (i9 != 0) {
                                                i10 = 0;
                                            } else if (i9 != 1) {
                                                i10 = i7;
                                            } else {
                                                i10 = 1;
                                            }
                                            float fB10 = aVar3.b(typedArrayObtainStyledAttributes2, "strokeMiterLimit", 10, 1.0f);
                                            i17 = 3;
                                            O.m mVarA3 = aVar3.a(typedArrayObtainStyledAttributes2, theme, "strokeColor", 3);
                                            float fB11 = aVar3.b(typedArrayObtainStyledAttributes2, "strokeAlpha", 11, 1.0f);
                                            float fB12 = aVar3.b(typedArrayObtainStyledAttributes2, "strokeWidth", 4, 1.0f);
                                            float fB13 = aVar3.b(typedArrayObtainStyledAttributes2, "trimPathEnd", 6, 1.0f);
                                            float fB14 = aVar3.b(typedArrayObtainStyledAttributes2, "trimPathOffset", 7, 0.0f);
                                            float fB15 = aVar3.b(typedArrayObtainStyledAttributes2, "trimPathStart", 5, 0.0f);
                                            if (W0.b.a(aVar3.a, "fillType")) {
                                                i11 = 0;
                                            } else {
                                                i11 = typedArrayObtainStyledAttributes2.getInt(13, 0);
                                            }
                                            aVar3.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                            typedArrayObtainStyledAttributes2.recycle();
                                            i12 = mVarA.a;
                                            shader = (Shader) mVarA.f2368b;
                                            if (shader == null) {
                                                p = null;
                                            } else if (shader != null) {
                                                p = new C0314p(shader);
                                            } else {
                                                p = new P(p006c0.I.c(i12));
                                            }
                                            i13 = mVarA3.a;
                                            shader2 = (Shader) mVarA3.f2368b;
                                            if (shader2 == null) {
                                                p2 = null;
                                            } else if (shader2 != null) {
                                                p2 = new C0314p(shader2);
                                            } else {
                                                p2 = new P(p006c0.I.c(i13));
                                            }
                                            if (i11 == 0) {
                                                i14 = 0;
                                            } else {
                                                i14 = 1;
                                            }
                                            c0340e.c();
                                            ArrayList arrayList2 = c0340e.f4741i;
                                            ((C0339d) arrayList2.get(arrayList2.size() - 1)).f4733j.add(new J(str, list, i14, p, fB3, p2, fB11, fB12, i8, i10, fB10, fB15, fB13, fB14));
                                        }
                                    } else if (iHashCode == 98629247 && name.equals("group")) {
                                        int[] iArr3 = p022i0.b.f4979b;
                                        if (theme == null) {
                                            resources = resources3;
                                            typedArrayObtainStyledAttributes3 = resources.obtainAttributes(attributeSetAsAttributeSet, iArr3);
                                        } else {
                                            resources = resources3;
                                            typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr3, 0, 0);
                                        }
                                        aVar3.c(typedArrayObtainStyledAttributes3.getChangingConfigurations());
                                        float fB16 = aVar3.b(typedArrayObtainStyledAttributes3, "rotation", 5, 0.0f);
                                        float f5 = typedArrayObtainStyledAttributes3.getFloat(1, 0.0f);
                                        aVar3.c(typedArrayObtainStyledAttributes3.getChangingConfigurations());
                                        float f6 = typedArrayObtainStyledAttributes3.getFloat(2, 0.0f);
                                        aVar3.c(typedArrayObtainStyledAttributes3.getChangingConfigurations());
                                        float fB17 = aVar3.b(typedArrayObtainStyledAttributes3, "scaleX", 3, 1.0f);
                                        float fB18 = aVar3.b(typedArrayObtainStyledAttributes3, "scaleY", 4, 1.0f);
                                        float fB19 = aVar3.b(typedArrayObtainStyledAttributes3, "translateX", 6, 0.0f);
                                        float fB20 = aVar3.b(typedArrayObtainStyledAttributes3, "translateY", 7, 0.0f);
                                        String string3 = typedArrayObtainStyledAttributes3.getString(0);
                                        aVar3.c(typedArrayObtainStyledAttributes3.getChangingConfigurations());
                                        String str2 = string3 == null ? "" : string3;
                                        typedArrayObtainStyledAttributes3.recycle();
                                        int i23 = G.a;
                                        c0340e2.c();
                                        c0340e = c0340e2;
                                        c0340e.f4741i.add(new C0339d(str2, fB16, f5, f6, fB17, fB18, fB19, fB20, listX, 512));
                                    } else {
                                        c0340e = c0340e2;
                                        resources = resources3;
                                    }
                                    i4 = 1;
                                    c2 = '\t';
                                    i17 = 3;
                                } else {
                                    c0340e = c0340e2;
                                    resources = resources3;
                                    c2 = '\t';
                                    i17 = 3;
                                    if (name.equals("clip-path")) {
                                        int[] iArr4 = p022i0.b.f4981d;
                                        if (theme == null) {
                                            typedArrayObtainStyledAttributes = resources.obtainAttributes(attributeSetAsAttributeSet, iArr4);
                                            i5 = 0;
                                        } else {
                                            i5 = 0;
                                            typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr4, 0, 0);
                                        }
                                        aVar3.c(typedArrayObtainStyledAttributes.getChangingConfigurations());
                                        String string4 = typedArrayObtainStyledAttributes.getString(i5);
                                        aVar3.c(typedArrayObtainStyledAttributes.getChangingConfigurations());
                                        String str3 = string4 == null ? "" : string4;
                                        String string5 = typedArrayObtainStyledAttributes.getString(1);
                                        aVar3.c(typedArrayObtainStyledAttributes.getChangingConfigurations());
                                        if (string5 == null) {
                                            int i24 = G.a;
                                        } else {
                                            listX = F.x(f4, string5);
                                        }
                                        List list2 = listX;
                                        typedArrayObtainStyledAttributes.recycle();
                                        c0340e.c();
                                        c0340e.f4741i.add(new C0339d(str3, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, list2, 512));
                                        i4 = 1;
                                        i20++;
                                    }
                                }
                                i4 = 1;
                            } else {
                                c0340e = c0340e2;
                                resources = resources3;
                                i4 = 1;
                                c2 = '\t';
                                i17 = 3;
                            }
                        } else if (eventType == i17 && "group".equals(xmlPullParser.getName())) {
                            int i25 = 1;
                            int i26 = i20 + 1;
                            int i27 = 0;
                            while (i27 < i26) {
                                c0340e.c();
                                ArrayList arrayList3 = c0340e.f4741i;
                                C0339d c0339d = (C0339d) arrayList3.remove(arrayList3.size() - i25);
                                ((C0339d) arrayList3.get(arrayList3.size() - 1)).f4733j.add(new p019h0.F(c0339d.a, c0339d.f4725b, c0339d.f4726c, c0339d.f4727d, c0339d.f4728e, c0339d.f4729f, c0339d.f4730g, c0339d.f4731h, c0339d.f4732i, c0339d.f4733j));
                                i25 = 1;
                                i27++;
                                i26 = i26;
                                bVar = bVar;
                                cVar = cVar;
                                i16 = i16;
                                xml = xml;
                                c0340e = c0340e;
                                resources = resources;
                                i17 = 3;
                            }
                            i16 = i16;
                            xml = xml;
                            cVar = cVar;
                            bVar = bVar;
                            c0340e = c0340e;
                            i17 = i17;
                            i20 = 0;
                            c2 = '\t';
                            Resources resources4 = resources;
                            i4 = i25;
                            resources = resources4;
                        } else {
                            i4 = 1;
                            c2 = '\t';
                        }
                        xml.next();
                        c0340e = c0340e;
                        i15 = i4;
                        i17 = i17;
                        bVar = bVar;
                        cVar = cVar;
                        i16 = i16;
                        xml = xml;
                        resources = resources;
                    }
                    p067y0.c cVar2 = cVar;
                    p067y0.b bVar2 = bVar;
                    aVar2 = new p067y0.a(c0340e.b(), i16);
                    cVar2.a.put(bVar2, new WeakReference(aVar2));
                }
                aVar = AbstractC0337b.c(aVar2.a, rVar);
                rVar.r(false);
            } else {
                rVar.U(-802884675);
                boolean zG = rVar.g(context.getTheme()) | rVar.g(charSequence) | rVar.e(R.drawable.ic_tiramisu_logo);
                Object objK = rVar.K();
                if (zG || objK == C0132m.a) {
                    try {
                        Drawable drawable = resources.getDrawable(R.drawable.ic_tiramisu_logo, null);
                        F1.j.c(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
                        objK = new C0304f(((BitmapDrawable) drawable).getBitmap());
                        rVar.e0(objK);
                    } catch (Exception e3) {
                        throw new C0183q("Error attempting to load resource: " + ((Object) charSequence), e3);
                    }
                }
                aVar = new p016g0.a((C0304f) objK);
                rVar.r(false);
            }
            S1.a.g(aVar, androidx.compose.foundation.layout.d.g(V.l.f3043b, 36), null, null, 0.0f, null, rVar, 432);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0254p(i2, 0);
        }
    }

    public static final void c(E1.a aVar, v vVar, R.a aVar2, J.r rVar, int i2) {
        int i3;
        Object obj;
        rVar.W(-2032877254);
        if ((i2 & 6) == 0) {
            i3 = (rVar.i(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.g(vVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.i(aVar2) ? 256 : 128;
        }
        int i4 = i3;
        if ((i4 & 147) == 146 && rVar.A()) {
            rVar.P();
        } else {
            View view = (View) rVar.l(AndroidCompositionLocals_androidKt.f4212f);
            O0.b bVar = (O0.b) rVar.l(AbstractC0596i0.f7264f);
            O0.k kVar = (O0.k) rVar.l(AbstractC0596i0.f7270l);
            C0136o c0136oO = C0114d.O(rVar);
            InterfaceC0119f0 interfaceC0119f0P = C0114d.P(aVar2, rVar);
            UUID uuid = (UUID) p031l0.c.O(new Object[0], null, f.f2776j, rVar, 3072, 6);
            boolean zG = rVar.g(view) | rVar.g(bVar);
            Object objK = rVar.K();
            Object obj2 = C0132m.a;
            if (zG || objK == obj2) {
                x xVar = new x(aVar, vVar, view, kVar, bVar, uuid);
                R.a aVar3 = new R.a(488261145, new e(interfaceC0119f0P, 1), true);
                u uVar = xVar.f2817n;
                uVar.setParentCompositionContext(c0136oO);
                uVar.f2806q.setValue(aVar3);
                uVar.f2808s = true;
                if (uVar.f7212k == null && !uVar.isAttachedToWindow()) {
                    throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.".toString());
                }
                uVar.c();
                rVar.e0(xVar);
                obj = xVar;
            } else {
                obj = objK;
            }
            x xVar2 = (x) obj;
            boolean zI = rVar.i(xVar2);
            Object objK2 = rVar.K();
            if (zI || objK2 == obj2) {
                objK2 = new C0205b(xVar2, 0);
                rVar.e0(objK2);
            }
            C0114d.c(xVar2, (E1.c) objK2, rVar);
            boolean zI2 = rVar.i(xVar2) | ((i4 & 14) == 4) | ((i4 & 112) == 32) | rVar.g(kVar);
            Object objK3 = rVar.K();
            if (zI2 || objK3 == obj2) {
                objK3 = new C0206c(xVar2, aVar, vVar, kVar, 0);
                rVar.e0(objK3);
            }
            C0114d.g((E1.a) objK3, rVar);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0012a(aVar, vVar, aVar2, i2, 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:208:0x0315  */
    public static final void d(V.o oVar, p051t.x xVar, p051t.c cVar, p045r.J j2, boolean z2, C0453m c0453m, boolean z3, InterfaceC0485h interfaceC0485h, InterfaceC0483f interfaceC0483f, E1.c cVar2, J.r rVar, int i2, int i3) {
        int i4;
        int i5;
        boolean z4;
        J.r rVar2;
        int i6;
        boolean z5;
        Object objK;
        rVar.W(-649686062);
        if ((i2 & 6) == 0) {
            i4 = (rVar.g(oVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= rVar.g(xVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= (i2 & 512) == 0 ? rVar.g(cVar) : rVar.i(cVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= rVar.g(j2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= rVar.h(z2) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= rVar.h(true) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= rVar.g(c0453m) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= rVar.h(z3) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= rVar.g(interfaceC0485h) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= rVar.g(interfaceC0483f) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (rVar.i(cVar2) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i4 & 306783379) == 306783378 && (i5 & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            rVar.R();
            if ((i2 & 1) != 0 && !rVar.z()) {
                rVar.P();
            }
            rVar.s();
            int i7 = i4 >> 3;
            int i8 = i7 & 14;
            int i9 = i8 | ((i5 << 3) & 112);
            InterfaceC0119f0 interfaceC0119f0P = C0114d.P(cVar2, rVar);
            boolean z6 = (((i9 & 14) ^ 6) > 4 && rVar.g(xVar)) || (i9 & 6) == 4;
            Object objK2 = rVar.K();
            Z z7 = C0132m.a;
            if (z6 || objK2 == z7) {
                Z z8 = Z.f1890k;
                int i10 = 6;
                objK2 = new G.Q(0, 3, W0.class, C0114d.E(new d0(C0114d.E(new H(interfaceC0119f0P, i10), z8), i10, xVar), z8), "value", "getValue()Ljava/lang/Object;");
                rVar.e0(objK2);
            }
            J1.c cVar3 = (J1.c) objK2;
            int i11 = i4 >> 9;
            int i12 = i8 | (i11 & 112);
            boolean z9 = ((((i12 & 112) ^ 48) > 32 && rVar.h(z2)) || (i12 & 48) == 32) | ((((i12 & 14) ^ 6) > 4 && rVar.g(xVar)) || (i12 & 6) == 4);
            Object objK3 = rVar.K();
            if (z9 || objK3 == z7) {
                objK3 = new p051t.z(xVar);
                rVar.e0(objK3);
            }
            p051t.z zVar = (p051t.z) objK3;
            Object objK4 = rVar.K();
            if (objK4 == z7) {
                J.A a2 = new J.A(C0114d.z(rVar));
                rVar.e0(a2);
                objK4 = a2;
            }
            InterfaceC0190y interfaceC0190y = ((J.A) objK4).f1728h;
            p006c0.y yVar = (p006c0.y) rVar.l(AbstractC0596i0.f7263e);
            int i13 = (i4 & 524272) | (i11 & 3670016) | (i7 & 29360128);
            boolean zG = ((((29360128 & i13) ^ 12582912) > 8388608 && rVar.g(interfaceC0485h)) || (i13 & 12582912) == 8388608) | ((((i13 & 896) ^ 384) > 256 && rVar.g(cVar)) || (i13 & 384) == 256) | ((((i13 & 112) ^ 48) > 32 && rVar.g(xVar)) || (i13 & 48) == 32) | ((((i13 & 7168) ^ 3072) > 2048 && rVar.g(j2)) || (i13 & 3072) == 2048) | ((((57344 & i13) ^ 24576) > 16384 && rVar.h(z2)) || (i13 & 24576) == 16384) | ((((458752 & i13) ^ 196608) > 131072 && rVar.h(true)) || (i13 & 196608) == 131072) | ((((i13 & 3670016) ^ 1572864) > 1048576 && rVar.g(interfaceC0483f)) || (i13 & 1572864) == 1048576) | rVar.g(yVar);
            Object objK5 = rVar.K();
            if (zG || objK5 == z7) {
                z4 = true;
                rVar2 = rVar;
                p051t.l lVar = new p051t.l(xVar, j2, z2, cVar3, cVar, interfaceC0485h, interfaceC0483f, (R1.d) interfaceC0190y, yVar);
                rVar2.e0(lVar);
                objK5 = lVar;
            } else {
                rVar2 = rVar;
                z4 = true;
            }
            E1.e eVar = (E1.e) objK5;
            N n2 = N.f5872h;
            V.o oVarA = androidx.compose.foundation.lazy.layout.c.a(oVar.g(xVar.f6624i).g(xVar.f6625j), cVar3, zVar, n2, z3, z2);
            if ((i8 ^ 6) <= 4 || !rVar2.g(xVar)) {
                i6 = i7;
                if ((i6 & 6) != 4) {
                    z5 = false;
                }
                objK = rVar.K();
                if (z5 || objK == z7) {
                    objK = new p051t.d(xVar);
                    rVar2.e0(objK);
                }
                S1.b.q(cVar3, L(S1.b.L(oVarA, (p051t.d) objK, xVar.f6627l, z2, (O0.k) rVar2.l(AbstractC0596i0.f7270l), n2, z3, rVar, (i6 & 7168) | 512 | (i6 & 3670016)).g(xVar.f6626k.f4088i), xVar, n2, z3, z2, c0453m, xVar.f6619d, rVar), xVar.f6628m, eVar, rVar, 0);
            } else {
                i6 = i7;
            }
            z5 = z4;
            objK = rVar.K();
            if (z5) {
                objK = new p051t.d(xVar);
                rVar2.e0(objK);
            } else {
                objK = new p051t.d(xVar);
                rVar2.e0(objK);
            }
            S1.b.q(cVar3, L(S1.b.L(oVarA, (p051t.d) objK, xVar.f6627l, z2, (O0.k) rVar2.l(AbstractC0596i0.f7270l), n2, z3, rVar, (i6 & 7168) | 512 | (i6 & 3670016)).g(xVar.f6626k.f4088i), xVar, n2, z3, z2, c0453m, xVar.f6619d, rVar), xVar.f6628m, eVar, rVar, 0);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new p051t.i(oVar, xVar, cVar, j2, z2, c0453m, z3, interfaceC0485h, interfaceC0483f, cVar2, i2, i3);
        }
    }

    public static final void e(Object obj, int i2, p054u.G g2, R.a aVar, J.r rVar, int i3) {
        int i4;
        rVar.W(-2079116560);
        if ((i3 & 6) == 0) {
            i4 = (rVar.i(obj) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= rVar.e(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= rVar.i(g2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= rVar.i(aVar) ? 2048 : 1024;
        }
        if ((i4 & 1171) == 1170 && rVar.A()) {
            rVar.P();
        } else {
            boolean zG = rVar.g(obj) | rVar.g(g2);
            Object objK = rVar.K();
            Object obj2 = C0132m.a;
            if (zG || objK == obj2) {
                objK = new p054u.F(obj, g2);
                rVar.e0(objK);
            }
            p054u.F f2 = (p054u.F) objK;
            C0129k0 c0129k0 = f2.f6941c;
            C0135n0 c0135n0 = f2.f6943e;
            C0135n0 c0135n1 = f2.f6944f;
            c0129k0.h(i2);
            AbstractC0146t0 abstractC0146t0 = p046r0.N.a;
            p054u.F f3 = (p054u.F) rVar.l(abstractC0146t0);
            T.g gVarC = T.r.c();
            E1.c cVarF = gVarC != null ? gVarC.f() : null;
            T.g gVarD = T.r.d(gVarC);
            try {
                if (f3 != ((p054u.F) c0135n1.getValue())) {
                    c0135n1.setValue(f3);
                    if (f2.f6942d.g() > 0) {
                        p054u.F f4 = (p054u.F) c0135n0.getValue();
                        if (f4 != null) {
                            f4.c();
                        }
                        if (f3 != null) {
                            f3.b();
                        } else {
                            f3 = null;
                        }
                        c0135n0.setValue(f3);
                    }
                }
                T.r.f(gVarC, gVarD, cVarF);
                boolean zG2 = rVar.g(f2);
                Object objK2 = rVar.K();
                if (zG2 || objK2 == obj2) {
                    objK2 = new C0554a(f2, 3);
                    rVar.e0(objK2);
                }
                C0114d.c(f2, (E1.c) objK2, rVar);
                C0114d.a(abstractC0146t0.a(f2), aVar, rVar, ((i4 >> 6) & 112) | 8);
            } catch (Throwable th) {
                T.r.f(gVarC, gVarD, cVarF);
                throw th;
            }
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0577x(obj, i2, g2, aVar, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:106:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:46:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0080  */
    /* JADX WARN: Code duplicated, block: B:55:0x0098  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x009e  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:65:0x00da  */
    /* JADX WARN: Code duplicated, block: B:68:0x012c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0156  */
    /* JADX WARN: Code duplicated, block: B:72:0x015d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0161  */
    /* JADX WARN: Code duplicated, block: B:76:0x0174  */
    /* JADX WARN: Code duplicated, block: B:78:0x0182  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:82:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:84:0x0224  */
    /* JADX WARN: Code duplicated, block: B:86:0x022b  */
    /* JADX WARN: Code duplicated, block: B:87:0x022f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0242  */
    /* JADX WARN: Code duplicated, block: B:92:0x0250  */
    /* JADX WARN: Code duplicated, block: B:95:0x025c  */
    /* JADX WARN: Code duplicated, block: B:96:0x025e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0287  */
    public static final void f(final Q q2, final boolean z2, final boolean z3, final V.o oVar, boolean z4, final E1.a aVar, J.r rVar, final int i2, final int i3) {
        int i4;
        boolean z5;
        boolean z6;
        long jD;
        long jF;
        W0 w0A;
        float f2;
        V.o oVarD;
        V.f fVar;
        V.l lVar;
        InterfaceC0116e interfaceC0116e;
        C0499w c0499wA;
        int i5;
        InterfaceC0142r0 interfaceC0142r0N;
        V.o oVarD2;
        C0542n c0542n;
        C0536h c0536h;
        String str;
        O oA;
        int i6;
        InterfaceC0142r0 interfaceC0142r0N2;
        V.o oVarD3;
        C0542n c0542n2;
        C0536h c0536h2;
        C0152w0 c0152w0T;
        int i7;
        rVar.W(2014856920);
        if ((i2 & 6) == 0) {
            i4 = (rVar.g(q2) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= rVar.h(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= rVar.h(z3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= rVar.g(oVar) ? 2048 : 1024;
        }
        int i8 = i3 & 16;
        if (i8 == 0) {
            if ((i2 & 24576) == 0) {
                z5 = z4;
                i4 |= rVar.h(z5) ? 16384 : 8192;
            }
            if ((196608 & i2) == 0) {
                if (rVar.i(aVar)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i4 |= i7;
            }
            if ((i4 & 74899) == 74898 || !rVar.A()) {
                if (i8 != 0) {
                    z6 = true;
                } else {
                    z6 = z5;
                }
                if (z2) {
                    jD = e1.d();
                } else {
                    jD = C0316s.f4448f;
                }
                W0 w0A2 = p027k.N.a(jD, AbstractC0377e.m(160, 0, null, 6), "tab", rVar, 432, 8);
                rVar.U(-1700231569);
                if (z2) {
                    jF = ((C0096w) rVar.l(AbstractC0098y.a)).f1278b;
                } else {
                    jF = e1.f();
                }
                rVar.r(false);
                w0A = p027k.N.a(jF, AbstractC0377e.m(160, 0, null, 6), "tabText", rVar, 432, 8);
                f2 = 14;
                oVarD = androidx.compose.foundation.layout.d.d(p057v.k.b(androidx.compose.foundation.a.a(S1.a.r(oVar, p063x.e.a(f2)), ((C0316s) w0A2.getValue()).a, p006c0.I.a), z2, new A0.f(4), aVar), 50, 0.0f, 2);
                fVar = V.b.f3030r;
                lVar = V.l.f3043b;
                interfaceC0116e = rVar.a;
                if (z3) {
                    rVar.U(-1167278476);
                    V.o oVarI = androidx.compose.foundation.layout.c.i(oVarD, f2, 0.0f, 2);
                    oA = p045r.N.a(AbstractC0488k.g(12), fVar, rVar, 54);
                    i6 = rVar.f1964P;
                    interfaceC0142r0N2 = rVar.n();
                    oVarD3 = V.a.d(rVar, oVarI);
                    InterfaceC0538j.f6850e.getClass();
                    c0542n2 = C0537i.f6845b;
                    if (!(interfaceC0116e instanceof InterfaceC0116e)) {
                        C0114d.H();
                        throw null;
                    }
                    rVar.Y();
                    if (rVar.f1963O) {
                        rVar.m(c0542n2);
                    } else {
                        rVar.h0();
                    }
                    C0114d.T(C0537i.f6848e, rVar, oA);
                    C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N2);
                    c0536h2 = C0537i.f6849f;
                    if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i6))) {
                        B.j.m(i6, rVar, i6, c0536h2);
                    }
                    C0114d.T(C0537i.f6846c, rVar, oVarD3);
                    L.a(q2.f3455j, null, androidx.compose.foundation.layout.d.g(lVar, 22), ((C0316s) w0A.getValue()).a, rVar, 432, 0);
                    G0.b(q2.f3453h, null, ((C0316s) w0A.getValue()).a, p031l0.c.D(15), null, H0.l.f1436l, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar, 199680, 0, 131026);
                    rVar.r(true);
                    rVar.r(false);
                } else {
                    rVar.U(-1166917326);
                    V.o oVarI2 = androidx.compose.foundation.layout.c.i(oVarD, 0.0f, 7, 1);
                    V.e eVar = V.b.f3032t;
                    C0479b c0479b = AbstractC0488k.a;
                    c0499wA = AbstractC0497u.a(new C0484g(3, false, new C0487j()), eVar, rVar, 54);
                    i5 = rVar.f1964P;
                    interfaceC0142r0N = rVar.n();
                    oVarD2 = V.a.d(rVar, oVarI2);
                    InterfaceC0538j.f6850e.getClass();
                    c0542n = C0537i.f6845b;
                    if (!(interfaceC0116e instanceof InterfaceC0116e)) {
                        C0114d.H();
                        throw null;
                    }
                    rVar.Y();
                    if (rVar.f1963O) {
                        rVar.m(c0542n);
                    } else {
                        rVar.h0();
                    }
                    C0114d.T(C0537i.f6848e, rVar, c0499wA);
                    C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
                    c0536h = C0537i.f6849f;
                    if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i5))) {
                        B.j.m(i5, rVar, i5, c0536h);
                    }
                    C0114d.T(C0537i.f6846c, rVar, oVarD2);
                    C0341f c0341f = q2.f3455j;
                    if (z6) {
                        str = null;
                    } else {
                        str = q2.f3453h;
                    }
                    L.a(c0341f, str, androidx.compose.foundation.layout.d.g(lVar, 22), ((C0316s) w0A.getValue()).a, rVar, 384, 0);
                    rVar.U(10630531);
                    if (z6) {
                        G0.b(q2.f3454i, null, ((C0316s) w0A.getValue()).a, p031l0.c.D(12), null, H0.l.f1435k, null, 0L, null, null, p031l0.c.D(15), 2, false, 1, 0, null, null, rVar, 199680, 3126, 119762);
                    }
                    rVar.r(false);
                    rVar.r(true);
                    rVar.r(false);
                }
                z5 = z6;
            } else {
                rVar.P();
            }
            c0152w0T = rVar.t();
            if (c0152w0T != null) {
                final boolean z7 = z5;
                c0152w0T.f2029d = new E1.e() { // from class: Y1.q
                    @Override // E1.e
                    public final Object i(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        S0.h.f(q2, z2, z3, oVar, z7, aVar, (J.r) obj, C0114d.W(i2 | 1), i3);
                        return p050s1.m.a;
                    }
                };
            }
        }
        i4 |= 24576;
        z5 = z4;
        if ((196608 & i2) == 0) {
            if (rVar.i(aVar)) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            i4 |= i7;
        }
        if ((i4 & 74899) == 74898) {
            if (i8 != 0) {
                z6 = true;
            } else {
                z6 = z5;
            }
            if (z2) {
                jD = e1.d();
            } else {
                jD = C0316s.f4448f;
            }
            W0 w0A3 = p027k.N.a(jD, AbstractC0377e.m(160, 0, null, 6), "tab", rVar, 432, 8);
            rVar.U(-1700231569);
            if (z2) {
                jF = ((C0096w) rVar.l(AbstractC0098y.a)).f1278b;
            } else {
                jF = e1.f();
            }
            rVar.r(false);
            w0A = p027k.N.a(jF, AbstractC0377e.m(160, 0, null, 6), "tabText", rVar, 432, 8);
            f2 = 14;
            oVarD = androidx.compose.foundation.layout.d.d(p057v.k.b(androidx.compose.foundation.a.a(S1.a.r(oVar, p063x.e.a(f2)), ((C0316s) w0A3.getValue()).a, p006c0.I.a), z2, new A0.f(4), aVar), 50, 0.0f, 2);
            fVar = V.b.f3030r;
            lVar = V.l.f3043b;
            interfaceC0116e = rVar.a;
            if (z3) {
                rVar.U(-1167278476);
                V.o oVarI3 = androidx.compose.foundation.layout.c.i(oVarD, f2, 0.0f, 2);
                oA = p045r.N.a(AbstractC0488k.g(12), fVar, rVar, 54);
                i6 = rVar.f1964P;
                interfaceC0142r0N2 = rVar.n();
                oVarD3 = V.a.d(rVar, oVarI3);
                InterfaceC0538j.f6850e.getClass();
                c0542n2 = C0537i.f6845b;
                if (!(interfaceC0116e instanceof InterfaceC0116e)) {
                    C0114d.H();
                    throw null;
                }
                rVar.Y();
                if (rVar.f1963O) {
                    rVar.m(c0542n2);
                } else {
                    rVar.h0();
                }
                C0114d.T(C0537i.f6848e, rVar, oA);
                C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N2);
                c0536h2 = C0537i.f6849f;
                if (rVar.f1963O) {
                    B.j.m(i6, rVar, i6, c0536h2);
                } else {
                    B.j.m(i6, rVar, i6, c0536h2);
                }
                C0114d.T(C0537i.f6846c, rVar, oVarD3);
                L.a(q2.f3455j, null, androidx.compose.foundation.layout.d.g(lVar, 22), ((C0316s) w0A.getValue()).a, rVar, 432, 0);
                G0.b(q2.f3453h, null, ((C0316s) w0A.getValue()).a, p031l0.c.D(15), null, H0.l.f1436l, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar, 199680, 0, 131026);
                rVar.r(true);
                rVar.r(false);
            } else {
                rVar.U(-1166917326);
                V.o oVarI4 = androidx.compose.foundation.layout.c.i(oVarD, 0.0f, 7, 1);
                V.e eVar2 = V.b.f3032t;
                C0479b c0479b2 = AbstractC0488k.a;
                c0499wA = AbstractC0497u.a(new C0484g(3, false, new C0487j()), eVar2, rVar, 54);
                i5 = rVar.f1964P;
                interfaceC0142r0N = rVar.n();
                oVarD2 = V.a.d(rVar, oVarI4);
                InterfaceC0538j.f6850e.getClass();
                c0542n = C0537i.f6845b;
                if (!(interfaceC0116e instanceof InterfaceC0116e)) {
                    C0114d.H();
                    throw null;
                }
                rVar.Y();
                if (rVar.f1963O) {
                    rVar.m(c0542n);
                } else {
                    rVar.h0();
                }
                C0114d.T(C0537i.f6848e, rVar, c0499wA);
                C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
                c0536h = C0537i.f6849f;
                if (rVar.f1963O) {
                    B.j.m(i5, rVar, i5, c0536h);
                } else {
                    B.j.m(i5, rVar, i5, c0536h);
                }
                C0114d.T(C0537i.f6846c, rVar, oVarD2);
                C0341f c0341f2 = q2.f3455j;
                if (z6) {
                    str = null;
                } else {
                    str = q2.f3453h;
                }
                L.a(c0341f2, str, androidx.compose.foundation.layout.d.g(lVar, 22), ((C0316s) w0A.getValue()).a, rVar, 384, 0);
                rVar.U(10630531);
                if (z6) {
                    G0.b(q2.f3454i, null, ((C0316s) w0A.getValue()).a, p031l0.c.D(12), null, H0.l.f1435k, null, 0L, null, null, p031l0.c.D(15), 2, false, 1, 0, null, null, rVar, 199680, 3126, 119762);
                }
                rVar.r(false);
                rVar.r(true);
                rVar.r(false);
            }
            z5 = z6;
        } else {
            if (i8 != 0) {
                z6 = true;
            } else {
                z6 = z5;
            }
            if (z2) {
                jD = e1.d();
            } else {
                jD = C0316s.f4448f;
            }
            W0 w0A4 = p027k.N.a(jD, AbstractC0377e.m(160, 0, null, 6), "tab", rVar, 432, 8);
            rVar.U(-1700231569);
            if (z2) {
                jF = ((C0096w) rVar.l(AbstractC0098y.a)).f1278b;
            } else {
                jF = e1.f();
            }
            rVar.r(false);
            w0A = p027k.N.a(jF, AbstractC0377e.m(160, 0, null, 6), "tabText", rVar, 432, 8);
            f2 = 14;
            oVarD = androidx.compose.foundation.layout.d.d(p057v.k.b(androidx.compose.foundation.a.a(S1.a.r(oVar, p063x.e.a(f2)), ((C0316s) w0A4.getValue()).a, p006c0.I.a), z2, new A0.f(4), aVar), 50, 0.0f, 2);
            fVar = V.b.f3030r;
            lVar = V.l.f3043b;
            interfaceC0116e = rVar.a;
            if (z3) {
                rVar.U(-1167278476);
                V.o oVarI5 = androidx.compose.foundation.layout.c.i(oVarD, f2, 0.0f, 2);
                oA = p045r.N.a(AbstractC0488k.g(12), fVar, rVar, 54);
                i6 = rVar.f1964P;
                interfaceC0142r0N2 = rVar.n();
                oVarD3 = V.a.d(rVar, oVarI5);
                InterfaceC0538j.f6850e.getClass();
                c0542n2 = C0537i.f6845b;
                if (!(interfaceC0116e instanceof InterfaceC0116e)) {
                    C0114d.H();
                    throw null;
                }
                rVar.Y();
                if (rVar.f1963O) {
                    rVar.m(c0542n2);
                } else {
                    rVar.h0();
                }
                C0114d.T(C0537i.f6848e, rVar, oA);
                C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N2);
                c0536h2 = C0537i.f6849f;
                if (rVar.f1963O) {
                    B.j.m(i6, rVar, i6, c0536h2);
                } else {
                    B.j.m(i6, rVar, i6, c0536h2);
                }
                C0114d.T(C0537i.f6846c, rVar, oVarD3);
                L.a(q2.f3455j, null, androidx.compose.foundation.layout.d.g(lVar, 22), ((C0316s) w0A.getValue()).a, rVar, 432, 0);
                G0.b(q2.f3453h, null, ((C0316s) w0A.getValue()).a, p031l0.c.D(15), null, H0.l.f1436l, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar, 199680, 0, 131026);
                rVar.r(true);
                rVar.r(false);
            } else {
                rVar.U(-1166917326);
                V.o oVarI6 = androidx.compose.foundation.layout.c.i(oVarD, 0.0f, 7, 1);
                V.e eVar3 = V.b.f3032t;
                C0479b c0479b3 = AbstractC0488k.a;
                c0499wA = AbstractC0497u.a(new C0484g(3, false, new C0487j()), eVar3, rVar, 54);
                i5 = rVar.f1964P;
                interfaceC0142r0N = rVar.n();
                oVarD2 = V.a.d(rVar, oVarI6);
                InterfaceC0538j.f6850e.getClass();
                c0542n = C0537i.f6845b;
                if (!(interfaceC0116e instanceof InterfaceC0116e)) {
                    C0114d.H();
                    throw null;
                }
                rVar.Y();
                if (rVar.f1963O) {
                    rVar.m(c0542n);
                } else {
                    rVar.h0();
                }
                C0114d.T(C0537i.f6848e, rVar, c0499wA);
                C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
                c0536h = C0537i.f6849f;
                if (rVar.f1963O) {
                    B.j.m(i5, rVar, i5, c0536h);
                } else {
                    B.j.m(i5, rVar, i5, c0536h);
                }
                C0114d.T(C0537i.f6846c, rVar, oVarD2);
                C0341f c0341f3 = q2.f3455j;
                if (z6) {
                    str = null;
                } else {
                    str = q2.f3453h;
                }
                L.a(c0341f3, str, androidx.compose.foundation.layout.d.g(lVar, 22), ((C0316s) w0A.getValue()).a, rVar, 384, 0);
                rVar.U(10630531);
                if (z6) {
                    G0.b(q2.f3454i, null, ((C0316s) w0A.getValue()).a, p031l0.c.D(12), null, H0.l.f1435k, null, 0L, null, null, p031l0.c.D(15), 2, false, 1, 0, null, null, rVar, 199680, 3126, 119762);
                }
                rVar.r(false);
                rVar.r(true);
                rVar.r(false);
            }
            z5 = z6;
        }
        c0152w0T = rVar.t();
        if (c0152w0T != null) {
            final boolean z8 = z5;
            c0152w0T.f2029d = new E1.e() { // from class: Y1.q
                @Override // E1.e
                public final Object i(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    S0.h.f(q2, z2, z3, oVar, z8, aVar, (J.r) obj, C0114d.W(i2 | 1), i3);
                    return p050s1.m.a;
                }
            };
        }
    }

    public static final p003b0.d g(long j2, long j3) {
        return new p003b0.d(p003b0.c.d(j2), p003b0.c.e(j2), p003b0.f.d(j3) + p003b0.c.d(j2), p003b0.f.b(j3) + p003b0.c.e(j2));
    }

    /* JADX WARN: Code duplicated, block: B:47:0x016a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0171  */
    /* JADX WARN: Code duplicated, block: B:50:0x0175  */
    /* JADX WARN: Code duplicated, block: B:55:0x0190  */
    /* JADX WARN: Code duplicated, block: B:58:0x023e  */
    /* JADX WARN: Code duplicated, block: B:64:0x02ee  */
    public static final void h(V.o oVar, J.r rVar, int i2) {
        int i3;
        p000a0.p pVar;
        C0536h c0536h;
        V.l lVar;
        float f2;
        p046r0.H hE;
        int i4;
        InterfaceC0142r0 interfaceC0142r0N;
        V.o oVarD;
        Object objK;
        rVar.W(-197853900);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            n0 n0VarS = S1.b.S(rVar);
            rVar.U(930820592);
            Object objK2 = rVar.K();
            Object obj = C0132m.a;
            Z z2 = Z.f1892m;
            if (objK2 == obj) {
                objK2 = C0114d.M("", z2);
                rVar.e0(objK2);
            }
            InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) objK2;
            Object objE = B.j.e(rVar, false, 930822195);
            if (objE == obj) {
                objE = C0114d.M(Boolean.FALSE, z2);
                rVar.e0(objE);
            }
            InterfaceC0119f0 interfaceC0119f1 = (InterfaceC0119f0) objE;
            Object objE2 = B.j.e(rVar, false, 930823848);
            if (objE2 == obj) {
                objE2 = new p000a0.p();
                rVar.e0(objE2);
            }
            p000a0.p pVar2 = (p000a0.p) objE2;
            rVar.r(false);
            p050s1.m mVar = p050s1.m.a;
            rVar.U(930826566);
            Object objK3 = rVar.K();
            if (objK3 == obj) {
                objK3 = new b1(interfaceC0119f1, null);
                rVar.e0(objK3);
            }
            rVar.r(false);
            C0114d.e((E1.e) objK3, rVar, mVar);
            Integer numValueOf = Integer.valueOf(AbstractC0264u0.f3811b.size());
            rVar.U(930832583);
            boolean zG = rVar.g(n0VarS);
            Object objK4 = rVar.K();
            if (zG || objK4 == obj) {
                objK4 = new c1(n0VarS, null);
                rVar.e0(objK4);
            }
            rVar.r(false);
            C0114d.e((E1.e) objK4, rVar, numValueOf);
            FillElement fillElement = androidx.compose.foundation.layout.d.f4069c;
            float f3 = 26;
            V.o oVarK = androidx.compose.foundation.layout.c.k(oVar.g(fillElement), f3, 0.0f, f3, 14, 2);
            C0499w c0499wA = AbstractC0497u.a(AbstractC0488k.f6210c, V.b.f3031s, rVar, 0);
            int i5 = rVar.f1964P;
            InterfaceC0142r0 interfaceC0142r0N2 = rVar.n();
            V.o oVarD2 = V.a.d(rVar, oVarK);
            InterfaceC0538j.f6850e.getClass();
            E1.a aVar = C0537i.f6845b;
            boolean z3 = rVar.a instanceof InterfaceC0116e;
            if (!z3) {
                C0114d.H();
                throw null;
            }
            rVar.Y();
            if (rVar.f1963O) {
                rVar.m(aVar);
            } else {
                rVar.h0();
            }
            C0536h c0536h2 = C0537i.f6848e;
            C0114d.T(c0536h2, rVar, c0499wA);
            C0536h c0536h3 = C0537i.f6847d;
            C0114d.T(c0536h3, rVar, interfaceC0142r0N2);
            C0536h c0536h4 = C0537i.f6849f;
            if (rVar.f1963O) {
                pVar = pVar2;
            } else {
                pVar = pVar2;
                if (!F1.j.a(rVar.K(), Integer.valueOf(i5))) {
                }
                c0536h = C0537i.f6846c;
                C0114d.T(c0536h, rVar, oVarD2);
                lVar = V.l.f3043b;
                f2 = 4;
                V.o oVarG = androidx.compose.foundation.layout.c.k(C0500x.a(lVar), 0.0f, f2, 0.0f, 0.0f, 13).g(androidx.compose.foundation.layout.d.a);
                hE = AbstractC0492o.e(V.b.f3021h, false);
                i4 = rVar.f1964P;
                interfaceC0142r0N = rVar.n();
                oVarD = V.a.d(rVar, oVarG);
                if (z3) {
                    C0114d.H();
                    throw null;
                }
                rVar.Y();
                if (rVar.f1963O) {
                    rVar.m(aVar);
                } else {
                    rVar.h0();
                }
                C0114d.T(c0536h2, rVar, hE);
                C0114d.T(c0536h3, rVar, interfaceC0142r0N);
                if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i4))) {
                    B.j.m(i4, rVar, i4, c0536h4);
                }
                C0114d.T(c0536h, rVar, oVarD);
                androidx.compose.foundation.layout.a aVar2 = androidx.compose.foundation.layout.a.a;
                float f4 = 12;
                p063x.d dVarA = p063x.e.a(f4);
                C0135n0 c0135n0 = e1.f3598f;
                long j2 = ((C0316s) c0135n0.getValue()).a;
                float f5 = 1;
                AbstractC0146t0 abstractC0146t0 = AbstractC0098y.a;
                p000a0.p pVar3 = pVar;
                y0.a(fillElement, dVarA, j2, 0.0f, S1.a.b(f5, C0316s.b(0.5f, ((C0096w) rVar.l(abstractC0146t0)).f1266B)), R.f.b(-1106769077, new C0227b0(n0VarS, 3), rVar), rVar, 12582918, 56);
                H0.n nVar = H0.r.f1442c;
                long jD = p031l0.c.D(12);
                long jF = e1.f();
                V.o oVarA = androidx.compose.foundation.a.a(S1.a.r(androidx.compose.foundation.layout.c.k(aVar2.a(V.b.f3023j), 0.0f, 5, f2, 0.0f, 9), p063x.e.a(8)), C0316s.b(0.9f, ((C0316s) e1.f3603k.getValue()).a), p006c0.I.a);
                rVar.U(940758986);
                objK = rVar.K();
                if (objK == obj) {
                    objK = new C0216h(13);
                    rVar.e0(objK);
                }
                rVar.r(false);
                G0.b("clear", androidx.compose.foundation.layout.c.h(androidx.compose.foundation.a.d(oVarA, false, null, (E1.a) objK, 7), 10, 3), jF, jD, null, null, nVar, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar, 3078, 0, 130992);
                rVar.r(true);
                y0.a(androidx.compose.foundation.layout.c.k(lVar, 0.0f, 6, 0.0f, 0.0f, 13), p063x.e.a(f4), ((C0316s) c0135n0.getValue()).a, 0.0f, S1.a.b(f5, C0316s.b(0.5f, ((C0096w) rVar.l(abstractC0146t0)).f1266B)), R.f.b(16501253, new C0246l(pVar3, interfaceC0119f0), rVar), rVar, 12582918, 56);
                rVar.r(true);
            }
            B.j.m(i5, rVar, i5, c0536h4);
            c0536h = C0537i.f6846c;
            C0114d.T(c0536h, rVar, oVarD2);
            lVar = V.l.f3043b;
            f2 = 4;
            V.o oVarG2 = androidx.compose.foundation.layout.c.k(C0500x.a(lVar), 0.0f, f2, 0.0f, 0.0f, 13).g(androidx.compose.foundation.layout.d.a);
            hE = AbstractC0492o.e(V.b.f3021h, false);
            i4 = rVar.f1964P;
            interfaceC0142r0N = rVar.n();
            oVarD = V.a.d(rVar, oVarG2);
            if (z3) {
                C0114d.H();
                throw null;
            }
            rVar.Y();
            if (rVar.f1963O) {
                rVar.m(aVar);
            } else {
                rVar.h0();
            }
            C0114d.T(c0536h2, rVar, hE);
            C0114d.T(c0536h3, rVar, interfaceC0142r0N);
            if (rVar.f1963O) {
                B.j.m(i4, rVar, i4, c0536h4);
            } else {
                B.j.m(i4, rVar, i4, c0536h4);
            }
            C0114d.T(c0536h, rVar, oVarD);
            androidx.compose.foundation.layout.a aVar3 = androidx.compose.foundation.layout.a.a;
            float f6 = 12;
            p063x.d dVarA2 = p063x.e.a(f6);
            C0135n0 c0135n1 = e1.f3598f;
            long j3 = ((C0316s) c0135n1.getValue()).a;
            float f7 = 1;
            AbstractC0146t0 abstractC0146t1 = AbstractC0098y.a;
            p000a0.p pVar4 = pVar;
            y0.a(fillElement, dVarA2, j3, 0.0f, S1.a.b(f7, C0316s.b(0.5f, ((C0096w) rVar.l(abstractC0146t1)).f1266B)), R.f.b(-1106769077, new C0227b0(n0VarS, 3), rVar), rVar, 12582918, 56);
            H0.n nVar2 = H0.r.f1442c;
            long jD2 = p031l0.c.D(12);
            long jF2 = e1.f();
            V.o oVarA2 = androidx.compose.foundation.a.a(S1.a.r(androidx.compose.foundation.layout.c.k(aVar3.a(V.b.f3023j), 0.0f, 5, f2, 0.0f, 9), p063x.e.a(8)), C0316s.b(0.9f, ((C0316s) e1.f3603k.getValue()).a), p006c0.I.a);
            rVar.U(940758986);
            objK = rVar.K();
            if (objK == obj) {
                objK = new C0216h(13);
                rVar.e0(objK);
            }
            rVar.r(false);
            G0.b("clear", androidx.compose.foundation.layout.c.h(androidx.compose.foundation.a.d(oVarA2, false, null, (E1.a) objK, 7), 10, 3), jF2, jD2, null, null, nVar2, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar, 3078, 0, 130992);
            rVar.r(true);
            y0.a(androidx.compose.foundation.layout.c.k(lVar, 0.0f, 6, 0.0f, 0.0f, 13), p063x.e.a(f6), ((C0316s) c0135n1.getValue()).a, 0.0f, S1.a.b(f7, C0316s.b(0.5f, ((C0096w) rVar.l(abstractC0146t1)).f1266B)), R.f.b(16501253, new C0246l(pVar4, interfaceC0119f0), rVar), rVar, 12582918, 56);
            rVar.r(true);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new T(oVar, i2, 4);
        }
    }

    public static final void i(V.o oVar, R.a aVar, J.r rVar, int i2) {
        int i3;
        rVar.W(-1177876616);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.i(aVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && rVar.A()) {
            rVar.P();
        } else {
            g gVar = g.f2780b;
            int i4 = rVar.f1964P;
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            V.o oVarD = V.a.d(rVar, oVar);
            InterfaceC0538j.f6850e.getClass();
            C0542n c0542n = C0537i.f6845b;
            int i5 = (((((i3 << 3) & 112) | (((i3 >> 3) & 14) | 384)) << 6) & 896) | 6;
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
            C0114d.T(C0537i.f6848e, rVar, gVar);
            C0114d.T(C0537i.f6847d, rVar, interfaceC0142r0N);
            C0536h c0536h = C0537i.f6849f;
            if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i4))) {
                B.j.m(i4, rVar, i4, c0536h);
            }
            C0114d.T(C0537i.f6846c, rVar, oVarD);
            aVar.i(rVar, Integer.valueOf((i5 >> 6) & 14));
            rVar.r(true);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new S(oVar, aVar, i2, 1);
        }
    }

    public static final void j(InterfaceC0578y interfaceC0578y, Object obj, int i2, Object obj2, J.r rVar, int i3) {
        int i4;
        rVar.W(1439843069);
        if ((i3 & 6) == 0) {
            i4 = (rVar.g(interfaceC0578y) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= rVar.g(obj) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= rVar.e(i2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= rVar.g(obj2) ? 2048 : 1024;
        }
        if ((i4 & 1171) == 1170 && rVar.A()) {
            rVar.P();
        } else {
            ((S.c) obj).f(obj2, R.f.b(980966366, new E0(i2, obj2, interfaceC0578y), rVar), rVar, 48);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0577x(interfaceC0578y, obj, i2, obj2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0014, code lost:
    
        if (r6 == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int k(int r3, int r4, int r5, boolean r6) {
        /*
            r0 = 0
            if (r4 < r5) goto L9
            if (r6 == 0) goto L6
            goto L28
        L6:
            int r0 = r5 - r4
            goto L28
        L9:
            r1 = r6 ^ 1
            if (r1 == 0) goto L10
            if (r4 > r3) goto L1a
            goto L14
        L10:
            int r2 = r5 - r4
            if (r2 <= r3) goto L1a
        L14:
            if (r6 == 0) goto L17
            goto L18
        L17:
            int r3 = r3 - r4
        L18:
            r0 = r3
            goto L28
        L1a:
            if (r6 == 0) goto L1f
            if (r4 > r3) goto L26
            goto L23
        L1f:
            int r6 = r5 - r4
            if (r6 <= r3) goto L26
        L23:
            if (r1 == 0) goto L17
            goto L18
        L26:
            if (r1 == 0) goto L6
        L28:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: S0.h.k(int, int, int, boolean):int");
    }

    public static boolean l(Context context) {
        return true;
    }

    public static final List m(InterfaceC0578y interfaceC0578y, p054u.G g2, p037n0.h hVar) {
        I1.d dVar;
        if (!hVar.a.l() && g2.f6945h.isEmpty()) {
            return p053t1.t.f6911h;
        }
        ArrayList arrayList = new ArrayList();
        L.d dVar2 = hVar.a;
        if (!dVar2.l()) {
            dVar = I1.d.f1727k;
        } else {
            if (dVar2.k()) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            Object[] objArr = dVar2.f2161h;
            int i2 = ((C0567m) objArr[0]).a;
            int i3 = dVar2.f2163j;
            if (i3 > 0) {
                int i4 = 0;
                do {
                    int i5 = ((C0567m) objArr[i4]).a;
                    if (i5 < i2) {
                        i2 = i5;
                    }
                    i4++;
                } while (i4 < i3);
            }
            if (i2 < 0) {
                throw new IllegalArgumentException("negative minIndex".toString());
            }
            if (dVar2.k()) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            Object[] objArr2 = dVar2.f2161h;
            int i6 = ((C0567m) objArr2[0]).f7026b;
            int i7 = dVar2.f2163j;
            if (i7 > 0) {
                int i8 = 0;
                do {
                    int i9 = ((C0567m) objArr2[i8]).f7026b;
                    if (i9 > i6) {
                        i6 = i9;
                    }
                    i8++;
                } while (i8 < i7);
            }
            dVar = new I1.d(i2, Math.min(i6, interfaceC0578y.a() - 1), 1);
        }
        int size = g2.f6945h.size();
        for (int i10 = 0; i10 < size; i10++) {
            p054u.F f2 = (p054u.F) g2.get(i10);
            int iY = S1.a.y(f2.f6941c.g(), f2.a, interfaceC0578y);
            int i11 = dVar.f1720h;
            if ((iY > dVar.f1721i || i11 > iY) && iY >= 0 && iY < interfaceC0578y.a()) {
                arrayList.add(Integer.valueOf(iY));
            }
        }
        int i12 = dVar.f1720h;
        int i13 = dVar.f1721i;
        if (i12 <= i13) {
            while (true) {
                arrayList.add(Integer.valueOf(i12));
                if (i12 == i13) {
                    break;
                }
                i12++;
            }
        }
        return arrayList;
    }

    public static void q(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static final void r(long j2, N n2) {
        if (n2 == N.f5872h) {
            if (O0.a.g(j2) == Integer.MAX_VALUE) {
                throw new IllegalStateException("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.".toString());
            }
        } else if (O0.a.h(j2) == Integer.MAX_VALUE) {
            throw new IllegalStateException("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.".toString());
        }
    }

    public static final p050s1.h t(Throwable th) {
        F1.j.e(th, "exception");
        return new p050s1.h(th);
    }

    public static p050s1.f u(String str) {
        String string;
        String string2;
        F1.j.e(str, "cmd");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str2 : p053t1.m.a0("/data/adb/ksu/bin/su", "/data/adb/ap/bin/su", "/system/bin/su", "/system/xbin/su", "/vendor/bin/su", "/data/local/tmp/su")) {
            if (new File(str2).canExecute()) {
                linkedHashSet.add(str2);
            }
        }
        linkedHashSet.add("su");
        String simpleName = "";
        Iterator it = linkedHashSet.iterator();
        F1.j.d(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            F1.j.d(next, "next(...)");
            Process process = null;
            try {
                Process processStart = new ProcessBuilder((String) next, "-c", str).redirectErrorStream(true).start();
                try {
                    processStart.getOutputStream().close();
                } catch (Throwable unused) {
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Thread thread = new Thread(new M(processStart, 0, byteArrayOutputStream));
                thread.setDaemon(true);
                thread.start();
                boolean zWaitFor = processStart.waitFor(30L, TimeUnit.SECONDS);
                if (!zWaitFor) {
                    processStart.destroyForcibly();
                }
                thread.join(1000L);
                synchronized (byteArrayOutputStream) {
                    string = byteArrayOutputStream.toString("UTF-8");
                }
                int iExitValue = zWaitFor ? processStart.exitValue() : -9;
                if (zWaitFor && iExitValue == 0) {
                    p050s1.f fVar = new p050s1.f(Boolean.TRUE, string);
                    if (processStart.isAlive()) {
                        processStart.destroyForcibly();
                    }
                    return fVar;
                }
                if (zWaitFor) {
                    F1.j.b(string);
                    string2 = true ^ L1.i.g0(string) ? L1.i.r0(string).toString() : "local su exited " + iExitValue;
                } else {
                    string2 = "local su command timed out";
                }
                p050s1.f fVar2 = new p050s1.f(Boolean.FALSE, string2);
                if (processStart.isAlive()) {
                    processStart.destroyForcibly();
                }
                return fVar2;
            } catch (Throwable th) {
                try {
                    String message = th.getMessage();
                    simpleName = message == null ? th.getClass().getSimpleName() : message;
                    if (0 != 0 && process.isAlive()) {
                        process.destroyForcibly();
                    }
                } catch (Throwable th2) {
                    if (0 != 0 && process.isAlive()) {
                        process.destroyForcibly();
                    }
                    throw th2;
                }
            }
        }
        Boolean bool = Boolean.FALSE;
        if (L1.i.g0(simpleName)) {
            simpleName = "local su not found";
        }
        return new p050s1.f(bool, simpleName);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0094 A[Catch: Exception -> 0x0012, TRY_LEAVE, TryCatch #6 {Exception -> 0x0012, blocks: (B:6:0x001e, B:9:0x005f, B:11:0x0068, B:18:0x0084, B:21:0x008b, B:37:0x00da, B:17:0x0080, B:24:0x0094, B:26:0x00bb, B:28:0x00c4, B:30:0x00cc, B:35:0x00d6, B:36:0x00d9, B:42:0x00e4, B:43:0x00e7, B:47:0x00eb, B:48:0x00ee, B:25:0x00b8, B:40:0x00e2, B:29:0x00c9, B:33:0x00d4, B:7:0x0040, B:45:0x00e9, B:14:0x0072), top: B:63:0x001e, inners: #0, #1, #2, #3, #4, #5, #7 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00c4 A[Catch: Exception -> 0x0012, TRY_LEAVE, TryCatch #6 {Exception -> 0x0012, blocks: (B:6:0x001e, B:9:0x005f, B:11:0x0068, B:18:0x0084, B:21:0x008b, B:37:0x00da, B:17:0x0080, B:24:0x0094, B:26:0x00bb, B:28:0x00c4, B:30:0x00cc, B:35:0x00d6, B:36:0x00d9, B:42:0x00e4, B:43:0x00e7, B:47:0x00eb, B:48:0x00ee, B:25:0x00b8, B:40:0x00e2, B:29:0x00c9, B:33:0x00d4, B:7:0x0040, B:45:0x00e9, B:14:0x0072), top: B:63:0x001e, inners: #0, #1, #2, #3, #4, #5, #7 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x00da A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0094, please report this as an issue */
    public static void v(Context context) {
        File file;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        Object objT;
        for (String str : p053t1.m.a0("nometa.sh", "rainbow.sh", "bootanimation.sh")) {
            try {
                File file2 = new File(context.getFilesDir(), str);
                InputStream inputStreamOpen = context.getAssets().open("scripts/" + str);
                try {
                    F1.j.b(inputStreamOpen);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStreamOpen.available()));
                    p031l0.c.o(inputStreamOpen, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    F1.j.d(byteArray, "toByteArray(...)");
                    H1.a.n(inputStreamOpen, null);
                    if (file2.isFile() && file2.length() == byteArray.length) {
                        try {
                            objT = Boolean.valueOf(Arrays.equals(K1.j.O(file2), byteArray));
                        } catch (Throwable th) {
                            objT = t(th);
                        }
                        Object obj = Boolean.FALSE;
                        if (objT instanceof p050s1.h) {
                            objT = obj;
                        }
                        if (!((Boolean) objT).booleanValue()) {
                            file = new File(context.getFilesDir(), "." + str + ".tmp");
                            fileOutputStream = new FileOutputStream(file);
                            fileOutputStream.write(byteArray);
                            H1.a.n(fileOutputStream, null);
                            if (!file.renameTo(file2)) {
                                fileOutputStream2 = new FileOutputStream(file2);
                                fileOutputStream2.write(byteArray);
                                H1.a.n(fileOutputStream2, null);
                                file.delete();
                            }
                        }
                        file2.setExecutable(true, false);
                    } else {
                        file = new File(context.getFilesDir(), "." + str + ".tmp");
                        fileOutputStream = new FileOutputStream(file);
                        try {
                            fileOutputStream.write(byteArray);
                            H1.a.n(fileOutputStream, null);
                            if (!file.renameTo(file2)) {
                                fileOutputStream2 = new FileOutputStream(file2);
                                try {
                                    fileOutputStream2.write(byteArray);
                                    H1.a.n(fileOutputStream2, null);
                                    file.delete();
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        H1.a.n(fileOutputStream2, th2);
                                        throw th3;
                                    }
                                }
                            }
                            file2.setExecutable(true, false);
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                H1.a.n(fileOutputStream, th4);
                                throw th5;
                            }
                        }
                    }
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        H1.a.n(inputStreamOpen, th6);
                        throw th7;
                    }
                }
            } catch (Exception unused) {
                continue;
            }
        }
    }

    public static C0453m w(J.r rVar) {
        float f2 = p027k.Q.a;
        O0.b bVar = (O0.b) rVar.l(AbstractC0596i0.f7264f);
        boolean zD = rVar.d(bVar.g());
        Object objK = rVar.K();
        Object obj = C0132m.a;
        if (zD || objK == obj) {
            objK = new C0396y(new F(bVar));
            rVar.e0(objK);
        }
        C0396y c0396y = (C0396y) objK;
        boolean zG = rVar.g(c0396y);
        Object objK2 = rVar.K();
        if (zG || objK2 == obj) {
            objK2 = new C0453m(c0396y);
            rVar.e0(objK2);
        }
        return (C0453m) objK2;
    }

    public static Set y() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.emptySet();
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.emptySet();
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.emptySet();
        }
    }

    public static final p017g1.a z(View view) {
        p017g1.a aVar = (p017g1.a) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (aVar != null) {
            return aVar;
        }
        p017g1.a aVar2 = new p017g1.a();
        view.setTag(R.id.pooling_container_listener_holder_tag, aVar2);
        return aVar2;
    }

    public abstract void F(T0.f fVar, T0.f fVar2);

    public abstract void G(T0.f fVar, Thread thread);

    public abstract void N(boolean z2);

    public abstract void O(boolean z2);

    public abstract boolean n(T0.g gVar, T0.c cVar);

    public abstract boolean o(T0.g gVar, Object obj, Object obj2);

    public abstract boolean p(T0.g gVar, T0.f fVar, T0.f fVar2);

    public abstract boolean s(p049s0.g gVar);

    public abstract Object x(p049s0.g gVar);
}
