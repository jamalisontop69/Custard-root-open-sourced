package J;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class C0 extends p068y1.i implements E1.f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List f1744l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List f1745m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List f1746n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p021i.B f1747o;
    public p021i.B p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public p021i.B f1748q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Set f1749r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p021i.B f1750s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1751t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ InterfaceC0109a0 f1752u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ D0 f1753v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0(D0 d2, p062w1.d dVar) {
        super(3, dVar);
        this.f1753v = d2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0083 A[Catch: all -> 0x0029, LOOP:1: B:12:0x0041->B:23:0x0083, LOOP_END, TryCatch #0 {all -> 0x0029, blocks: (B:4:0x000b, B:6:0x0018, B:9:0x002c, B:12:0x0041, B:14:0x004c, B:16:0x0058, B:18:0x0062, B:19:0x0072, B:23:0x0083, B:24:0x008c, B:27:0x0099, B:29:0x00a8, B:31:0x00b4, B:33:0x00be, B:34:0x00c8, B:38:0x00d4, B:39:0x00d7, B:42:0x00e7, B:44:0x00f6, B:46:0x0102, B:48:0x010c, B:49:0x011c, B:55:0x0138, B:56:0x013b), top: B:61:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d4 A[Catch: all -> 0x0029, LOOP:3: B:27:0x0099->B:38:0x00d4, LOOP_END, TryCatch #0 {all -> 0x0029, blocks: (B:4:0x000b, B:6:0x0018, B:9:0x002c, B:12:0x0041, B:14:0x004c, B:16:0x0058, B:18:0x0062, B:19:0x0072, B:23:0x0083, B:24:0x008c, B:27:0x0099, B:29:0x00a8, B:31:0x00b4, B:33:0x00be, B:34:0x00c8, B:38:0x00d4, B:39:0x00d7, B:42:0x00e7, B:44:0x00f6, B:46:0x0102, B:48:0x010c, B:49:0x011c, B:55:0x0138, B:56:0x013b), top: B:61:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:65:0x008c A[EDGE_INSN: B:65:0x008c->B:24:0x008c BREAK  A[LOOP:1: B:12:0x0041->B:23:0x0083], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00d7 A[EDGE_INSN: B:70:0x00d7->B:39:0x00d7 BREAK  A[LOOP:3: B:27:0x0099->B:38:0x00d4], SYNTHETIC] */
    public static final void q(D0 d2, List list, List list2, List list3, p021i.B b2, p021i.B b3, p021i.B b4, p021i.B b5) {
        synchronized (d2.f1756b) {
            try {
                list.clear();
                list2.clear();
                int size = list3.size();
                for (int i2 = 0; i2 < size; i2++) {
                    C0151w c0151w = (C0151w) list3.get(i2);
                    c0151w.b();
                    d2.D(c0151w);
                }
                list3.clear();
                Object[] objArr = b2.f4886b;
                long[] jArr = b2.a;
                int length = jArr.length - 2;
                long j2 = -9187201950435737472L;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j3 = jArr[i3];
                        long[] jArr2 = jArr;
                        if ((((~j3) << 7) & j3 & j2) != j2) {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((j3 & 255) < 128) {
                                    C0151w c0151w2 = (C0151w) objArr[(i3 << 3) + i5];
                                    c0151w2.b();
                                    d2.D(c0151w2);
                                }
                                j3 >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            }
                            if (i3 != length) {
                                break;
                            }
                            i3++;
                            jArr = jArr2;
                            j2 = -9187201950435737472L;
                        } else if (i3 != length) {
                            break;
                            break;
                        } else {
                            i3++;
                            jArr = jArr2;
                            j2 = -9187201950435737472L;
                        }
                    }
                }
                b2.b();
                Object[] objArr2 = b3.f4886b;
                long[] jArr3 = b3.a;
                int length2 = jArr3.length - 2;
                if (length2 >= 0) {
                    int i6 = 0;
                    while (true) {
                        long j4 = jArr3[i6];
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i6 != length2) {
                                break;
                                break;
                            }
                            i6++;
                        } else {
                            int i7 = 8 - ((~(i6 - length2)) >>> 31);
                            for (int i8 = 0; i8 < i7; i8++) {
                                if ((j4 & 255) < 128) {
                                    ((C0151w) objArr2[(i6 << 3) + i8]).i();
                                }
                                j4 >>= 8;
                            }
                            if (i7 != 8) {
                                break;
                            } else if (i6 != length2) {
                                break;
                            } else {
                                i6++;
                            }
                        }
                    }
                }
                b3.b();
                b4.b();
                Object[] objArr3 = b5.f4886b;
                long[] jArr4 = b5.a;
                int length3 = jArr4.length - 2;
                if (length3 >= 0) {
                    int i9 = 0;
                    while (true) {
                        long j5 = jArr4[i9];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i10 = 8 - ((~(i9 - length3)) >>> 31);
                            for (int i11 = 0; i11 < i10; i11++) {
                                if ((j5 & 255) < 128) {
                                    C0151w c0151w3 = (C0151w) objArr3[(i9 << 3) + i11];
                                    c0151w3.b();
                                    d2.D(c0151w3);
                                }
                                j5 >>= 8;
                            }
                            if (i10 != 8) {
                                break;
                            }
                        }
                        if (i9 == length3) {
                            break;
                        } else {
                            i9++;
                        }
                    }
                }
                b5.b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void s(List list, D0 d2) {
        list.clear();
        synchronized (d2.f1756b) {
            try {
                ArrayList arrayList = d2.f1764j;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    list.add((AbstractC0115d0) arrayList.get(i2));
                }
                d2.f1764j.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        C0 c2 = new C0(this.f1753v, (p062w1.d) obj3);
        c2.f1752u = (InterfaceC0109a0) obj2;
        c2.o(p050s1.m.a);
        return p065x1.a.f7495h;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0096 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:17:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:21:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:22:0x00cd A[Catch: all -> 0x00e4, TRY_LEAVE, TryCatch #1 {, blocks: (B:19:0x00c5, B:22:0x00cd), top: B:70:0x00c5 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00eb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:42:0x0148 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0149  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0149 -> B:44:0x0150). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x01ff -> B:64:0x01fa). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p068y1.a
    public final java.lang.Object o(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 531
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: J.C0.o(java.lang.Object):java.lang.Object");
    }
}
