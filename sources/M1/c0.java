package M1;

import I0.C0100a;
import J.C0150v0;
import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import p052t0.AbstractC0534f;
import p055u0.C0618u;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c0 extends F1.h implements E1.c {
    public final /* synthetic */ int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(int i2, Object obj, Class cls, String str, String str2, int i3, int i4) {
        super(i2, i3, cls, obj, str, str2);
        this.p = i4;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0075  */
    @Override // E1.c
    public final Object k(Object obj) {
        C0100a c0100a;
        int iN;
        Integer numValueOf;
        switch (this.p) {
            case 0:
                ((V) this.f790i).e((Throwable) obj);
                return p050s1.m.a;
            case 1:
                int i2 = ((p000a0.b) obj).a;
                R0.p pVar = (R0.p) this.f790i;
                pVar.getClass();
                View viewC = R0.l.c(pVar);
                if (viewC.isFocused() || viewC.hasFocus()) {
                    return p000a0.p.f3963b;
                }
                return p000a0.d.E(viewC, p000a0.d.J(i2), R0.l.b(((C0618u) AbstractC0534f.u(pVar)).getFocusOwner(), (View) AbstractC0534f.u(pVar), viewC)) ? p000a0.p.f3963b : p000a0.p.f3964c;
            case 2:
                int i3 = ((p000a0.b) obj).a;
                R0.p pVar2 = (R0.p) this.f790i;
                pVar2.getClass();
                View viewC2 = R0.l.c(pVar2);
                if (!viewC2.hasFocus()) {
                    return p000a0.p.f3963b;
                }
                p000a0.h focusOwner = ((C0618u) AbstractC0534f.u(pVar2)).getFocusOwner();
                View view = (View) AbstractC0534f.u(pVar2);
                if (!(viewC2 instanceof ViewGroup)) {
                    if (view.requestFocus()) {
                        return p000a0.p.f3963b;
                    }
                    throw new IllegalStateException("host view did not take focus".toString());
                }
                Rect rectB = R0.l.b(focusOwner, view, viewC2);
                Integer numJ = p000a0.d.J(i3);
                int iIntValue = numJ != null ? numJ.intValue() : 130;
                FocusFinder focusFinder = FocusFinder.getInstance();
                View view2 = pVar2.f2677u;
                View viewFindNextFocus = view2 != null ? focusFinder.findNextFocus((ViewGroup) view, view2, iIntValue) : focusFinder.findNextFocusFromRect((ViewGroup) view, rectB, iIntValue);
                if (viewFindNextFocus != null && R0.l.a(viewC2, viewFindNextFocus)) {
                    viewFindNextFocus.requestFocus(iIntValue, rectB);
                    return p000a0.p.f3964c;
                }
                if (view.requestFocus()) {
                    return p000a0.p.f3963b;
                }
                throw new IllegalStateException("host view did not take focus".toString());
            case 3:
                E1.a aVar = (E1.a) obj;
                L.d dVar = ((C0618u) this.f790i).f7407x0;
                if (!dVar.h(aVar)) {
                    dVar.b(aVar);
                }
                return p050s1.m.a;
            case 4:
                int i4 = ((p000a0.b) obj).a;
                C0618u c0618u = (C0618u) this.f790i;
                c0618u.getClass();
                boolean zE = false;
                if (!p000a0.b.a(i4, 7) && !p000a0.b.a(i4, 8)) {
                    Integer numJ2 = p000a0.d.J(i4);
                    if (numJ2 == null) {
                        throw new IllegalStateException("Invalid focus direction".toString());
                    }
                    int iIntValue2 = numJ2.intValue();
                    p003b0.d dVarX = c0618u.x();
                    Rect rectZ = dVarX != null ? p006c0.I.z(dVarX) : null;
                    FocusFinder focusFinder2 = FocusFinder.getInstance();
                    View viewFindNextFocus2 = rectZ == null ? focusFinder2.findNextFocus(c0618u, c0618u.findFocus(), iIntValue2) : focusFinder2.findNextFocusFromRect(c0618u, rectZ, iIntValue2);
                    if (viewFindNextFocus2 != null) {
                        zE = p000a0.d.E(viewFindNextFocus2, Integer.valueOf(iIntValue2), rectZ);
                    }
                }
                return Boolean.valueOf(zE);
            default:
                KeyEvent keyEvent = ((p031l0.b) obj).a;
                p066y.f0 f0Var = (p066y.f0) this.f790i;
                f0Var.getClass();
                boolean z2 = true;
                if (keyEvent.getAction() != 0 || Character.isISOControl(keyEvent.getUnicodeChar())) {
                    c0100a = null;
                } else {
                    p066y.E e2 = f0Var.f7668i;
                    e2.getClass();
                    int unicodeChar = keyEvent.getUnicodeChar();
                    if ((Integer.MIN_VALUE & unicodeChar) != 0) {
                        e2.a = Integer.valueOf(unicodeChar & Integer.MAX_VALUE);
                        numValueOf = null;
                    } else {
                        Integer num = e2.a;
                        if (num != null) {
                            e2.a = null;
                            int deadChar = KeyCharacterMap.getDeadChar(num.intValue(), unicodeChar);
                            numValueOf = Integer.valueOf(deadChar);
                            if (deadChar == 0) {
                                numValueOf = null;
                            }
                            if (numValueOf == null) {
                                numValueOf = Integer.valueOf(unicodeChar);
                            }
                        } else {
                            numValueOf = Integer.valueOf(unicodeChar);
                        }
                    }
                    if (numValueOf != null) {
                        c0100a = new C0100a(new StringBuilder().appendCodePoint(numValueOf.intValue()).toString(), 1);
                    } else {
                        c0100a = null;
                    }
                }
                C.g0 g0Var = f0Var.f7665f;
                boolean z3 = f0Var.f7663d;
                boolean z4 = false;
                if (c0100a != null) {
                    if (z3) {
                        f0Var.a(S1.a.F(c0100a));
                        g0Var.a = null;
                    } else {
                        z2 = false;
                    }
                    z4 = z2;
                } else if (S1.a.w(p031l0.c.G(keyEvent), 2) && (iN = f0Var.f7669j.n(keyEvent)) != 0) {
                    boolean z5 = true;
                    switch (iN) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                            z5 = false;
                            break;
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                            break;
                        default:
                            throw null;
                    }
                    if (!z5 || z3) {
                        F1.q qVar = new F1.q();
                        qVar.f801h = true;
                        C0150v0 c0150v0 = new C0150v0(iN, f0Var, qVar);
                        p066y.r0 r0VarD = f0Var.a.d();
                        I0.z zVar = f0Var.f7662c;
                        C.U u2 = new C.U(zVar, f0Var.f7666g, r0VarD, g0Var);
                        c0150v0.k(u2);
                        if (!C0.J.a(u2.f317f, zVar.f1717b) || !F1.j.a(u2.f318g, zVar.a)) {
                            f0Var.f7670k.k(I0.z.a(zVar, u2.f318g, u2.f317f, 4));
                        }
                        p066y.s0 s0Var = f0Var.f7667h;
                        if (s0Var != null) {
                            s0Var.f7807f = true;
                        }
                        z4 = qVar.f801h;
                    }
                }
                return Boolean.valueOf(z4);
        }
    }
}
