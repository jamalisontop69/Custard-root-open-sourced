package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class v {
    public final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p018h.a f4286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EnumC0289o f4287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakReference f4288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4291g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f4292h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final P1.K f4293i;

    public v(InterfaceC0293t interfaceC0293t) {
        F1.j.e(interfaceC0293t, "provider");
        new AtomicReference(null);
        this.a = true;
        this.f4286b = new p018h.a();
        EnumC0289o enumC0289o = EnumC0289o.f4280i;
        this.f4287c = enumC0289o;
        this.f4292h = new ArrayList();
        this.f4288d = new WeakReference(interfaceC0293t);
        this.f4293i = new P1.K(enumC0289o);
    }

    public final void a(InterfaceC0292s interfaceC0292s) {
        r c0281g;
        InterfaceC0293t interfaceC0293t;
        ArrayList arrayList = this.f4292h;
        int i2 = 1;
        F1.j.e(interfaceC0292s, "observer");
        c("addObserver");
        EnumC0289o enumC0289o = this.f4287c;
        EnumC0289o enumC0289o2 = EnumC0289o.f4279h;
        if (enumC0289o != enumC0289o2) {
            enumC0289o2 = EnumC0289o.f4280i;
        }
        u uVar = new u();
        HashMap map = w.a;
        boolean z2 = interfaceC0292s instanceof r;
        boolean z3 = interfaceC0292s instanceof InterfaceC0279e;
        Object obj = null;
        if (z2 && z3) {
            c0281g = new C0281g((InterfaceC0279e) interfaceC0292s, (r) interfaceC0292s);
        } else if (z3) {
            c0281g = new C0281g((InterfaceC0279e) interfaceC0292s, (r) null);
        } else if (z2) {
            c0281g = (r) interfaceC0292s;
        } else {
            Class<?> cls = interfaceC0292s.getClass();
            if (w.b(cls) == 2) {
                Object obj2 = w.f4294b.get(cls);
                F1.j.b(obj2);
                List list = (List) obj2;
                if (list.size() == 1) {
                    w.a((Constructor) list.get(0), interfaceC0292s);
                    throw null;
                }
                int size = list.size();
                InterfaceC0283i[] interfaceC0283iArr = new InterfaceC0283i[size];
                if (size > 0) {
                    w.a((Constructor) list.get(0), interfaceC0292s);
                    throw null;
                }
                c0281g = new p041o1.b(interfaceC0283iArr, i2);
            } else {
                c0281g = new C0281g(interfaceC0292s);
            }
        }
        uVar.f4285b = c0281g;
        uVar.a = enumC0289o2;
        p018h.a aVar = this.f4286b;
        p018h.c cVarA = aVar.a(interfaceC0292s);
        if (cVarA != null) {
            obj = cVarA.f4648i;
        } else {
            HashMap map2 = aVar.f4643l;
            p018h.c cVar = new p018h.c(interfaceC0292s, uVar);
            aVar.f4657k++;
            p018h.c cVar2 = aVar.f4655i;
            if (cVar2 == null) {
                aVar.f4654h = cVar;
                aVar.f4655i = cVar;
            } else {
                cVar2.f4649j = cVar;
                cVar.f4650k = cVar2;
                aVar.f4655i = cVar;
            }
            map2.put(interfaceC0292s, cVar);
        }
        if (((u) obj) == null && (interfaceC0293t = (InterfaceC0293t) this.f4288d.get()) != null) {
            boolean z4 = this.f4289e != 0 || this.f4290f;
            EnumC0289o enumC0289oB = b(interfaceC0292s);
            this.f4289e++;
            while (uVar.a.compareTo(enumC0289oB) < 0 && this.f4286b.f4643l.containsKey(interfaceC0292s)) {
                arrayList.add(uVar.a);
                C0286l c0286l = EnumC0288n.Companion;
                EnumC0289o enumC0289o3 = uVar.a;
                c0286l.getClass();
                EnumC0288n enumC0288nA = C0286l.a(enumC0289o3);
                if (enumC0288nA == null) {
                    throw new IllegalStateException("no event up from " + uVar.a);
                }
                uVar.a(interfaceC0293t, enumC0288nA);
                arrayList.remove(arrayList.size() - 1);
                enumC0289oB = b(interfaceC0292s);
            }
            if (!z4) {
                g();
            }
            this.f4289e--;
        }
    }

    public final EnumC0289o b(InterfaceC0292s interfaceC0292s) {
        u uVar;
        HashMap map = this.f4286b.f4643l;
        p018h.c cVar = map.containsKey(interfaceC0292s) ? ((p018h.c) map.get(interfaceC0292s)).f4650k : null;
        EnumC0289o enumC0289o = (cVar == null || (uVar = (u) cVar.f4648i) == null) ? null : uVar.a;
        ArrayList arrayList = this.f4292h;
        EnumC0289o enumC0289o2 = arrayList.isEmpty() ^ true ? (EnumC0289o) arrayList.get(arrayList.size() - 1) : null;
        EnumC0289o enumC0289o3 = this.f4287c;
        F1.j.e(enumC0289o3, "state1");
        if (enumC0289o == null || enumC0289o.compareTo(enumC0289o3) >= 0) {
            enumC0289o = enumC0289o3;
        }
        return (enumC0289o2 == null || enumC0289o2.compareTo(enumC0289o) >= 0) ? enumC0289o : enumC0289o2;
    }

    public final void c(String str) {
        p015g.a aVar;
        if (this.a) {
            if (p015g.a.f4632b != null) {
                aVar = p015g.a.f4632b;
            } else {
                synchronized (p015g.a.class) {
                    try {
                        if (p015g.a.f4632b == null) {
                            p015g.a.f4632b = new p015g.a(0);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                aVar = p015g.a.f4632b;
            }
            ((p015g.a) aVar.a).getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                return;
            }
            throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
        }
    }

    public final void d(EnumC0288n enumC0288n) {
        F1.j.e(enumC0288n, "event");
        c("handleLifecycleEvent");
        e(enumC0288n.a());
    }

    public final void e(EnumC0289o enumC0289o) {
        EnumC0289o enumC0289o2 = this.f4287c;
        if (enumC0289o2 == enumC0289o) {
            return;
        }
        EnumC0289o enumC0289o3 = EnumC0289o.f4280i;
        EnumC0289o enumC0289o4 = EnumC0289o.f4279h;
        if (enumC0289o2 == enumC0289o3 && enumC0289o == enumC0289o4) {
            throw new IllegalStateException(("State must be at least CREATED to move to " + enumC0289o + ", but was " + this.f4287c + " in component " + this.f4288d.get()).toString());
        }
        this.f4287c = enumC0289o;
        if (this.f4290f || this.f4289e != 0) {
            this.f4291g = true;
            return;
        }
        this.f4290f = true;
        g();
        this.f4290f = false;
        if (this.f4287c == enumC0289o4) {
            this.f4286b = new p018h.a();
        }
    }

    public final void f(InterfaceC0292s interfaceC0292s) {
        F1.j.e(interfaceC0292s, "observer");
        c("removeObserver");
        this.f4286b.b(interfaceC0292s);
    }

    public final void g() {
        EnumC0288n enumC0288n;
        InterfaceC0293t interfaceC0293t = (InterfaceC0293t) this.f4288d.get();
        if (interfaceC0293t == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            p018h.a aVar = this.f4286b;
            if (aVar.f4657k != 0) {
                p018h.c cVar = aVar.f4654h;
                F1.j.b(cVar);
                EnumC0289o enumC0289o = ((u) cVar.f4648i).a;
                p018h.c cVar2 = this.f4286b.f4655i;
                F1.j.b(cVar2);
                EnumC0289o enumC0289o2 = ((u) cVar2.f4648i).a;
                if (enumC0289o == enumC0289o2 && this.f4287c == enumC0289o2) {
                    break;
                }
                this.f4291g = false;
                EnumC0289o enumC0289o3 = this.f4287c;
                p018h.c cVar3 = this.f4286b.f4654h;
                F1.j.b(cVar3);
                if (enumC0289o3.compareTo(((u) cVar3.f4648i).a) < 0) {
                    p018h.a aVar2 = this.f4286b;
                    p018h.b bVar = new p018h.b(aVar2.f4655i, aVar2.f4654h, 1);
                    aVar2.f4656j.put(bVar, Boolean.FALSE);
                    while (bVar.hasNext() && !this.f4291g) {
                        Map.Entry entry = (Map.Entry) bVar.next();
                        F1.j.d(entry, "next()");
                        InterfaceC0292s interfaceC0292s = (InterfaceC0292s) entry.getKey();
                        u uVar = (u) entry.getValue();
                        while (uVar.a.compareTo(this.f4287c) > 0 && !this.f4291g && this.f4286b.f4643l.containsKey(interfaceC0292s)) {
                            C0286l c0286l = EnumC0288n.Companion;
                            EnumC0289o enumC0289o4 = uVar.a;
                            c0286l.getClass();
                            F1.j.e(enumC0289o4, "state");
                            int iOrdinal = enumC0289o4.ordinal();
                            if (iOrdinal == 2) {
                                enumC0288n = EnumC0288n.ON_DESTROY;
                            } else if (iOrdinal != 3) {
                                enumC0288n = iOrdinal != 4 ? null : EnumC0288n.ON_PAUSE;
                            } else {
                                enumC0288n = EnumC0288n.ON_STOP;
                            }
                            if (enumC0288n == null) {
                                throw new IllegalStateException("no event down from " + uVar.a);
                            }
                            this.f4292h.add(enumC0288n.a());
                            uVar.a(interfaceC0293t, enumC0288n);
                            ArrayList arrayList = this.f4292h;
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                p018h.c cVar4 = this.f4286b.f4655i;
                if (!this.f4291g && cVar4 != null && this.f4287c.compareTo(((u) cVar4.f4648i).a) > 0) {
                    p018h.a aVar3 = this.f4286b;
                    aVar3.getClass();
                    p018h.d dVar = new p018h.d(aVar3);
                    aVar3.f4656j.put(dVar, Boolean.FALSE);
                    while (dVar.hasNext() && !this.f4291g) {
                        Map.Entry entry2 = (Map.Entry) dVar.next();
                        InterfaceC0292s interfaceC0292s2 = (InterfaceC0292s) entry2.getKey();
                        u uVar2 = (u) entry2.getValue();
                        while (uVar2.a.compareTo(this.f4287c) < 0 && !this.f4291g && this.f4286b.f4643l.containsKey(interfaceC0292s2)) {
                            this.f4292h.add(uVar2.a);
                            C0286l c0286l2 = EnumC0288n.Companion;
                            EnumC0289o enumC0289o5 = uVar2.a;
                            c0286l2.getClass();
                            EnumC0288n enumC0288nA = C0286l.a(enumC0289o5);
                            if (enumC0288nA == null) {
                                throw new IllegalStateException("no event up from " + uVar2.a);
                            }
                            uVar2.a(interfaceC0293t, enumC0288nA);
                            ArrayList arrayList2 = this.f4292h;
                            arrayList2.remove(arrayList2.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.f4291g = false;
        Object obj = this.f4287c;
        P1.K k2 = this.f4293i;
        k2.getClass();
        if (obj == null) {
            obj = Q1.c.f2542b;
        }
        k2.j(null, obj);
    }
}
