package p002b;

import F1.j;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.EnumC0288n;
import androidx.lifecycle.InterfaceC0293t;
import androidx.lifecycle.O;
import androidx.lifecycle.r;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p041o1.e;

/* JADX INFO: renamed from: b.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0297d implements r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4311h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f4312i;

    public /* synthetic */ C0297d(Object obj, int i2) {
        this.f4311h = i2;
        this.f4312i = obj;
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0293t interfaceC0293t, EnumC0288n enumC0288n) {
        Window window;
        View viewPeekDecorView;
        switch (this.f4311h) {
            case 0:
                l lVar = (l) this.f4312i;
                j.e(lVar, "this$0");
                if (enumC0288n == EnumC0288n.ON_STOP && (window = lVar.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                    viewPeekDecorView.cancelPendingInputEvents();
                    break;
                }
                break;
            case 1:
                l lVar2 = (l) this.f4312i;
                j.e(lVar2, "this$0");
                if (enumC0288n == EnumC0288n.ON_DESTROY) {
                    lVar2.f4328i.f4499b = null;
                    if (!lVar2.isChangingConfigurations()) {
                        LinkedHashMap linkedHashMap = (LinkedHashMap) lVar2.e().f23i;
                        Iterator it = linkedHashMap.values().iterator();
                        while (it.hasNext()) {
                            ((O) it.next()).a();
                        }
                        linkedHashMap.clear();
                    }
                    i iVar = lVar2.f4332m;
                    l lVar3 = iVar.f4318k;
                    lVar3.getWindow().getDecorView().removeCallbacks(iVar);
                    lVar3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(iVar);
                }
                break;
            default:
                e eVar = (e) this.f4312i;
                j.e(eVar, "this$0");
                if (enumC0288n == EnumC0288n.ON_START) {
                    eVar.f6110f = true;
                } else if (enumC0288n == EnumC0288n.ON_STOP) {
                    eVar.f6110f = false;
                }
                break;
        }
    }
}
