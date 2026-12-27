package Y1;

import J.C0114d;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: Y1.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0254p implements E1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3753h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f3754i;

    public /* synthetic */ C0254p(int i2, int i3) {
        this.f3753h = i3;
        this.f3754i = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) throws XmlPullParserException, IOException {
        int i2 = this.f3753h;
        J.r rVar = (J.r) obj;
        ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                S0.h.b(C0114d.W(this.f3754i | 1), rVar);
                break;
            case 1:
                M0.e(C0114d.W(this.f3754i | 1), rVar);
                break;
            default:
                A1.b(C0114d.W(this.f3754i | 1), rVar);
                break;
        }
        return p050s1.m.a;
    }
}
