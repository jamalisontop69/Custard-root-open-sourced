package p055u0;

import A0.a;
import A0.i;
import A0.m;
import A0.t;
import android.R;
import p009d1.c;
import p009d1.h;

/* JADX INFO: renamed from: u0.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0628z {
    public static final void a(h hVar, m mVar) {
        if (M.j(mVar)) {
            t tVar = A0.h.a;
            t tVar2 = A0.h.f121w;
            i iVar = mVar.f133d;
            a aVar = (a) H1.a.y(iVar, tVar2);
            if (aVar != null) {
                hVar.a(new c(aVar.a, R.id.accessibilityActionPageUp));
            }
            a aVar2 = (a) H1.a.y(iVar, A0.h.f123y);
            if (aVar2 != null) {
                hVar.a(new c(aVar2.a, R.id.accessibilityActionPageDown));
            }
            a aVar3 = (a) H1.a.y(iVar, A0.h.f122x);
            if (aVar3 != null) {
                hVar.a(new c(aVar3.a, R.id.accessibilityActionPageLeft));
            }
            a aVar4 = (a) H1.a.y(iVar, A0.h.f124z);
            if (aVar4 != null) {
                hVar.a(new c(aVar4.a, R.id.accessibilityActionPageRight));
            }
        }
    }
}
