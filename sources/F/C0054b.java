package F;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.LinkedHashMap;
import p006c0.AbstractC0301c;
import p006c0.InterfaceC0315q;
import p052t0.AbstractC0534f;

/* JADX INFO: renamed from: F.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0054b extends y implements s {
    public r E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public u f697F;

    @Override // V.n
    public final void B0() {
        r rVar = this.E;
        if (rVar != null) {
            z();
            A.z zVar = rVar.f740k;
            u uVar = (u) ((LinkedHashMap) zVar.f88i).get(this);
            if (uVar != null) {
                uVar.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) zVar.f88i;
                u uVar2 = (u) linkedHashMap.get(this);
                if (uVar2 != null) {
                }
                linkedHashMap.remove(this);
                rVar.f739j.add(uVar);
            }
        }
    }

    @Override // F.y
    public final void I0(p044q.l lVar, long j2, float f2) {
        r rVarA = this.E;
        if (rVarA == null) {
            rVarA = C.a(C.b((View) AbstractC0534f.i(this, AndroidCompositionLocals_androidKt.f4212f)));
            this.E = rVarA;
            F1.j.b(rVarA);
        }
        u uVarA = rVarA.a(this);
        uVarA.b(lVar, this.f760v, j2, H1.a.O(f2), this.f762x.a(), ((C0060h) this.f763y.b()).f710d, new A.y(this, 5));
        this.f697F = uVarA;
        AbstractC0534f.m(this);
    }

    @Override // F.y
    public final void J0(p010e0.d dVar) {
        InterfaceC0315q interfaceC0315qD = dVar.B().d();
        u uVar = this.f697F;
        if (uVar != null) {
            uVar.e(this.f757B, this.f762x.a(), ((C0060h) this.f763y.b()).f710d);
            uVar.draw(AbstractC0301c.a(interfaceC0315qD));
        }
    }

    @Override // F.y
    public final void L0(p044q.l lVar) {
        u uVar = this.f697F;
        if (uVar != null) {
            uVar.d();
        }
    }

    @Override // F.s
    public final void z() {
        this.f697F = null;
        AbstractC0534f.m(this);
    }
}
