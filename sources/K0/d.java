package K0;

import A.F;
import A.z;
import C.I;
import C0.AbstractC0044h;
import C0.C0041e;
import C0.C0046j;
import C0.D;
import C0.K;
import C0.t;
import C0.u;
import C0.w;
import C0.y;
import D0.p;
import D0.q;
import H0.r;
import I0.n;
import J.W0;
import N0.o;
import O0.m;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import p006c0.AbstractC0313o;
import p006c0.C0316s;
import p006c0.L;
import p006c0.M;
import p006c0.P;
import p020h1.v;

/* JADX INFO: loaded from: classes.dex */
public final class d implements t {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f2106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f2107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f2108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final H0.e f2109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final O0.b f2110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f2111g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CharSequence f2112h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f2113i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public n f2114j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f2115k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f2116l;

    /* JADX WARN: Code duplicated, block: B:15:0x0075  */
    /* JADX WARN: Code duplicated, block: B:18:0x007e  */
    /* JADX WARN: Code duplicated, block: B:258:0x0473  */
    /* JADX WARN: Code duplicated, block: B:260:0x0477  */
    /* JADX WARN: Code duplicated, block: B:261:0x047a  */
    /* JADX WARN: Code duplicated, block: B:264:0x048c  */
    /* JADX WARN: Code duplicated, block: B:270:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:272:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:274:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:276:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:277:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:279:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:282:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:285:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:287:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:289:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:291:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:294:0x050d  */
    /* JADX WARN: Code duplicated, block: B:295:0x0510  */
    /* JADX WARN: Code duplicated, block: B:298:0x0516  */
    /* JADX WARN: Code duplicated, block: B:299:0x0519  */
    /* JADX WARN: Code duplicated, block: B:301:0x052f  */
    /* JADX WARN: Code duplicated, block: B:305:0x053d  */
    /* JADX WARN: Code duplicated, block: B:316:0x0574  */
    /* JADX WARN: Code duplicated, block: B:317:0x057e  */
    /* JADX WARN: Code duplicated, block: B:319:0x0589  */
    /* JADX WARN: Code duplicated, block: B:320:0x058f  */
    /* JADX WARN: Code duplicated, block: B:323:0x059f  */
    /* JADX WARN: Code duplicated, block: B:324:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:326:0x05af  */
    /* JADX WARN: Code duplicated, block: B:327:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:329:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:332:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:340:0x0600  */
    /* JADX WARN: Code duplicated, block: B:346:0x060c  */
    /* JADX WARN: Code duplicated, block: B:356:0x0623  */
    /* JADX WARN: Code duplicated, block: B:362:0x062d  */
    /* JADX WARN: Code duplicated, block: B:365:0x0665  */
    /* JADX WARN: Code duplicated, block: B:367:0x066c  */
    /* JADX WARN: Code duplicated, block: B:370:0x067a  */
    /* JADX WARN: Code duplicated, block: B:372:0x069b  */
    /* JADX WARN: Code duplicated, block: B:374:0x06a7 A[LOOP:6: B:373:0x06a5->B:374:0x06a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:377:0x06b8 A[LOOP:7: B:376:0x06b6->B:377:0x06b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:380:0x06da  */
    /* JADX WARN: Code duplicated, block: B:382:0x06df  */
    /* JADX WARN: Code duplicated, block: B:384:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:386:0x06f1  */
    /* JADX WARN: Code duplicated, block: B:387:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:389:0x0704  */
    /* JADX WARN: Code duplicated, block: B:400:0x073d  */
    /* JADX WARN: Code duplicated, block: B:405:0x0757  */
    /* JADX WARN: Code duplicated, block: B:413:0x0771  */
    /* JADX WARN: Code duplicated, block: B:467:0x089f  */
    /* JADX WARN: Code duplicated, block: B:469:0x08a6  */
    /* JADX WARN: Code duplicated, block: B:489:0x0911  */
    /* JADX WARN: Code duplicated, block: B:493:0x0926  */
    /* JADX WARN: Code duplicated, block: B:495:0x0940 A[LOOP:5: B:494:0x093e->B:495:0x0940, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:500:0x095c  */
    /* JADX WARN: Instruction removed from duplicated block: B:493:0x0926, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v64, types: [I0.n, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public d(String str, K k2, List list, List list2, H0.e eVar, O0.b bVar) {
        boolean zBooleanValue;
        Locale locale;
        int i2;
        ?? arrayList;
        Class<v> cls;
        ?? r2;
        Spannable spannableString;
        y yVar;
        boolean z2;
        N0.g gVar;
        float fM;
        int length;
        int i3;
        boolean z3;
        boolean z4;
        o oVar;
        ArrayList arrayList2;
        int size;
        int i4;
        D d2;
        r rVar;
        boolean z5;
        D d3;
        I i5;
        int size2;
        int i6;
        Integer[] numArr;
        int i7;
        int size3;
        int i8;
        Integer[] numArr2;
        int iIntValue;
        int i9;
        Integer num;
        int iIntValue2;
        int size4;
        int i10;
        ArrayList arrayList3;
        Integer[] numArr3;
        int i11;
        int i12;
        int i13;
        int i14;
        int size5;
        boolean z6;
        int i15;
        int i16;
        int size6;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        Object obj;
        D d4;
        boolean z7;
        long j2;
        boolean zA;
        long j3;
        long jB;
        float fC;
        long jB2;
        float fC2;
        u uVar;
        float fM2;
        w wVar;
        ?? r3;
        ?? r4;
        p020h1.w wVar2;
        int iMin;
        v[] vVarArr;
        w wVar3;
        int i26;
        C0041e c0041e;
        Typeface typeface;
        int i27 = 0;
        this.a = str;
        this.f2106b = k2;
        this.f2107c = list;
        this.f2108d = list2;
        this.f2109e = eVar;
        this.f2110f = bVar;
        float fG = bVar.g();
        f fVar = new f(1);
        ((TextPaint) fVar).density = fG;
        fVar.f2120b = N0.j.f2329b;
        fVar.f2121c = 3;
        fVar.f2122d = M.f4411d;
        this.f2111g = fVar;
        if (k.a(k2)) {
            F f2 = j.a;
            F f3 = j.a;
            W0 w0R = (W0) f3.f23i;
            if (w0R == null) {
                if (p020h1.i.c()) {
                    w0R = f3.r();
                    f3.f23i = w0R;
                } else {
                    w0R = k.a;
                }
            }
            zBooleanValue = ((Boolean) w0R.getValue()).booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.f2115k = zBooleanValue;
        int i28 = k2.f526b.f583b;
        J0.b bVar2 = k2.a.f497k;
        if (N0.k.a(i28, 4)) {
            i2 = 2;
        } else if (N0.k.a(i28, 5)) {
            i2 = 3;
        } else if (N0.k.a(i28, 1)) {
            i2 = 0;
        } else if (N0.k.a(i28, 2)) {
            i2 = 1;
        } else {
            if (!(N0.k.a(i28, 3) ? true : N0.k.a(i28, Integer.MIN_VALUE))) {
                throw new IllegalStateException("Invalid TextDirection.".toString());
            }
            int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((bVar2 == null || (locale = ((J0.a) bVar2.f2047h.get(0)).a) == null) ? Locale.getDefault() : locale);
            if (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) {
                i2 = 2;
            } else {
                i2 = 3;
            }
        }
        this.f2116l = i2;
        c cVar = new c(this, i27);
        N0.p pVar = k2.f526b.f590i;
        pVar = pVar == null ? N0.p.f2336c : pVar;
        fVar.setFlags(pVar.f2338b ? fVar.getFlags() | 128 : fVar.getFlags() & (-129));
        int i29 = pVar.a;
        if (i29 == 1) {
            fVar.setFlags(fVar.getFlags() | 64);
            fVar.setHinting(0);
        } else if (i29 == 2) {
            fVar.getFlags();
            fVar.setHinting(1);
        } else if (i29 == 3) {
            fVar.getFlags();
            fVar.setHinting(0);
        } else {
            fVar.getFlags();
        }
        D d5 = k2.a;
        boolean z8 = !list.isEmpty();
        long jB3 = m.b(d5.f488b);
        boolean zA2 = O0.n.a(jB3, 4294967296L);
        long j4 = d5.f488b;
        if (zA2) {
            fVar.setTextSize(bVar.j(j4));
        } else if (O0.n.a(jB3, 8589934592L)) {
            fVar.setTextSize(m.c(j4) * fVar.getTextSize());
        }
        r rVar2 = d5.f492f;
        if ((rVar2 == null && d5.f490d == null && d5.f489c == null) ? false : true) {
            H0.l lVar = d5.f489c;
            lVar = lVar == null ? H0.l.f1434j : lVar;
            H0.j jVar = d5.f490d;
            int i30 = jVar != null ? jVar.a : 0;
            H0.k kVar = d5.f491e;
            H0.t tVarB = ((H0.f) eVar).b(rVar2, lVar, i30, kVar != null ? kVar.a : 1);
            if (tVarB instanceof H0.t) {
                Object obj2 = tVarB.f1447h;
                F1.j.c(obj2, "null cannot be cast to non-null type android.graphics.Typeface");
                typeface = (Typeface) obj2;
            } else {
                n nVar = new n(tVarB, this.f2114j);
                this.f2114j = nVar;
                Object obj3 = nVar.f1705c;
                F1.j.c(obj3, "null cannot be cast to non-null type android.graphics.Typeface");
                typeface = (Typeface) obj3;
            }
            fVar.setTypeface(typeface);
        }
        J0.b bVar3 = d5.f497k;
        L0.a aVar = L0.a.a;
        if (bVar3 != null) {
            J0.b bVar4 = J0.b.f2046j;
            if (!bVar3.equals(J0.c.a.e())) {
                aVar.b(fVar, bVar3);
            }
        }
        String str2 = d5.f493g;
        if (str2 != null && !str2.equals("")) {
            fVar.setFontFeatureSettings(str2);
        }
        N0.n nVar2 = d5.f496j;
        if (nVar2 != null && !nVar2.equals(N0.n.f2332c)) {
            fVar.setTextScaleX(fVar.getTextScaleX() * nVar2.a);
            fVar.setTextSkewX(fVar.getTextSkewX() + nVar2.f2333b);
        }
        N0.m mVar = d5.a;
        fVar.d(mVar.a());
        fVar.c(mVar.b(), 9205357640488583168L, mVar.c());
        fVar.f(d5.f500n);
        fVar.g(d5.f499m);
        fVar.e(d5.p);
        long j5 = d5.f494h;
        if (O0.n.a(m.b(j5), 4294967296L) && m.c(j5) != 0.0f) {
            float textScaleX = fVar.getTextScaleX() * fVar.getTextSize();
            float fJ = bVar.j(j5);
            if (textScaleX != 0.0f) {
                fVar.setLetterSpacing(fJ / textScaleX);
            }
        } else if (O0.n.a(m.b(j5), 8589934592L)) {
            fVar.setLetterSpacing(m.c(j5));
        }
        boolean z9 = z8 && O0.n.a(m.b(j5), 4294967296L) && m.c(j5) != 0.0f;
        long j6 = C0316s.f4449g;
        long j7 = d5.f498l;
        boolean z10 = (C0316s.c(j7, j6) || C0316s.c(j7, C0316s.f4448f)) ? false : true;
        N0.a aVar2 = d5.f495i;
        boolean z11 = (aVar2 == null || Float.compare(aVar2.a, 0.0f) == 0) ? false : true;
        D d6 = (z9 || z10 || z11) ? new D(0L, 0L, null, null, null, null, null, z9 ? j5 : m.f2392c, z11 ? aVar2 : null, null, null, z10 ? j7 : j6, null, null, 63103) : null;
        if (d6 != null) {
            int size7 = list.size() + 1;
            arrayList = new ArrayList(size7);
            int i31 = 0;
            while (i31 < size7) {
                if (i31 == 0) {
                    c0041e = new C0041e(0, this.a.length(), d6);
                    i26 = 1;
                } else {
                    i26 = 1;
                    c0041e = (C0041e) this.f2107c.get(i31 - 1);
                }
                arrayList.add(c0041e);
                i31 += i26;
            }
        } else {
            arrayList = list;
        }
        ?? r5 = this.a;
        float textSize = this.f2111g.getTextSize();
        K k3 = this.f2106b;
        List list3 = this.f2108d;
        O0.b bVar5 = this.f2110f;
        boolean z12 = this.f2115k;
        a aVar3 = b.a;
        Class<v> cls2 = v.class;
        if (z12 && p020h1.i.c()) {
            y yVar2 = k3.f527c;
            C0046j c0046j = (yVar2 == null || (wVar3 = yVar2.f594b) == null) ? null : new C0046j(wVar3.f593b);
            boolean z13 = c0046j != null && c0046j.a == 2;
            p020h1.i iVarA = p020h1.i.a();
            int length2 = r5.length();
            if (!(iVarA.b() == 1)) {
                throw new IllegalStateException("Not initialized yet");
            }
            if (length2 < 0) {
                throw new IllegalArgumentException("end cannot be negative");
            }
            if (!(length2 >= 0)) {
                throw new IllegalArgumentException("start should be <= than end");
            }
            if (!(r5.length() >= 0)) {
                throw new IllegalArgumentException("start should be < than charSequence length");
            }
            if (!(length2 <= r5.length())) {
                throw new IllegalArgumentException("end should be < than charSequence length");
            }
            if (r5.length() == 0 || length2 == 0) {
                cls = cls2;
            } else {
                boolean z14 = z13;
                ?? r9 = iVarA.f4844e.f4835b;
                r9.getClass();
                if (r5 instanceof Spannable) {
                    wVar2 = new p020h1.w((Spannable) r5);
                } else if (!(r5 instanceof Spanned) || ((Spanned) r5).nextSpanTransition(-1, length2 + 1, cls2) > length2) {
                    wVar2 = null;
                } else {
                    wVar2 = new p020h1.w();
                    wVar2.a = false;
                    wVar2.f4884b = new SpannableString(r5);
                }
                if (wVar2 == null || (vVarArr = (v[]) wVar2.f4884b.getSpans(0, length2, cls2)) == null || vVarArr.length <= 0) {
                    cls = cls2;
                    iMin = 0;
                } else {
                    int length3 = vVarArr.length;
                    iMin = 0;
                    int i32 = 0;
                    while (i32 < length3) {
                        int i33 = length3;
                        v vVar = vVarArr[i32];
                        v[] vVarArr2 = vVarArr;
                        int spanStart = wVar2.f4884b.getSpanStart(vVar);
                        Class<v> cls3 = cls2;
                        int spanEnd = wVar2.f4884b.getSpanEnd(vVar);
                        if (spanStart != length2) {
                            wVar2.removeSpan(vVar);
                        }
                        iMin = Math.min(spanStart, iMin);
                        length2 = Math.max(spanEnd, length2);
                        i32++;
                        vVarArr = vVarArr2;
                        cls2 = cls3;
                        length3 = i33;
                    }
                    cls = cls2;
                }
                if (iMin != length2 && iMin < r5.length()) {
                    p020h1.w wVar4 = (p020h1.w) r9.k(r5, iMin, length2, Integer.MAX_VALUE, z14, new z(wVar2, 11, (H0.a) r9.a));
                    r4 = wVar4 != null ? wVar4.f4884b : r4;
                }
                F1.j.b(r4);
                r2 = r4;
            }
            r4 = r5;
            F1.j.b(r4);
            r2 = r4;
        } else {
            cls = cls2;
            r2 = r5;
        }
        if (arrayList.isEmpty() && list3.isEmpty() && F1.j.a(k3.f526b.f585d, o.f2334c)) {
            r3 = r2;
            if (!p031l0.c.J(k3.f526b.f584c)) {
                if (r2 instanceof Spannable) {
                    spannableString = (Spannable) r2;
                } else {
                    spannableString = new SpannableString(r2);
                }
                if (F1.j.a(k3.a.f499m, N0.j.f2330c)) {
                    spannableString.setSpan(b.a, 0, r5.length(), 33);
                }
                yVar = k3.f527c;
                if (yVar != null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (z2) {
                    uVar = k3.f526b;
                    if (uVar.f587f == null) {
                        fM2 = H1.a.M(uVar.f584c, textSize, bVar5);
                        if (!Float.isNaN(fM2)) {
                            spannableString.setSpan(new F0.g(fM2), 0, spannableString.length(), 33);
                        }
                    } else {
                        u uVar2 = k3.f526b;
                        gVar = uVar2.f587f;
                        if (gVar == null) {
                        }
                        fM = H1.a.M(uVar2.f584c, textSize, bVar5);
                        if (!Float.isNaN(fM)) {
                            if (spannableString.length() != 0) {
                                length = spannableString.length() + 1;
                            } else {
                                if (spannableString.length() != 0) {
                                    throw new NoSuchElementException("Char sequence is empty.");
                                }
                                if (spannableString.charAt(L1.i.c0(spannableString)) == '\n') {
                                    length = spannableString.length() + 1;
                                } else {
                                    length = spannableString.length();
                                }
                            }
                            int i34 = length;
                            i3 = gVar.f2325b;
                            if ((i3 & 1) > 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if ((i3 & 16) > 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            spannableString.setSpan(new F0.h(fM, i34, z3, z4, gVar.a), 0, spannableString.length(), 33);
                        }
                    }
                } else {
                    u uVar3 = k3.f526b;
                    gVar = uVar3.f587f;
                    if (gVar == null) {
                    }
                    fM = H1.a.M(uVar3.f584c, textSize, bVar5);
                    if (!Float.isNaN(fM)) {
                        if (spannableString.length() != 0) {
                            length = spannableString.length() + 1;
                        } else {
                            if (spannableString.length() != 0) {
                                throw new NoSuchElementException("Char sequence is empty.");
                            }
                            if (spannableString.charAt(L1.i.c0(spannableString)) == '\n') {
                                length = spannableString.length() + 1;
                            } else {
                                length = spannableString.length();
                            }
                        }
                        int i35 = length;
                        i3 = gVar.f2325b;
                        if ((i3 & 1) > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((i3 & 16) > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        spannableString.setSpan(new F0.h(fM, i35, z3, z4, gVar.a), 0, spannableString.length(), 33);
                    }
                }
                oVar = k3.f526b.f585d;
                if (oVar != null) {
                    long jD = p031l0.c.D(0);
                    j2 = oVar.a;
                    zA = m.a(j2, jD);
                    j3 = oVar.f2335b;
                    if (zA) {
                        jB = m.b(j2);
                        if (O0.n.a(jB, 4294967296L)) {
                            fC = bVar5.j(j2);
                        } else if (O0.n.a(jB, 8589934592L)) {
                            fC = m.c(j2) * textSize;
                        } else {
                            fC = 0.0f;
                        }
                        jB2 = m.b(j3);
                        if (O0.n.a(jB2, 4294967296L)) {
                            fC2 = bVar5.j(j3);
                        } else if (O0.n.a(jB2, 8589934592L)) {
                            fC2 = textSize * m.c(j3);
                        } else {
                            fC2 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                    } else {
                        jB = m.b(j2);
                        if (O0.n.a(jB, 4294967296L)) {
                            fC = bVar5.j(j2);
                        } else if (O0.n.a(jB, 8589934592L)) {
                            fC = m.c(j2) * textSize;
                        } else {
                            fC = 0.0f;
                        }
                        jB2 = m.b(j3);
                        if (O0.n.a(jB2, 4294967296L)) {
                            fC2 = bVar5.j(j3);
                        } else if (O0.n.a(jB2, 8589934592L)) {
                            fC2 = textSize * m.c(j3);
                        } else {
                            fC2 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                    }
                }
                arrayList2 = new ArrayList(arrayList.size());
                size = arrayList.size();
                for (i4 = 0; i4 < size; i4++) {
                    obj = arrayList.get(i4);
                    Object obj4 = ((C0041e) obj).a;
                    d4 = (D) obj4;
                    if (d4.f492f != null) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (z7) {
                        arrayList2.add(obj);
                    } else {
                        arrayList2.add(obj);
                    }
                }
                d2 = k3.a;
                rVar = d2.f492f;
                if (rVar != null) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (z5) {
                    d3 = new D(0L, 0L, d2.f489c, d2.f490d, d2.f491e, rVar, null, 0L, null, null, null, 0L, null, null, 65475);
                } else {
                    d3 = new D(0L, 0L, d2.f489c, d2.f490d, d2.f491e, rVar, null, 0L, null, null, null, 0L, null, null, 65475);
                }
                i5 = new I(spannableString, 1, cVar);
                if (arrayList2.size() <= 1) {
                    size2 = arrayList2.size();
                    i6 = size2 * 2;
                    numArr = new Integer[i6];
                    for (i7 = 0; i7 < i6; i7++) {
                        numArr[i7] = 0;
                    }
                    size3 = arrayList2.size();
                    for (i8 = 0; i8 < size3; i8++) {
                        C0041e c0041e2 = (C0041e) arrayList2.get(i8);
                        numArr[i8] = Integer.valueOf(c0041e2.f541b);
                        numArr[i8 + size2] = Integer.valueOf(c0041e2.f542c);
                    }
                    numArr2 = numArr;
                    if (numArr2.length > 1) {
                        Arrays.sort(numArr2);
                    }
                    if (i6 != 0) {
                        throw new NoSuchElementException("Array is empty.");
                    }
                    iIntValue = numArr[0].intValue();
                    i9 = 0;
                    while (i9 < i6) {
                        num = numArr[i9];
                        iIntValue2 = num.intValue();
                        if (iIntValue2 == iIntValue) {
                            arrayList3 = arrayList2;
                            numArr3 = numArr;
                            i11 = i6;
                            i12 = 1;
                        } else {
                            size4 = arrayList2.size();
                            i10 = 0;
                            while (i10 < size4) {
                                ArrayList arrayList4 = arrayList2;
                                C0041e c0041e3 = (C0041e) arrayList2.get(i10);
                                Integer[] numArr4 = numArr;
                                i13 = c0041e3.f541b;
                                int i36 = i6;
                                i14 = c0041e3.f542c;
                                if (i13 == i14) {
                                }
                                i10++;
                                numArr = numArr4;
                                arrayList2 = arrayList4;
                                i6 = i36;
                            }
                            arrayList3 = arrayList2;
                            numArr3 = numArr;
                            i11 = i6;
                            i12 = 1;
                            if (d3 != null) {
                                i5.g(d3, Integer.valueOf(iIntValue), num);
                            }
                            iIntValue = iIntValue2;
                        }
                        i9 += i12;
                        d3 = d3;
                        numArr = numArr3;
                        arrayList2 = arrayList3;
                        i6 = i11;
                    }
                } else if (!arrayList2.isEmpty()) {
                    D d7 = (D) ((C0041e) arrayList2.get(0)).a;
                    i5.g(d3 != null ? d3.c(d7) : d7, Integer.valueOf(((C0041e) arrayList2.get(0)).f541b), Integer.valueOf(((C0041e) arrayList2.get(0)).f542c));
                }
                size5 = arrayList.size();
                z6 = false;
                i15 = 0;
                while (i15 < size5) {
                    C0041e c0041e4 = (C0041e) arrayList.get(i15);
                    i21 = c0041e4.f541b;
                    if (i21 >= 0) {
                        aVar = aVar;
                        i22 = 1;
                    } else {
                        aVar = aVar;
                        i22 = 1;
                    }
                    i15 += i22;
                    aVar = aVar;
                }
                if (z6) {
                    size6 = arrayList.size();
                    i17 = 0;
                    while (i17 < size6) {
                        C0041e c0041e5 = (C0041e) arrayList.get(i17);
                        i18 = c0041e5.f541b;
                        D d8 = (D) c0041e5.a;
                        i19 = i18 < 0 ? 1 : 1;
                        i17 += i19;
                    }
                }
                r3 = spannableString;
                if (list3.size() > 0) {
                    C0041e c0041e6 = (C0041e) list3.get(0);
                    B.j.o(c0041e6.a);
                    for (Object obj5 : spannableString.getSpans(c0041e6.f541b, c0041e6.f542c, cls)) {
                        spannableString.removeSpan((v) obj5);
                    }
                    throw null;
                }
            }
        } else {
            if (r2 instanceof Spannable) {
                spannableString = (Spannable) r2;
            } else {
                spannableString = new SpannableString(r2);
            }
            if (F1.j.a(k3.a.f499m, N0.j.f2330c)) {
                spannableString.setSpan(b.a, 0, r5.length(), 33);
            }
            yVar = k3.f527c;
            if (yVar != null || (wVar = yVar.f594b) == null) {
                z2 = false;
            } else {
                z2 = wVar.a;
            }
            if (z2) {
                uVar = k3.f526b;
                if (uVar.f587f == null) {
                    fM2 = H1.a.M(uVar.f584c, textSize, bVar5);
                    if (!Float.isNaN(fM2)) {
                        spannableString.setSpan(new F0.g(fM2), 0, spannableString.length(), 33);
                    }
                } else {
                    u uVar4 = k3.f526b;
                    gVar = uVar4.f587f;
                    gVar = gVar == null ? N0.g.f2324c : gVar;
                    fM = H1.a.M(uVar4.f584c, textSize, bVar5);
                    if (!Float.isNaN(fM)) {
                        if (spannableString.length() != 0) {
                            length = spannableString.length() + 1;
                        } else {
                            if (spannableString.length() != 0) {
                                throw new NoSuchElementException("Char sequence is empty.");
                            }
                            if (spannableString.charAt(L1.i.c0(spannableString)) == '\n') {
                                length = spannableString.length() + 1;
                            } else {
                                length = spannableString.length();
                            }
                        }
                        int i37 = length;
                        i3 = gVar.f2325b;
                        if ((i3 & 1) > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((i3 & 16) > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        spannableString.setSpan(new F0.h(fM, i37, z3, z4, gVar.a), 0, spannableString.length(), 33);
                    }
                }
            } else {
                u uVar5 = k3.f526b;
                gVar = uVar5.f587f;
                if (gVar == null) {
                }
                fM = H1.a.M(uVar5.f584c, textSize, bVar5);
                if (!Float.isNaN(fM)) {
                    if (spannableString.length() != 0) {
                        length = spannableString.length() + 1;
                    } else {
                        if (spannableString.length() != 0) {
                            throw new NoSuchElementException("Char sequence is empty.");
                        }
                        if (spannableString.charAt(L1.i.c0(spannableString)) == '\n') {
                            length = spannableString.length() + 1;
                        } else {
                            length = spannableString.length();
                        }
                    }
                    int i38 = length;
                    i3 = gVar.f2325b;
                    if ((i3 & 1) > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((i3 & 16) > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    spannableString.setSpan(new F0.h(fM, i38, z3, z4, gVar.a), 0, spannableString.length(), 33);
                }
            }
            oVar = k3.f526b.f585d;
            if (oVar != null) {
                long jD2 = p031l0.c.D(0);
                j2 = oVar.a;
                zA = m.a(j2, jD2);
                j3 = oVar.f2335b;
                if ((zA || !m.a(j3, p031l0.c.D(0))) && !p031l0.c.J(j2) && !p031l0.c.J(j3)) {
                    jB = m.b(j2);
                    if (O0.n.a(jB, 4294967296L)) {
                        fC = bVar5.j(j2);
                    } else if (O0.n.a(jB, 8589934592L)) {
                        fC = m.c(j2) * textSize;
                    } else {
                        fC = 0.0f;
                    }
                    jB2 = m.b(j3);
                    if (O0.n.a(jB2, 4294967296L)) {
                        fC2 = bVar5.j(j3);
                    } else if (O0.n.a(jB2, 8589934592L)) {
                        fC2 = textSize * m.c(j3);
                    } else {
                        fC2 = 0.0f;
                    }
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                }
            }
            arrayList2 = new ArrayList(arrayList.size());
            size = arrayList.size();
            while (i4 < size) {
                obj = arrayList.get(i4);
                Object obj6 = ((C0041e) obj).a;
                d4 = (D) obj6;
                if (d4.f492f != null && d4.f490d == null && d4.f489c == null) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                if (z7 || ((D) obj6).f491e != null) {
                    arrayList2.add(obj);
                }
            }
            d2 = k3.a;
            rVar = d2.f492f;
            if (rVar != null && d2.f490d == null && d2.f489c == null) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (z5 || d2.f491e != null) {
                d3 = new D(0L, 0L, d2.f489c, d2.f490d, d2.f491e, rVar, null, 0L, null, null, null, 0L, null, null, 65475);
            } else {
                d3 = null;
            }
            i5 = new I(spannableString, 1, cVar);
            if (arrayList2.size() <= 1) {
                size2 = arrayList2.size();
                i6 = size2 * 2;
                numArr = new Integer[i6];
                while (i7 < i6) {
                    numArr[i7] = 0;
                }
                size3 = arrayList2.size();
                while (i8 < size3) {
                    C0041e c0041e7 = (C0041e) arrayList2.get(i8);
                    numArr[i8] = Integer.valueOf(c0041e7.f541b);
                    numArr[i8 + size2] = Integer.valueOf(c0041e7.f542c);
                }
                numArr2 = numArr;
                if (numArr2.length > 1) {
                    Arrays.sort(numArr2);
                }
                if (i6 != 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                iIntValue = numArr[0].intValue();
                i9 = 0;
                while (i9 < i6) {
                    num = numArr[i9];
                    iIntValue2 = num.intValue();
                    if (iIntValue2 == iIntValue) {
                        arrayList3 = arrayList2;
                        numArr3 = numArr;
                        i11 = i6;
                        i12 = 1;
                    } else {
                        size4 = arrayList2.size();
                        i10 = 0;
                        while (i10 < size4) {
                            ArrayList arrayList5 = arrayList2;
                            C0041e c0041e8 = (C0041e) arrayList2.get(i10);
                            Integer[] numArr5 = numArr;
                            i13 = c0041e8.f541b;
                            int i39 = i6;
                            i14 = c0041e8.f542c;
                            if (i13 == i14 && AbstractC0044h.c(iIntValue, iIntValue2, i13, i14)) {
                                D d9 = (D) c0041e8.a;
                                d3 = d3 != null ? d3.c(d9) : d9;
                            }
                            i10++;
                            numArr = numArr5;
                            arrayList2 = arrayList5;
                            i6 = i39;
                        }
                        arrayList3 = arrayList2;
                        numArr3 = numArr;
                        i11 = i6;
                        i12 = 1;
                        if (d3 != null) {
                            i5.g(d3, Integer.valueOf(iIntValue), num);
                        }
                        iIntValue = iIntValue2;
                    }
                    i9 += i12;
                    d3 = d3;
                    numArr = numArr3;
                    arrayList2 = arrayList3;
                    i6 = i11;
                }
            } else if (!arrayList2.isEmpty()) {
                D d10 = (D) ((C0041e) arrayList2.get(0)).a;
                i5.g(d3 != null ? d3.c(d10) : d10, Integer.valueOf(((C0041e) arrayList2.get(0)).f541b), Integer.valueOf(((C0041e) arrayList2.get(0)).f542c));
            }
            size5 = arrayList.size();
            z6 = false;
            i15 = 0;
            while (i15 < size5) {
                C0041e c0041e9 = (C0041e) arrayList.get(i15);
                i21 = c0041e9.f541b;
                if (i21 >= 0 || i21 >= spannableString.length() || (i23 = c0041e9.f542c) <= i21 || i23 > spannableString.length()) {
                    aVar = aVar;
                } else {
                    D d11 = (D) c0041e9.a;
                    N0.a aVar4 = d11.f495i;
                    int i40 = c0041e9.f541b;
                    int i41 = c0041e9.f542c;
                    if (aVar4 != null) {
                        spannableString.setSpan(new F0.a(aVar4.a, 0), i40, i41, 33);
                    }
                    N0.m mVar2 = d11.a;
                    H1.a.P(spannableString, mVar2.a(), i40, i41);
                    AbstractC0313o abstractC0313oB = mVar2.b();
                    float fC3 = mVar2.c();
                    if (abstractC0313oB != null) {
                        if (abstractC0313oB instanceof P) {
                            H1.a.P(spannableString, ((P) abstractC0313oB).a, i40, i41);
                        } else {
                            spannableString.setSpan(new M0.b((L) abstractC0313oB, fC3), i40, i41, 33);
                        }
                    }
                    N0.j jVar2 = d11.f499m;
                    if (jVar2 != null) {
                        int i42 = jVar2.a;
                        spannableString.setSpan(new F0.k((i42 | 1) == i42, (i42 | 2) == i42), i40, i41, 33);
                    }
                    H1.a.Q(spannableString, d11.f488b, bVar5, i40, i41);
                    String str3 = d11.f493g;
                    if (str3 != null) {
                        F0.b bVar6 = new F0.b(str3, 0);
                        i24 = 33;
                        spannableString.setSpan(bVar6, i40, i41, 33);
                    } else {
                        i24 = 33;
                    }
                    N0.n nVar3 = d11.f496j;
                    if (nVar3 != null) {
                        spannableString.setSpan(new ScaleXSpan(nVar3.a), i40, i41, i24);
                        spannableString.setSpan(new F0.a(nVar3.f2333b, 1), i40, i41, i24);
                    }
                    J0.b bVar7 = d11.f497k;
                    if (bVar7 != null) {
                        spannableString.setSpan(aVar.a(bVar7), i40, i41, i24);
                    }
                    long j8 = d11.f498l;
                    if (j8 != 16) {
                        spannableString.setSpan(new BackgroundColorSpan(p006c0.I.B(j8)), i40, i41, 33);
                    }
                    M m2 = d11.f500n;
                    if (m2 != null) {
                        int iB = p006c0.I.B(m2.a);
                        long j9 = m2.f4412b;
                        float fD = p003b0.c.d(j9);
                        float fE = p003b0.c.e(j9);
                        float f4 = m2.f4413c;
                        F0.j jVar3 = new F0.j(iB, fD, fE, f4 == 0.0f ? Float.MIN_VALUE : f4);
                        i25 = 33;
                        spannableString.setSpan(jVar3, i40, i41, 33);
                    } else {
                        i25 = 33;
                    }
                    p010e0.e eVar2 = d11.p;
                    if (eVar2 != null) {
                        spannableString.setSpan(new M0.a(eVar2), i40, i41, i25);
                    }
                    if (O0.n.a(m.b(d11.f494h), 4294967296L) || O0.n.a(m.b(d11.f494h), 8589934592L)) {
                        i22 = 1;
                        z6 = true;
                    }
                    i15 += i22;
                    aVar = aVar;
                }
                i22 = 1;
                i15 += i22;
                aVar = aVar;
            }
            if (z6) {
                size6 = arrayList.size();
                i17 = 0;
                while (i17 < size6) {
                    C0041e c0041e10 = (C0041e) arrayList.get(i17);
                    i18 = c0041e10.f541b;
                    D d12 = (D) c0041e10.a;
                    if (i18 < 0 && i18 < spannableString.length() && (i20 = c0041e10.f542c) > i18) {
                        if (i20 > spannableString.length()) {
                            i19 = 1;
                        } else {
                            long j10 = d12.f494h;
                            long jB4 = m.b(j10);
                            Object fVar2 = O0.n.a(jB4, 4294967296L) ? new F0.f(bVar5.j(j10)) : O0.n.a(jB4, 8589934592L) ? new F0.e(m.c(j10)) : null;
                            if (fVar2 != null) {
                                spannableString.setSpan(fVar2, i18, i20, 33);
                            }
                        }
                        i17 += i19;
                    }
                    i17 += i19;
                }
            }
            r3 = spannableString;
            if (list3.size() > 0) {
                C0041e c0041e11 = (C0041e) list3.get(0);
                B.j.o(c0041e11.a);
                while (i16 < r3) {
                    spannableString.removeSpan((v) obj5);
                }
                throw null;
            }
        }
        this.f2112h = r3;
        this.f2113i = new p(r3, this.f2111g, this.f2116l);
    }

    @Override // C0.t
    public final float a() {
        p pVar = this.f2113i;
        if (!Float.isNaN(pVar.f642e)) {
            return pVar.f642e;
        }
        TextPaint textPaint = pVar.f639b;
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = pVar.a;
        lineInstance.setText(new D0.l(charSequence, charSequence.length()));
        PriorityQueue<p050s1.f> priorityQueue = new PriorityQueue(10, new q(0));
        int i2 = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new p050s1.f(Integer.valueOf(i2), Integer.valueOf(next)));
            } else {
                p050s1.f fVar = (p050s1.f) priorityQueue.peek();
                if (fVar != null && ((Number) fVar.f6500i).intValue() - ((Number) fVar.f6499h).intValue() < next - i2) {
                    priorityQueue.poll();
                    priorityQueue.add(new p050s1.f(Integer.valueOf(i2), Integer.valueOf(next)));
                }
            }
            i2 = next;
        }
        float fMax = 0.0f;
        for (p050s1.f fVar2 : priorityQueue) {
            fMax = Math.max(fMax, Layout.getDesiredWidth(charSequence, ((Number) fVar2.f6499h).intValue(), ((Number) fVar2.f6500i).intValue(), textPaint));
        }
        pVar.f642e = fMax;
        return fMax;
    }

    @Override // C0.t
    public final boolean b() {
        n nVar = this.f2114j;
        if (!(nVar != null ? nVar.j() : false)) {
            if (this.f2115k || !k.a(this.f2106b)) {
                return false;
            }
            F f2 = j.a;
            F f3 = j.a;
            W0 w0R = (W0) f3.f23i;
            if (w0R == null) {
                if (p020h1.i.c()) {
                    w0R = f3.r();
                    f3.f23i = w0R;
                } else {
                    w0R = k.a;
                }
            }
            if (!((Boolean) w0R.getValue()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @Override // C0.t
    public final float c() {
        return this.f2113i.b();
    }
}
