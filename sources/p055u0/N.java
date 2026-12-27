package p055u0;

import E1.a;
import F1.k;
import M1.A;
import M1.G;
import R1.m;
import T1.e;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: loaded from: classes.dex */
public final class N extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7152i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final N f7136j = new N(0, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final N f7137k = new N(0, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final N f7138l = new N(0, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final N f7139m = new N(0, 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final N f7140n = new N(0, 4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final N f7141o = new N(0, 5);
    public static final N p = new N(0, 6);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final N f7142q = new N(0, 7);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final N f7143r = new N(0, 8);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final N f7144s = new N(0, 9);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final N f7145t = new N(0, 10);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final N f7146u = new N(0, 11);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final N f7147v = new N(0, 12);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final N f7148w = new N(0, 13);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final N f7149x = new N(0, 14);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final N f7150y = new N(0, 15);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final N f7151z = new N(0, 16);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final N f7127A = new N(0, 17);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final N f7128B = new N(0, 18);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final N f7129C = new N(0, 19);
    public static final N D = new N(0, 20);
    public static final N E = new N(0, 21);

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final N f7130F = new N(0, 22);

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final N f7131G = new N(0, 23);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final N f7132H = new N(0, 24);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final N f7133I = new N(0, 25);

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final N f7134J = new N(0, 26);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final N f7135K = new N(0, 27);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ N(int i2, int i3) {
        super(i2);
        this.f7152i = i3;
    }

    @Override // E1.a
    public final Object b() {
        Choreographer choreographer;
        switch (this.f7152i) {
            case 0:
                AndroidCompositionLocals_androidKt.b("LocalConfiguration");
                throw null;
            case 1:
                AndroidCompositionLocals_androidKt.b("LocalContext");
                throw null;
            case 2:
                AndroidCompositionLocals_androidKt.b("LocalImageVectorCache");
                throw null;
            case 3:
                AndroidCompositionLocals_androidKt.b("LocalResourceIdCache");
                throw null;
            case 4:
                AndroidCompositionLocals_androidKt.b("LocalSavedStateRegistryOwner");
                throw null;
            case 5:
                AndroidCompositionLocals_androidKt.b("LocalView");
                throw null;
            case 6:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    e eVar = G.a;
                    choreographer = (Choreographer) A.s(m.a, new V(2, null));
                }
                Y y2 = new Y(choreographer, Handler.createAsync(Looper.getMainLooper()));
                return p058v0.a.d(y2, y2.f7205s);
            case 7:
            case 8:
                return null;
            case 9:
                AbstractC0596i0.b("LocalAutofillTree");
                throw null;
            case 10:
                AbstractC0596i0.b("LocalClipboardManager");
                throw null;
            case 11:
                AbstractC0596i0.b("LocalDensity");
                throw null;
            case 12:
                AbstractC0596i0.b("LocalFocusManager");
                throw null;
            case 13:
                AbstractC0596i0.b("LocalFontFamilyResolver");
                throw null;
            case 14:
                AbstractC0596i0.b("LocalFontLoader");
                throw null;
            case 15:
                AbstractC0596i0.b("LocalGraphicsContext");
                throw null;
            case 16:
                AbstractC0596i0.b("LocalHapticFeedback");
                throw null;
            case 17:
                AbstractC0596i0.b("LocalInputManager");
                throw null;
            case 18:
                AbstractC0596i0.b("LocalLayoutDirection");
                throw null;
            case 19:
                return null;
            case 20:
                return Boolean.FALSE;
            case 21:
            case 22:
                return null;
            case 23:
                AbstractC0596i0.b("LocalTextToolbar");
                throw null;
            case 24:
                AbstractC0596i0.b("LocalUriHandler");
                throw null;
            case 25:
                AbstractC0596i0.b("LocalViewConfiguration");
                throw null;
            case 26:
                AbstractC0596i0.b("LocalWindowInfo");
                throw null;
            default:
                return null;
        }
    }
}
