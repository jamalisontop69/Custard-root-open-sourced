package p055u0;

import A0.b;
import A0.f;
import A0.i;
import A0.m;
import A0.p;
import A0.q;
import A0.t;
import C0.AbstractC0044h;
import C0.AbstractC0049m;
import C0.C0041e;
import C0.C0043g;
import C0.C0048l;
import C0.L;
import C0.M;
import H0.j;
import H1.a;
import I0.n;
import K0.g;
import M1.C0183q;
import N.e;
import N0.l;
import R0.k;
import android.content.ClipDescription;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.lifecycle.EnumC0289o;
import androidx.lifecycle.InterfaceC0293t;
import androidx.lifecycle.v;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import konata.app.R;
import p006c0.C0316s;
import p006c0.I;
import p009d1.c;
import p009d1.d;
import p009d1.h;
import p021i.C;
import p052t0.D;
import p052t0.Z;

/* JADX INFO: loaded from: classes.dex */
public final class A extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ G f7050i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(G g2) {
        super(3);
        this.f7050i = g2;
    }

    @Override // N.e
    public final void a(int i2, h hVar, String str, Bundle bundle) {
        this.f7050i.c(i2, hVar, str, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    /* JADX WARN: Code duplicated, block: B:285:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:308:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:321:0x061d  */
    /* JADX WARN: Code duplicated, block: B:380:0x075f  */
    /* JADX WARN: Code duplicated, block: B:381:0x0761  */
    /* JADX WARN: Code duplicated, block: B:383:0x0769  */
    /* JADX WARN: Code duplicated, block: B:390:0x0780  */
    /* JADX WARN: Code duplicated, block: B:393:0x0784 A[LOOP:9: B:382:0x0767->B:393:0x0784, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:396:0x078c  */
    /* JADX WARN: Code duplicated, block: B:398:0x0792  */
    /* JADX WARN: Code duplicated, block: B:400:0x079c  */
    /* JADX WARN: Code duplicated, block: B:402:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:485:0x0988  */
    /* JADX WARN: Code duplicated, block: B:590:0x0bba  */
    /* JADX WARN: Code duplicated, block: B:637:0x078a A[EDGE_INSN: B:637:0x078a->B:395:0x078a BREAK  A[LOOP:9: B:382:0x0767->B:393:0x0784], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:638:0x0789 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [t1.t] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v51 */
    /* JADX WARN: Type inference failed for: r6v52, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v53 */
    /* JADX WARN: Type inference failed for: r6v54, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v64, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v65, types: [java.util.ArrayList] */
    @Override // N.e
    public final h b(int i2) {
        C0618u c0618u;
        h hVar;
        AccessibilityNodeInfo accessibilityNodeInfo;
        m mVar;
        i iVar;
        SpannableString spannableString;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        boolean z2;
        h hVar2;
        int i3;
        C0618u c0618u2;
        h hVar3;
        k kVarW;
        b bVar;
        int i4;
        D dT;
        i iVarP;
        boolean zA;
        Object obj;
        i iVarP2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean zBooleanValue;
        ?? arrayList;
        ?? arrayList2;
        n nVar;
        int i5;
        int i6;
        InterfaceC0293t interfaceC0293t;
        v vVarC;
        G g2 = this.f7050i;
        C0618u c0618u3 = g2.f7099d;
        C0601l viewTreeOwners = c0618u3.getViewTreeOwners();
        if (((viewTreeOwners == null || (interfaceC0293t = viewTreeOwners.a) == null || (vVarC = interfaceC0293t.c()) == null) ? null : vVarC.f4287c) == EnumC0289o.f4279h) {
            i3 = i2;
            hVar3 = null;
        } else {
            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
            h hVar4 = new h(accessibilityNodeInfoObtain);
            AccessibilityNodeInfo accessibilityNodeInfo3 = hVar4.a;
            H0 h2 = (H0) g2.m().f(i2);
            if (h2 == null) {
                i3 = i2;
                hVar3 = null;
            } else {
                m mVar2 = h2.a;
                if (i2 == -1) {
                    Object parentForAccessibility = c0618u3.getParentForAccessibility();
                    View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
                    hVar4.f4578b = -1;
                    accessibilityNodeInfoObtain.setParent(view);
                } else {
                    m mVarJ = mVar2.j();
                    Integer numValueOf = mVarJ != null ? Integer.valueOf(mVarJ.f136g) : null;
                    if (numValueOf == null) {
                        S1.b.Z("semanticsNode " + i2 + " has null parent");
                        throw null;
                    }
                    int iIntValue = numValueOf.intValue();
                    if (iIntValue == c0618u3.getSemanticsOwner().a().f136g) {
                        iIntValue = -1;
                    }
                    hVar4.f4578b = iIntValue;
                    accessibilityNodeInfoObtain.setParent(c0618u3, iIntValue);
                }
                hVar4.f4579c = i2;
                accessibilityNodeInfoObtain.setSource(c0618u3, i2);
                accessibilityNodeInfoObtain.setBoundsInScreen(g2.d(h2));
                hVar4.g("android.view.View");
                if (mVar2.f133d.f125h.containsKey(p.f176x)) {
                    hVar4.g("android.widget.EditText");
                }
                t tVar = p.f173u;
                i iVar2 = mVar2.f133d;
                if (iVar2.f125h.containsKey(tVar)) {
                    hVar4.g("android.widget.TextView");
                }
                t tVar2 = p.f171s;
                LinkedHashMap linkedHashMap = iVar2.f125h;
                Object obj2 = linkedHashMap.get(tVar2);
                if (obj2 == null) {
                    obj2 = null;
                }
                f fVar = (f) obj2;
                if (fVar != null && (mVar2.f134e || m.h(mVar2, true, 4).isEmpty())) {
                    int i7 = fVar.a;
                    if (f.a(i7, 4)) {
                        accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", c0618u3.getContext().getResources().getString(R.string.tab));
                    } else if (f.a(i7, 2)) {
                        accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", c0618u3.getContext().getResources().getString(R.string.switch_role));
                    } else {
                        String strY = M.y(i7);
                        if (!f.a(i7, 5) || mVar2.n() || iVar2.f126i) {
                            hVar4.g(strY);
                        }
                    }
                }
                if (linkedHashMap.containsKey(A0.h.f108i)) {
                    hVar4.g("android.widget.EditText");
                }
                if (linkedHashMap.containsKey(tVar)) {
                    hVar4.g("android.widget.TextView");
                }
                accessibilityNodeInfoObtain.setPackageName(c0618u3.getContext().getPackageName());
                accessibilityNodeInfoObtain.setImportantForAccessibility(M.r(mVar2));
                List listH = m.h(mVar2, true, 4);
                int size = listH.size();
                for (int i8 = 0; i8 < size; i8++) {
                    m mVar3 = (m) listH.get(i8);
                    if (g2.m().b(mVar3.f136g)) {
                        k kVar = c0618u3.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(mVar3.f132c);
                        int i9 = mVar3.f136g;
                        if (i9 != -1) {
                            if (kVar != null) {
                                accessibilityNodeInfoObtain.addChild(kVar);
                            } else {
                                accessibilityNodeInfoObtain.addChild(c0618u3, i9);
                            }
                        }
                    }
                }
                if (i2 == g2.f7109n) {
                    accessibilityNodeInfo3.setAccessibilityFocused(true);
                    hVar4.a(c.f4570d);
                } else {
                    accessibilityNodeInfo3.setAccessibilityFocused(false);
                    hVar4.a(c.f4569c);
                }
                C0043g c0043gP = G.p(mVar2);
                if (c0043gP != null) {
                    c0618u3.getFontFamilyResolver();
                    O0.b density = c0618u3.getDensity();
                    String str = c0043gP.a;
                    SpannableString spannableString2 = new SpannableString(str);
                    List list = c0043gP.f544b;
                    if (list != null) {
                        int size2 = list.size();
                        int i10 = 0;
                        while (i10 < size2) {
                            int i11 = size2;
                            C0041e c0041e = (C0041e) list.get(i10);
                            List list2 = list;
                            C0.D d2 = (C0.D) c0041e.a;
                            C0618u c0618u4 = c0618u3;
                            h hVar5 = hVar4;
                            AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfo3;
                            long jA = d2.a.a();
                            N0.m cVar = d2.a;
                            m mVar4 = mVar2;
                            i iVar3 = iVar2;
                            if (!C0316s.c(jA, cVar.a())) {
                                cVar = jA != 16 ? new N0.c(jA) : l.a;
                            }
                            long jA2 = cVar.a();
                            int i12 = c0041e.f541b;
                            int i13 = c0041e.f542c;
                            a.P(spannableString2, jA2, i12, i13);
                            a.Q(spannableString2, d2.f488b, density, i12, i13);
                            H0.l lVar = d2.f489c;
                            j jVar = d2.f490d;
                            if (lVar == null && jVar == null) {
                                i6 = 33;
                            } else {
                                if (lVar == null) {
                                    lVar = H0.l.f1434j;
                                }
                                int i14 = jVar != null ? jVar.a : 0;
                                boolean z6 = F1.j.f(lVar.f1438h, H0.l.f1433i.f1438h) >= 0;
                                boolean zA2 = j.a(i14, 1);
                                if (zA2 && z6) {
                                    i5 = 3;
                                } else if (z6) {
                                    i5 = 1;
                                } else {
                                    i5 = zA2 ? 2 : 0;
                                }
                                StyleSpan styleSpan = new StyleSpan(i5);
                                i6 = 33;
                                spannableString2.setSpan(styleSpan, i12, i13, 33);
                            }
                            N0.j jVar2 = d2.f499m;
                            if (jVar2 != null) {
                                int i15 = jVar2.a;
                                if ((i15 | 1) == i15) {
                                    spannableString2.setSpan(new UnderlineSpan(), i12, i13, i6);
                                }
                                if ((i15 | 2) == i15) {
                                    spannableString2.setSpan(new StrikethroughSpan(), i12, i13, i6);
                                }
                            }
                            N0.n nVar2 = d2.f496j;
                            if (nVar2 != null) {
                                spannableString2.setSpan(new ScaleXSpan(nVar2.a), i12, i13, i6);
                            }
                            J0.b bVar2 = d2.f497k;
                            if (bVar2 != null) {
                                spannableString2.setSpan(L0.a.a.a(bVar2), i12, i13, i6);
                            }
                            long j2 = d2.f498l;
                            if (j2 != 16) {
                                spannableString2.setSpan(new BackgroundColorSpan(I.B(j2)), i12, i13, i6);
                            }
                            i10++;
                            size2 = i11;
                            list = list2;
                            c0618u3 = c0618u4;
                            hVar4 = hVar5;
                            accessibilityNodeInfo3 = accessibilityNodeInfo4;
                            mVar2 = mVar4;
                            iVar2 = iVar3;
                        }
                    }
                    c0618u = c0618u3;
                    hVar = hVar4;
                    accessibilityNodeInfo = accessibilityNodeInfo3;
                    mVar = mVar2;
                    iVar = iVar2;
                    int length = str.length();
                    ?? arrayList3 = p053t1.t.f6911h;
                    List list3 = c0043gP.f546d;
                    if (list3 != null) {
                        arrayList = new ArrayList(list3.size());
                        int size3 = list3.size();
                        for (int i16 = 0; i16 < size3; i16++) {
                            Object obj3 = list3.get(i16);
                            C0041e c0041e2 = (C0041e) obj3;
                            if ((c0041e2.a instanceof M) && AbstractC0044h.c(0, length, c0041e2.f541b, c0041e2.f542c)) {
                                arrayList.add(obj3);
                            }
                        }
                    } else {
                        arrayList = arrayList3;
                    }
                    int size4 = arrayList.size();
                    for (int i17 = 0; i17 < size4; i17++) {
                        C0041e c0041e3 = (C0041e) arrayList.get(i17);
                        M m2 = (M) c0041e3.a;
                        if (!(m2 instanceof M)) {
                            throw new C0183q();
                        }
                        spannableString2.setSpan(new TtsSpan.VerbatimBuilder(m2.a).build(), c0041e3.f541b, c0041e3.f542c, 33);
                    }
                    int length2 = str.length();
                    if (list3 != null) {
                        arrayList2 = new ArrayList(list3.size());
                        int size5 = list3.size();
                        for (int i18 = 0; i18 < size5; i18++) {
                            Object obj4 = list3.get(i18);
                            C0041e c0041e4 = (C0041e) obj4;
                            if ((c0041e4.a instanceof L) && AbstractC0044h.c(0, length2, c0041e4.f541b, c0041e4.f542c)) {
                                arrayList2.add(obj4);
                            }
                        }
                    } else {
                        arrayList2 = arrayList3;
                    }
                    int size6 = arrayList2.size();
                    int i19 = 0;
                    while (true) {
                        nVar = g2.f7092G;
                        if (i19 >= size6) {
                            break;
                        }
                        C0041e c0041e5 = (C0041e) arrayList2.get(i19);
                        L l2 = (L) c0041e5.a;
                        WeakHashMap weakHashMap = (WeakHashMap) nVar.a;
                        Object uRLSpan = weakHashMap.get(l2);
                        if (uRLSpan == null) {
                            uRLSpan = new URLSpan(l2.a);
                            weakHashMap.put(l2, uRLSpan);
                        }
                        spannableString2.setSpan((URLSpan) uRLSpan, c0041e5.f541b, c0041e5.f542c, 33);
                        i19++;
                    }
                    int length3 = str.length();
                    if (list3 != null) {
                        arrayList3 = new ArrayList(list3.size());
                        int size7 = list3.size();
                        for (int i20 = 0; i20 < size7; i20++) {
                            Object obj5 = list3.get(i20);
                            C0041e c0041e6 = (C0041e) obj5;
                            if ((c0041e6.a instanceof AbstractC0049m) && AbstractC0044h.c(0, length3, c0041e6.f541b, c0041e6.f542c)) {
                                arrayList3.add(obj5);
                            }
                        }
                    }
                    int size8 = arrayList3.size();
                    for (int i21 = 0; i21 < size8; i21++) {
                        C0041e c0041e7 = (C0041e) arrayList3.get(i21);
                        Object obj6 = c0041e7.a;
                        AbstractC0049m abstractC0049m = (AbstractC0049m) obj6;
                        boolean z7 = abstractC0049m instanceof C0048l;
                        int i22 = c0041e7.f542c;
                        int i23 = c0041e7.f541b;
                        if (z7) {
                            abstractC0049m.getClass();
                            F1.j.c(obj6, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                            C0048l c0048l = (C0048l) obj6;
                            C0041e c0041e8 = new C0041e(i23, i22, c0048l);
                            WeakHashMap weakHashMap2 = (WeakHashMap) nVar.f1704b;
                            Object uRLSpan2 = weakHashMap2.get(c0041e8);
                            if (uRLSpan2 == null) {
                                uRLSpan2 = new URLSpan(c0048l.a);
                                weakHashMap2.put(c0041e8, uRLSpan2);
                            }
                            spannableString2.setSpan((URLSpan) uRLSpan2, i23, i22, 33);
                        } else {
                            WeakHashMap weakHashMap3 = (WeakHashMap) nVar.f1705c;
                            Object gVar = weakHashMap3.get(c0041e7);
                            if (gVar == null) {
                                gVar = new g(abstractC0049m);
                                weakHashMap3.put(c0041e7, gVar);
                            }
                            spannableString2.setSpan((ClickableSpan) gVar, i23, i22, 33);
                        }
                    }
                    spannableString = (SpannableString) G.J(spannableString2);
                } else {
                    c0618u = c0618u3;
                    hVar = hVar4;
                    accessibilityNodeInfo = accessibilityNodeInfo3;
                    mVar = mVar2;
                    iVar = iVar2;
                    spannableString = null;
                }
                accessibilityNodeInfoObtain.setText(spannableString);
                t tVar3 = p.D;
                if (linkedHashMap.containsKey(tVar3)) {
                    accessibilityNodeInfoObtain.setContentInvalid(true);
                    Object obj7 = linkedHashMap.get(tVar3);
                    if (obj7 == null) {
                        obj7 = null;
                    }
                    accessibilityNodeInfoObtain.setError((CharSequence) obj7);
                }
                m mVar5 = mVar;
                String strO = g2.o(mVar5);
                if (Build.VERSION.SDK_INT >= 30) {
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    d.c(accessibilityNodeInfo2, strO);
                } else {
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strO);
                }
                accessibilityNodeInfoObtain.setCheckable(G.n(mVar5));
                Object obj8 = linkedHashMap.get(p.f151B);
                if (obj8 == null) {
                    obj8 = null;
                }
                B0.a aVar = (B0.a) obj8;
                if (aVar != null) {
                    if (aVar == B0.a.f258h) {
                        accessibilityNodeInfo2.setChecked(true);
                    } else if (aVar == B0.a.f259i) {
                        accessibilityNodeInfo2.setChecked(false);
                    }
                }
                Object obj9 = linkedHashMap.get(p.f150A);
                if (obj9 == null) {
                    obj9 = null;
                }
                Boolean bool = (Boolean) obj9;
                if (bool != null) {
                    boolean zBooleanValue2 = bool.booleanValue();
                    if (fVar == null ? false : f.a(fVar.a, 4)) {
                        accessibilityNodeInfoObtain.setSelected(zBooleanValue2);
                    } else {
                        accessibilityNodeInfo2.setChecked(zBooleanValue2);
                    }
                }
                i iVar4 = iVar;
                if (!iVar4.f126i || m.h(mVar5, true, 4).isEmpty()) {
                    Object obj10 = linkedHashMap.get(p.a);
                    if (obj10 == null) {
                        obj10 = null;
                    }
                    List list4 = (List) obj10;
                    accessibilityNodeInfoObtain.setContentDescription(list4 != null ? (String) p053t1.l.l0(list4) : null);
                }
                Object obj11 = linkedHashMap.get(p.f172t);
                if (obj11 == null) {
                    obj11 = null;
                }
                String str2 = (String) obj11;
                if (str2 != null) {
                    m mVarJ2 = mVar5;
                    while (true) {
                        if (mVarJ2 == null) {
                            zBooleanValue = false;
                            break;
                        }
                        t tVar4 = q.a;
                        i iVar5 = mVarJ2.f133d;
                        if (iVar5.f125h.containsKey(tVar4)) {
                            zBooleanValue = ((Boolean) iVar5.b(tVar4)).booleanValue();
                            break;
                        }
                        mVarJ2 = mVarJ2.j();
                    }
                    if (zBooleanValue) {
                        accessibilityNodeInfoObtain.setViewIdResourceName(str2);
                    }
                }
                t tVar5 = p.a;
                Object obj12 = linkedHashMap.get(p.f161h);
                if (obj12 == null) {
                    obj12 = null;
                }
                if (((p050s1.m) obj12) != null) {
                    accessibilityNodeInfo2.setHeading(true);
                }
                accessibilityNodeInfoObtain.setPassword(linkedHashMap.containsKey(p.f152C));
                accessibilityNodeInfoObtain.setEditable(linkedHashMap.containsKey(p.f153F));
                Object obj13 = linkedHashMap.get(p.f154G);
                if (obj13 == null) {
                    obj13 = null;
                }
                Integer num = (Integer) obj13;
                accessibilityNodeInfoObtain.setMaxTextLength(num != null ? num.intValue() : -1);
                accessibilityNodeInfoObtain.setEnabled(M.j(mVar5));
                t tVar6 = p.f164k;
                accessibilityNodeInfoObtain.setFocusable(linkedHashMap.containsKey(tVar6));
                if (accessibilityNodeInfoObtain.isFocusable()) {
                    accessibilityNodeInfoObtain.setFocused(((Boolean) iVar4.b(tVar6)).booleanValue());
                    if (accessibilityNodeInfoObtain.isFocused()) {
                        accessibilityNodeInfo2.addAction(2);
                    } else {
                        accessibilityNodeInfo2.addAction(1);
                    }
                }
                Z zC = mVar5.c();
                if (zC != null ? zC.X0() : false) {
                    z2 = false;
                } else if (iVar4.f125h.containsKey(p.f166m)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                accessibilityNodeInfo2.setVisibleToUser(z2);
                Object obj14 = linkedHashMap.get(p.f163j);
                if (obj14 == null) {
                    obj14 = null;
                }
                B.j.o(obj14);
                accessibilityNodeInfo2.setClickable(false);
                Object obj15 = linkedHashMap.get(A0.h.f101b);
                if (obj15 == null) {
                    obj15 = null;
                }
                A0.a aVar2 = (A0.a) obj15;
                if (aVar2 == null) {
                    hVar2 = hVar;
                } else {
                    Object obj16 = linkedHashMap.get(p.f150A);
                    if (obj16 == null) {
                        obj16 = null;
                    }
                    boolean zA3 = F1.j.a(obj16, Boolean.TRUE);
                    if (fVar == null ? false : f.a(fVar.a, 4)) {
                        z5 = true;
                    } else if (fVar == null ? false : f.a(fVar.a, 3)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    accessibilityNodeInfo2.setClickable(!z5 || (z5 && !zA3));
                    if (M.j(mVar5) && accessibilityNodeInfoObtain.isClickable()) {
                        c cVar2 = new c(null, 16, aVar2.a, null);
                        hVar2 = hVar;
                        hVar2.a(cVar2);
                    } else {
                        hVar2 = hVar;
                    }
                }
                accessibilityNodeInfo2.setLongClickable(false);
                Object obj17 = linkedHashMap.get(A0.h.f102c);
                if (obj17 == null) {
                    obj17 = null;
                }
                A0.a aVar3 = (A0.a) obj17;
                if (aVar3 != null) {
                    accessibilityNodeInfo2.setLongClickable(true);
                    if (M.j(mVar5)) {
                        hVar2.a(new c(null, 32, aVar3.a, null));
                    }
                }
                A0.a aVar4 = (A0.a) a.y(iVar4, A0.h.f114o);
                if (aVar4 != null) {
                    hVar2.a(new c(null, 16384, aVar4.a, null));
                }
                if (M.j(mVar5)) {
                    A0.a aVar5 = (A0.a) a.y(iVar4, A0.h.f108i);
                    if (aVar5 != null) {
                        hVar2.a(new c(null, 2097152, aVar5.a, null));
                    }
                    A0.a aVar6 = (A0.a) a.y(iVar4, A0.h.f113n);
                    if (aVar6 != null) {
                        hVar2.a(new c(null, android.R.id.accessibilityActionImeEnter, aVar6.a, null));
                    }
                    A0.a aVar7 = (A0.a) a.y(iVar4, A0.h.p);
                    if (aVar7 != null) {
                        hVar2.a(new c(null, 65536, aVar7.a, null));
                    }
                    A0.a aVar8 = (A0.a) a.y(iVar4, A0.h.f115q);
                    if (aVar8 != null && accessibilityNodeInfo2.isFocused()) {
                        ClipDescription primaryClipDescription = c0618u.getClipboardManager().a.getPrimaryClipDescription();
                        if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                            hVar2.a(new c(null, 32768, aVar8.a, null));
                        }
                    }
                }
                String strQ = G.q(mVar5);
                if (!(strQ == null || strQ.length() == 0)) {
                    hVar2.i(g2.l(mVar5), g2.k(mVar5));
                    A0.a aVar9 = (A0.a) a.y(iVar4, A0.h.f107h);
                    hVar2.a(new c(null, 131072, aVar9 != null ? aVar9.a : null, null));
                    accessibilityNodeInfo2.addAction(256);
                    accessibilityNodeInfo2.addAction(512);
                    accessibilityNodeInfo2.setMovementGranularities(11);
                    List list5 = (List) a.y(iVar4, p.a);
                    if (list5 == null || list5.isEmpty()) {
                        if (iVar4.f125h.containsKey(A0.h.a)) {
                            if (!mVar5.f133d.f125h.containsKey(p.f176x)) {
                                dT = mVar5.f132c.t();
                                while (true) {
                                    if (dT == null) {
                                        dT = null;
                                        break;
                                    }
                                    iVarP2 = dT.p();
                                    if (iVarP2 != null) {
                                        z3 = false;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        break;
                                        break;
                                    }
                                    dT = dT.t();
                                }
                                if (dT != null) {
                                    iVarP = dT.p();
                                    if (iVarP != null) {
                                        obj = iVarP.f125h.get(p.f164k);
                                        if (obj == null) {
                                            obj = null;
                                        }
                                        zA = F1.j.a(obj, Boolean.TRUE);
                                    } else {
                                        zA = false;
                                    }
                                    if (zA) {
                                    }
                                }
                            } else if (F1.j.a(a.y(mVar5.f133d, p.f164k), Boolean.TRUE)) {
                                dT = mVar5.f132c.t();
                                while (true) {
                                    if (dT == null) {
                                        dT = null;
                                        break;
                                    }
                                    iVarP2 = dT.p();
                                    if (iVarP2 != null || !iVarP2.f126i) {
                                        z3 = false;
                                    } else if (iVarP2.f125h.containsKey(p.f176x)) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        break;
                                    }
                                    dT = dT.t();
                                }
                                if (dT != null) {
                                    iVarP = dT.p();
                                    if (iVarP != null) {
                                        obj = iVarP.f125h.get(p.f164k);
                                        if (obj == null) {
                                            obj = null;
                                        }
                                        zA = F1.j.a(obj, Boolean.TRUE);
                                    } else {
                                        zA = false;
                                    }
                                    z4 = zA ? false : true;
                                }
                            }
                            if (!z4) {
                                accessibilityNodeInfo2.setMovementGranularities(accessibilityNodeInfo2.getMovementGranularities() | 20);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add("androidx.compose.ui.semantics.id");
                CharSequence charSequenceE = hVar2.e();
                if (!(charSequenceE == null || charSequenceE.length() == 0)) {
                    if (iVar4.f125h.containsKey(A0.h.a)) {
                        arrayList4.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                }
                if (iVar4.f125h.containsKey(p.f172t)) {
                    arrayList4.add("androidx.compose.ui.semantics.testTag");
                }
                hVar2.f(arrayList4);
                A0.e eVar = (A0.e) a.y(iVar4, p.f156c);
                if (eVar != null) {
                    t tVar7 = A0.h.f106g;
                    if (iVar4.f125h.containsKey(tVar7)) {
                        hVar2.g("android.widget.SeekBar");
                    } else {
                        hVar2.g("android.widget.ProgressBar");
                    }
                    A0.e eVar2 = A0.e.f95d;
                    float f2 = eVar.a;
                    I1.a aVar10 = eVar.f96b;
                    if (eVar != eVar2) {
                        hVar2.h(new e(AccessibilityNodeInfo.RangeInfo.obtain(1, Float.valueOf(aVar10.a).floatValue(), Float.valueOf(aVar10.f1719b).floatValue(), f2)));
                    }
                    if (iVar4.f125h.containsKey(tVar7) && M.j(mVar5)) {
                        if (f2 < K1.j.p(Float.valueOf(aVar10.f1719b).floatValue(), Float.valueOf(aVar10.a).floatValue())) {
                            hVar2.a(c.f4571e);
                        }
                        if (f2 > K1.j.q(Float.valueOf(aVar10.a).floatValue(), Float.valueOf(aVar10.f1719b).floatValue())) {
                            hVar2.a(c.f4572f);
                        }
                    }
                }
                AbstractC0626y.a(hVar2, mVar5);
                b bVar3 = (b) a.y(mVar5.i(), p.f159f);
                if (bVar3 != null) {
                    accessibilityNodeInfo2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(bVar3.a, bVar3.f91b, false, 0));
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    if (a.y(mVar5.i(), p.f158e) != null) {
                        List listH2 = m.h(mVar5, true, 4);
                        int size9 = listH2.size();
                        for (int i24 = 0; i24 < size9; i24++) {
                            m mVar6 = (m) listH2.get(i24);
                            if (mVar6.i().f125h.containsKey(p.f150A)) {
                                arrayList5.add(mVar6);
                            }
                        }
                    }
                    if (!arrayList5.isEmpty()) {
                        boolean zA4 = p058v0.a.a(arrayList5);
                        accessibilityNodeInfo2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(zA4 ? 1 : arrayList5.size(), zA4 ? arrayList5.size() : 1, false, 0));
                    }
                }
                B.j.o(a.y(mVar5.i(), p.f160g));
                m mVarJ3 = mVar5.j();
                if (mVarJ3 != null && a.y(mVarJ3.i(), p.f158e) != null && ((bVar = (b) a.y(mVarJ3.i(), p.f159f)) == null || (bVar.a >= 0 && bVar.f91b >= 0))) {
                    if (mVar5.i().f125h.containsKey(p.f150A)) {
                        ArrayList arrayList6 = new ArrayList();
                        List listH3 = m.h(mVarJ3, true, 4);
                        int size10 = listH3.size();
                        int i25 = 0;
                        int i26 = 0;
                        while (i25 < size10) {
                            m mVar7 = (m) listH3.get(i25);
                            if (mVar7.i().f125h.containsKey(p.f150A)) {
                                arrayList6.add(mVar7);
                                if (mVar7.f132c.u() < mVar5.f132c.u()) {
                                    i4 = 1;
                                    i26++;
                                } else {
                                    i4 = 1;
                                }
                            } else {
                                i4 = 1;
                            }
                            i25 += i4;
                        }
                        if (!arrayList6.isEmpty()) {
                            boolean zA5 = p058v0.a.a(arrayList6);
                            int i27 = zA5 ? 0 : i26;
                            int i28 = zA5 ? i26 : 0;
                            Object obj18 = mVar5.i().f125h.get(p.f150A);
                            if (obj18 == null) {
                                obj18 = Boolean.FALSE;
                            }
                            accessibilityNodeInfo2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i27, 1, i28, 1, false, ((Boolean) obj18).booleanValue()));
                        }
                    }
                }
                A0.g gVar2 = (A0.g) a.y(iVar4, p.f168o);
                A0.a aVar11 = (A0.a) a.y(iVar4, A0.h.f103d);
                if (gVar2 != null && aVar11 != null) {
                    if (!((a.y(mVar5.i(), p.f159f) == null && a.y(mVar5.i(), p.f158e) == null) ? false : true)) {
                        hVar2.g("android.widget.HorizontalScrollView");
                    }
                    if (((Number) gVar2.f98b.b()).floatValue() > 0.0f) {
                        accessibilityNodeInfo2.setScrollable(true);
                    }
                    if (M.j(mVar5)) {
                        if (G.w(gVar2)) {
                            hVar2.a(c.f4571e);
                            hVar2.a(!M.k(mVar5) ? c.f4576j : c.f4574h);
                        }
                        if (G.v(gVar2)) {
                            hVar2.a(c.f4572f);
                            hVar2.a(!M.k(mVar5) ? c.f4574h : c.f4576j);
                        }
                    }
                }
                A0.g gVar3 = (A0.g) a.y(iVar4, p.p);
                if (gVar3 != null && aVar11 != null) {
                    if (!((a.y(mVar5.i(), p.f159f) == null && a.y(mVar5.i(), p.f158e) == null) ? false : true)) {
                        hVar2.g("android.widget.ScrollView");
                    }
                    if (((Number) gVar3.f98b.b()).floatValue() > 0.0f) {
                        accessibilityNodeInfo2.setScrollable(true);
                    }
                    if (M.j(mVar5)) {
                        if (G.w(gVar3)) {
                            hVar2.a(c.f4571e);
                            hVar2.a(c.f4575i);
                        }
                        if (G.v(gVar3)) {
                            hVar2.a(c.f4572f);
                            hVar2.a(c.f4573g);
                        }
                    }
                }
                AbstractC0628z.a(hVar2, mVar5);
                accessibilityNodeInfo2.setPaneTitle((CharSequence) a.y(iVar4, p.f157d));
                if (M.j(mVar5)) {
                    A0.a aVar12 = (A0.a) a.y(iVar4, A0.h.f116r);
                    if (aVar12 != null) {
                        hVar2.a(new c(null, 262144, aVar12.a, null));
                    }
                    A0.a aVar13 = (A0.a) a.y(iVar4, A0.h.f117s);
                    if (aVar13 != null) {
                        hVar2.a(new c(aVar13.a, 524288));
                    }
                    A0.a aVar14 = (A0.a) a.y(iVar4, A0.h.f118t);
                    if (aVar14 != null) {
                        hVar2.a(new c(aVar14.a(), 1048576));
                    }
                    i iVarL = mVar5.l();
                    t tVar8 = A0.h.f120v;
                    if (iVarL.a(tVar8)) {
                        List list6 = (List) mVar5.l().b(tVar8);
                        int size11 = list6.size();
                        p021i.p pVar = G.f7087N;
                        if (size11 >= pVar.f4926b) {
                            throw new IllegalStateException("Can't have more than " + pVar.f4926b + " custom actions for one widget");
                        }
                        p021i.I i29 = new p021i.I();
                        p021i.v vVar = C.a;
                        p021i.v vVar2 = new p021i.v();
                        p021i.I i30 = g2.f7114t;
                        i3 = i2;
                        if (i30.b(i3)) {
                            p021i.v vVar3 = (p021i.v) i30.c(i3);
                            p021i.p pVar2 = new p021i.p();
                            int[] iArr = pVar.a;
                            int i31 = pVar.f4926b;
                            for (int i32 = 0; i32 < i31; i32++) {
                                pVar2.a(iArr[i32]);
                            }
                            ArrayList arrayList7 = new ArrayList();
                            if (list6.size() > 0) {
                                B.j.o(list6.get(0));
                                F1.j.b(vVar3);
                                throw null;
                            }
                            if (arrayList7.size() > 0) {
                                B.j.o(arrayList7.get(0));
                                pVar2.c(0);
                                throw null;
                            }
                        } else if (list6.size() > 0) {
                            B.j.o(list6.get(0));
                            pVar.c(0);
                            throw null;
                        }
                        g2.f7113s.d(i3, i29);
                        i30.d(i3, vVar2);
                    } else {
                        i3 = i2;
                    }
                } else {
                    i3 = i2;
                }
                accessibilityNodeInfo2.setScreenReaderFocusable(g2.s(mVar5));
                int iE = g2.f7090C.e(i3);
                if (iE != -1) {
                    k kVarW2 = M.w(c0618u.getAndroidViewsHandler$ui_release(), iE);
                    if (kVarW2 != null) {
                        accessibilityNodeInfo2.setTraversalBefore(kVarW2);
                        c0618u2 = c0618u;
                    } else {
                        c0618u2 = c0618u;
                        accessibilityNodeInfo2.setTraversalBefore(c0618u2, iE);
                    }
                    g2.c(i3, hVar2, g2.E, null);
                } else {
                    c0618u2 = c0618u;
                }
                int iE2 = g2.D.e(i3);
                if (iE2 != -1 && (kVarW = M.w(c0618u2.getAndroidViewsHandler$ui_release(), iE2)) != null) {
                    accessibilityNodeInfo2.setTraversalAfter(kVarW);
                    g2.c(i3, hVar2, g2.f7091F, null);
                }
                hVar3 = hVar2;
            }
        }
        if (g2.p && i3 == g2.f7109n) {
            g2.f7110o = hVar3;
        }
        return hVar3;
    }

    @Override // N.e
    public final h d() {
        return b(this.f7050i.f7109n);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:108:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:296:0x049f  */
    /* JADX WARN: Code duplicated, block: B:298:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:303:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:304:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:307:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:310:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:313:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:321:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:323:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:326:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:328:0x0503  */
    /* JADX WARN: Code duplicated, block: B:331:0x050a  */
    /* JADX WARN: Code duplicated, block: B:334:0x050f  */
    /* JADX WARN: Code duplicated, block: B:411:0x0648  */
    /* JADX WARN: Code duplicated, block: B:418:0x065e  */
    /* JADX WARN: Code duplicated, block: B:420:0x0662  */
    /* JADX WARN: Code duplicated, block: B:422:0x0677  */
    /* JADX WARN: Code duplicated, block: B:424:0x067b  */
    /* JADX WARN: Code duplicated, block: B:462:0x073d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:463:0x073f  */
    /* JADX WARN: Code duplicated, block: B:464:0x0741  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v14 */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x0161 -> B:83:0x0162). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:83:0x0162
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // N.e
    public final boolean f(int r17, int r18, android.os.Bundle r19) {
        /*
            Method dump skipped, instruction units count: 2022
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p055u0.A.f(int, int, android.os.Bundle):boolean");
    }
}
