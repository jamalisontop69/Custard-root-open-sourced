package A;

import C.C0034x;
import C.T;
import C0.C0043g;
import J.C0114d;
import J.C0135n0;
import J.Z;
import P1.C0194c;
import P1.InterfaceC0196e;
import P1.InterfaceC0197f;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p046r0.a0;
import p046r0.b0;
import p052t0.AbstractC0534f;
import p052t0.AbstractC0541m;
import p052t0.InterfaceC0544p;
import p052t0.q0;
import p054u.C0576w;

/* JADX INFO: loaded from: classes.dex */
public final class z implements E0.c, InterfaceC0196e, S.n, p020h1.o, b0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f87h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f88i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f89j;

    public /* synthetic */ z(Object obj, int i2, Object obj2) {
        this.f87h = i2;
        this.f88i = obj;
        this.f89j = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [V.n] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [V.n] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v5 */
    public static void q(p052t0.D d2) {
        p052t0.K k2 = d2.E;
        int i2 = 0;
        if (k2.f6725c == 5 && !k2.f6727e && !k2.f6726d && !d2.f6648N && d2.F()) {
            V.n nVar = (V.n) d2.D.f2000f;
            if ((nVar.f3047k & 256) != 0) {
                while (nVar != null) {
                    if ((nVar.f3046j & 256) != 0) {
                        ?? F2 = nVar;
                        ?? dVar = 0;
                        while (F2 != 0) {
                            if (F2 instanceof InterfaceC0544p) {
                                InterfaceC0544p interfaceC0544p = (InterfaceC0544p) F2;
                                interfaceC0544p.a0(AbstractC0534f.r(interfaceC0544p, 256));
                            } else if ((F2.f3046j & 256) != 0 && (F2 instanceof AbstractC0541m)) {
                                V.n nVar2 = ((AbstractC0541m) F2).f6854v;
                                int i3 = 0;
                                F2 = F2;
                                dVar = dVar;
                                while (nVar2 != null) {
                                    if ((nVar2.f3046j & 256) != 0) {
                                        i3++;
                                        dVar = dVar;
                                        if (i3 == 1) {
                                            F2 = nVar2;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new L.d(new V.n[16]);
                                            }
                                            if (F2 != 0) {
                                                dVar.b(F2);
                                                F2 = 0;
                                            }
                                            dVar.b(nVar2);
                                        }
                                    }
                                    nVar2 = nVar2.f3049m;
                                    F2 = F2;
                                    dVar = dVar;
                                }
                                if (i3 == 1) {
                                }
                            }
                            F2 = AbstractC0534f.f(dVar);
                        }
                    }
                    if ((nVar.f3047k & 256) == 0) {
                        break;
                    } else {
                        nVar = nVar.f3049m;
                    }
                }
            }
        }
        d2.f6647M = false;
        L.d dVarW = d2.w();
        int i4 = dVarW.f2163j;
        if (i4 > 0) {
            Object[] objArr = dVarW.f2161h;
            do {
                q((p052t0.D) objArr[i2]);
                i2++;
            } while (i2 < i4);
        }
    }

    @Override // S.n
    public Object a(S.b bVar, Object obj) {
        return ((E1.e) this.f88i).i(bVar, obj);
    }

    @Override // p020h1.o
    public Object b() {
        return (p020h1.w) this.f88i;
    }

    @Override // p020h1.o
    public boolean d(CharSequence charSequence, int i2, int i3, p020h1.u uVar) {
        if ((uVar.f4879c & 4) > 0) {
            return true;
        }
        if (((p020h1.w) this.f88i) == null) {
            this.f88i = new p020h1.w(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((H0.a) this.f89j).getClass();
        ((p020h1.w) this.f88i).setSpan(new p020h1.v(uVar), i2, i3, 33);
        return true;
    }

    @Override // p046r0.b0
    public boolean f(Object obj, Object obj2) {
        C0576w c0576w = (C0576w) this.f88i;
        return F1.j.a(c0576w.b(obj), c0576w.b(obj2));
    }

    @Override // P1.InterfaceC0196e
    public Object g(InterfaceC0197f interfaceC0197f, p062w1.d dVar) {
        Object objG = ((InterfaceC0196e) this.f88i).g(new C0194c(new F1.q(), interfaceC0197f, (E1.e) this.f89j), dVar);
        return objG == p065x1.a.f7495h ? objG : p050s1.m.a;
    }

    @Override // E0.c
    public int h(int i2) {
        switch (this.f87h) {
            case 1:
                CharSequence charSequence = (CharSequence) this.f88i;
                return ((TextPaint) this.f89j).getTextRunCursor(charSequence, 0, charSequence.length(), false, i2, 2);
        }
        do {
            E0.d dVar = (E0.d) this.f89j;
            dVar.a(i2);
            i2 = ((BreakIterator) dVar.f668e).preceding(i2);
            if (i2 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f88i).charAt(i2)));
        return i2;
    }

    @Override // E0.c
    public int i(int i2) {
        switch (this.f87h) {
            case 1:
                CharSequence charSequence = (CharSequence) this.f88i;
                return ((TextPaint) this.f89j).getTextRunCursor(charSequence, 0, charSequence.length(), false, i2, 0);
        }
        do {
            E0.d dVar = (E0.d) this.f89j;
            dVar.a(i2);
            i2 = ((BreakIterator) dVar.f668e).following(i2);
            if (i2 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f88i).charAt(i2 - 1)));
        return i2;
    }

    @Override // p046r0.b0
    public void j(a0 a0Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f89j;
        linkedHashMap.clear();
        Iterator it = a0Var.f6291h.iterator();
        while (it.hasNext()) {
            Object objB = ((C0576w) this.f88i).b(it.next());
            Integer num = (Integer) linkedHashMap.get(objB);
            int iIntValue = num != null ? num.intValue() : 0;
            if (iIntValue == 7) {
                it.remove();
            } else {
                linkedHashMap.put(objB, Integer.valueOf(iIntValue + 1));
            }
        }
    }

    @Override // E0.c
    public int l(int i2) {
        CharSequence charSequence;
        switch (this.f87h) {
            case 1:
                CharSequence charSequence2 = (CharSequence) this.f88i;
                int textRunCursor = ((TextPaint) this.f89j).getTextRunCursor(charSequence2, 0, charSequence2.length(), false, i2, 0);
                if (textRunCursor == -1) {
                    return -1;
                }
                if (((TextPaint) this.f89j).getTextRunCursor(charSequence2, 0, charSequence2.length(), false, textRunCursor, 0) == -1) {
                    textRunCursor = -1;
                }
                return textRunCursor;
        }
        do {
            E0.d dVar = (E0.d) this.f89j;
            dVar.a(i2);
            i2 = ((BreakIterator) dVar.f668e).following(i2);
            if (i2 != -1) {
                charSequence = (CharSequence) this.f88i;
                if (i2 == charSequence.length()) {
                }
            }
            return -1;
        } while (Character.isWhitespace(charSequence.charAt(i2)));
        return i2;
    }

    @Override // E0.c
    public int m(int i2) {
        switch (this.f87h) {
            case 1:
                CharSequence charSequence = (CharSequence) this.f88i;
                int textRunCursor = ((TextPaint) this.f89j).getTextRunCursor(charSequence, 0, charSequence.length(), false, i2, 2);
                if (textRunCursor == -1) {
                    return -1;
                }
                if (((TextPaint) this.f89j).getTextRunCursor(charSequence, 0, charSequence.length(), false, textRunCursor, 2) == -1) {
                    textRunCursor = -1;
                }
                return textRunCursor;
        }
        do {
            E0.d dVar = (E0.d) this.f89j;
            dVar.a(i2);
            i2 = ((BreakIterator) dVar.f668e).preceding(i2);
            if (i2 == -1 || i2 == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f88i).charAt(i2 - 1)));
        return i2;
    }

    public void n(p052t0.D d2, boolean z2) {
        T t2 = (T) this.f89j;
        T t3 = (T) this.f88i;
        if (z2) {
            t3.d(d2);
            t2.d(d2);
        } else {
            if (t3.e(d2)) {
                return;
            }
            t2.d(d2);
        }
    }

    public I0.z o(List list) {
        I0.i iVar;
        Exception e2;
        try {
            int size = list.size();
            int i2 = 0;
            iVar = null;
            while (i2 < size) {
                try {
                    I0.i iVar2 = (I0.i) list.get(i2);
                    try {
                        iVar2.a((I0.j) this.f89j);
                        i2++;
                        iVar = iVar2;
                    } catch (Exception e3) {
                        e2 = e3;
                        iVar = iVar2;
                        StringBuilder sb = new StringBuilder();
                        StringBuilder sb2 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                        sb2.append(((I0.j) this.f89j).a.b());
                        sb2.append(", composition=");
                        sb2.append(((I0.j) this.f89j).c());
                        sb2.append(", selection=");
                        I0.j jVar = (I0.j) this.f89j;
                        sb2.append((Object) C0.J.g(H1.a.c(jVar.f1694b, jVar.f1695c)));
                        sb2.append("):");
                        sb.append(sb2.toString());
                        sb.append('\n');
                        p053t1.l.n0(list, sb, new C0034x(iVar, 7, this), 60);
                        String string = sb.toString();
                        F1.j.d(string, "StringBuilder().apply(builderAction).toString()");
                        throw new RuntimeException(string, e2);
                    }
                } catch (Exception e4) {
                    e2 = e4;
                }
            }
            I0.j jVar2 = (I0.j) this.f89j;
            jVar2.getClass();
            C0043g c0043g = new C0043g(jVar2.a.toString(), null, 6);
            I0.j jVar3 = (I0.j) this.f89j;
            long jC = H1.a.c(jVar3.f1694b, jVar3.f1695c);
            C0.J j2 = C0.J.f(((I0.z) this.f88i).f1717b) ? null : new C0.J(jC);
            I0.z zVar = new I0.z(c0043g, j2 != null ? j2.a : H1.a.c(C0.J.d(jC), C0.J.e(jC)), ((I0.j) this.f89j).c());
            this.f88i = zVar;
            return zVar;
        } catch (Exception e5) {
            iVar = null;
            e2 = e5;
        }
    }

    public boolean p(p052t0.D d2, boolean z2) {
        boolean zE = ((T) this.f88i).e(d2);
        if (z2) {
            return zE;
        }
        return zE || ((T) this.f89j).e(d2);
    }

    public InputMethodManager r() {
        return (InputMethodManager) ((p050s1.d) this.f89j).getValue();
    }

    public p046r0.H s() {
        return (p046r0.H) ((C0135n0) this.f89j).getValue();
    }

    public boolean t() {
        return !(((q0) ((T) this.f89j).f312d).isEmpty() && ((q0) ((T) this.f88i).f312d).isEmpty());
    }

    public String toString() {
        switch (this.f87h) {
            case 10:
                return "Bounds{lower=" + ((X0.c) this.f88i) + " upper=" + ((X0.c) this.f89j) + "}";
            default:
                return super.toString();
        }
    }

    public void u(I0.z zVar, I0.F f2) {
        C0.J jC = ((I0.j) this.f89j).c();
        C0.J j2 = zVar.f1718c;
        boolean z2 = true;
        boolean z3 = !F1.j.a(j2, jC);
        C0043g c0043g = ((I0.z) this.f88i).a;
        C0043g c0043g2 = zVar.a;
        boolean zA = F1.j.a(c0043g, c0043g2);
        boolean z4 = false;
        long j3 = zVar.f1717b;
        if (!zA) {
            this.f89j = new I0.j(c0043g2, j3);
        } else if (C0.J.a(((I0.z) this.f88i).f1717b, j3)) {
            z2 = false;
        } else {
            ((I0.j) this.f89j).f(C0.J.e(j3), C0.J.d(j3));
            z4 = true;
            z2 = false;
        }
        if (j2 == null) {
            I0.j jVar = (I0.j) this.f89j;
            jVar.f1696d = -1;
            jVar.f1697e = -1;
        } else {
            long j4 = j2.a;
            if (!C0.J.b(j4)) {
                ((I0.j) this.f89j).e(C0.J.e(j4), C0.J.d(j4));
            }
        }
        if (z2 || (!z4 && z3)) {
            I0.j jVar2 = (I0.j) this.f89j;
            jVar2.f1696d = -1;
            jVar2.f1697e = -1;
            zVar = I0.z.a(zVar, null, 0L, 3);
        }
        I0.z zVar2 = (I0.z) this.f88i;
        this.f88i = zVar;
        if (f2 != null) {
            f2.a(zVar2, zVar);
        }
    }

    public z(p052t0.D d2, p046r0.H h2) {
        this.f87h = 14;
        this.f88i = d2;
        this.f89j = C0114d.M(h2, Z.f1892m);
    }

    public z(View view) {
        this.f87h = 0;
        this.f88i = view;
        this.f89j = S1.b.J(new y(this, 0));
    }

    public z(C0576w c0576w) {
        this.f87h = 17;
        this.f88i = c0576w;
        this.f89j = new LinkedHashMap();
    }

    public z(int i2) {
        this.f87h = i2;
        switch (i2) {
            case 4:
                this.f88i = new H0.a(3, false);
                this.f89j = new G0.b();
                break;
            case 5:
                break;
            case 13:
                this.f88i = new T(4);
                this.f89j = new T(4);
                break;
            case 16:
                this.f88i = new L.d(new p052t0.D[16]);
                break;
            case 18:
                this.f88i = new L.d(new Reference[16]);
                this.f89j = new ReferenceQueue();
                break;
            default:
                this.f88i = new LinkedHashMap();
                this.f89j = new LinkedHashMap();
                break;
        }
    }

    public z(ArrayList arrayList, ArrayList arrayList2) {
        this.f87h = 9;
        int size = arrayList.size();
        this.f88i = new int[size];
        this.f89j = new float[size];
        for (int i2 = 0; i2 < size; i2++) {
            ((int[]) this.f88i)[i2] = ((Integer) arrayList.get(i2)).intValue();
            ((float[]) this.f89j)[i2] = ((Float) arrayList2.get(i2)).floatValue();
        }
    }

    public z(int i2, int i3) {
        this.f87h = 9;
        this.f88i = new int[]{i2, i3};
        this.f89j = new float[]{0.0f, 1.0f};
    }

    public z(int i2, int i3, int i4) {
        this.f87h = 9;
        this.f88i = new int[]{i2, i3, i4};
        this.f89j = new float[]{0.0f, 0.5f, 1.0f};
    }
}
