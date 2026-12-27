package p048s;

import O0.a;
import V.e;
import V.f;
import java.util.List;
import p031l0.c;
import p054u.B;
import p054u.D;

/* JADX INFO: loaded from: classes.dex */
public final class l implements D {
    public final j a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f6386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f6388d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B f6389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f6391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e f6392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f f6393i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f6394j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6395k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f6396l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f6397m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ x f6398n;

    public l(long j2, j jVar, B b2, int i2, int i3, e eVar, f fVar, boolean z2, int i4, int i5, long j3, x xVar) {
        this.f6389e = b2;
        this.f6390f = i2;
        this.f6391g = i3;
        this.f6392h = eVar;
        this.f6393i = fVar;
        this.f6394j = z2;
        this.f6395k = i4;
        this.f6396l = i5;
        this.f6397m = j3;
        this.f6398n = xVar;
        this.a = jVar;
        this.f6386b = b2;
        this.f6387c = c.b(a.h(j2), Integer.MAX_VALUE, 5);
    }

    public final p a(long j2, int i2) {
        j jVar = this.a;
        Object objB = jVar.b(i2);
        Object objZ = jVar.f6370b.z(i2);
        List listA = this.f6386b.a(j2, i2);
        int i3 = i2 == this.f6390f + (-1) ? 0 : this.f6391g;
        return new p(i2, listA, this.f6388d, this.f6392h, this.f6393i, this.f6389e.f6933i.getLayoutDirection(), this.f6394j, this.f6395k, this.f6396l, i3, this.f6397m, objB, objZ, this.f6398n.f6477n, j2);
    }
}
