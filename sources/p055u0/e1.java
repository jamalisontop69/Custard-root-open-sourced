package p055u0;

import A.F;
import J.AbstractC0145t;
import M1.G;
import M1.q0;
import O1.c;
import O1.j;
import P1.H;
import P1.I;
import P1.x;
import R1.d;
import R1.m;
import T1.e;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import java.util.LinkedHashMap;
import konata.app.R;
import p058v0.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class e1 {
    public static final LinkedHashMap a = new LinkedHashMap();

    public static final I a(Context context) {
        I i2;
        LinkedHashMap linkedHashMap = a;
        synchronized (linkedHashMap) {
            try {
                Object objF = linkedHashMap.get(context);
                if (objF == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    c cVarA = j.a(-1, 6, null);
                    F f2 = new F(new c1(contentResolver, uriFor, new d1(cVarA, Handler.createAsync(Looper.getMainLooper())), cVarA, context, null), 9);
                    q0 q0Var = new q0(null);
                    e eVar = G.a;
                    objF = x.f(f2, new d(a.d(q0Var, m.a)), new H(0L, Long.MAX_VALUE), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    linkedHashMap.put(context, objF);
                }
                i2 = (I) objF;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i2;
    }

    public static final AbstractC0145t b(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof AbstractC0145t) {
            return (AbstractC0145t) tag;
        }
        return null;
    }
}
