package V1;

import J.C0114d;
import J.C0132m;
import J.InterfaceC0119f0;
import J.Z;
import Y1.C0266v0;
import Y1.EnumC0268w0;
import Y1.Q;
import Y1.e1;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Locale;
import t1ramisu.app.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class s implements E1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3151h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MainActivity f3152i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ W1.r f3153j;

    public /* synthetic */ s(MainActivity mainActivity, W1.r rVar, int i2) {
        this.f3151h = i2;
        this.f3152i = mainActivity;
        this.f3153j = rVar;
    }

    public static final void a(InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, InterfaceC0119f0 interfaceC0119f2, InterfaceC0119f0 interfaceC0119f3, InterfaceC0119f0 interfaceC0119f4) {
        int iOrdinal = ((Q) interfaceC0119f0.getValue()).ordinal();
        if (iOrdinal == 1) {
            if (((L) interfaceC0119f1.getValue()) != null) {
                interfaceC0119f1.setValue(null);
                return;
            } else {
                if (((J) interfaceC0119f2.getValue()) != null) {
                    interfaceC0119f2.setValue(null);
                    return;
                }
                return;
            }
        }
        if (iOrdinal == 2) {
            interfaceC0119f0.setValue(Q.ROOT);
            return;
        }
        if (iOrdinal != 3) {
            return;
        }
        if (((C0266v0) interfaceC0119f3.getValue()) != null) {
            interfaceC0119f3.setValue(null);
        } else if (((EnumC0268w0) interfaceC0119f4.getValue()) != null) {
            interfaceC0119f4.setValue(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:132:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:135:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:139:0x040f  */
    /* JADX WARN: Code duplicated, block: B:142:0x0468  */
    /* JADX WARN: Code duplicated, block: B:145:0x0480  */
    /* JADX WARN: Code duplicated, block: B:148:0x0495  */
    /* JADX WARN: Code duplicated, block: B:150:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:153:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:156:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:160:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:164:0x0511  */
    /* JADX WARN: Code duplicated, block: B:167:0x0527  */
    /* JADX WARN: Code duplicated, block: B:171:? A[RETURN, SYNTHETIC] */
    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        InterfaceC0119f0 interfaceC0119f0;
        Q q2;
        boolean z2;
        String strReplace;
        String str;
        String str2;
        boolean zG;
        Object objK;
        Object objE;
        boolean zG2;
        Object objK2;
        InterfaceC0119f0 interfaceC0119f1;
        Context context;
        boolean z3;
        boolean zG3;
        Object objK3;
        boolean zI;
        Object objK4;
        boolean zG4;
        Object objK5;
        Object objE2;
        boolean zI2;
        Object objK6;
        Object objE3;
        String strName;
        String string;
        switch (this.f3151h) {
            case 0:
                J.r rVar = (J.r) obj;
                int iIntValue = ((Number) obj2).intValue() & 3;
                p050s1.m mVar = p050s1.m.a;
                if (iIntValue == 2 && rVar.A()) {
                    rVar.P();
                } else {
                    rVar.U(-633015363);
                    Object objK7 = rVar.K();
                    Z z4 = C0132m.a;
                    Z z5 = Z.f1892m;
                    MainActivity mainActivity = this.f3152i;
                    if (objK7 == z4) {
                        objK7 = C0114d.M(Boolean.valueOf(!((Boolean) mainActivity.f6923z.getValue()).booleanValue()), z5);
                        rVar.e0(objK7);
                    }
                    InterfaceC0119f0 interfaceC0119f2 = (InterfaceC0119f0) objK7;
                    rVar.r(false);
                    Object value = mainActivity.f6923z.getValue();
                    rVar.U(-633012196);
                    boolean zG5 = rVar.g(mainActivity);
                    Object objK8 = rVar.K();
                    if (zG5 || objK8 == z4) {
                        objK8 = new C0219k(mainActivity, interfaceC0119f2, null);
                        rVar.e0(objK8);
                    }
                    rVar.r(false);
                    C0114d.e((E1.e) objK8, rVar, value);
                    rVar.U(-633009091);
                    if (!((Boolean) interfaceC0119f2.getValue()).booleanValue()) {
                        rVar.r(false);
                        Context context2 = (Context) rVar.l(AndroidCompositionLocals_androidKt.f4208b);
                        Object[] objArr = new Object[0];
                        rVar.U(-633001525);
                        Object objK9 = rVar.K();
                        if (objK9 == z4) {
                            objK9 = new C0216h(0);
                            rVar.e0(objK9);
                        }
                        rVar.r(false);
                        Context context3 = context2;
                        InterfaceC0119f0 interfaceC0119f3 = (InterfaceC0119f0) p031l0.c.O(objArr, null, (E1.a) objK9, rVar, 3072, 6);
                        rVar.U(-632998101);
                        boolean zI3 = rVar.i(context3) | rVar.g(interfaceC0119f3);
                        W1.r rVar2 = this.f3153j;
                        boolean zI4 = zI3 | rVar.i(rVar2);
                        Object objK10 = rVar.K();
                        if (zI4 || objK10 == z4) {
                            objK10 = new o(interfaceC0119f3, rVar2, context3, null);
                            rVar.e0(objK10);
                        }
                        rVar.r(false);
                        C0114d.e((E1.e) objK10, rVar, mVar);
                        rVar.U(-632960240);
                        Object objK11 = rVar.K();
                        if (objK11 == z4) {
                            objK11 = C0114d.M(Boolean.FALSE, z5);
                            rVar.e0(objK11);
                        }
                        InterfaceC0119f0 interfaceC0119f4 = (InterfaceC0119f0) objK11;
                        Object objE4 = B.j.e(rVar, false, -632958032);
                        if (objE4 == z4) {
                            objE4 = C0114d.M(Boolean.FALSE, z5);
                            rVar.e0(objE4);
                        }
                        InterfaceC0119f0 interfaceC0119f5 = (InterfaceC0119f0) objE4;
                        Object objE5 = B.j.e(rVar, false, -632955863);
                        if (objE5 == z4) {
                            objE5 = C0114d.M(S1.b.M(context3), z5);
                            rVar.e0(objE5);
                        }
                        InterfaceC0119f0 interfaceC0119f6 = (InterfaceC0119f0) objE5;
                        Object objE6 = B.j.e(rVar, false, -632952724);
                        if (objE6 == z4) {
                            objE6 = C0114d.M(null, z5);
                            rVar.e0(objE6);
                        }
                        InterfaceC0119f0 interfaceC0119f7 = (InterfaceC0119f0) objE6;
                        Object objE7 = B.j.e(rVar, false, -632949689);
                        if (objE7 == z4) {
                            objE7 = C0114d.M(null, z5);
                            rVar.e0(objE7);
                        }
                        InterfaceC0119f0 interfaceC0119f8 = (InterfaceC0119f0) objE7;
                        Object objE8 = B.j.e(rVar, false, -632946674);
                        if (objE8 == z4) {
                            objE8 = C0114d.M(null, z5);
                            rVar.e0(objE8);
                        }
                        InterfaceC0119f0 interfaceC0119f9 = (InterfaceC0119f0) objE8;
                        Object objE9 = B.j.e(rVar, false, -632943409);
                        if (objE9 == z4) {
                            objE9 = C0114d.M(null, z5);
                            rVar.e0(objE9);
                        }
                        InterfaceC0119f0 interfaceC0119f10 = (InterfaceC0119f0) objE9;
                        rVar.r(false);
                        int iOrdinal = ((Q) interfaceC0119f3.getValue()).ordinal();
                        boolean z6 = iOrdinal == 1 ? ((J) interfaceC0119f7.getValue()) != null : !(iOrdinal != 2 && (iOrdinal != 3 || ((EnumC0268w0) interfaceC0119f9.getValue()) == null));
                        rVar.U(-632914308);
                        boolean zG6 = rVar.g(interfaceC0119f3);
                        Object objK12 = rVar.K();
                        if (zG6 || objK12 == z4) {
                            objK12 = new C0217i(interfaceC0119f3, interfaceC0119f8, interfaceC0119f7, interfaceC0119f10, interfaceC0119f9, 0);
                            rVar.e0(objK12);
                        }
                        rVar.r(false);
                        S1.a.a(z6, (E1.a) objK12, rVar, 0);
                        rVar.U(-632906515);
                        boolean zI5 = rVar.i(context3) | rVar.i(rVar2);
                        Object objK13 = rVar.K();
                        if (zI5 || objK13 == z4) {
                            objK13 = new q(interfaceC0119f6, rVar2, context3, null);
                            rVar.e0(objK13);
                        }
                        rVar.r(false);
                        C0114d.e((E1.e) objK13, rVar, mVar);
                        W1.o oVarR = rVar2.r();
                        rVar.U(-632860129);
                        boolean zI6 = rVar.i(rVar2) | rVar.i(context3);
                        Object objK14 = rVar.K();
                        if (zI6 || objK14 == z4) {
                            objK14 = new r(rVar2, context3, null);
                            rVar.e0(objK14);
                        }
                        rVar.r(false);
                        C0114d.e((E1.e) objK14, rVar, oVarR);
                        Q q4 = (Q) interfaceC0119f3.getValue();
                        int iOrdinal2 = ((Q) interfaceC0119f3.getValue()).ordinal();
                        if (iOrdinal2 == 1) {
                            interfaceC0119f0 = interfaceC0119f6;
                            q2 = q4;
                            context3 = context3;
                            z2 = z6;
                            L l2 = (L) interfaceC0119f8.getValue();
                            if (l2 == null || (strReplace = l2.f3097b) == null) {
                                J j2 = (J) interfaceC0119f7.getValue();
                                strReplace = j2 != null ? j2.f3091b : ((Q) interfaceC0119f3.getValue()).f3453h;
                            }
                        } else if (iOrdinal2 != 3) {
                            interfaceC0119f0 = interfaceC0119f6;
                            q2 = q4;
                            context3 = context3;
                            strReplace = ((Q) interfaceC0119f3.getValue()).f3453h;
                            z2 = z6;
                        } else {
                            C0266v0 c0266v0 = (C0266v0) interfaceC0119f10.getValue();
                            z2 = z6;
                            q2 = q4;
                            if (c0266v0 == null || (string = c0266v0.a) == null) {
                                interfaceC0119f0 = interfaceC0119f6;
                                context3 = context3;
                            } else {
                                interfaceC0119f0 = interfaceC0119f6;
                                if (string.length() > 0) {
                                    StringBuilder sb = new StringBuilder();
                                    String strValueOf = String.valueOf(string.charAt(0));
                                    F1.j.c(strValueOf, "null cannot be cast to non-null type java.lang.String");
                                    String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                                    F1.j.d(upperCase, "toUpperCase(...)");
                                    sb.append((Object) upperCase);
                                    String strSubstring = string.substring(1);
                                    F1.j.d(strSubstring, "substring(...)");
                                    sb.append(strSubstring);
                                    string = sb.toString();
                                }
                                if (string != null) {
                                    strReplace = string;
                                }
                            }
                            EnumC0268w0 enumC0268w0 = (EnumC0268w0) interfaceC0119f9.getValue();
                            if (enumC0268w0 == null || (strName = enumC0268w0.name()) == null) {
                                strReplace = ((Q) interfaceC0119f3.getValue()).f3453h;
                            } else {
                                Locale locale = Locale.ROOT;
                                String lowerCase = strName.toLowerCase(locale);
                                F1.j.d(lowerCase, "toLowerCase(...)");
                                strReplace = lowerCase.replace('_', ' ');
                                F1.j.d(strReplace, "replace(...)");
                                if (strReplace.length() > 0) {
                                    StringBuilder sb2 = new StringBuilder();
                                    String strValueOf2 = String.valueOf(strReplace.charAt(0));
                                    F1.j.c(strValueOf2, "null cannot be cast to non-null type java.lang.String");
                                    String upperCase2 = strValueOf2.toUpperCase(locale);
                                    F1.j.d(upperCase2, "toUpperCase(...)");
                                    sb2.append((Object) upperCase2);
                                    String strSubstring2 = strReplace.substring(1);
                                    F1.j.d(strSubstring2, "substring(...)");
                                    sb2.append(strSubstring2);
                                    strReplace = sb2.toString();
                                }
                            }
                        }
                        if (!rVar2.t()) {
                            if (rVar2.r() == W1.o.f3235i) {
                                str2 = "Rooting";
                            } else {
                                str = null;
                            }
                            rVar.U(-632826180);
                            zG = rVar.g(interfaceC0119f3);
                            objK = rVar.K();
                            if (zG || objK == z4) {
                                objK = new C0217i(interfaceC0119f3, interfaceC0119f8, interfaceC0119f7, interfaceC0119f10, interfaceC0119f9, 1);
                                rVar.e0(objK);
                            }
                            E1.a aVar = (E1.a) objK;
                            objE = B.j.e(rVar, false, -632824669);
                            if (objE == z4) {
                                objE = new C0213e(interfaceC0119f5, 3);
                                rVar.e0(objE);
                            }
                            E1.a aVar2 = (E1.a) objE;
                            rVar.r(false);
                            rVar.U(-632822949);
                            zG2 = rVar.g(interfaceC0119f3);
                            objK2 = rVar.K();
                            if (zG2 || objK2 == z4) {
                                objK2 = new C0214f(interfaceC0119f3, 1);
                                rVar.e0(objK2);
                            }
                            rVar.r(false);
                            String str3 = strReplace;
                            interfaceC0119f1 = interfaceC0119f0;
                            context = context3;
                            S0.h.a(q2, str3, str, z2, aVar, aVar2, (E1.c) objK2, R.f.b(458698019, new C0220l(this.f3153j, context3, interfaceC0119f3, interfaceC0119f0, interfaceC0119f7, interfaceC0119f8, interfaceC0119f9, interfaceC0119f10), rVar), rVar, 12779520);
                            rVar.U(-632772470);
                            if (((Boolean) interfaceC0119f5.getValue()).booleanValue()) {
                                H h2 = (H) interfaceC0119f1.getValue();
                                rVar.U(-632767766);
                                zI2 = rVar.i(context);
                                objK6 = rVar.K();
                                if (zI2 || objK6 == z4) {
                                    objK6 = new C0218j(context, interfaceC0119f1, 0);
                                    rVar.e0(objK6);
                                }
                                E1.c cVar = (E1.c) objK6;
                                z3 = false;
                                objE3 = B.j.e(rVar, false, -632765660);
                                if (objE3 == z4) {
                                    objE3 = new C0213e(interfaceC0119f5, 4);
                                    rVar.e0(objE3);
                                }
                                rVar.r(false);
                                S1.b.l(h2, cVar, (E1.a) objE3, rVar, 384);
                            } else {
                                z3 = false;
                            }
                            rVar.r(z3);
                            if (((Boolean) interfaceC0119f4.getValue()).booleanValue()) {
                                return mVar;
                            }
                            rVar.U(-632760037);
                            zG3 = rVar.g(interfaceC0119f3);
                            objK3 = rVar.K();
                            if (zG3 || objK3 == z4) {
                                objK3 = new C0214f(interfaceC0119f3, 0);
                                rVar.e0(objK3);
                            }
                            E1.c cVar2 = (E1.c) objK3;
                            rVar.r(false);
                            rVar.U(-632758267);
                            zI = rVar.i(context);
                            objK4 = rVar.K();
                            if (zI || objK4 == z4) {
                                objK4 = new C0215g(context, 0);
                                rVar.e0(objK4);
                            }
                            E1.a aVar3 = (E1.a) objK4;
                            rVar.r(false);
                            rVar.U(-632756154);
                            zG4 = rVar.g(interfaceC0119f3);
                            objK5 = rVar.K();
                            if (zG4 || objK5 == z4) {
                                objK5 = new C0213e(interfaceC0119f3, 1);
                                rVar.e0(objK5);
                            }
                            E1.a aVar4 = (E1.a) objK5;
                            objE2 = B.j.e(rVar, false, -632754169);
                            if (objE2 == z4) {
                                objE2 = new C0213e(interfaceC0119f4, 2);
                                rVar.e0(objE2);
                            }
                            rVar.r(false);
                            S1.b.w(cVar2, aVar3, aVar4, (E1.a) objE2, rVar, 3072);
                            return mVar;
                        }
                        str2 = "Rooted";
                        str = str2;
                        rVar.U(-632826180);
                        zG = rVar.g(interfaceC0119f3);
                        objK = rVar.K();
                        if (zG) {
                            objK = new C0217i(interfaceC0119f3, interfaceC0119f8, interfaceC0119f7, interfaceC0119f10, interfaceC0119f9, 1);
                            rVar.e0(objK);
                        } else {
                            objK = new C0217i(interfaceC0119f3, interfaceC0119f8, interfaceC0119f7, interfaceC0119f10, interfaceC0119f9, 1);
                            rVar.e0(objK);
                        }
                        E1.a aVar5 = (E1.a) objK;
                        objE = B.j.e(rVar, false, -632824669);
                        if (objE == z4) {
                            objE = new C0213e(interfaceC0119f5, 3);
                            rVar.e0(objE);
                        }
                        E1.a aVar6 = (E1.a) objE;
                        rVar.r(false);
                        rVar.U(-632822949);
                        zG2 = rVar.g(interfaceC0119f3);
                        objK2 = rVar.K();
                        if (zG2) {
                            objK2 = new C0214f(interfaceC0119f3, 1);
                            rVar.e0(objK2);
                        } else {
                            objK2 = new C0214f(interfaceC0119f3, 1);
                            rVar.e0(objK2);
                        }
                        rVar.r(false);
                        String str4 = strReplace;
                        interfaceC0119f1 = interfaceC0119f0;
                        context = context3;
                        S0.h.a(q2, str4, str, z2, aVar5, aVar6, (E1.c) objK2, R.f.b(458698019, new C0220l(this.f3153j, context3, interfaceC0119f3, interfaceC0119f0, interfaceC0119f7, interfaceC0119f8, interfaceC0119f9, interfaceC0119f10), rVar), rVar, 12779520);
                        rVar.U(-632772470);
                        if (((Boolean) interfaceC0119f5.getValue()).booleanValue()) {
                            H h3 = (H) interfaceC0119f1.getValue();
                            rVar.U(-632767766);
                            zI2 = rVar.i(context);
                            objK6 = rVar.K();
                            if (zI2) {
                                objK6 = new C0218j(context, interfaceC0119f1, 0);
                                rVar.e0(objK6);
                            } else {
                                objK6 = new C0218j(context, interfaceC0119f1, 0);
                                rVar.e0(objK6);
                            }
                            E1.c cVar3 = (E1.c) objK6;
                            z3 = false;
                            objE3 = B.j.e(rVar, false, -632765660);
                            if (objE3 == z4) {
                                objE3 = new C0213e(interfaceC0119f5, 4);
                                rVar.e0(objE3);
                            }
                            rVar.r(false);
                            S1.b.l(h3, cVar3, (E1.a) objE3, rVar, 384);
                        } else {
                            z3 = false;
                        }
                        rVar.r(z3);
                        if (((Boolean) interfaceC0119f4.getValue()).booleanValue()) {
                            return mVar;
                        }
                        rVar.U(-632760037);
                        zG3 = rVar.g(interfaceC0119f3);
                        objK3 = rVar.K();
                        if (zG3) {
                            objK3 = new C0214f(interfaceC0119f3, 0);
                            rVar.e0(objK3);
                        } else {
                            objK3 = new C0214f(interfaceC0119f3, 0);
                            rVar.e0(objK3);
                        }
                        E1.c cVar4 = (E1.c) objK3;
                        rVar.r(false);
                        rVar.U(-632758267);
                        zI = rVar.i(context);
                        objK4 = rVar.K();
                        if (zI) {
                            objK4 = new C0215g(context, 0);
                            rVar.e0(objK4);
                        } else {
                            objK4 = new C0215g(context, 0);
                            rVar.e0(objK4);
                        }
                        E1.a aVar7 = (E1.a) objK4;
                        rVar.r(false);
                        rVar.U(-632756154);
                        zG4 = rVar.g(interfaceC0119f3);
                        objK5 = rVar.K();
                        if (zG4) {
                            objK5 = new C0213e(interfaceC0119f3, 1);
                            rVar.e0(objK5);
                        } else {
                            objK5 = new C0213e(interfaceC0119f3, 1);
                            rVar.e0(objK5);
                        }
                        E1.a aVar8 = (E1.a) objK5;
                        objE2 = B.j.e(rVar, false, -632754169);
                        if (objE2 == z4) {
                            objE2 = new C0213e(interfaceC0119f4, 2);
                            rVar.e0(objE2);
                        }
                        rVar.r(false);
                        S1.b.w(cVar4, aVar7, aVar8, (E1.a) objE2, rVar, 3072);
                        return mVar;
                    }
                    rVar.U(-633007135);
                    Object objK15 = rVar.K();
                    if (objK15 == z4) {
                        objK15 = new C0213e(interfaceC0119f2, 0);
                        rVar.e0(objK15);
                    }
                    rVar.r(false);
                    S1.a.j((E1.a) objK15, rVar, 6);
                    rVar.r(false);
                }
                return mVar;
            default:
                J.r rVar3 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar3.A()) {
                    rVar3.P();
                } else {
                    e1.b(R.f.b(1230136449, new s(this.f3152i, this.f3153j, 0), rVar3), rVar3, 6);
                }
                return p050s1.m.a;
        }
    }
}
