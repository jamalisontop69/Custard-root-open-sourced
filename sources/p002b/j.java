package p002b;

import android.content.Intent;
import android.os.Bundle;
import e.b;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public final LinkedHashMap a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f4319b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f4320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient LinkedHashMap f4321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f4322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bundle f4323f;

    public j() {
        new LinkedHashMap();
        this.f4320c = new ArrayList();
        this.f4321d = new LinkedHashMap();
        this.f4322e = new LinkedHashMap();
        this.f4323f = new Bundle();
    }

    public final boolean a(int i2, int i3, Intent intent) {
        String str = (String) this.a.get(Integer.valueOf(i2));
        if (str == null) {
            return false;
        }
        B.j.o(this.f4321d.get(str));
        this.f4322e.remove(str);
        this.f4323f.putParcelable(str, new b(intent, i3));
        return true;
    }
}
