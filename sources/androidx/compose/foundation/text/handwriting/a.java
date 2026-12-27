package androidx.compose.foundation.text.handwriting;

import V.l;
import V.o;
import androidx.compose.foundation.layout.c;
import p069z.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final float a = 40;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f4116b = 10;

    public static final o a(E1.a aVar, boolean z2) {
        l lVar = l.f3043b;
        return (z2 && d.a) ? c.h(new StylusHandwritingElementWithNegativePadding(aVar), f4116b, a) : lVar;
    }
}
