package p037n0;

import A.z;
import C.T;
import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    public final List a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f5703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5705d;

    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0040  */
    public i(List list, T t2) {
        this.a = list;
        this.f5703b = t2;
        MotionEvent motionEventA = a();
        int i2 = 0;
        this.f5704c = motionEventA != null ? motionEventA.getButtonState() : 0;
        MotionEvent motionEventA2 = a();
        if (motionEventA2 != null) {
            motionEventA2.getMetaState();
        }
        MotionEvent motionEventA3 = a();
        int i3 = 1;
        if (motionEventA3 != null) {
            int actionMasked = motionEventA3.getActionMasked();
            if (actionMasked == 0) {
                i2 = 1;
            } else if (actionMasked == 1) {
                i2 = 2;
            } else if (actionMasked != 2) {
                switch (actionMasked) {
                    case 5:
                        i2 = 1;
                        break;
                    case 6:
                        i2 = 2;
                        break;
                    case 7:
                        i2 = 3;
                        break;
                    case 8:
                        i2 = 6;
                        break;
                    case 9:
                        i2 = 4;
                        break;
                    case 10:
                        i2 = 5;
                        break;
                }
            } else {
                i2 = 3;
            }
            i3 = i2;
        } else {
            int size = list.size();
            while (i2 < size) {
                s sVar = (s) list.get(i2);
                if (q.c(sVar)) {
                    i3 = 2;
                } else if (!q.a(sVar)) {
                    i2++;
                }
            }
            i3 = 3;
        }
        this.f5705d = i3;
    }

    public final MotionEvent a() {
        T t2 = this.f5703b;
        if (t2 != null) {
            return (MotionEvent) ((z) t2.f312d).f89j;
        }
        return null;
    }
}
