package androidx.compose.foundation;

import A0.r;
import A0.t;
import F1.j;
import V.n;
import android.view.View;
import p033m.Y;
import p033m.Z;
import p033m.e0;
import p052t0.AbstractC0534f;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
public final class MagnifierElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E1.c f4006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E1.c f4007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final E1.c f4008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4010f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f4011g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f4012h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f4013i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f4014j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e0 f4015k;

    public MagnifierElement(r rVar, E1.c cVar, E1.c cVar2, float f2, boolean z2, long j2, float f3, float f4, boolean z3, e0 e0Var) {
        this.f4006b = rVar;
        this.f4007c = cVar;
        this.f4008d = cVar2;
        this.f4009e = f2;
        this.f4010f = z2;
        this.f4011g = j2;
        this.f4012h = f3;
        this.f4013i = f4;
        this.f4014j = z3;
        this.f4015k = e0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MagnifierElement)) {
            return false;
        }
        MagnifierElement magnifierElement = (MagnifierElement) obj;
        return this.f4006b == magnifierElement.f4006b && this.f4007c == magnifierElement.f4007c && this.f4009e == magnifierElement.f4009e && this.f4010f == magnifierElement.f4010f && this.f4011g == magnifierElement.f4011g && O0.e.a(this.f4012h, magnifierElement.f4012h) && O0.e.a(this.f4013i, magnifierElement.f4013i) && this.f4014j == magnifierElement.f4014j && this.f4008d == magnifierElement.f4008d && j.a(this.f4015k, magnifierElement.f4015k);
    }

    public final int hashCode() {
        int iHashCode = this.f4006b.hashCode() * 31;
        E1.c cVar = this.f4007c;
        int iD = B.j.d(B.j.a(this.f4013i, B.j.a(this.f4012h, B.j.b(B.j.d(B.j.a(this.f4009e, (iHashCode + (cVar != null ? cVar.hashCode() : 0)) * 31, 31), 31, this.f4010f), 31, this.f4011g), 31), 31), 31, this.f4014j);
        E1.c cVar2 = this.f4008d;
        return this.f4015k.hashCode() + ((iD + (cVar2 != null ? cVar2.hashCode() : 0)) * 31);
    }

    @Override // p052t0.Q
    public final n j() {
        return new Y((r) this.f4006b, this.f4007c, this.f4008d, this.f4009e, this.f4010f, this.f4011g, this.f4012h, this.f4013i, this.f4014j, this.f4015k);
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        Y y2 = (Y) nVar;
        float f2 = y2.f5442x;
        long j2 = y2.f5444z;
        float f3 = y2.f5429A;
        boolean z2 = y2.f5443y;
        float f4 = y2.f5430B;
        boolean z3 = y2.f5431C;
        e0 e0Var = y2.D;
        View view = y2.E;
        O0.b bVar = y2.f5432F;
        y2.f5439u = this.f4006b;
        y2.f5440v = this.f4007c;
        float f5 = this.f4009e;
        y2.f5442x = f5;
        boolean z4 = this.f4010f;
        y2.f5443y = z4;
        long j3 = this.f4011g;
        y2.f5444z = j3;
        float f6 = this.f4012h;
        y2.f5429A = f6;
        float f7 = this.f4013i;
        y2.f5430B = f7;
        boolean z5 = this.f4014j;
        y2.f5431C = z5;
        y2.f5441w = this.f4008d;
        e0 e0Var2 = this.f4015k;
        y2.D = e0Var2;
        View viewV = AbstractC0534f.v(y2);
        O0.b bVar2 = AbstractC0534f.t(y2).f6667y;
        if (y2.f5433G != null) {
            t tVar = Z.a;
            if (((!Float.isNaN(f5) || !Float.isNaN(f2)) && f5 != f2 && !e0Var2.h()) || j3 != j2 || !O0.e.a(f6, f3) || !O0.e.a(f7, f4) || z4 != z2 || z5 != z3 || !j.a(e0Var2, e0Var) || !viewV.equals(view) || !j.a(bVar2, bVar)) {
                y2.J0();
            }
        }
        y2.K0();
    }
}
