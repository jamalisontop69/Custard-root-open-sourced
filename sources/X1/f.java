package X1;

import F1.j;
import T.u;
import Y1.Q;
import java.util.Iterator;
import java.util.ListIterator;
import org.json.JSONArray;
import org.json.JSONObject;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements E1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3304h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f3305i;

    public /* synthetic */ f(Object obj, int i2) {
        this.f3304h = i2;
        this.f3305i = obj;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f3304h) {
            case 0:
                d dVar = (d) this.f3305i;
                synchronized (g.a) {
                    try {
                        Iterator it = g.f3307c.iterator();
                        int i2 = 0;
                        while (true) {
                            u uVar = (u) it;
                            if (!uVar.hasNext()) {
                                i2 = -1;
                            } else if (!j.a(((d) uVar.next()).a, dVar.a)) {
                                i2++;
                            }
                        }
                        if (i2 >= 0) {
                            g.f3307c.set(i2, dVar);
                        } else {
                            g.f3307c.add(dVar);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return m.a;
            case 1:
                F1.u uVar2 = (F1.u) this.f3305i;
                synchronized (g.a) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        JSONArray jSONArray = new JSONArray();
                        ListIterator listIterator = g.f3306b.listIterator();
                        while (true) {
                            u uVar3 = (u) listIterator;
                            if (uVar3.hasNext()) {
                                a aVar = (a) uVar3.next();
                                jSONArray.put(new JSONObject().put("id", aVar.a).put("name", aVar.f3281b).put("enabled", aVar.f3282c));
                            } else {
                                JSONArray jSONArray2 = new JSONArray();
                                ListIterator listIterator2 = g.f3307c.listIterator();
                                while (true) {
                                    u uVar4 = (u) listIterator2;
                                    if (uVar4.hasNext()) {
                                        d dVar2 = (d) uVar4.next();
                                        JSONObject jSONObjectPut = new JSONObject().put("id", dVar2.a).put("name", dVar2.f3296b).put("target", dVar2.f3298d).put("enabled", dVar2.f3299e).put("fileName", dVar2.f3300f);
                                        String str = dVar2.f3297c;
                                        if (str != null) {
                                            jSONObjectPut.put("category", str);
                                        }
                                        jSONArray2.put(jSONObjectPut);
                                    } else {
                                        jSONObject.put("categories", jSONArray);
                                        jSONObject.put("scripts", jSONArray2);
                                        uVar2.f805h = jSONObject.toString(2);
                                    }
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return m.a;
            default:
                ((E1.c) this.f3305i).k(Q.ROOT);
                return m.a;
        }
    }
}
