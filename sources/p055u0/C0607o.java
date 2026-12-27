package p055u0;

import E1.c;
import F1.k;
import p000a0.b;
import p000a0.d;
import p000a0.t;

/* JADX INFO: renamed from: u0.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0607o extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7299i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ b f7300j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0607o(b bVar, int i2) {
        super(1);
        this.f7299i = i2;
        this.f7300j = bVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f7299i) {
            case 0:
                Boolean boolC = d.C((t) obj, this.f7300j.a);
                return Boolean.valueOf(boolC != null ? boolC.booleanValue() : true);
            default:
                Boolean boolC2 = d.C((t) obj, this.f7300j.a);
                return Boolean.valueOf(boolC2 != null ? boolC2.booleanValue() : true);
        }
    }
}
