package androidx.lifecycle;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F implements p041o1.d {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4243b;

    public /* synthetic */ F(Object obj, int i2) {
        this.a = i2;
        this.f4243b = obj;
    }

    @Override // p041o1.d
    public final Bundle a() {
        switch (this.a) {
            case 0:
                return G.a((G) this.f4243b);
            case 1:
                p002b.l lVar = (p002b.l) this.f4243b;
                F1.j.e(lVar, "this$0");
                Bundle bundle = new Bundle();
                p002b.j jVar = lVar.f4334o;
                jVar.getClass();
                LinkedHashMap linkedHashMap = jVar.f4319b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(jVar.f4320c));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(jVar.f4323f));
                return bundle;
            default:
                Map mapE = ((S.k) this.f4243b).e();
                Bundle bundle2 = new Bundle();
                for (Map.Entry entry : mapE.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    bundle2.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
                }
                return bundle2;
        }
    }
}
