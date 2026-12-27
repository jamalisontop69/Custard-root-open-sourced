package p019h0;

import java.util.ArrayList;
import java.util.List;
import p053t1.t;

/* JADX INFO: renamed from: h0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0339d {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f4729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f4730g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f4731h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f4732i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f4733j;

    public C0339d(String str, float f2, float f3, float f4, float f5, float f6, float f7, float f8, List list, int i2) {
        str = (i2 & 1) != 0 ? "" : str;
        f2 = (i2 & 2) != 0 ? 0.0f : f2;
        f3 = (i2 & 4) != 0 ? 0.0f : f3;
        f4 = (i2 & 8) != 0 ? 0.0f : f4;
        f5 = (i2 & 16) != 0 ? 1.0f : f5;
        f6 = (i2 & 32) != 0 ? 1.0f : f6;
        f7 = (i2 & 64) != 0 ? 0.0f : f7;
        f8 = (i2 & 128) != 0 ? 0.0f : f8;
        if ((i2 & 256) != 0) {
            int i3 = G.a;
            list = t.f6911h;
        }
        ArrayList arrayList = new ArrayList();
        this.a = str;
        this.f4725b = f2;
        this.f4726c = f3;
        this.f4727d = f4;
        this.f4728e = f5;
        this.f4729f = f6;
        this.f4730g = f7;
        this.f4731h = f8;
        this.f4732i = list;
        this.f4733j = arrayList;
    }
}
