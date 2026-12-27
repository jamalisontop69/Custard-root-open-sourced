package p055u0;

import A0.f;
import A0.g;
import A0.i;
import A0.m;
import B.j;
import B0.a;
import C.d0;
import C0.C0043g;
import C0.H;
import C0.J;
import F.t;
import I0.n;
import M1.C0183q;
import N.e;
import O1.c;
import S1.b;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import konata.app.R;
import p003b0.d;
import p007c1.AbstractC0319b;
import p009d1.h;
import p021i.AbstractC0354i;
import p021i.C0352g;
import p021i.I;
import p021i.o;
import p021i.p;
import p021i.q;
import p021i.r;
import p052t0.D;
import p052t0.Z;
import p053t1.k;
import p053t1.l;

/* JADX INFO: loaded from: classes.dex */
public final class G extends AbstractC0319b {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final p f7087N;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public q f7088A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final r f7089B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final o f7090C;
    public final o D;
    public final String E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final String f7091F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final n f7092G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final q f7093H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public G0 f7094I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f7095J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final t f7096K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final ArrayList f7097L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final E f7098M;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0618u f7099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7100e = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final E f7101f = new E(this, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AccessibilityManager f7102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f7103h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AccessibilityManagerAccessibilityStateChangeListenerC0620v f7104i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AccessibilityManagerTouchExplorationStateChangeListenerC0622w f7105j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f7106k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Handler f7107l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final A f7108m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7109n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public h f7110o;
    public boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final q f7111q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final q f7112r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final I f7113s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final I f7114t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f7115u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Integer f7116v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final C0352g f7117w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final c f7118x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f7119y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public C f7120z;

    static {
        int[] iArr = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        int i2 = AbstractC0354i.a;
        p pVar = new p(32);
        int i3 = pVar.f4926b;
        if (i3 < 0) {
            StringBuilder sbJ = j.j(i3, "Index ", " must be in 0..");
            sbJ.append(pVar.f4926b);
            throw new IndexOutOfBoundsException(sbJ.toString());
        }
        int i4 = i3 + 32;
        pVar.b(i4);
        int[] iArr2 = pVar.a;
        int i5 = pVar.f4926b;
        if (i3 != i5) {
            k.V(iArr2, iArr2, i4, i3, i5);
        }
        k.X(iArr, iArr2, i3, 0, 12);
        pVar.f4926b += 32;
        f7087N = pVar;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [u0.v] */
    /* JADX WARN: Type inference failed for: r2v5, types: [u0.w] */
    public G(C0618u c0618u) {
        this.f7099d = c0618u;
        Object systemService = c0618u.getContext().getSystemService("accessibility");
        F1.j.c(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.f7102g = accessibilityManager;
        this.f7103h = 100L;
        this.f7104i = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: u0.v
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z2) {
                G g2 = this.a;
                g2.f7106k = z2 ? g2.f7102g.getEnabledAccessibilityServiceList(-1) : p053t1.t.f6911h;
            }
        };
        this.f7105j = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: u0.w
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z2) {
                G g2 = this.a;
                g2.f7106k = g2.f7102g.getEnabledAccessibilityServiceList(-1);
            }
        };
        this.f7106k = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.f7107l = new Handler(Looper.getMainLooper());
        this.f7108m = new A(this);
        this.f7109n = Integer.MIN_VALUE;
        this.f7111q = new q();
        this.f7112r = new q();
        this.f7113s = new I();
        this.f7114t = new I();
        this.f7115u = -1;
        this.f7117w = new C0352g();
        this.f7118x = O1.j.a(1, 6, null);
        this.f7119y = true;
        q qVar = p021i.j.a;
        F1.j.c(qVar, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f7088A = qVar;
        this.f7089B = new r();
        this.f7090C = new o();
        this.D = new o();
        this.E = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.f7091F = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.f7092G = new n(4);
        this.f7093H = new q();
        m mVarA = c0618u.getSemanticsOwner().a();
        F1.j.c(qVar, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f7094I = new G0(mVarA, qVar);
        c0618u.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0624x(this, 0));
        this.f7096K = new t(this, 11);
        this.f7097L = new ArrayList();
        this.f7098M = new E(this, 1);
    }

    public static /* synthetic */ void B(G g2, int i2, int i3, Integer num, int i4) {
        if ((i4 & 4) != 0) {
            num = null;
        }
        g2.A(i2, i3, num, null);
    }

    public static CharSequence J(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i2 = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i2 = 99999;
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(0, i2);
                F1.j.c(charSequenceSubSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
                return charSequenceSubSequence;
            }
        }
        return charSequence;
    }

    public static boolean n(m mVar) {
        a aVar = (a) H1.a.y(mVar.f133d, A0.p.f151B);
        A0.t tVar = A0.p.f171s;
        i iVar = mVar.f133d;
        f fVar = (f) H1.a.y(iVar, tVar);
        boolean z2 = aVar != null;
        Object obj = iVar.f125h.get(A0.p.f150A);
        if (obj == null) {
            obj = null;
        }
        if (((Boolean) obj) != null) {
            return fVar != null ? f.a(fVar.a, 4) : false ? z2 : true;
        }
        return z2;
    }

    public static C0043g p(m mVar) {
        C0043g c0043g = (C0043g) H1.a.y(mVar.f133d, A0.p.f176x);
        List list = (List) H1.a.y(mVar.f133d, A0.p.f173u);
        return c0043g == null ? list != null ? (C0043g) l.l0(list) : null : c0043g;
    }

    public static String q(m mVar) {
        C0043g c0043g;
        if (mVar == null) {
            return null;
        }
        A0.t tVar = A0.p.a;
        i iVar = mVar.f133d;
        if (iVar.f125h.containsKey(tVar)) {
            return p031l0.c.u((List) iVar.b(tVar), ",");
        }
        A0.t tVar2 = A0.p.f176x;
        LinkedHashMap linkedHashMap = iVar.f125h;
        if (linkedHashMap.containsKey(tVar2)) {
            C0043g c0043g2 = (C0043g) H1.a.y(iVar, tVar2);
            if (c0043g2 != null) {
                return c0043g2.a;
            }
            return null;
        }
        Object obj = linkedHashMap.get(A0.p.f173u);
        if (obj == null) {
            obj = null;
        }
        List list = (List) obj;
        if (list == null || (c0043g = (C0043g) l.l0(list)) == null) {
            return null;
        }
        return c0043g.a;
    }

    public static final boolean u(g gVar, float f2) {
        E1.a aVar = gVar.a;
        return (f2 < 0.0f && ((Number) aVar.b()).floatValue() > 0.0f) || (f2 > 0.0f && ((Number) aVar.b()).floatValue() < ((Number) gVar.f98b.b()).floatValue());
    }

    public static final boolean v(g gVar) {
        E1.a aVar = gVar.a;
        float fFloatValue = ((Number) aVar.b()).floatValue();
        boolean z2 = gVar.f99c;
        return (fFloatValue > 0.0f && !z2) || (((Number) aVar.b()).floatValue() < ((Number) gVar.f98b.b()).floatValue() && z2);
    }

    public static final boolean w(g gVar) {
        E1.a aVar = gVar.a;
        float fFloatValue = ((Number) aVar.b()).floatValue();
        float fFloatValue2 = ((Number) gVar.f98b.b()).floatValue();
        boolean z2 = gVar.f99c;
        return (fFloatValue < fFloatValue2 && !z2) || (((Number) aVar.b()).floatValue() > 0.0f && z2);
    }

    public final boolean A(int i2, int i3, Integer num, List list) {
        if (i2 == Integer.MIN_VALUE || !r()) {
            return false;
        }
        AccessibilityEvent accessibilityEventH = h(i2, i3);
        if (num != null) {
            accessibilityEventH.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventH.setContentDescription(p031l0.c.u(list, ","));
        }
        Trace.beginSection("sendEvent");
        try {
            return z(accessibilityEventH);
        } finally {
            Trace.endSection();
        }
    }

    public final void C(int i2, int i3, String str) {
        AccessibilityEvent accessibilityEventH = h(x(i2), 32);
        accessibilityEventH.setContentChangeTypes(i3);
        if (str != null) {
            accessibilityEventH.getText().add(str);
        }
        z(accessibilityEventH);
    }

    public final void D(int i2) {
        C c2 = this.f7120z;
        if (c2 != null) {
            m mVar = c2.a;
            if (i2 != mVar.f136g) {
                return;
            }
            if (SystemClock.uptimeMillis() - c2.f7060f <= 1000) {
                AccessibilityEvent accessibilityEventH = h(x(mVar.f136g), 131072);
                accessibilityEventH.setFromIndex(c2.f7058d);
                accessibilityEventH.setToIndex(c2.f7059e);
                accessibilityEventH.setAction(c2.f7056b);
                accessibilityEventH.setMovementGranularity(c2.f7057c);
                accessibilityEventH.getText().add(q(mVar));
                z(accessibilityEventH);
            }
        }
        this.f7120z = null;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:106:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:109:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:110:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:114:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:117:0x02d8 A[LOOP:4: B:112:0x02c7->B:117:0x02d8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:122:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:125:0x02fa A[LOOP:5: B:120:0x02e2->B:125:0x02fa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x0318 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x031e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0321 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:136:0x0328  */
    /* JADX WARN: Code duplicated, block: B:138:0x032c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:141:0x035a  */
    /* JADX WARN: Code duplicated, block: B:144:0x038c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:147:0x0393  */
    /* JADX WARN: Code duplicated, block: B:148:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:149:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:153:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:158:0x042d  */
    /* JADX WARN: Code duplicated, block: B:160:0x0434  */
    /* JADX WARN: Code duplicated, block: B:161:0x0436  */
    /* JADX WARN: Code duplicated, block: B:165:0x0448  */
    /* JADX WARN: Code duplicated, block: B:168:0x0459 A[LOOP:3: B:164:0x0446->B:168:0x0459, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:172:0x0467  */
    /* JADX WARN: Code duplicated, block: B:175:0x0475  */
    /* JADX WARN: Code duplicated, block: B:179:0x0485  */
    /* JADX WARN: Code duplicated, block: B:180:0x0499  */
    /* JADX WARN: Code duplicated, block: B:184:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:186:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:188:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:192:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:194:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:196:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:199:0x0505  */
    /* JADX WARN: Code duplicated, block: B:206:0x0530  */
    /* JADX WARN: Code duplicated, block: B:211:0x0557  */
    /* JADX WARN: Code duplicated, block: B:213:0x056e  */
    /* JADX WARN: Code duplicated, block: B:214:0x0570  */
    /* JADX WARN: Code duplicated, block: B:217:0x0576  */
    /* JADX WARN: Code duplicated, block: B:220:0x0583  */
    /* JADX WARN: Code duplicated, block: B:222:0x0589 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:224:0x058c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:243:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:253:0x0527 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x051e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x0538 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x03e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x043e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x04a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x0174 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x054e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x04e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x01ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x050a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x026b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x0295 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x045c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x0452 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x02df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x02e1 A[EDGE_INSN: B:282:0x02e1->B:119:0x02e1 BREAK  A[LOOP:4: B:112:0x02c7->B:117:0x02d8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:284:0x02ff A[EDGE_INSN: B:284:0x02ff->B:126:0x02ff BREAK  A[LOOP:5: B:120:0x02e2->B:125:0x02fa], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:49:0x0117  */
    /* JADX WARN: Code duplicated, block: B:50:0x0129  */
    /* JADX WARN: Code duplicated, block: B:52:0x0131  */
    /* JADX WARN: Code duplicated, block: B:53:0x0133  */
    /* JADX WARN: Code duplicated, block: B:57:0x0166  */
    /* JADX WARN: Code duplicated, block: B:61:0x019b  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:82:0x0209  */
    /* JADX WARN: Code duplicated, block: B:83:0x020e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0212  */
    /* JADX WARN: Code duplicated, block: B:87:0x0217  */
    /* JADX WARN: Code duplicated, block: B:89:0x022d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0245  */
    /* JADX WARN: Code duplicated, block: B:92:0x0261  */
    /* JADX WARN: Code duplicated, block: B:95:0x0284  */
    /* JADX WARN: Code duplicated, block: B:99:0x029d  */
    /* JADX WARN: Not found block with instruction: 0x02c4: MOVE (r0v17 ?? I:??[OBJECT, ARRAY]) A[DONT_GENERATE, REMOVE] */
    public final void E(q qVar) {
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        int i2;
        int i3;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        int i4;
        int i5;
        int i6;
        int i7;
        F0 f2;
        boolean z2;
        A0.t tVar;
        A0.t tVar2;
        String str;
        int i8;
        ArrayList arrayList3;
        int[] iArr3;
        int i9;
        boolean zA;
        int i10;
        int i11;
        A0.t tVar3;
        boolean zA2;
        D d2;
        LinkedHashMap linkedHashMap;
        Object obj;
        f fVar;
        boolean zA3;
        Object obj2;
        AccessibilityEvent accessibilityEventH;
        List list;
        String strU;
        List list2;
        String strU2;
        A0.t tVar4;
        String str2;
        G0 g2;
        int i12;
        C0043g c0043g;
        CharSequence charSequence;
        CharSequence charSequenceJ;
        int length;
        int length2;
        int i13;
        int i14;
        int i15;
        boolean zContainsKey;
        boolean z3;
        boolean z4;
        AccessibilityEvent accessibilityEventI;
        int i16;
        A0.t tVar5;
        boolean zA4;
        int i17;
        C0043g c0043g2;
        String str3;
        boolean zA5;
        int size;
        int i18;
        F0 f3;
        Object obj3;
        Object obj4;
        Object value;
        A0.t tVar6;
        A0.a aVar;
        Object objY;
        A0.a aVar2;
        boolean z5;
        List list3;
        List list4;
        LinkedHashSet linkedHashSet;
        LinkedHashSet linkedHashSet2;
        q qVar2 = qVar;
        ArrayList arrayList4 = this.f7097L;
        ArrayList arrayList5 = new ArrayList(arrayList4);
        arrayList4.clear();
        int[] iArr4 = qVar2.f4927b;
        long[] jArr3 = qVar2.a;
        int length3 = jArr3.length - 2;
        if (length3 < 0) {
            return;
        }
        int i19 = 0;
        while (true) {
            long j2 = jArr3[i19];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i20 = 8;
                int i21 = 8 - ((~(i19 - length3)) >>> 31);
                long j3 = j2;
                int i22 = 0;
                while (i22 < i21) {
                    if ((j3 & 255) < 128) {
                        int i23 = iArr4[(i19 << 3) + i22];
                        G0 g3 = (G0) this.f7093H.f(i23);
                        if (g3 == null) {
                            i3 = i22;
                            arrayList2 = arrayList5;
                            iArr2 = iArr4;
                            jArr2 = jArr3;
                            i4 = length3;
                            i5 = i20;
                            i6 = i21;
                        } else {
                            H0 h2 = (H0) qVar2.f(i23);
                            m mVar = h2 != null ? h2.a : null;
                            if (mVar == null) {
                                b.Z("no value for specified key");
                                throw null;
                            }
                            i iVar = mVar.f133d;
                            Iterator it = iVar.iterator();
                            boolean z6 = false;
                            while (true) {
                                boolean zHasNext = it.hasNext();
                                i iVar2 = g3.a;
                                if (!zHasNext) {
                                    i3 = i22;
                                    arrayList2 = arrayList5;
                                    iArr2 = iArr4;
                                    jArr2 = jArr3;
                                    i4 = length3;
                                    m mVar2 = mVar;
                                    int i24 = i23;
                                    i5 = i20;
                                    i6 = i21;
                                    if (!z6) {
                                        Iterator it2 = iVar2.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                z6 = false;
                                                break;
                                            }
                                            if (!mVar2.i().f125h.containsKey((A0.t) ((Map.Entry) it2.next()).getKey())) {
                                                z6 = true;
                                                break;
                                            }
                                        }
                                    }
                                    if (!z6) {
                                        break;
                                    }
                                    B(this, x(i24), 2048, 0, i5);
                                    break;
                                }
                                Map.Entry entry = (Map.Entry) it.next();
                                Object key = entry.getKey();
                                G0 g4 = g3;
                                A0.t tVar7 = A0.p.f168o;
                                if (F1.j.a(key, tVar7)) {
                                    i7 = i22;
                                } else {
                                    i7 = i22;
                                    if (!F1.j.a(entry.getKey(), A0.p.p)) {
                                        z2 = false;
                                    }
                                    if (z2 || !F1.j.a(entry.getValue(), H1.a.y(iVar2, (A0.t) entry.getKey()))) {
                                        tVar = (A0.t) entry.getKey();
                                        tVar2 = A0.p.f157d;
                                        if (F1.j.a(tVar, tVar2)) {
                                            Object value2 = entry.getValue();
                                            F1.j.c(value2, "null cannot be cast to non-null type kotlin.String");
                                            str = (String) value2;
                                            if (iVar2.f125h.containsKey(tVar2)) {
                                                C(i23, 8, str);
                                                i8 = i21;
                                                arrayList3 = arrayList5;
                                                iArr3 = iArr4;
                                                jArr3 = jArr3;
                                                length3 = length3;
                                                mVar = mVar;
                                                i23 = i23;
                                                i9 = 8;
                                            }
                                        } else {
                                            if (F1.j.a(tVar, A0.p.f155b)) {
                                                zA = true;
                                            } else {
                                                zA = F1.j.a(tVar, A0.p.f151B);
                                            }
                                            if (zA) {
                                                B(this, x(i23), 2048, 64, 8);
                                                B(this, x(i23), 2048, 0, 8);
                                                arrayList3 = arrayList5;
                                                iArr3 = iArr4;
                                                jArr3 = jArr3;
                                                length3 = length3;
                                                mVar = mVar;
                                                i23 = i23;
                                                i9 = 8;
                                                i8 = i21;
                                            } else {
                                                i10 = i21;
                                                i11 = 8;
                                                if (F1.j.a(tVar, A0.p.f156c)) {
                                                    B(this, x(i23), 2048, 64, 8);
                                                    B(this, x(i23), 2048, 0, 8);
                                                    arrayList3 = arrayList5;
                                                    iArr3 = iArr4;
                                                } else {
                                                    tVar3 = A0.p.f150A;
                                                    zA2 = F1.j.a(tVar, tVar3);
                                                    d2 = mVar.f132c;
                                                    arrayList3 = arrayList5;
                                                    linkedHashMap = iVar.f125h;
                                                    iArr3 = iArr4;
                                                    if (zA2) {
                                                        obj = linkedHashMap.get(A0.p.f171s);
                                                        if (obj == null) {
                                                            obj = null;
                                                        }
                                                        fVar = (f) obj;
                                                        if (fVar == null) {
                                                            zA3 = false;
                                                        } else {
                                                            zA3 = f.a(fVar.a, 4);
                                                        }
                                                        if (zA3) {
                                                            obj2 = linkedHashMap.get(tVar3);
                                                            if (obj2 == null) {
                                                                obj2 = null;
                                                            }
                                                            if (F1.j.a(obj2, Boolean.TRUE)) {
                                                                accessibilityEventH = h(x(i23), 4);
                                                                m mVar3 = new m(mVar.a, true, d2, iVar);
                                                                list = (List) H1.a.y(mVar3.i(), A0.p.a);
                                                                if (list != null) {
                                                                    strU = p031l0.c.u(list, ",");
                                                                } else {
                                                                    strU = null;
                                                                }
                                                                list2 = (List) H1.a.y(mVar3.i(), A0.p.f173u);
                                                                if (list2 != null) {
                                                                    strU2 = p031l0.c.u(list2, ",");
                                                                } else {
                                                                    strU2 = null;
                                                                }
                                                                if (strU != null) {
                                                                    accessibilityEventH.setContentDescription(strU);
                                                                }
                                                                if (strU2 != null) {
                                                                    accessibilityEventH.getText().add(strU2);
                                                                }
                                                                z(accessibilityEventH);
                                                                mVar = mVar;
                                                                i23 = i23;
                                                                jArr3 = jArr3;
                                                                length3 = length3;
                                                                i8 = i10;
                                                                i9 = 8;
                                                            } else {
                                                                i11 = 8;
                                                                B(this, x(i23), 2048, 0, 8);
                                                            }
                                                        } else {
                                                            i11 = 8;
                                                            B(this, x(i23), 2048, 64, 8);
                                                            B(this, x(i23), 2048, 0, 8);
                                                        }
                                                    } else {
                                                        i11 = 8;
                                                        if (F1.j.a(tVar, A0.p.a)) {
                                                            int iX = x(i23);
                                                            Object value3 = entry.getValue();
                                                            F1.j.c(value3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                            A(iX, 2048, 4, (List) value3);
                                                        } else {
                                                            tVar4 = A0.p.f176x;
                                                            str2 = "";
                                                            if (F1.j.a(tVar, tVar4)) {
                                                                if (linkedHashMap.containsKey(A0.h.f108i)) {
                                                                    c0043g = (C0043g) H1.a.y(iVar2, tVar4);
                                                                    if (c0043g == null) {
                                                                        c0043g = "";
                                                                    }
                                                                    charSequence = (C0043g) H1.a.y(iVar, tVar4);
                                                                    if (charSequence == null) {
                                                                        charSequence = "";
                                                                    }
                                                                    charSequenceJ = J(charSequence);
                                                                    length = c0043g.length();
                                                                    length2 = charSequence.length();
                                                                    if (length > length2) {
                                                                        i13 = length2;
                                                                    } else {
                                                                        i13 = length;
                                                                    }
                                                                    i14 = 0;
                                                                    while (true) {
                                                                        jArr3 = jArr3;
                                                                        if (i14 >= i13) {
                                                                            length3 = length3;
                                                                            break;
                                                                        }
                                                                        length3 = length3;
                                                                        if (c0043g.charAt(i14) != charSequence.charAt(i14)) {
                                                                            break;
                                                                        }
                                                                        i14++;
                                                                        jArr3 = jArr3;
                                                                        length3 = length3;
                                                                    }
                                                                    i15 = 0;
                                                                    while (i15 < i13 - i14) {
                                                                        i16 = i13;
                                                                        if (c0043g.charAt((length - 1) - i15) != charSequence.charAt((length2 - 1) - i15)) {
                                                                            break;
                                                                        }
                                                                        i15++;
                                                                        i13 = i16;
                                                                    }
                                                                    int i25 = (length - i15) - i14;
                                                                    int i26 = (length2 - i15) - i14;
                                                                    A0.t tVar8 = A0.p.f152C;
                                                                    LinkedHashMap linkedHashMap2 = iVar2.f125h;
                                                                    boolean zContainsKey2 = linkedHashMap2.containsKey(tVar8);
                                                                    boolean zContainsKey3 = linkedHashMap.containsKey(tVar8);
                                                                    zContainsKey = linkedHashMap2.containsKey(A0.p.f176x);
                                                                    if (zContainsKey || zContainsKey2 || !zContainsKey3) {
                                                                        z3 = false;
                                                                    } else {
                                                                        z3 = true;
                                                                    }
                                                                    if (zContainsKey || !zContainsKey2 || zContainsKey3) {
                                                                        z4 = false;
                                                                    } else {
                                                                        z4 = true;
                                                                    }
                                                                    if (!z3 || z4) {
                                                                        i12 = i7;
                                                                        g2 = g4;
                                                                        i9 = 8;
                                                                        accessibilityEventI = i(x(i23), 0, 0, Integer.valueOf(length2), charSequenceJ);
                                                                    } else {
                                                                        accessibilityEventI = h(x(i23), 16);
                                                                        accessibilityEventI.setFromIndex(i14);
                                                                        accessibilityEventI.setRemovedCount(i25);
                                                                        accessibilityEventI.setAddedCount(i26);
                                                                        accessibilityEventI.setBeforeText(c0043g);
                                                                        accessibilityEventI.getText().add(charSequenceJ);
                                                                        i9 = 8;
                                                                        int i27 = i7;
                                                                        g2 = g4;
                                                                        i12 = i27;
                                                                    }
                                                                    accessibilityEventI.setClassName("android.widget.EditText");
                                                                    z(accessibilityEventI);
                                                                    if (z3 || z4) {
                                                                        long j4 = ((J) iVar.b(A0.p.f177y)).a;
                                                                        accessibilityEventI.setFromIndex((int) (j4 >> 32));
                                                                        accessibilityEventI.setToIndex((int) (j4 & 4294967295L));
                                                                        z(accessibilityEventI);
                                                                    }
                                                                } else {
                                                                    i23 = i23;
                                                                    jArr3 = jArr3;
                                                                    length3 = length3;
                                                                    i10 = i10;
                                                                    i9 = 8;
                                                                    int i28 = i7;
                                                                    g2 = g4;
                                                                    i12 = i28;
                                                                    B(this, x(i23), 2048, 2, 8);
                                                                }
                                                                i23 = i23;
                                                                i8 = i10;
                                                            } else {
                                                                mVar = mVar;
                                                                jArr3 = jArr3;
                                                                length3 = length3;
                                                                i9 = 8;
                                                                i8 = i10;
                                                                int i29 = i7;
                                                                g2 = g4;
                                                                i12 = i29;
                                                                tVar5 = A0.p.f177y;
                                                                zA4 = F1.j.a(tVar, tVar5);
                                                                i17 = mVar.f136g;
                                                                if (zA4) {
                                                                    c0043g2 = (C0043g) H1.a.y(iVar, tVar4);
                                                                    if (c0043g2 != null && (str3 = c0043g2.a) != null) {
                                                                        str2 = str3;
                                                                    }
                                                                    J j5 = (J) iVar.b(tVar5);
                                                                    int iX2 = x(i23);
                                                                    long j6 = j5.a;
                                                                    z(i(iX2, Integer.valueOf((int) (j6 >> 32)), Integer.valueOf((int) (j6 & 4294967295L)), Integer.valueOf(str2.length()), J(str2)));
                                                                    D(i17);
                                                                    i8 = i8;
                                                                    i23 = i23;
                                                                } else {
                                                                    i23 = i23;
                                                                    if (F1.j.a(tVar, tVar7)) {
                                                                        zA5 = true;
                                                                    } else {
                                                                        zA5 = F1.j.a(tVar, A0.p.p);
                                                                    }
                                                                    if (zA5) {
                                                                        t(d2);
                                                                        size = arrayList4.size();
                                                                        i18 = 0;
                                                                        while (true) {
                                                                            if (i18 >= size) {
                                                                                f3 = null;
                                                                                break;
                                                                            } else {
                                                                                if (((F0) arrayList4.get(i18)).f7081h == i23) {
                                                                                    f3 = (F0) arrayList4.get(i18);
                                                                                    break;
                                                                                }
                                                                                i18++;
                                                                            }
                                                                        }
                                                                        F1.j.b(f3);
                                                                        obj3 = linkedHashMap.get(tVar7);
                                                                        if (obj3 == null) {
                                                                            obj3 = null;
                                                                        }
                                                                        f3.f7085l = (g) obj3;
                                                                        obj4 = linkedHashMap.get(A0.p.p);
                                                                        if (obj4 == null) {
                                                                            obj4 = null;
                                                                        }
                                                                        f3.f7086m = (g) obj4;
                                                                        if (f3.f7082i.contains(f3)) {
                                                                            this.f7099d.getSnapshotObserver().a(f3, this.f7098M, new d0(f3, 12, this));
                                                                        }
                                                                    } else if (F1.j.a(tVar, A0.p.f164k)) {
                                                                        value = entry.getValue();
                                                                        F1.j.c(value, "null cannot be cast to non-null type kotlin.Boolean");
                                                                        if (((Boolean) value).booleanValue()) {
                                                                            z(h(x(i17), 8));
                                                                        }
                                                                        B(this, x(i17), 2048, 0, 8);
                                                                    } else {
                                                                        tVar6 = A0.h.f120v;
                                                                        if (F1.j.a(tVar, tVar6)) {
                                                                            list3 = (List) iVar.b(tVar6);
                                                                            list4 = (List) H1.a.y(iVar2, tVar6);
                                                                            if (list4 != null) {
                                                                                linkedHashSet = new LinkedHashSet();
                                                                                if (list3.size() > 0) {
                                                                                    j.o(list3.get(0));
                                                                                    throw null;
                                                                                }
                                                                                linkedHashSet2 = new LinkedHashSet();
                                                                                if (list4.size() > 0) {
                                                                                    j.o(list4.get(0));
                                                                                    throw null;
                                                                                }
                                                                                if (linkedHashSet.containsAll(linkedHashSet2) || !linkedHashSet2.containsAll(linkedHashSet)) {
                                                                                    z6 = true;
                                                                                } else {
                                                                                    z6 = false;
                                                                                }
                                                                            } else if (!list3.isEmpty()) {
                                                                                z6 = true;
                                                                                i21 = i8;
                                                                                i20 = 8;
                                                                                i22 = i12;
                                                                                g3 = g2;
                                                                                arrayList5 = arrayList3;
                                                                                jArr3 = jArr3;
                                                                                length3 = length3;
                                                                                i23 = i23;
                                                                                mVar = mVar;
                                                                                iArr4 = iArr3;
                                                                            }
                                                                        } else {
                                                                            if (entry.getValue() instanceof A0.a) {
                                                                                Object value4 = entry.getValue();
                                                                                F1.j.c(value4, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                                aVar = (A0.a) value4;
                                                                                objY = H1.a.y(iVar2, (A0.t) entry.getKey());
                                                                                if (aVar != objY) {
                                                                                    if (objY instanceof A0.a) {
                                                                                        aVar2 = (A0.a) objY;
                                                                                        if (F1.j.a(aVar.a, aVar2.a)) {
                                                                                            p050s1.c cVar = aVar2.f90b;
                                                                                            p050s1.c cVar2 = aVar.f90b;
                                                                                            z5 = (cVar2 == null || cVar == null) && (cVar2 == null || cVar != null);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if (z5) {
                                                                                    z6 = false;
                                                                                }
                                                                            }
                                                                            z6 = true;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            i23 = i23;
                                                            i21 = i8;
                                                            mVar = mVar;
                                                            i20 = i9;
                                                            i22 = i12;
                                                            g3 = g2;
                                                            arrayList5 = arrayList3;
                                                            iArr4 = iArr3;
                                                            jArr3 = jArr3;
                                                            length3 = length3;
                                                        }
                                                    }
                                                }
                                                i9 = i11;
                                                i8 = i10;
                                            }
                                        }
                                        int i30 = i7;
                                        g2 = g4;
                                        i12 = i30;
                                        i23 = i23;
                                        i21 = i8;
                                        mVar = mVar;
                                        i20 = i9;
                                        i22 = i12;
                                        g3 = g2;
                                        arrayList5 = arrayList3;
                                        iArr4 = iArr3;
                                        jArr3 = jArr3;
                                        length3 = length3;
                                    }
                                    i8 = i21;
                                    arrayList3 = arrayList5;
                                    iArr3 = iArr4;
                                    jArr3 = jArr3;
                                    length3 = length3;
                                    i9 = 8;
                                    mVar = mVar;
                                    i23 = i23;
                                    int i31 = i7;
                                    g2 = g4;
                                    i12 = i31;
                                    i23 = i23;
                                    i21 = i8;
                                    mVar = mVar;
                                    i20 = i9;
                                    i22 = i12;
                                    g3 = g2;
                                    arrayList5 = arrayList3;
                                    iArr4 = iArr3;
                                    jArr3 = jArr3;
                                    length3 = length3;
                                }
                                int size2 = arrayList5.size();
                                int i32 = 0;
                                while (true) {
                                    if (i32 >= size2) {
                                        f2 = null;
                                        break;
                                    }
                                    int i33 = size2;
                                    if (((F0) arrayList5.get(i32)).f7081h == i23) {
                                        f2 = (F0) arrayList5.get(i32);
                                        break;
                                    } else {
                                        i32++;
                                        size2 = i33;
                                    }
                                }
                                if (f2 != null) {
                                    z2 = false;
                                } else {
                                    f2 = new F0(i23, arrayList4);
                                    z2 = true;
                                }
                                arrayList4.add(f2);
                                if (z2) {
                                    tVar = (A0.t) entry.getKey();
                                    tVar2 = A0.p.f157d;
                                    if (F1.j.a(tVar, tVar2)) {
                                        Object value5 = entry.getValue();
                                        F1.j.c(value5, "null cannot be cast to non-null type kotlin.String");
                                        str = (String) value5;
                                        if (iVar2.f125h.containsKey(tVar2)) {
                                            C(i23, 8, str);
                                            i8 = i21;
                                            arrayList3 = arrayList5;
                                            iArr3 = iArr4;
                                            jArr3 = jArr3;
                                            length3 = length3;
                                            mVar = mVar;
                                            i23 = i23;
                                            i9 = 8;
                                        } else {
                                            i8 = i21;
                                            arrayList3 = arrayList5;
                                            iArr3 = iArr4;
                                            jArr3 = jArr3;
                                            length3 = length3;
                                            i9 = 8;
                                            mVar = mVar;
                                            i23 = i23;
                                        }
                                    } else {
                                        if (F1.j.a(tVar, A0.p.f155b)) {
                                            zA = true;
                                        } else {
                                            zA = F1.j.a(tVar, A0.p.f151B);
                                        }
                                        if (zA) {
                                            B(this, x(i23), 2048, 64, 8);
                                            B(this, x(i23), 2048, 0, 8);
                                            arrayList3 = arrayList5;
                                            iArr3 = iArr4;
                                            jArr3 = jArr3;
                                            length3 = length3;
                                            mVar = mVar;
                                            i23 = i23;
                                            i9 = 8;
                                            i8 = i21;
                                        } else {
                                            i10 = i21;
                                            i11 = 8;
                                            if (F1.j.a(tVar, A0.p.f156c)) {
                                                B(this, x(i23), 2048, 64, 8);
                                                B(this, x(i23), 2048, 0, 8);
                                                arrayList3 = arrayList5;
                                                iArr3 = iArr4;
                                            } else {
                                                tVar3 = A0.p.f150A;
                                                zA2 = F1.j.a(tVar, tVar3);
                                                d2 = mVar.f132c;
                                                arrayList3 = arrayList5;
                                                linkedHashMap = iVar.f125h;
                                                iArr3 = iArr4;
                                                if (zA2) {
                                                    obj = linkedHashMap.get(A0.p.f171s);
                                                    if (obj == null) {
                                                        obj = null;
                                                    }
                                                    fVar = (f) obj;
                                                    if (fVar == null) {
                                                        zA3 = false;
                                                    } else {
                                                        zA3 = f.a(fVar.a, 4);
                                                    }
                                                    if (zA3) {
                                                        obj2 = linkedHashMap.get(tVar3);
                                                        if (obj2 == null) {
                                                            obj2 = null;
                                                        }
                                                        if (F1.j.a(obj2, Boolean.TRUE)) {
                                                            accessibilityEventH = h(x(i23), 4);
                                                            m mVar4 = new m(mVar.a, true, d2, iVar);
                                                            list = (List) H1.a.y(mVar4.i(), A0.p.a);
                                                            if (list != null) {
                                                                strU = p031l0.c.u(list, ",");
                                                            } else {
                                                                strU = null;
                                                            }
                                                            list2 = (List) H1.a.y(mVar4.i(), A0.p.f173u);
                                                            if (list2 != null) {
                                                                strU2 = p031l0.c.u(list2, ",");
                                                            } else {
                                                                strU2 = null;
                                                            }
                                                            if (strU != null) {
                                                                accessibilityEventH.setContentDescription(strU);
                                                            }
                                                            if (strU2 != null) {
                                                                accessibilityEventH.getText().add(strU2);
                                                            }
                                                            z(accessibilityEventH);
                                                            mVar = mVar;
                                                            i23 = i23;
                                                            jArr3 = jArr3;
                                                            length3 = length3;
                                                            i8 = i10;
                                                            i9 = 8;
                                                        } else {
                                                            i11 = 8;
                                                            B(this, x(i23), 2048, 0, 8);
                                                        }
                                                    } else {
                                                        i11 = 8;
                                                        B(this, x(i23), 2048, 64, 8);
                                                        B(this, x(i23), 2048, 0, 8);
                                                    }
                                                } else {
                                                    i11 = 8;
                                                    if (F1.j.a(tVar, A0.p.a)) {
                                                        int iX3 = x(i23);
                                                        Object value6 = entry.getValue();
                                                        F1.j.c(value6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                        A(iX3, 2048, 4, (List) value6);
                                                    } else {
                                                        tVar4 = A0.p.f176x;
                                                        str2 = "";
                                                        if (F1.j.a(tVar, tVar4)) {
                                                            if (linkedHashMap.containsKey(A0.h.f108i)) {
                                                                c0043g = (C0043g) H1.a.y(iVar2, tVar4);
                                                                if (c0043g == null) {
                                                                    c0043g = "";
                                                                }
                                                                charSequence = (C0043g) H1.a.y(iVar, tVar4);
                                                                if (charSequence == null) {
                                                                    charSequence = "";
                                                                }
                                                                charSequenceJ = J(charSequence);
                                                                length = c0043g.length();
                                                                length2 = charSequence.length();
                                                                if (length > length2) {
                                                                    i13 = length2;
                                                                } else {
                                                                    i13 = length;
                                                                }
                                                                i14 = 0;
                                                                while (true) {
                                                                    jArr3 = jArr3;
                                                                    if (i14 >= i13) {
                                                                        length3 = length3;
                                                                        break;
                                                                    }
                                                                    length3 = length3;
                                                                    if (c0043g.charAt(i14) != charSequence.charAt(i14)) {
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        i14++;
                                                                        jArr3 = jArr3;
                                                                        length3 = length3;
                                                                    }
                                                                }
                                                                i15 = 0;
                                                                while (i15 < i13 - i14) {
                                                                    i16 = i13;
                                                                    if (c0043g.charAt((length - 1) - i15) != charSequence.charAt((length2 - 1) - i15)) {
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        i15++;
                                                                        i13 = i16;
                                                                    }
                                                                }
                                                                int i210 = (length - i15) - i14;
                                                                int i211 = (length2 - i15) - i14;
                                                                A0.t tVar9 = A0.p.f152C;
                                                                LinkedHashMap linkedHashMap3 = iVar2.f125h;
                                                                boolean zContainsKey4 = linkedHashMap3.containsKey(tVar9);
                                                                boolean zContainsKey5 = linkedHashMap.containsKey(tVar9);
                                                                zContainsKey = linkedHashMap3.containsKey(A0.p.f176x);
                                                                if (zContainsKey) {
                                                                    z3 = false;
                                                                } else {
                                                                    z3 = false;
                                                                }
                                                                if (zContainsKey) {
                                                                    z4 = false;
                                                                } else {
                                                                    z4 = false;
                                                                }
                                                                if (z3) {
                                                                    i12 = i7;
                                                                    g2 = g4;
                                                                    i9 = 8;
                                                                    accessibilityEventI = i(x(i23), 0, 0, Integer.valueOf(length2), charSequenceJ);
                                                                } else {
                                                                    i12 = i7;
                                                                    g2 = g4;
                                                                    i9 = 8;
                                                                    accessibilityEventI = i(x(i23), 0, 0, Integer.valueOf(length2), charSequenceJ);
                                                                }
                                                                accessibilityEventI.setClassName("android.widget.EditText");
                                                                z(accessibilityEventI);
                                                                if (z3) {
                                                                    long j7 = ((J) iVar.b(A0.p.f177y)).a;
                                                                    accessibilityEventI.setFromIndex((int) (j7 >> 32));
                                                                    accessibilityEventI.setToIndex((int) (j7 & 4294967295L));
                                                                    z(accessibilityEventI);
                                                                } else {
                                                                    long j8 = ((J) iVar.b(A0.p.f177y)).a;
                                                                    accessibilityEventI.setFromIndex((int) (j8 >> 32));
                                                                    accessibilityEventI.setToIndex((int) (j8 & 4294967295L));
                                                                    z(accessibilityEventI);
                                                                }
                                                            } else {
                                                                i23 = i23;
                                                                jArr3 = jArr3;
                                                                length3 = length3;
                                                                i10 = i10;
                                                                i9 = 8;
                                                                int i212 = i7;
                                                                g2 = g4;
                                                                i12 = i212;
                                                                B(this, x(i23), 2048, 2, 8);
                                                            }
                                                            i23 = i23;
                                                            i8 = i10;
                                                        } else {
                                                            mVar = mVar;
                                                            jArr3 = jArr3;
                                                            length3 = length3;
                                                            i9 = 8;
                                                            i8 = i10;
                                                            int i213 = i7;
                                                            g2 = g4;
                                                            i12 = i213;
                                                            tVar5 = A0.p.f177y;
                                                            zA4 = F1.j.a(tVar, tVar5);
                                                            i17 = mVar.f136g;
                                                            if (zA4) {
                                                                c0043g2 = (C0043g) H1.a.y(iVar, tVar4);
                                                                if (c0043g2 != null) {
                                                                    str2 = str3;
                                                                }
                                                                J j9 = (J) iVar.b(tVar5);
                                                                int iX4 = x(i23);
                                                                long j10 = j9.a;
                                                                z(i(iX4, Integer.valueOf((int) (j10 >> 32)), Integer.valueOf((int) (j10 & 4294967295L)), Integer.valueOf(str2.length()), J(str2)));
                                                                D(i17);
                                                                i8 = i8;
                                                                i23 = i23;
                                                            } else {
                                                                i23 = i23;
                                                                if (F1.j.a(tVar, tVar7)) {
                                                                    zA5 = true;
                                                                } else {
                                                                    zA5 = F1.j.a(tVar, A0.p.p);
                                                                }
                                                                if (zA5) {
                                                                    t(d2);
                                                                    size = arrayList4.size();
                                                                    i18 = 0;
                                                                    while (true) {
                                                                        if (i18 >= size) {
                                                                            f3 = null;
                                                                            break;
                                                                        } else {
                                                                            if (((F0) arrayList4.get(i18)).f7081h == i23) {
                                                                                f3 = (F0) arrayList4.get(i18);
                                                                                break;
                                                                            }
                                                                            i18++;
                                                                        }
                                                                    }
                                                                    F1.j.b(f3);
                                                                    obj3 = linkedHashMap.get(tVar7);
                                                                    if (obj3 == null) {
                                                                        obj3 = null;
                                                                    }
                                                                    f3.f7085l = (g) obj3;
                                                                    obj4 = linkedHashMap.get(A0.p.p);
                                                                    if (obj4 == null) {
                                                                        obj4 = null;
                                                                    }
                                                                    f3.f7086m = (g) obj4;
                                                                    if (f3.f7082i.contains(f3)) {
                                                                        this.f7099d.getSnapshotObserver().a(f3, this.f7098M, new d0(f3, 12, this));
                                                                    }
                                                                } else if (F1.j.a(tVar, A0.p.f164k)) {
                                                                    value = entry.getValue();
                                                                    F1.j.c(value, "null cannot be cast to non-null type kotlin.Boolean");
                                                                    if (((Boolean) value).booleanValue()) {
                                                                        z(h(x(i17), 8));
                                                                    }
                                                                    B(this, x(i17), 2048, 0, 8);
                                                                } else {
                                                                    tVar6 = A0.h.f120v;
                                                                    if (F1.j.a(tVar, tVar6)) {
                                                                        list3 = (List) iVar.b(tVar6);
                                                                        list4 = (List) H1.a.y(iVar2, tVar6);
                                                                        if (list4 != null) {
                                                                            linkedHashSet = new LinkedHashSet();
                                                                            if (list3.size() > 0) {
                                                                                j.o(list3.get(0));
                                                                                throw null;
                                                                            }
                                                                            linkedHashSet2 = new LinkedHashSet();
                                                                            if (list4.size() > 0) {
                                                                                j.o(list4.get(0));
                                                                                throw null;
                                                                            }
                                                                            if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                            }
                                                                            z6 = true;
                                                                        } else if (!list3.isEmpty()) {
                                                                            z6 = true;
                                                                            i21 = i8;
                                                                            i20 = 8;
                                                                            i22 = i12;
                                                                            g3 = g2;
                                                                            arrayList5 = arrayList3;
                                                                            jArr3 = jArr3;
                                                                            length3 = length3;
                                                                            i23 = i23;
                                                                            mVar = mVar;
                                                                            iArr4 = iArr3;
                                                                        }
                                                                    } else {
                                                                        if (entry.getValue() instanceof A0.a) {
                                                                            Object value7 = entry.getValue();
                                                                            F1.j.c(value7, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                            aVar = (A0.a) value7;
                                                                            objY = H1.a.y(iVar2, (A0.t) entry.getKey());
                                                                            if (aVar != objY) {
                                                                                if (objY instanceof A0.a) {
                                                                                    aVar2 = (A0.a) objY;
                                                                                    if (F1.j.a(aVar.a, aVar2.a)) {
                                                                                        p050s1.c cVar3 = aVar2.f90b;
                                                                                        p050s1.c cVar4 = aVar.f90b;
                                                                                        if (cVar4 == null) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (z5) {
                                                                                z6 = false;
                                                                            }
                                                                        }
                                                                        z6 = true;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        i23 = i23;
                                                        i21 = i8;
                                                        mVar = mVar;
                                                        i20 = i9;
                                                        i22 = i12;
                                                        g3 = g2;
                                                        arrayList5 = arrayList3;
                                                        iArr4 = iArr3;
                                                        jArr3 = jArr3;
                                                        length3 = length3;
                                                    }
                                                }
                                            }
                                            i9 = i11;
                                            i8 = i10;
                                        }
                                    }
                                    int i34 = i7;
                                    g2 = g4;
                                    i12 = i34;
                                    i23 = i23;
                                    i21 = i8;
                                    mVar = mVar;
                                    i20 = i9;
                                    i22 = i12;
                                    g3 = g2;
                                    arrayList5 = arrayList3;
                                    iArr4 = iArr3;
                                    jArr3 = jArr3;
                                    length3 = length3;
                                } else {
                                    tVar = (A0.t) entry.getKey();
                                    tVar2 = A0.p.f157d;
                                    if (F1.j.a(tVar, tVar2)) {
                                        Object value8 = entry.getValue();
                                        F1.j.c(value8, "null cannot be cast to non-null type kotlin.String");
                                        str = (String) value8;
                                        if (iVar2.f125h.containsKey(tVar2)) {
                                            C(i23, 8, str);
                                            i8 = i21;
                                            arrayList3 = arrayList5;
                                            iArr3 = iArr4;
                                            jArr3 = jArr3;
                                            length3 = length3;
                                            mVar = mVar;
                                            i23 = i23;
                                            i9 = 8;
                                        } else {
                                            i8 = i21;
                                            arrayList3 = arrayList5;
                                            iArr3 = iArr4;
                                            jArr3 = jArr3;
                                            length3 = length3;
                                            i9 = 8;
                                            mVar = mVar;
                                            i23 = i23;
                                        }
                                    } else {
                                        if (F1.j.a(tVar, A0.p.f155b)) {
                                            zA = true;
                                        } else {
                                            zA = F1.j.a(tVar, A0.p.f151B);
                                        }
                                        if (zA) {
                                            B(this, x(i23), 2048, 64, 8);
                                            B(this, x(i23), 2048, 0, 8);
                                            arrayList3 = arrayList5;
                                            iArr3 = iArr4;
                                            jArr3 = jArr3;
                                            length3 = length3;
                                            mVar = mVar;
                                            i23 = i23;
                                            i9 = 8;
                                            i8 = i21;
                                        } else {
                                            i10 = i21;
                                            i11 = 8;
                                            if (F1.j.a(tVar, A0.p.f156c)) {
                                                B(this, x(i23), 2048, 64, 8);
                                                B(this, x(i23), 2048, 0, 8);
                                                arrayList3 = arrayList5;
                                                iArr3 = iArr4;
                                            } else {
                                                tVar3 = A0.p.f150A;
                                                zA2 = F1.j.a(tVar, tVar3);
                                                d2 = mVar.f132c;
                                                arrayList3 = arrayList5;
                                                linkedHashMap = iVar.f125h;
                                                iArr3 = iArr4;
                                                if (zA2) {
                                                    obj = linkedHashMap.get(A0.p.f171s);
                                                    if (obj == null) {
                                                        obj = null;
                                                    }
                                                    fVar = (f) obj;
                                                    if (fVar == null) {
                                                        zA3 = false;
                                                    } else {
                                                        zA3 = f.a(fVar.a, 4);
                                                    }
                                                    if (zA3) {
                                                        obj2 = linkedHashMap.get(tVar3);
                                                        if (obj2 == null) {
                                                            obj2 = null;
                                                        }
                                                        if (F1.j.a(obj2, Boolean.TRUE)) {
                                                            accessibilityEventH = h(x(i23), 4);
                                                            m mVar5 = new m(mVar.a, true, d2, iVar);
                                                            list = (List) H1.a.y(mVar5.i(), A0.p.a);
                                                            if (list != null) {
                                                                strU = p031l0.c.u(list, ",");
                                                            } else {
                                                                strU = null;
                                                            }
                                                            list2 = (List) H1.a.y(mVar5.i(), A0.p.f173u);
                                                            if (list2 != null) {
                                                                strU2 = p031l0.c.u(list2, ",");
                                                            } else {
                                                                strU2 = null;
                                                            }
                                                            if (strU != null) {
                                                                accessibilityEventH.setContentDescription(strU);
                                                            }
                                                            if (strU2 != null) {
                                                                accessibilityEventH.getText().add(strU2);
                                                            }
                                                            z(accessibilityEventH);
                                                            mVar = mVar;
                                                            i23 = i23;
                                                            jArr3 = jArr3;
                                                            length3 = length3;
                                                            i8 = i10;
                                                            i9 = 8;
                                                        } else {
                                                            i11 = 8;
                                                            B(this, x(i23), 2048, 0, 8);
                                                        }
                                                    } else {
                                                        i11 = 8;
                                                        B(this, x(i23), 2048, 64, 8);
                                                        B(this, x(i23), 2048, 0, 8);
                                                    }
                                                } else {
                                                    i11 = 8;
                                                    if (F1.j.a(tVar, A0.p.a)) {
                                                        int iX5 = x(i23);
                                                        Object value9 = entry.getValue();
                                                        F1.j.c(value9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                        A(iX5, 2048, 4, (List) value9);
                                                    } else {
                                                        tVar4 = A0.p.f176x;
                                                        str2 = "";
                                                        if (F1.j.a(tVar, tVar4)) {
                                                            if (linkedHashMap.containsKey(A0.h.f108i)) {
                                                                c0043g = (C0043g) H1.a.y(iVar2, tVar4);
                                                                if (c0043g == null) {
                                                                    c0043g = "";
                                                                }
                                                                charSequence = (C0043g) H1.a.y(iVar, tVar4);
                                                                if (charSequence == null) {
                                                                    charSequence = "";
                                                                }
                                                                charSequenceJ = J(charSequence);
                                                                length = c0043g.length();
                                                                length2 = charSequence.length();
                                                                if (length > length2) {
                                                                    i13 = length2;
                                                                } else {
                                                                    i13 = length;
                                                                }
                                                                i14 = 0;
                                                                while (true) {
                                                                    jArr3 = jArr3;
                                                                    if (i14 >= i13) {
                                                                        length3 = length3;
                                                                        break;
                                                                    }
                                                                    length3 = length3;
                                                                    if (c0043g.charAt(i14) != charSequence.charAt(i14)) {
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        i14++;
                                                                        jArr3 = jArr3;
                                                                        length3 = length3;
                                                                    }
                                                                }
                                                                i15 = 0;
                                                                while (i15 < i13 - i14) {
                                                                    i16 = i13;
                                                                    if (c0043g.charAt((length - 1) - i15) != charSequence.charAt((length2 - 1) - i15)) {
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        i15++;
                                                                        i13 = i16;
                                                                    }
                                                                }
                                                                int i214 = (length - i15) - i14;
                                                                int i215 = (length2 - i15) - i14;
                                                                A0.t tVar10 = A0.p.f152C;
                                                                LinkedHashMap linkedHashMap4 = iVar2.f125h;
                                                                boolean zContainsKey6 = linkedHashMap4.containsKey(tVar10);
                                                                boolean zContainsKey7 = linkedHashMap.containsKey(tVar10);
                                                                zContainsKey = linkedHashMap4.containsKey(A0.p.f176x);
                                                                if (zContainsKey) {
                                                                    z3 = false;
                                                                } else {
                                                                    z3 = false;
                                                                }
                                                                if (zContainsKey) {
                                                                    z4 = false;
                                                                } else {
                                                                    z4 = false;
                                                                }
                                                                if (z3) {
                                                                    i12 = i7;
                                                                    g2 = g4;
                                                                    i9 = 8;
                                                                    accessibilityEventI = i(x(i23), 0, 0, Integer.valueOf(length2), charSequenceJ);
                                                                } else {
                                                                    i12 = i7;
                                                                    g2 = g4;
                                                                    i9 = 8;
                                                                    accessibilityEventI = i(x(i23), 0, 0, Integer.valueOf(length2), charSequenceJ);
                                                                }
                                                                accessibilityEventI.setClassName("android.widget.EditText");
                                                                z(accessibilityEventI);
                                                                if (z3) {
                                                                    long j11 = ((J) iVar.b(A0.p.f177y)).a;
                                                                    accessibilityEventI.setFromIndex((int) (j11 >> 32));
                                                                    accessibilityEventI.setToIndex((int) (j11 & 4294967295L));
                                                                    z(accessibilityEventI);
                                                                } else {
                                                                    long j12 = ((J) iVar.b(A0.p.f177y)).a;
                                                                    accessibilityEventI.setFromIndex((int) (j12 >> 32));
                                                                    accessibilityEventI.setToIndex((int) (j12 & 4294967295L));
                                                                    z(accessibilityEventI);
                                                                }
                                                            } else {
                                                                i23 = i23;
                                                                jArr3 = jArr3;
                                                                length3 = length3;
                                                                i10 = i10;
                                                                i9 = 8;
                                                                int i216 = i7;
                                                                g2 = g4;
                                                                i12 = i216;
                                                                B(this, x(i23), 2048, 2, 8);
                                                            }
                                                            i23 = i23;
                                                            i8 = i10;
                                                        } else {
                                                            mVar = mVar;
                                                            jArr3 = jArr3;
                                                            length3 = length3;
                                                            i9 = 8;
                                                            i8 = i10;
                                                            int i217 = i7;
                                                            g2 = g4;
                                                            i12 = i217;
                                                            tVar5 = A0.p.f177y;
                                                            zA4 = F1.j.a(tVar, tVar5);
                                                            i17 = mVar.f136g;
                                                            if (zA4) {
                                                                c0043g2 = (C0043g) H1.a.y(iVar, tVar4);
                                                                if (c0043g2 != null) {
                                                                    str2 = str3;
                                                                }
                                                                J j13 = (J) iVar.b(tVar5);
                                                                int iX6 = x(i23);
                                                                long j14 = j13.a;
                                                                z(i(iX6, Integer.valueOf((int) (j14 >> 32)), Integer.valueOf((int) (j14 & 4294967295L)), Integer.valueOf(str2.length()), J(str2)));
                                                                D(i17);
                                                                i8 = i8;
                                                                i23 = i23;
                                                            } else {
                                                                i23 = i23;
                                                                if (F1.j.a(tVar, tVar7)) {
                                                                    zA5 = true;
                                                                } else {
                                                                    zA5 = F1.j.a(tVar, A0.p.p);
                                                                }
                                                                if (zA5) {
                                                                    t(d2);
                                                                    size = arrayList4.size();
                                                                    i18 = 0;
                                                                    while (true) {
                                                                        if (i18 >= size) {
                                                                            f3 = null;
                                                                            break;
                                                                        } else {
                                                                            if (((F0) arrayList4.get(i18)).f7081h == i23) {
                                                                                f3 = (F0) arrayList4.get(i18);
                                                                                break;
                                                                            }
                                                                            i18++;
                                                                        }
                                                                    }
                                                                    F1.j.b(f3);
                                                                    obj3 = linkedHashMap.get(tVar7);
                                                                    if (obj3 == null) {
                                                                        obj3 = null;
                                                                    }
                                                                    f3.f7085l = (g) obj3;
                                                                    obj4 = linkedHashMap.get(A0.p.p);
                                                                    if (obj4 == null) {
                                                                        obj4 = null;
                                                                    }
                                                                    f3.f7086m = (g) obj4;
                                                                    if (f3.f7082i.contains(f3)) {
                                                                        this.f7099d.getSnapshotObserver().a(f3, this.f7098M, new d0(f3, 12, this));
                                                                    }
                                                                } else if (F1.j.a(tVar, A0.p.f164k)) {
                                                                    value = entry.getValue();
                                                                    F1.j.c(value, "null cannot be cast to non-null type kotlin.Boolean");
                                                                    if (((Boolean) value).booleanValue()) {
                                                                        z(h(x(i17), 8));
                                                                    }
                                                                    B(this, x(i17), 2048, 0, 8);
                                                                } else {
                                                                    tVar6 = A0.h.f120v;
                                                                    if (F1.j.a(tVar, tVar6)) {
                                                                        list3 = (List) iVar.b(tVar6);
                                                                        list4 = (List) H1.a.y(iVar2, tVar6);
                                                                        if (list4 != null) {
                                                                            linkedHashSet = new LinkedHashSet();
                                                                            if (list3.size() > 0) {
                                                                                j.o(list3.get(0));
                                                                                throw null;
                                                                            }
                                                                            linkedHashSet2 = new LinkedHashSet();
                                                                            if (list4.size() > 0) {
                                                                                j.o(list4.get(0));
                                                                                throw null;
                                                                            }
                                                                            if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                            }
                                                                            z6 = true;
                                                                        } else if (!list3.isEmpty()) {
                                                                            z6 = true;
                                                                            i21 = i8;
                                                                            i20 = 8;
                                                                            i22 = i12;
                                                                            g3 = g2;
                                                                            arrayList5 = arrayList3;
                                                                            jArr3 = jArr3;
                                                                            length3 = length3;
                                                                            i23 = i23;
                                                                            mVar = mVar;
                                                                            iArr4 = iArr3;
                                                                        }
                                                                    } else {
                                                                        if (entry.getValue() instanceof A0.a) {
                                                                            Object value10 = entry.getValue();
                                                                            F1.j.c(value10, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                            aVar = (A0.a) value10;
                                                                            objY = H1.a.y(iVar2, (A0.t) entry.getKey());
                                                                            if (aVar != objY) {
                                                                                if (objY instanceof A0.a) {
                                                                                    aVar2 = (A0.a) objY;
                                                                                    if (F1.j.a(aVar.a, aVar2.a)) {
                                                                                        p050s1.c cVar5 = aVar2.f90b;
                                                                                        p050s1.c cVar6 = aVar.f90b;
                                                                                        if (cVar6 == null) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (z5) {
                                                                                z6 = false;
                                                                            }
                                                                        }
                                                                        z6 = true;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        i23 = i23;
                                                        i21 = i8;
                                                        mVar = mVar;
                                                        i20 = i9;
                                                        i22 = i12;
                                                        g3 = g2;
                                                        arrayList5 = arrayList3;
                                                        iArr4 = iArr3;
                                                        jArr3 = jArr3;
                                                        length3 = length3;
                                                    }
                                                }
                                            }
                                            i9 = i11;
                                            i8 = i10;
                                        }
                                    }
                                    int i35 = i7;
                                    g2 = g4;
                                    i12 = i35;
                                    i23 = i23;
                                    i21 = i8;
                                    mVar = mVar;
                                    i20 = i9;
                                    i22 = i12;
                                    g3 = g2;
                                    arrayList5 = arrayList3;
                                    iArr4 = iArr3;
                                    jArr3 = jArr3;
                                    length3 = length3;
                                }
                            }
                        }
                    } else {
                        i3 = i22;
                        arrayList2 = arrayList5;
                        iArr2 = iArr4;
                        jArr2 = jArr3;
                        i4 = length3;
                        i5 = i20;
                        i6 = i21;
                    }
                    j3 >>= i5;
                    i22 = i3 + 1;
                    qVar2 = qVar;
                    i21 = i6;
                    i20 = i5;
                    arrayList5 = arrayList2;
                    iArr4 = iArr2;
                    jArr3 = jArr2;
                    length3 = i4;
                }
                arrayList = arrayList5;
                iArr = iArr4;
                jArr = jArr3;
                int i36 = length3;
                if (i21 != i20) {
                    return;
                } else {
                    i2 = i36;
                }
            } else {
                arrayList = arrayList5;
                iArr = iArr4;
                jArr = jArr3;
                i2 = length3;
            }
            if (i19 == i2) {
                return;
            }
            i19++;
            qVar2 = qVar;
            length3 = i2;
            arrayList5 = arrayList;
            iArr4 = iArr;
            jArr3 = jArr;
        }
    }

    public final void F(D d2, r rVar) {
        i iVarP;
        if (d2.E() && !this.f7099d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(d2)) {
            D d3 = null;
            if (!d2.D.f(8)) {
                d2 = d2.t();
                while (true) {
                    if (d2 == null) {
                        d2 = null;
                        break;
                    } else if (d2.D.f(8)) {
                        break;
                    } else {
                        d2 = d2.t();
                    }
                }
            }
            if (d2 == null || (iVarP = d2.p()) == null) {
                return;
            }
            if (!iVarP.f126i) {
                for (D dT = d2.t(); dT != null; dT = dT.t()) {
                    i iVarP2 = dT.p();
                    boolean z2 = false;
                    if (iVarP2 != null && iVarP2.f126i) {
                        z2 = true;
                    }
                    if (z2) {
                        d3 = dT;
                        break;
                    }
                }
                if (d3 != null) {
                    d2 = d3;
                }
            }
            int i2 = d2.f6652i;
            if (rVar.a(i2)) {
                B(this, x(i2), 2048, 1, 8);
            }
        }
    }

    public final void G(D d2) {
        if (d2.E() && !this.f7099d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(d2)) {
            int i2 = d2.f6652i;
            g gVar = (g) this.f7111q.f(i2);
            g gVar2 = (g) this.f7112r.f(i2);
            if (gVar == null && gVar2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventH = h(i2, 4096);
            if (gVar != null) {
                accessibilityEventH.setScrollX((int) ((Number) gVar.a.b()).floatValue());
                accessibilityEventH.setMaxScrollX((int) ((Number) gVar.f98b.b()).floatValue());
            }
            if (gVar2 != null) {
                accessibilityEventH.setScrollY((int) ((Number) gVar2.a.b()).floatValue());
                accessibilityEventH.setMaxScrollY((int) ((Number) gVar2.f98b.b()).floatValue());
            }
            z(accessibilityEventH);
        }
    }

    public final boolean H(m mVar, int i2, int i3, boolean z2) {
        String strQ;
        i iVar = mVar.f133d;
        A0.t tVar = A0.h.f107h;
        if (iVar.f125h.containsKey(tVar) && M.j(mVar)) {
            E1.f fVar = (E1.f) ((A0.a) mVar.f133d.b(tVar)).f90b;
            if (fVar != null) {
                return ((Boolean) fVar.g(Integer.valueOf(i2), Integer.valueOf(i3), Boolean.valueOf(z2))).booleanValue();
            }
            return false;
        }
        if ((i2 == i3 && i3 == this.f7115u) || (strQ = q(mVar)) == null) {
            return false;
        }
        if (i2 < 0 || i2 != i3 || i3 > strQ.length()) {
            i2 = -1;
        }
        this.f7115u = i2;
        boolean z3 = strQ.length() > 0;
        int i4 = mVar.f136g;
        z(i(x(i4), z3 ? Integer.valueOf(this.f7115u) : null, z3 ? Integer.valueOf(this.f7115u) : null, z3 ? Integer.valueOf(strQ.length()) : null, strQ));
        D(i4);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b8 A[EDGE_INSN: B:28:0x00b8->B:29:0x00cc BREAK  A[LOOP:2: B:17:0x0051->B:27:0x00b6]] */
    public final ArrayList I(boolean z2, ArrayList arrayList) {
        q qVar = p021i.j.a;
        q qVar2 = new q();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            j((m) arrayList.get(i2), arrayList2, qVar2);
        }
        ArrayList arrayList3 = new ArrayList();
        int iZ = p053t1.m.Z(arrayList2);
        if (iZ >= 0) {
            int i3 = 0;
            while (true) {
                m mVar = (m) arrayList2.get(i3);
                if (i3 == 0) {
                    arrayList3.add(new p050s1.f(mVar.f(), p053t1.m.b0(mVar)));
                    break;
                }
                d dVarF = mVar.f();
                d dVarF2 = mVar.f();
                float f2 = dVarF.f4366b;
                float f3 = dVarF2.f4368d;
                boolean z3 = f2 >= f3;
                int iZ2 = p053t1.m.Z(arrayList3);
                if (iZ2 < 0) {
                    arrayList3.add(new p050s1.f(mVar.f(), p053t1.m.b0(mVar)));
                    break;
                }
                int i4 = 0;
                while (true) {
                    d dVar = (d) ((p050s1.f) arrayList3.get(i4)).f6499h;
                    float f4 = dVar.f4366b;
                    float f5 = dVar.f4368d;
                    boolean z4 = f4 >= f5;
                    if (!z3 && !z4 && Math.max(f2, f4) < Math.min(f3, f5)) {
                        arrayList3.set(i4, new p050s1.f(new d(Math.max(dVar.a, 0.0f), Math.max(dVar.f4366b, f2), Math.min(dVar.f4367c, Float.POSITIVE_INFINITY), Math.min(f5, f3)), ((p050s1.f) arrayList3.get(i4)).f6500i));
                        ((List) ((p050s1.f) arrayList3.get(i4)).f6500i).add(mVar);
                        break;
                    }
                    if (i4 == iZ2) {
                        arrayList3.add(new p050s1.f(mVar.f(), p053t1.m.b0(mVar)));
                        break;
                    }
                    i4++;
                }
                if (i3 == iZ) {
                    break;
                }
                i3++;
            }
        }
        p053t1.q.e0(arrayList3, B.f7055d);
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        for (int i5 = 0; i5 < size2; i5++) {
            p050s1.f fVar = (p050s1.f) arrayList3.get(i5);
            p053t1.q.e0((List) fVar.f6500i, new F(new F(z2 ? B.f7054c : B.f7053b)));
            arrayList4.addAll((Collection) fVar.f6500i);
        }
        p053t1.q.e0(arrayList4, new D0.q(4));
        int size3 = 0;
        while (size3 <= p053t1.m.Z(arrayList4)) {
            List list = (List) qVar2.f(((m) arrayList4.get(size3)).f136g);
            if (list != null) {
                if (s((m) arrayList4.get(size3))) {
                    size3++;
                } else {
                    arrayList4.remove(size3);
                }
                arrayList4.addAll(size3, list);
                size3 += list.size();
            } else {
                size3++;
            }
        }
        return arrayList4;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x007c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0095 A[LOOP:0: B:5:0x001d->B:31:0x0095, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x009f A[EDGE_INSN: B:93:0x009f->B:32:0x009f BREAK  A[LOOP:0: B:5:0x001d->B:31:0x0095], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [u0.G] */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r29v0, types: [u0.G] */
    public final void K() {
        ?? r13;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int i2;
        int i3;
        int[] iArr2;
        int iNumberOfTrailingZeros;
        G0 g2;
        i iVar;
        r rVar = new r();
        r rVar2 = this.f7089B;
        int[] iArr3 = rVar2.f4932b;
        long[] jArr3 = rVar2.a;
        int length = jArr3.length - 2;
        q qVar = this.f7093H;
        char c2 = 7;
        long j2 = -9187201950435737472L;
        int i4 = 8;
        if (length >= 0) {
            int i5 = 0;
            while (true) {
                long j3 = jArr3[i5];
                if ((((~j3) << c2) & j3 & j2) != j2) {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((j3 & 255) < 128) {
                            int i8 = iArr3[(i5 << 3) + i7];
                            H0 h2 = (H0) m().f(i8);
                            Object obj = null;
                            m mVar = h2 != null ? h2.a : null;
                            if (mVar == null) {
                                rVar.a(i8);
                                g2 = (G0) qVar.f(i8);
                                if (g2 != null) {
                                    Object obj2 = iVar.f125h.get(A0.p.f157d);
                                    obj = (String) (obj2 != null ? obj2 : null);
                                }
                                C(i8, 32, obj);
                            } else if (!mVar.f133d.f125h.containsKey(A0.p.f157d)) {
                                rVar.a(i8);
                                g2 = (G0) qVar.f(i8);
                                if (g2 != null && (iVar = g2.a) != null) {
                                    Object obj3 = iVar.f125h.get(A0.p.f157d);
                                    obj = (String) (obj3 != null ? obj3 : null);
                                }
                                C(i8, 32, obj);
                            }
                        }
                        j3 >>= 8;
                    }
                    if (i6 != 8) {
                        break;
                    }
                    if (i5 != length) {
                        break;
                    }
                    i5++;
                    c2 = 7;
                    j2 = -9187201950435737472L;
                } else if (i5 != length) {
                    break;
                    break;
                } else {
                    i5++;
                    c2 = 7;
                    j2 = -9187201950435737472L;
                }
            }
        }
        int[] iArr4 = rVar.f4932b;
        long[] jArr4 = rVar.a;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i9 = 0;
            while (true) {
                long j4 = jArr4[i9];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i10 = 8 - ((~(i9 - length2)) >>> 31);
                    int i11 = 0;
                    while (i11 < i10) {
                        if ((j4 & 255) < 128) {
                            int i12 = iArr4[(i9 << 3) + i11];
                            int iHashCode = Integer.hashCode(i12) * (-862048943);
                            int i13 = iHashCode ^ (iHashCode << 16);
                            int i14 = i13 & 127;
                            int i15 = rVar2.f4933c;
                            int i16 = (i13 >>> 7) & i15;
                            int i17 = 0;
                            while (true) {
                                long[] jArr5 = rVar2.a;
                                int i18 = i16 >> 3;
                                jArr2 = jArr4;
                                int i19 = (i16 & 7) << 3;
                                long j5 = (jArr5[i18] >>> i19) | ((jArr5[i18 + 1] << (64 - i19)) & ((-i19) >> 63));
                                iArr2 = iArr4;
                                i2 = length2;
                                long j6 = (((long) i14) * 72340172838076673L) ^ j5;
                                long j7 = (j6 - 72340172838076673L) & (~j6) & (-9187201950435737472L);
                                while (j7 != 0) {
                                    iNumberOfTrailingZeros = (i16 + (Long.numberOfTrailingZeros(j7) >> 3)) & i15;
                                    int i20 = i14;
                                    if (rVar2.f4932b[iNumberOfTrailingZeros] == i12) {
                                        break;
                                    }
                                    j7 &= j7 - 1;
                                    i14 = i20;
                                }
                                int i21 = i14;
                                if ((j5 & ((~j5) << 6) & (-9187201950435737472L)) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                i17 += 8;
                                i16 = (i16 + i17) & i15;
                                iArr4 = iArr2;
                                length2 = i2;
                                jArr4 = jArr2;
                                i14 = i21;
                            }
                            int i22 = iNumberOfTrailingZeros;
                            if (i22 >= 0) {
                                rVar2.f(i22);
                            }
                            i3 = 8;
                        } else {
                            jArr2 = jArr4;
                            i2 = length2;
                            i3 = i4;
                            iArr2 = iArr4;
                        }
                        j4 >>= i3;
                        i11++;
                        iArr4 = iArr2;
                        length2 = i2;
                        jArr4 = jArr2;
                        i4 = i3;
                    }
                    jArr = jArr4;
                    int i23 = length2;
                    int i24 = i4;
                    iArr = iArr4;
                    if (i10 != i24) {
                        break;
                    } else {
                        length2 = i23;
                    }
                } else {
                    jArr = jArr4;
                    iArr = iArr4;
                }
                if (i9 == length2) {
                    break;
                }
                i9++;
                iArr4 = iArr;
                jArr4 = jArr;
                i4 = 8;
            }
        }
        qVar.a();
        q qVarM = m();
        int[] iArr5 = qVarM.f4927b;
        Object[] objArr = qVarM.f4928c;
        long[] jArr6 = qVarM.a;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i25 = 0;
            while (true) {
                long j8 = jArr6[i25];
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i26 = 8 - ((~(i25 - length3)) >>> 31);
                    for (int i27 = 0; i27 < i26; i27++) {
                        if ((j8 & 255) < 128) {
                            int i28 = (i25 << 3) + i27;
                            int i29 = iArr5[i28];
                            H0 h3 = (H0) objArr[i28];
                            i iVar2 = h3.a.f133d;
                            A0.t tVar = A0.p.f157d;
                            boolean zContainsKey = iVar2.f125h.containsKey(tVar);
                            m mVar2 = h3.a;
                            if (zContainsKey && rVar2.a(i29)) {
                                C(i29, 16, (String) mVar2.f133d.b(tVar));
                            }
                            qVar.i(i29, new G0(mVar2, m()));
                        }
                        j8 >>= 8;
                    }
                    r13 = this;
                    r13 = r13;
                    if (i26 != 8) {
                        break;
                    }
                } else {
                    r13 = this;
                }
                if (i25 == length3) {
                    break;
                } else {
                    i25++;
                }
            }
        } else {
            r13 = this;
        }
        r13.f7094I = new G0(r13.f7099d.getSemanticsOwner().a(), m());
    }

    @Override // p007c1.AbstractC0319b
    public final e a(View view) {
        return this.f7108m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i2, h hVar, String str, Bundle bundle) {
        m mVar;
        RectF rectF;
        H0 h2 = (H0) m().f(i2);
        if (h2 == null || (mVar = h2.a) == null) {
            return;
        }
        String strQ = q(mVar);
        boolean zA = F1.j.a(str, this.E);
        AccessibilityNodeInfo accessibilityNodeInfo = hVar.a;
        if (zA) {
            int iE = this.f7090C.e(i2);
            if (iE != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iE);
                return;
            }
            return;
        }
        if (F1.j.a(str, this.f7091F)) {
            int iE2 = this.D.e(i2);
            if (iE2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iE2);
                return;
            }
            return;
        }
        A0.t tVar = A0.h.a;
        i iVar = mVar.f133d;
        Z z2 = null;
        if (!iVar.f125h.containsKey(tVar) || bundle == null || !F1.j.a(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            A0.t tVar2 = A0.p.f172t;
            LinkedHashMap linkedHashMap = iVar.f125h;
            if (!linkedHashMap.containsKey(tVar2) || bundle == null || !F1.j.a(str, "androidx.compose.ui.semantics.testTag")) {
                if (F1.j.a(str, "androidx.compose.ui.semantics.id")) {
                    accessibilityNodeInfo.getExtras().putInt(str, mVar.f136g);
                    return;
                }
                return;
            } else {
                Object obj = linkedHashMap.get(tVar2);
                String str2 = (String) (obj == null ? null : obj);
                if (str2 != null) {
                    accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                    return;
                }
                return;
            }
        }
        int i3 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int i4 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (i4 > 0 && i3 >= 0) {
            if (i3 < (strQ != null ? strQ.length() : Integer.MAX_VALUE)) {
                H hP = M.p(iVar);
                if (hP == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                int i5 = 0;
                while (i5 < i4) {
                    int i6 = i3 + i5;
                    if (i6 >= hP.a.a.a.length()) {
                        arrayList.add(z2);
                    } else {
                        d dVarB = hP.b(i6);
                        Z zC = mVar.c();
                        long jM = 0;
                        if (zC != null) {
                            if (!zC.Q0().f3055t) {
                                zC = z2;
                            }
                            if (zC != null) {
                                jM = zC.m(0L);
                            }
                        }
                        d dVarI = dVarB.i(jM);
                        d dVarE = mVar.e();
                        d dVarE2 = dVarI.g(dVarE) ? dVarI.e(dVarE) : z2;
                        if (dVarE2 != 0) {
                            long jV = b.v(dVarE2.a, dVarE2.f4366b);
                            C0618u c0618u = this.f7099d;
                            long jS = c0618u.s(jV);
                            long jS2 = c0618u.s(b.v(dVarE2.f4367c, dVarE2.f4368d));
                            rectF = new RectF(p003b0.c.d(jS), p003b0.c.e(jS), p003b0.c.d(jS2), p003b0.c.e(jS2));
                        } else {
                            rectF = null;
                        }
                        arrayList.add(rectF);
                    }
                    i5++;
                    z2 = null;
                }
                accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                return;
            }
        }
        Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
    }

    public final Rect d(H0 h2) {
        Rect rect = h2.f7122b;
        long jV = b.v(rect.left, rect.top);
        C0618u c0618u = this.f7099d;
        long jS = c0618u.s(jV);
        long jS2 = c0618u.s(b.v(rect.right, rect.bottom));
        return new Rect((int) Math.floor(p003b0.c.d(jS)), (int) Math.floor(p003b0.c.e(jS)), (int) Math.ceil(p003b0.c.d(jS2)), (int) Math.ceil(p003b0.c.e(jS2)));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0078 A[Catch: all -> 0x0097, TRY_LEAVE, TryCatch #1 {all -> 0x0097, blocks: (B:24:0x005e, B:28:0x0070, B:30:0x0078, B:33:0x0083, B:35:0x0088, B:38:0x009b, B:40:0x00a2, B:41:0x00ab, B:23:0x004f), top: B:50:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0083 A[Catch: all -> 0x0097, TRY_ENTER, TryCatch #1 {all -> 0x0097, blocks: (B:24:0x005e, B:28:0x0070, B:30:0x0078, B:33:0x0083, B:35:0x0088, B:38:0x009b, B:40:0x00a2, B:41:0x00ab, B:23:0x004f), top: B:50:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0088 A[Catch: all -> 0x0097, LOOP:0: B:34:0x0086->B:35:0x0088, LOOP_END, TryCatch #1 {all -> 0x0097, blocks: (B:24:0x005e, B:28:0x0070, B:30:0x0078, B:33:0x0083, B:35:0x0088, B:38:0x009b, B:40:0x00a2, B:41:0x00ab, B:23:0x004f), top: B:50:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2 A[Catch: all -> 0x0097, TryCatch #1 {all -> 0x0097, blocks: (B:24:0x005e, B:28:0x0070, B:30:0x0078, B:33:0x0083, B:35:0x0088, B:38:0x009b, B:40:0x00a2, B:41:0x00ab, B:23:0x004f), top: B:50:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object e(p062w1.d r11) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p055u0.G.e(w1.d):java.lang.Object");
    }

    public final boolean f(boolean z2, int i2, long j2) {
        A0.t tVar;
        long[] jArr;
        Object[] objArr;
        int i3;
        g gVar;
        int i4 = 0;
        if (!F1.j.a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return false;
        }
        q qVarM = m();
        if (!p003b0.c.b(j2, 9205357640488583168L) && p003b0.c.f(j2)) {
            if (z2) {
                tVar = A0.p.p;
            } else {
                if (z2) {
                    throw new C0183q();
                }
                tVar = A0.p.f168o;
            }
            Object[] objArr2 = qVarM.f4928c;
            long[] jArr2 = qVarM.a;
            int length = jArr2.length - 2;
            if (length >= 0) {
                int i5 = 0;
                boolean z3 = false;
                while (true) {
                    long j3 = jArr2[i5];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i6 = 8;
                        int i7 = 8 - ((~(i5 - length)) >>> 31);
                        int i8 = i4;
                        while (i8 < i7) {
                            if ((j3 & 255) < 128) {
                                H0 h2 = (H0) objArr2[(i5 << 3) + i8];
                                Rect rect = h2.f7122b;
                                if ((p003b0.c.d(j2) >= ((float) rect.left) && p003b0.c.d(j2) < ((float) rect.right) && p003b0.c.e(j2) >= ((float) rect.top) && p003b0.c.e(j2) < ((float) rect.bottom)) && (gVar = (g) H1.a.y(h2.a.f133d, tVar)) != null) {
                                    boolean z4 = gVar.f99c;
                                    int i9 = z4 ? -i2 : i2;
                                    if (i2 == 0 && z4) {
                                        i9 = -1;
                                    }
                                    E1.a aVar = gVar.a;
                                    if (i9 >= 0 ? ((Number) aVar.b()).floatValue() < ((Number) gVar.f98b.b()).floatValue() : ((Number) aVar.b()).floatValue() > 0.0f) {
                                        z3 = true;
                                    }
                                }
                                i3 = 8;
                            } else {
                                i3 = i6;
                            }
                            j3 >>= i3;
                            i8++;
                            i6 = i3;
                            jArr2 = jArr2;
                            objArr2 = objArr2;
                        }
                        jArr = jArr2;
                        objArr = objArr2;
                        if (i7 != i6) {
                            break;
                        }
                    } else {
                        jArr = jArr2;
                        objArr = objArr2;
                    }
                    if (i5 == length) {
                        break;
                    }
                    i5++;
                    jArr2 = jArr;
                    objArr2 = objArr;
                    i4 = 0;
                }
                return z3;
            }
        }
        return false;
    }

    public final void g() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (r()) {
                y(this.f7099d.getSemanticsOwner().a(), this.f7094I);
            }
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                E(m());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    K();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final AccessibilityEvent h(int i2, int i3) {
        H0 h2;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i3);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        C0618u c0618u = this.f7099d;
        accessibilityEventObtain.setPackageName(c0618u.getContext().getPackageName());
        accessibilityEventObtain.setSource(c0618u, i2);
        if (r() && (h2 = (H0) m().f(i2)) != null) {
            accessibilityEventObtain.setPassword(h2.a.f133d.f125h.containsKey(A0.p.f152C));
        }
        return accessibilityEventObtain;
    }

    public final AccessibilityEvent i(int i2, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventH = h(i2, 8192);
        if (num != null) {
            accessibilityEventH.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventH.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventH.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventH.getText().add(charSequence);
        }
        return accessibilityEventH;
    }

    public final void j(m mVar, ArrayList arrayList, q qVar) {
        boolean zK = M.k(mVar);
        Object obj = mVar.f133d.f125h.get(A0.p.f165l);
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i2 = mVar.f136g;
        if ((zBooleanValue || s(mVar)) && m().c(i2)) {
            arrayList.add(mVar);
        }
        if (zBooleanValue) {
            qVar.i(i2, I(zK, l.x0(m.h(mVar, false, 7))));
            return;
        }
        List listH = m.h(mVar, false, 7);
        int size = listH.size();
        for (int i3 = 0; i3 < size; i3++) {
            j((m) listH.get(i3), arrayList, qVar);
        }
    }

    public final int k(m mVar) {
        i iVar = mVar.f133d;
        if (!iVar.f125h.containsKey(A0.p.a)) {
            A0.t tVar = A0.p.f177y;
            i iVar2 = mVar.f133d;
            if (iVar2.f125h.containsKey(tVar)) {
                return (int) (((J) iVar2.b(tVar)).a & 4294967295L);
            }
        }
        return this.f7115u;
    }

    public final int l(m mVar) {
        i iVar = mVar.f133d;
        if (!iVar.f125h.containsKey(A0.p.a)) {
            A0.t tVar = A0.p.f177y;
            i iVar2 = mVar.f133d;
            if (iVar2.f125h.containsKey(tVar)) {
                return (int) (((J) iVar2.b(tVar)).a >> 32);
            }
        }
        return this.f7115u;
    }

    public final q m() {
        if (this.f7119y) {
            this.f7119y = false;
            this.f7088A = M.n(this.f7099d.getSemanticsOwner());
            if (r()) {
                o oVar = this.f7090C;
                oVar.a();
                o oVar2 = this.D;
                oVar2.a();
                H0 h2 = (H0) m().f(-1);
                m mVar = h2 != null ? h2.a : null;
                F1.j.b(mVar);
                ArrayList arrayListI = I(M.k(mVar), p053t1.m.b0(mVar));
                int iZ = p053t1.m.Z(arrayListI);
                int i2 = 1;
                if (1 <= iZ) {
                    while (true) {
                        int i3 = ((m) arrayListI.get(i2 - 1)).f136g;
                        int i4 = ((m) arrayListI.get(i2)).f136g;
                        oVar.g(i3, i4);
                        oVar2.g(i4, i3);
                        if (i2 == iZ) {
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
        return this.f7088A;
    }

    public final String o(m mVar) {
        Object objY = H1.a.y(mVar.f133d, A0.p.f155b);
        A0.t tVar = A0.p.f151B;
        i iVar = mVar.f133d;
        a aVar = (a) H1.a.y(iVar, tVar);
        A0.t tVar2 = A0.p.f171s;
        LinkedHashMap linkedHashMap = iVar.f125h;
        Object obj = linkedHashMap.get(tVar2);
        Object string = null;
        if (obj == null) {
            obj = null;
        }
        f fVar = (f) obj;
        int iT = 0;
        C0618u c0618u = this.f7099d;
        if (aVar != null) {
            int iOrdinal = aVar.ordinal();
            if (iOrdinal == 0) {
                if ((fVar == null ? false : f.a(fVar.a, 2)) && objY == null) {
                    objY = c0618u.getContext().getResources().getString(R.string.state_on);
                }
            } else if (iOrdinal == 1) {
                if ((fVar == null ? false : f.a(fVar.a, 2)) && objY == null) {
                    objY = c0618u.getContext().getResources().getString(R.string.state_off);
                }
            } else if (iOrdinal == 2 && objY == null) {
                objY = c0618u.getContext().getResources().getString(R.string.indeterminate);
            }
        }
        Object obj2 = linkedHashMap.get(A0.p.f150A);
        if (obj2 == null) {
            obj2 = null;
        }
        Boolean bool = (Boolean) obj2;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (!(fVar == null ? false : f.a(fVar.a, 4)) && objY == null) {
                objY = zBooleanValue ? c0618u.getContext().getResources().getString(R.string.selected) : c0618u.getContext().getResources().getString(R.string.not_selected);
            }
        }
        Object obj3 = linkedHashMap.get(A0.p.f156c);
        if (obj3 == null) {
            obj3 = null;
        }
        A0.e eVar = (A0.e) obj3;
        if (eVar != null) {
            if (eVar != A0.e.f95d) {
                if (objY == null) {
                    I1.a aVar2 = eVar.f96b;
                    float f2 = aVar2.f1719b;
                    float f3 = aVar2.a;
                    float f4 = ((f2 - f3) > 0.0f ? 1 : ((f2 - f3) == 0.0f ? 0 : -1)) == 0 ? 0.0f : (eVar.a - f3) / (aVar2.f1719b - f3);
                    if (f4 < 0.0f) {
                        f4 = 0.0f;
                    }
                    if (f4 > 1.0f) {
                        f4 = 1.0f;
                    }
                    if (!(f4 == 0.0f)) {
                        iT = (f4 == 1.0f ? 1 : 0) != 0 ? 100 : K1.j.t(Math.round(f4 * 100), 1, 99);
                    }
                    objY = c0618u.getContext().getResources().getString(R.string.template_percent, Integer.valueOf(iT));
                }
            } else if (objY == null) {
                objY = c0618u.getContext().getResources().getString(R.string.in_progress);
            }
        }
        A0.t tVar3 = A0.p.f176x;
        if (linkedHashMap.containsKey(tVar3)) {
            i iVarI = new m(mVar.a, true, mVar.f132c, iVar).i();
            Collection collection = (Collection) H1.a.y(iVarI, A0.p.a);
            if (collection == null || collection.isEmpty()) {
                A0.t tVar4 = A0.p.f173u;
                LinkedHashMap linkedHashMap2 = iVarI.f125h;
                Object obj4 = linkedHashMap2.get(tVar4);
                if (obj4 == null) {
                    obj4 = null;
                }
                Collection collection2 = (Collection) obj4;
                if (collection2 == null || collection2.isEmpty()) {
                    Object obj5 = linkedHashMap2.get(tVar3);
                    if (obj5 == null) {
                        obj5 = null;
                    }
                    CharSequence charSequence = (CharSequence) obj5;
                    if (charSequence == null || charSequence.length() == 0) {
                        string = c0618u.getContext().getResources().getString(R.string.state_empty);
                    }
                }
            }
            objY = string;
        }
        return (String) objY;
    }

    public final boolean r() {
        return this.f7102g.isEnabled() && (this.f7106k.isEmpty() ^ true);
    }

    public final boolean s(m mVar) {
        List list = (List) H1.a.y(mVar.f133d, A0.p.a);
        boolean z2 = ((list != null ? (String) l.l0(list) : null) == null && p(mVar) == null && o(mVar) == null && !n(mVar)) ? false : true;
        if (mVar.f133d.f126i) {
            return true;
        }
        return mVar.n() && z2;
    }

    public final void t(D d2) {
        if (this.f7117w.add(d2)) {
            this.f7118x.y(p050s1.m.a);
        }
    }

    public final int x(int i2) {
        if (i2 == this.f7099d.getSemanticsOwner().a().f136g) {
            return -1;
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x008a A[LOOP:1: B:16:0x004d->B:29:0x008a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x008c A[EDGE_INSN: B:43:0x008c->B:30:0x008c BREAK  A[LOOP:1: B:16:0x004d->B:29:0x008a], SYNTHETIC] */
    public final void y(m mVar, G0 g2) {
        int[] iArr = p021i.k.a;
        r rVar = new r();
        List listH = m.h(mVar, true, 4);
        int size = listH.size();
        int i2 = 0;
        while (true) {
            D d2 = mVar.f132c;
            if (i2 >= size) {
                r rVar2 = g2.f7121b;
                int[] iArr2 = rVar2.f4932b;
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
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((j2 & 255) < 128 && !rVar.c(iArr2[(i3 << 3) + i5])) {
                                    t(d2);
                                    return;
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
                for (int i6 = 0; i6 < size2; i6++) {
                    m mVar2 = (m) listH2.get(i6);
                    if (m().b(mVar2.f136g)) {
                        Object objF = this.f7093H.f(mVar2.f136g);
                        F1.j.b(objF);
                        y(mVar2, (G0) objF);
                    }
                }
                return;
            }
            m mVar3 = (m) listH.get(i2);
            if (m().b(mVar3.f136g)) {
                r rVar3 = g2.f7121b;
                int i7 = mVar3.f136g;
                if (!rVar3.c(i7)) {
                    t(d2);
                    return;
                }
                rVar.a(i7);
            }
            i2++;
        }
    }

    public final boolean z(AccessibilityEvent accessibilityEvent) {
        if (!r()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.p = true;
        }
        try {
            return ((Boolean) this.f7101f.k(accessibilityEvent)).booleanValue();
        } finally {
            this.p = false;
        }
    }
}
