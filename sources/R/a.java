package R;

import C.C0012a;
import E1.g;
import F1.j;
import F1.x;
import G.E0;
import J.C0152w0;
import J.r;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a implements E1.e, E1.f, g, p050s1.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2592h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2593i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f2594j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C0152w0 f2595k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f2596l;

    public a(int i2, Object obj, boolean z2) {
        this.f2592h = i2;
        this.f2593i = z2;
        this.f2594j = obj;
    }

    public final Object a(Object obj, r rVar, int i2) {
        rVar.W(this.f2592h);
        d(rVar);
        int iA = rVar.g(this) ? f.a(2, 1) : f.a(1, 1);
        Object obj2 = this.f2594j;
        j.c(obj2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        x.d(3, obj2);
        Object objG = ((E1.f) obj2).g(obj, rVar, Integer.valueOf(iA | i2));
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new E0(i2, 3, this, obj);
        }
        return objG;
    }

    public final Object c(Object obj, Object obj2, r rVar, int i2) {
        rVar.W(this.f2592h);
        d(rVar);
        int iA = rVar.g(this) ? f.a(2, 2) : f.a(1, 2);
        Object obj3 = this.f2594j;
        j.c(obj3, "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        x.d(4, obj3);
        Object objF = ((g) obj3).f(obj, obj2, rVar, Integer.valueOf(iA | i2));
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0012a(this, obj, obj2, i2, 1);
        }
        return objF;
    }

    public final void d(r rVar) {
        C0152w0 c0152w0Y;
        if (!this.f2593i || (c0152w0Y = rVar.y()) == null) {
            return;
        }
        rVar.getClass();
        c0152w0Y.a |= 1;
        if (f.c(this.f2595k, c0152w0Y)) {
            this.f2595k = c0152w0Y;
            return;
        }
        ArrayList arrayList = this.f2596l;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.f2596l = arrayList2;
            arrayList2.add(c0152w0Y);
            return;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (f.c((C0152w0) arrayList.get(i2), c0152w0Y)) {
                arrayList.set(i2, c0152w0Y);
                return;
            }
        }
        arrayList.add(c0152w0Y);
    }

    @Override // E1.g
    public final /* bridge */ /* synthetic */ Object f(Object obj, Object obj2, Object obj3, Object obj4) {
        return c(obj, obj2, (r) obj3, ((Number) obj4).intValue());
    }

    @Override // E1.f
    public final /* bridge */ /* synthetic */ Object g(Object obj, Object obj2, Object obj3) {
        return a(obj, (r) obj2, ((Number) obj3).intValue());
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        r rVar = (r) obj;
        int iIntValue = ((Number) obj2).intValue();
        rVar.W(this.f2592h);
        d(rVar);
        int iA = iIntValue | (rVar.g(this) ? f.a(2, 0) : f.a(1, 0));
        Object obj3 = this.f2594j;
        j.c(obj3, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        x.d(2, obj3);
        Object objI = ((E1.e) obj3).i(rVar, Integer.valueOf(iA));
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            x.d(2, this);
            c0152w0T.f2029d = this;
        }
        return objI;
    }
}
