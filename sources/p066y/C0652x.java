package p066y;

import A0.i;
import C0.C0043g;
import C0.J;
import E1.c;
import F1.j;
import F1.k;
import H1.a;
import I0.C0100a;
import I0.F;
import I0.z;
import p050s1.m;

/* JADX INFO: renamed from: y.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0652x extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f7839i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f7840j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ T f7841k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ z f7842l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0652x(boolean z2, boolean z3, T t2, i iVar, z zVar) {
        super(1);
        this.f7839i = z2;
        this.f7840j = z3;
        this.f7841k = t2;
        this.f7842l = zVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        C0043g c0043g = (C0043g) obj;
        if (this.f7839i || !this.f7840j) {
            return Boolean.FALSE;
        }
        T t2 = this.f7841k;
        F f2 = t2.f7554e;
        C0647s c0647s = t2.f7568t;
        m mVar = null;
        if (f2 != null) {
            z zVarO = t2.f7553d.o(p053t1.m.a0(new I0.k(), new C0100a(c0043g, 1)));
            f2.a(null, zVarO);
            c0647s.k(zVarO);
            mVar = m.a;
        }
        if (mVar == null) {
            z zVar = this.f7842l;
            String str = zVar.a.a;
            int i2 = J.f524c;
            long j2 = zVar.f1717b;
            int i3 = (int) (j2 >> 32);
            int i4 = (int) (j2 & 4294967295L);
            j.e(str, "<this>");
            j.e(c0043g, "replacement");
            if (i4 < i3) {
                throw new IndexOutOfBoundsException("End index (" + i4 + ") is less than start index (" + i3 + ").");
            }
            StringBuilder sb = new StringBuilder();
            sb.append((CharSequence) str, 0, i3);
            sb.append((CharSequence) c0043g);
            sb.append((CharSequence) str, i4, str.length());
            String string = sb.toString();
            int length = c0043g.a.length() + i3;
            c0647s.k(new z(string, a.c(length, length), 4));
        }
        return Boolean.TRUE;
    }
}
