package G;

import J.X0;
import p006c0.C0316s;
import p030l.AbstractC0382j;

/* JADX INFO: renamed from: G.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0098y {
    public static final X0 a = new X0(C0097x.f1309j);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final X0 f1330b = new X0(C0097x.f1310k);

    /* JADX WARN: Code duplicated, block: B:34:0x008e  */
    public static final long a(long j2, J.r rVar) {
        long j3;
        rVar.U(-1680936624);
        C0096w c0096w = (C0096w) rVar.l(a);
        if (C0316s.c(j2, c0096w.a)) {
            j3 = c0096w.f1278b;
        } else if (C0316s.c(j2, c0096w.f1282f)) {
            j3 = c0096w.f1283g;
        } else if (C0316s.c(j2, c0096w.f1286j)) {
            j3 = c0096w.f1287k;
        } else if (C0316s.c(j2, c0096w.f1290n)) {
            j3 = c0096w.f1291o;
        } else if (C0316s.c(j2, c0096w.f1298w)) {
            j3 = c0096w.f1299x;
        } else if (C0316s.c(j2, c0096w.f1279c)) {
            j3 = c0096w.f1280d;
        } else if (C0316s.c(j2, c0096w.f1284h)) {
            j3 = c0096w.f1285i;
        } else if (C0316s.c(j2, c0096w.f1288l)) {
            j3 = c0096w.f1289m;
        } else if (C0316s.c(j2, c0096w.f1300y)) {
            j3 = c0096w.f1301z;
        } else if (C0316s.c(j2, c0096w.f1296u)) {
            j3 = c0096w.f1297v;
        } else {
            boolean zC = C0316s.c(j2, c0096w.p);
            long j4 = c0096w.f1292q;
            if (zC) {
                j3 = j4;
            } else if (C0316s.c(j2, c0096w.f1293r)) {
                j3 = c0096w.f1294s;
            } else if (C0316s.c(j2, c0096w.D) || C0316s.c(j2, c0096w.f1268F) || C0316s.c(j2, c0096w.f1269G) || C0316s.c(j2, c0096w.f1270H) || C0316s.c(j2, c0096w.f1271I) || C0316s.c(j2, c0096w.f1272J)) {
                j3 = j4;
            } else {
                j3 = C0316s.f4449g;
            }
        }
        if (j3 == 16) {
            j3 = ((C0316s) rVar.l(A.a)).a;
        }
        rVar.r(false);
        return j3;
    }

    public static final long b(C0096w c0096w, int i2) {
        switch (AbstractC0382j.c(i2)) {
            case 0:
                return c0096w.f1290n;
            case 1:
                return c0096w.f1298w;
            case 2:
                return c0096w.f1300y;
            case 3:
                return c0096w.f1297v;
            case 4:
                return c0096w.f1281e;
            case 5:
                return c0096w.f1296u;
            case 6:
                return c0096w.f1291o;
            case 7:
                return c0096w.f1299x;
            case 8:
                return c0096w.f1301z;
            case 9:
                return c0096w.f1278b;
            case 10:
                return c0096w.f1280d;
            case 11:
            case 12:
            case 15:
            case 16:
            case 21:
            case 22:
            case 27:
            case 28:
            case 32:
            case 33:
            default:
                return C0316s.f4449g;
            case 13:
                return c0096w.f1283g;
            case 14:
                return c0096w.f1285i;
            case 17:
                return c0096w.f1292q;
            case 18:
                return c0096w.f1294s;
            case 19:
                return c0096w.f1287k;
            case 20:
                return c0096w.f1289m;
            case 23:
                return c0096w.f1265A;
            case 24:
                return c0096w.f1266B;
            case 25:
                return c0096w.a;
            case 26:
                return c0096w.f1279c;
            case 29:
                return c0096w.f1267C;
            case 30:
                return c0096w.f1282f;
            case 31:
                return c0096w.f1284h;
            case 34:
                return c0096w.p;
            case 35:
                return c0096w.D;
            case 36:
                return c0096w.f1268F;
            case 37:
                return c0096w.f1269G;
            case 38:
                return c0096w.f1270H;
            case 39:
                return c0096w.f1271I;
            case 40:
                return c0096w.f1272J;
            case 41:
                return c0096w.E;
            case 42:
                return c0096w.f1295t;
            case 43:
                return c0096w.f1293r;
            case 44:
                return c0096w.f1286j;
            case 45:
                return c0096w.f1288l;
        }
    }

    public static final long c(int i2, J.r rVar) {
        return b((C0096w) rVar.l(a), i2);
    }
}
