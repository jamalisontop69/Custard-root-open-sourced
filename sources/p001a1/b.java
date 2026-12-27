package p001a1;

import A.F;
import I1.c;
import K1.j;
import android.graphics.Typeface;
import android.util.Base64;
import java.util.Iterator;
import java.util.List;
import p020h1.t;
import p020h1.u;
import p023i1.a;
import p027k.AbstractC0356b;
import p027k.K;
import p027k.L;
import p030l.AbstractC0390s;
import p030l.D;
import p030l.InterfaceC0391t;
import p030l.s0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements s0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3975h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f3976i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f3977j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f3978k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f3979l;

    public b(String str, String str2, String str3, List list) {
        this.f3975h = 0;
        str.getClass();
        this.f3976i = str;
        str2.getClass();
        this.f3977j = str2;
        this.f3978k = str3;
        list.getClass();
        this.f3979l = list;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("-");
        sb.append(str2);
        sb.append("-");
        sb.append(str3);
    }

    @Override // p030l.q0
    public long b(AbstractC0390s abstractC0390s, AbstractC0390s abstractC0390s2, AbstractC0390s abstractC0390s3) {
        Iterator it = j.T(0, abstractC0390s.b()).iterator();
        long jMax = 0;
        while (((c) it).f1725j) {
            int iA = ((c) it).a();
            jMax = Math.max(jMax, ((InterfaceC0391t) this.f3976i).get(iA).e(abstractC0390s.a(iA), abstractC0390s2.a(iA), abstractC0390s3.a(iA)));
        }
        return jMax;
    }

    public AbstractC0390s c(long j2, AbstractC0390s abstractC0390s, AbstractC0390s abstractC0390s2) {
        if (((AbstractC0390s) this.f3978k) == null) {
            this.f3978k = abstractC0390s.c();
        }
        AbstractC0390s abstractC0390s3 = (AbstractC0390s) this.f3978k;
        if (abstractC0390s3 == null) {
            F1.j.h("velocityVector");
            throw null;
        }
        int iB = abstractC0390s3.b();
        for (int i2 = 0; i2 < iB; i2++) {
            AbstractC0390s abstractC0390s4 = (AbstractC0390s) this.f3978k;
            if (abstractC0390s4 == null) {
                F1.j.h("velocityVector");
                throw null;
            }
            abstractC0390s.getClass();
            long j3 = j2 / 1000000;
            K kA = ((L) ((F) this.f3976i).f23i).a(abstractC0390s2.a(i2));
            long j4 = kA.f5020c;
            abstractC0390s4.e((((Math.signum(kA.a) * AbstractC0356b.a(j4 > 0 ? j3 / j4 : 1.0f).f5027b) * kA.f5019b) / j4) * 1000.0f, i2);
        }
        AbstractC0390s abstractC0390s5 = (AbstractC0390s) this.f3978k;
        if (abstractC0390s5 != null) {
            return abstractC0390s5;
        }
        F1.j.h("velocityVector");
        throw null;
    }

    @Override // p030l.q0
    public AbstractC0390s d(AbstractC0390s abstractC0390s, AbstractC0390s abstractC0390s2, AbstractC0390s abstractC0390s3) {
        if (((AbstractC0390s) this.f3979l) == null) {
            this.f3979l = abstractC0390s3.c();
        }
        AbstractC0390s abstractC0390s4 = (AbstractC0390s) this.f3979l;
        if (abstractC0390s4 == null) {
            F1.j.h("endVelocityVector");
            throw null;
        }
        int iB = abstractC0390s4.b();
        for (int i2 = 0; i2 < iB; i2++) {
            AbstractC0390s abstractC0390s5 = (AbstractC0390s) this.f3979l;
            if (abstractC0390s5 == null) {
                F1.j.h("endVelocityVector");
                throw null;
            }
            abstractC0390s5.e(((InterfaceC0391t) this.f3976i).get(i2).d(abstractC0390s.a(i2), abstractC0390s2.a(i2), abstractC0390s3.a(i2)), i2);
        }
        AbstractC0390s abstractC0390s6 = (AbstractC0390s) this.f3979l;
        if (abstractC0390s6 != null) {
            return abstractC0390s6;
        }
        F1.j.h("endVelocityVector");
        throw null;
    }

    @Override // p030l.q0
    public AbstractC0390s h(long j2, AbstractC0390s abstractC0390s, AbstractC0390s abstractC0390s2, AbstractC0390s abstractC0390s3) {
        if (((AbstractC0390s) this.f3977j) == null) {
            this.f3977j = abstractC0390s.c();
        }
        AbstractC0390s abstractC0390s4 = (AbstractC0390s) this.f3977j;
        if (abstractC0390s4 == null) {
            F1.j.h("valueVector");
            throw null;
        }
        int iB = abstractC0390s4.b();
        for (int i2 = 0; i2 < iB; i2++) {
            AbstractC0390s abstractC0390s5 = (AbstractC0390s) this.f3977j;
            if (abstractC0390s5 == null) {
                F1.j.h("valueVector");
                throw null;
            }
            abstractC0390s5.e(((InterfaceC0391t) this.f3976i).get(i2).b(j2, abstractC0390s.a(i2), abstractC0390s2.a(i2), abstractC0390s3.a(i2)), i2);
        }
        AbstractC0390s abstractC0390s6 = (AbstractC0390s) this.f3977j;
        if (abstractC0390s6 != null) {
            return abstractC0390s6;
        }
        F1.j.h("valueVector");
        throw null;
    }

    @Override // p030l.q0
    public AbstractC0390s i(long j2, AbstractC0390s abstractC0390s, AbstractC0390s abstractC0390s2, AbstractC0390s abstractC0390s3) {
        if (((AbstractC0390s) this.f3978k) == null) {
            this.f3978k = abstractC0390s3.c();
        }
        AbstractC0390s abstractC0390s4 = (AbstractC0390s) this.f3978k;
        if (abstractC0390s4 == null) {
            F1.j.h("velocityVector");
            throw null;
        }
        int iB = abstractC0390s4.b();
        for (int i2 = 0; i2 < iB; i2++) {
            AbstractC0390s abstractC0390s5 = (AbstractC0390s) this.f3978k;
            if (abstractC0390s5 == null) {
                F1.j.h("velocityVector");
                throw null;
            }
            abstractC0390s5.e(((InterfaceC0391t) this.f3976i).get(i2).c(j2, abstractC0390s.a(i2), abstractC0390s2.a(i2), abstractC0390s3.a(i2)), i2);
        }
        AbstractC0390s abstractC0390s6 = (AbstractC0390s) this.f3978k;
        if (abstractC0390s6 != null) {
            return abstractC0390s6;
        }
        F1.j.h("velocityVector");
        throw null;
    }

    public String toString() {
        switch (this.f3975h) {
            case 0:
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.f3976i) + ", mProviderPackage: " + ((String) this.f3977j) + ", mQuery: " + ((String) this.f3978k) + ", mCertificates:");
                int i2 = 0;
                while (true) {
                    List list = (List) this.f3979l;
                    if (i2 >= list.size()) {
                        sb.append("}mCertificatesArray: 0");
                        return sb.toString();
                    }
                    sb.append(" [");
                    List list2 = (List) list.get(i2);
                    for (int i3 = 0; i3 < list2.size(); i3++) {
                        sb.append(" \"");
                        sb.append(Base64.encodeToString((byte[]) list2.get(i3), 0));
                        sb.append("\"");
                    }
                    sb.append(" ]");
                    i2++;
                }
                break;
            default:
                return super.toString();
        }
    }

    public b(Typeface typeface, p023i1.b bVar) {
        int i2;
        int i3;
        this.f3975h = 1;
        this.f3979l = typeface;
        this.f3976i = bVar;
        this.f3978k = new t(1024);
        int iA = bVar.a(6);
        if (iA != 0) {
            int i4 = iA + bVar.a;
            i2 = bVar.f4982b.getInt(bVar.f4982b.getInt(i4) + i4);
        } else {
            i2 = 0;
        }
        this.f3977j = new char[i2 * 2];
        int iA2 = bVar.a(6);
        if (iA2 != 0) {
            int i5 = iA2 + bVar.a;
            i3 = bVar.f4982b.getInt(bVar.f4982b.getInt(i5) + i5);
        } else {
            i3 = 0;
        }
        for (int i6 = 0; i6 < i3; i6++) {
            u uVar = new u(this, i6);
            a aVarC = uVar.c();
            int iA3 = aVarC.a(4);
            Character.toChars(iA3 != 0 ? aVarC.f4982b.getInt(iA3 + aVarC.a) : 0, (char[]) this.f3977j, i6 * 2);
            if (uVar.b() > 0) {
                ((t) this.f3978k).a(uVar, 0, uVar.b() - 1);
            } else {
                throw new IllegalArgumentException("invalid metadata codepoint length");
            }
        }
    }

    public b(F f2) {
        this.f3975h = 3;
        this.f3976i = f2;
        f2.getClass();
    }

    public b(InterfaceC0391t interfaceC0391t) {
        this.f3975h = 2;
        this.f3976i = interfaceC0391t;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(D d2) {
        this((InterfaceC0391t) new F(d2, 22));
        this.f3975h = 2;
    }
}
