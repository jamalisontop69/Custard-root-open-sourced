package p066y;

import A0.i;
import C0.C0043g;
import C0.J;
import E1.c;
import F1.j;
import F1.k;
import H1.a;
import I0.C0100a;
import I0.C0105f;
import I0.F;
import I0.l;
import I0.z;
import J.C0151w;
import J.C0152w0;
import androidx.compose.ui.focus.b;
import java.util.List;
import p000a0.h;
import p046r0.r;
import p050s1.m;
import p055u0.C0600k0;
import p055u0.I0;

/* JADX INFO: renamed from: y.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0647s extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7801i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ T f7802j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0647s(T t2, int i2) {
        super(1);
        this.f7801i = i2;
        this.f7802j = t2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        c cVar;
        m mVar;
        I0 i2;
        boolean z2 = false;
        m mVar2 = null;
        m mVar3 = m.a;
        T t2 = this.f7802j;
        switch (this.f7801i) {
            case 0:
                r rVar = (r) obj;
                r0 r0VarD = t2.d();
                if (r0VarD != null) {
                    r0VarD.f7800c = rVar;
                }
                return mVar3;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                t2.f7565q.setValue(bool);
                return mVar3;
            case 2:
                List list = (List) obj;
                if (t2.d() != null) {
                    r0 r0VarD2 = t2.d();
                    j.b(r0VarD2);
                    list.add(r0VarD2.a);
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 3:
                C0043g c0043g = (C0043g) obj;
                F f2 = t2.f7554e;
                C0647s c0647s = t2.f7568t;
                if (f2 != null) {
                    z zVarO = t2.f7553d.o(p053t1.m.a0(new C0105f(), new C0100a(c0043g, 1)));
                    f2.a(null, zVarO);
                    c0647s.k(zVarO);
                    mVar2 = mVar3;
                }
                if (mVar2 == null) {
                    String str = c0043g.a;
                    int length = str.length();
                    c0647s.k(new z(str, a.c(length, length), 4));
                }
                return Boolean.TRUE;
            case 4:
                int i3 = ((l) obj).a;
                P p = t2.f7566r;
                p.getClass();
                if (l.a(i3, 7)) {
                    cVar = p.a().a;
                } else if (l.a(i3, 2)) {
                    cVar = p.a().f7540b;
                } else if (l.a(i3, 6)) {
                    cVar = p.a().f7541c;
                } else if (l.a(i3, 5)) {
                    cVar = p.a().f7542d;
                } else if (l.a(i3, 3)) {
                    cVar = p.a().f7543e;
                } else if (l.a(i3, 4)) {
                    cVar = p.a().f7544f;
                } else {
                    if (!(l.a(i3, 1) ? true : l.a(i3, 0))) {
                        throw new IllegalStateException("invalid ImeAction".toString());
                    }
                    cVar = null;
                }
                if (cVar != null) {
                    cVar.k(p);
                    mVar = mVar3;
                } else {
                    mVar = null;
                }
                if (mVar == null) {
                    if (l.a(i3, 6)) {
                        h hVar = p.f7538c;
                        if (hVar == null) {
                            j.h("focusManager");
                            throw null;
                        }
                        ((b) hVar).d(1);
                    } else if (l.a(i3, 5)) {
                        h hVar2 = p.f7538c;
                        if (hVar2 == null) {
                            j.h("focusManager");
                            throw null;
                        }
                        ((b) hVar2).d(2);
                    } else if (l.a(i3, 7) && (i2 = p.a) != null) {
                        ((C0600k0) i2).a();
                    }
                }
                return mVar3;
            default:
                z zVar = (z) obj;
                String str2 = zVar.a.a;
                C0043g c0043g2 = t2.f7559j;
                if (!j.a(str2, c0043g2 != null ? c0043g2.a : null)) {
                    t2.f7560k.setValue(H.f7523h);
                }
                long j2 = J.f523b;
                t2.g(j2);
                t2.f(j2);
                t2.f7567s.k(zVar);
                C0152w0 c0152w0 = t2.f7551b;
                C0151w c0151w = c0152w0.f2027b;
                if (c0151w != null) {
                    c0151w.q(c0152w0, null);
                }
                return mVar3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0647s(T t2, i iVar) {
        super(1);
        this.f7801i = 3;
        this.f7802j = t2;
    }
}
