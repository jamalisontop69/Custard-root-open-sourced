package androidx.compose.ui.focus;

import E1.c;
import V.o;
import p000a0.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final o a(o oVar, p pVar) {
        return oVar.g(new FocusRequesterElement(pVar));
    }

    public static final o b(o oVar, c cVar) {
        return oVar.g(new FocusChangedElement(cVar));
    }
}
