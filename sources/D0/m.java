package D0;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    public int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f636c;

    public m(int i2, p070z0.e eVar) {
        this.a = i2;
        this.f636c = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public float a(int i2, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        int i3 = 1;
        B b2 = (B) this.f636c;
        if (z2) {
            int iC = w.c(b2.f619f, i2, z2);
            int lineStart = b2.f619f.getLineStart(iC);
            int iF = b2.f(iC);
            if (i2 == lineStart || i2 == iF) {
                z5 = true;
            } else {
                z5 = false;
            }
        } else {
            z5 = false;
        }
        int i4 = i2 * 4;
        if (!z4) {
            i3 = z5 ? 2 : 3;
        } else if (z5) {
            i3 = 0;
        }
        int i5 = i4 + i3;
        if (this.a == i5) {
            return this.f635b;
        }
        float fH = z4 ? b2.h(i2, z2) : b2.i(i2, z2);
        if (z3) {
            this.a = i5;
            this.f635b = fH;
        }
        return fH;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(float f2, p062w1.d dVar) {
        p070z0.h hVar;
        if (dVar instanceof p070z0.h) {
            hVar = (p070z0.h) dVar;
            int i2 = hVar.f7901n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hVar.f7901n = i2 - Integer.MIN_VALUE;
            } else {
                hVar = new p070z0.h(this, dVar);
            }
        } else {
            hVar = new p070z0.h(this, dVar);
        }
        Object objI = hVar.f7899l;
        p065x1.a aVar = p065x1.a.f7495h;
        int i3 = hVar.f7901n;
        if (i3 == 0) {
            S0.h.R(objI);
            Float f3 = new Float(f2);
            hVar.f7898k = this;
            hVar.f7901n = 1;
            objI = ((E1.e) this.f636c).i(f3, hVar);
            if (objI == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = hVar.f7898k;
            S0.h.R(objI);
        }
        this.f635b += ((Number) objI).floatValue();
        return p050s1.m.a;
    }

    public m(B b2) {
        this.f636c = b2;
        this.a = -1;
    }
}
