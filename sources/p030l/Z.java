package p030l;

import E1.c;
import F1.k;
import F1.u;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class Z extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ u f5155i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f5156j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0381i f5157k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ AbstractC0390s f5158l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0386n f5159m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f5160n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ c f5161o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(u uVar, Object obj, InterfaceC0381i interfaceC0381i, AbstractC0390s abstractC0390s, C0386n c0386n, float f2, c cVar) {
        super(1);
        this.f5155i = uVar;
        this.f5156j = obj;
        this.f5157k = interfaceC0381i;
        this.f5158l = abstractC0390s;
        this.f5159m = c0386n;
        this.f5160n = f2;
        this.f5161o = cVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        InterfaceC0381i interfaceC0381i = this.f5157k;
        o0 o0VarG = interfaceC0381i.g();
        Object objB = interfaceC0381i.b();
        Y y2 = new Y(0, this.f5159m);
        C0384l c0384l = new C0384l(this.f5156j, o0VarG, this.f5158l, jLongValue, objB, jLongValue, y2);
        AbstractC0377e.i(c0384l, jLongValue, this.f5160n, this.f5157k, this.f5159m, this.f5161o);
        this.f5155i.f805h = c0384l;
        return m.a;
    }
}
