package androidx.compose.foundation.layout;

import C0.C0037a;
import F1.j;
import V.f;
import V.g;
import V.o;
import p045r.C0487j;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final FillElement a = new FillElement(1.0f, 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final FillElement f4068b = new FillElement(1.0f, 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FillElement f4069c = new FillElement(1.0f, 3);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final WrapContentElement f4070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final WrapContentElement f4071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final WrapContentElement f4072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final WrapContentElement f4073g;

    static {
        f fVar = V.b.f3030r;
        f4070d = new WrapContentElement(1, false, new C0487j(fVar), fVar);
        f fVar2 = V.b.f3029q;
        f4071e = new WrapContentElement(1, false, new C0487j(fVar2), fVar2);
        g gVar = V.b.f3025l;
        f4072f = new WrapContentElement(3, false, new C0037a(gVar, 9), gVar);
        g gVar2 = V.b.f3021h;
        f4073g = new WrapContentElement(3, false, new C0037a(gVar2, 9), gVar2);
    }

    public static final o a(o oVar, float f2, float f3) {
        return oVar.g(new UnspecifiedConstraintsElement(f2, f3));
    }

    public static final o b(o oVar, float f2) {
        return oVar.g(new SizeElement(0.0f, f2, 0.0f, f2, 5));
    }

    public static final o c(o oVar, float f2, float f3) {
        return oVar.g(new SizeElement(0.0f, f2, 0.0f, f3, 5));
    }

    public static /* synthetic */ o d(o oVar, float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = Float.NaN;
        }
        if ((i2 & 2) != 0) {
            f3 = Float.NaN;
        }
        return c(oVar, f2, f3);
    }

    public static final o e(o oVar, float f2, float f3) {
        return oVar.g(new SizeElement(f2, f3, f2, f3, false));
    }

    public static o f(o oVar, float f2, float f3, float f4, float f5, int i2) {
        return oVar.g(new SizeElement(f2, (i2 & 2) != 0 ? Float.NaN : f3, (i2 & 4) != 0 ? Float.NaN : f4, (i2 & 8) != 0 ? Float.NaN : f5, false));
    }

    public static final o g(o oVar, float f2) {
        return oVar.g(new SizeElement(f2, f2, f2, f2, true));
    }

    public static final o h(o oVar, float f2, float f3) {
        return oVar.g(new SizeElement(f2, f3, f2, f3, true));
    }

    public static final o i(o oVar, float f2, float f3, float f4, float f5) {
        return oVar.g(new SizeElement(f2, f3, f4, f5, true));
    }

    public static final o j(float f2) {
        return new SizeElement(f2, 0.0f, f2, 0.0f, 10);
    }

    public static o k(float f2) {
        return new SizeElement(Float.NaN, 0.0f, f2, 0.0f, 10);
    }

    public static o l(o oVar) {
        WrapContentElement wrapContentElement;
        f fVar = V.b.f3030r;
        if (j.a(fVar, fVar)) {
            wrapContentElement = f4070d;
        } else {
            wrapContentElement = j.a(fVar, V.b.f3029q) ? f4071e : new WrapContentElement(1, false, new C0487j(fVar), fVar);
        }
        return oVar.g(wrapContentElement);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static o m(o oVar) {
        WrapContentElement wrapContentElement;
        g gVar = V.b.f3025l;
        if (gVar.equals(gVar)) {
            wrapContentElement = f4072f;
        } else {
            wrapContentElement = gVar.equals(V.b.f3021h) ? f4073g : new WrapContentElement(3, false, new C0037a(gVar, 9), gVar);
        }
        return oVar.g(wrapContentElement);
    }
}
