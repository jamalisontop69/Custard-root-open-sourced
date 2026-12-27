package H0;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.fonts.FontStyle;
import android.util.Log;
import androidx.lifecycle.O;
import androidx.lifecycle.Q;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import p006c0.D;
import p006c0.F;
import p006c0.N;
import p030l.C0392u;

/* JADX INFO: loaded from: classes.dex */
public class a implements p034m0.a, Q, N, p038n1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static a f1425i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static a f1426j;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f1427h;

    public /* synthetic */ a(int i2, boolean z2) {
        this.f1427h = i2;
    }

    public static final float[] e() {
        float[] fArr = C0392u.f5305s;
        if (fArr != null) {
            return fArr;
        }
        float[] fArr2 = new float[91];
        C0392u.f5305s = fArr2;
        return fArr2;
    }

    public static final float g(float f2, float[] fArr, float[] fArr2) {
        float f3;
        float f4;
        float f5;
        float f6;
        float fMax;
        float fAbs = Math.abs(f2);
        float fSignum = Math.signum(f2);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            fMax = fSignum * fArr2[iBinarySearch];
        } else {
            int i2 = -(iBinarySearch + 1);
            int i3 = i2 - 1;
            if (i3 >= fArr.length - 1) {
                float f7 = fArr[fArr.length - 1];
                float f8 = fArr2[fArr.length - 1];
                if (f7 == 0.0f) {
                    return 0.0f;
                }
                return (f8 / f7) * f2;
            }
            if (i3 == -1) {
                float f9 = fArr[0];
                f5 = fArr2[0];
                f6 = f9;
                f4 = 0.0f;
                f3 = 0.0f;
            } else {
                float f10 = fArr[i3];
                float f11 = fArr[i2];
                f3 = fArr2[i3];
                f4 = f10;
                f5 = fArr2[i2];
                f6 = f11;
            }
            fMax = fSignum * (((f5 - f3) * Math.max(0.0f, Math.min(1.0f, f4 == f6 ? 0.0f : (fAbs - f4) / (f6 - f4)))) + f3);
        }
        return fMax;
    }

    public static Typeface h(String str, l lVar, int i2) {
        if (j.a(i2, 0) && F1.j.a(lVar, l.f1434j) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), lVar.f1438h, j.a(i2, 1));
    }

    public static int i(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    private final void k() {
    }

    private final void l(int i2, Serializable serializable) {
    }

    @Override // androidx.lifecycle.Q
    public O a(F1.e eVar, p032l1.c cVar) {
        return d(p031l0.c.x(eVar), cVar);
    }

    @Override // androidx.lifecycle.Q
    public O b(Class cls) throws InvocationTargetException {
        try {
            Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            F1.j.d(objNewInstance, "{\n            modelClass…).newInstance()\n        }");
            return (O) objNewInstance;
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Cannot create an instance of " + cls, e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException("Cannot create an instance of " + cls, e3);
        } catch (NoSuchMethodException e4) {
            throw new RuntimeException("Cannot create an instance of " + cls, e4);
        }
    }

    @Override // p006c0.N
    public F c(long j2, O0.k kVar, O0.b bVar) {
        return new D(S0.h.g(0L, j2));
    }

    @Override // androidx.lifecycle.Q
    public O d(Class cls, p032l1.c cVar) {
        return b(cls);
    }

    @Override // p038n1.e
    public void f(int i2, Serializable serializable) {
        String str;
        switch (this.f1427h) {
            case 23:
                break;
            default:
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
                break;
        }
    }

    @Override // p038n1.e
    public void j() {
        switch (this.f1427h) {
            case 23:
                break;
            default:
                Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                break;
        }
    }

    public String toString() {
        switch (this.f1427h) {
            case 15:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }

    public a(Context context) {
        this.f1427h = 0;
        context.getApplicationContext();
    }

    public a(int i2) {
        this.f1427h = i2;
        switch (i2) {
            case 8:
                new ConcurrentHashMap();
                break;
            case 21:
                new LinkedHashMap(0, 0.75f, true);
                break;
            default:
                new G0.b();
                G0.c cVar = new G0.c();
                cVar.a = G0.a.a;
                cVar.f1351b = G0.a.f1345b;
                cVar.f1352c = 0;
                break;
        }
    }
}
