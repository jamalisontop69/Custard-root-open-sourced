package p052t0;

import H1.a;
import O0.c;
import S1.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class G {
    public static final c a = a.a();

    public static final f0 a(D d2) {
        f0 f0Var = d2.p;
        if (f0Var != null) {
            return f0Var;
        }
        b.Z("LayoutNode should be attached to an owner");
        throw null;
    }
}
