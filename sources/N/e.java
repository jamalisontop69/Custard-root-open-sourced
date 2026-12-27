package N;

import P1.InterfaceC0196e;
import P1.InterfaceC0197f;
import P1.z;
import android.os.Bundle;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public class e implements InterfaceC0196e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f2296h;

    public void a(int i2, p009d1.h hVar, String str, Bundle bundle) {
    }

    public p009d1.h b(int i2) {
        return null;
    }

    public p009d1.h d() {
        return null;
    }

    public boolean f(int i2, int i3, Bundle bundle) {
        return false;
    }

    @Override // P1.InterfaceC0196e
    public Object g(InterfaceC0197f interfaceC0197f, p062w1.d dVar) {
        Object objA = interfaceC0197f.a(this.f2296h, dVar);
        return objA == p065x1.a.f7495h ? objA : m.a;
    }

    public e(int i2) {
        switch (i2) {
            case 3:
                this.f2296h = new p009d1.i(this);
                break;
            default:
                this.f2296h = z.f2533h;
                break;
        }
    }
}
