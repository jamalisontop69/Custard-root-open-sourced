package p000a0;

import E1.c;
import L.d;
import V.n;
import p052t0.AbstractC0534f;
import p052t0.AbstractC0541m;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f3963b = new p();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f3964c = new p();
    public final d a = new d(new q[16]);

    public final boolean a(c cVar) {
        if (this == f3963b) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n".toString());
        }
        if (this == f3964c) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n".toString());
        }
        d dVar = this.a;
        if (!dVar.l()) {
            throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n".toString());
        }
        int i2 = dVar.f2163j;
        if (i2 <= 0) {
            return false;
        }
        Object[] objArr = dVar.f2161h;
        int i3 = 0;
        boolean z2 = false;
        do {
            n nVar = ((n) ((q) objArr[i3])).f3044h;
            if (!nVar.f3055t) {
                throw new IllegalStateException("visitChildren called on an unattached node".toString());
            }
            d dVar2 = new d(new n[16]);
            n nVar2 = nVar.f3049m;
            if (nVar2 == null) {
                AbstractC0534f.b(dVar2, nVar);
            } else {
                dVar2.b(nVar2);
            }
            while (dVar2.l()) {
                n nVarF = (n) dVar2.n(dVar2.f2163j - 1);
                if ((nVarF.f3047k & 1024) == 0) {
                    AbstractC0534f.b(dVar2, nVarF);
                } else {
                    while (nVarF != null) {
                        if ((nVarF.f3046j & 1024) != 0) {
                            d dVar3 = null;
                            while (nVarF != null) {
                                if (nVarF instanceof t) {
                                    t tVar = (t) nVarF;
                                    if (tVar.I0().a ? ((Boolean) cVar.k(tVar)).booleanValue() : d.i(tVar, 7, cVar)) {
                                        z2 = true;
                                        break;
                                    }
                                } else if (((nVarF.f3046j & 1024) != 0) && (nVarF instanceof AbstractC0541m)) {
                                    int i4 = 0;
                                    for (n nVar3 = ((AbstractC0541m) nVarF).f6854v; nVar3 != null; nVar3 = nVar3.f3049m) {
                                        if ((nVar3.f3046j & 1024) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                nVarF = nVar3;
                                            } else {
                                                if (dVar3 == null) {
                                                    dVar3 = new d(new n[16]);
                                                }
                                                if (nVarF != null) {
                                                    dVar3.b(nVarF);
                                                    nVarF = null;
                                                }
                                                dVar3.b(nVar3);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                nVarF = AbstractC0534f.f(dVar3);
                            }
                            break;
                        }
                        nVarF = nVarF.f3049m;
                    }
                }
            }
            i3++;
        } while (i3 < i2);
        return z2;
    }
}
