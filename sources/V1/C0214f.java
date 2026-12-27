package V1;

import A.RunnableC0008i;
import J.InterfaceC0119f0;
import Y1.AbstractC0264u0;
import Y1.C0266v0;
import Y1.EnumC0268w0;
import Y1.Q;
import android.os.Handler;
import p066y.P;

/* JADX INFO: renamed from: V1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0214f implements E1.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3111h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3112i;

    public /* synthetic */ C0214f(InterfaceC0119f0 interfaceC0119f0, int i2) {
        this.f3111h = i2;
        this.f3112i = interfaceC0119f0;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f3111h) {
            case 0:
                Q q2 = (Q) obj;
                F1.j.e(q2, "it");
                this.f3112i.setValue(q2);
                break;
            case 1:
                Q q4 = (Q) obj;
                F1.j.e(q4, "it");
                this.f3112i.setValue(q4);
                break;
            case 2:
                this.f3112i.setValue((J) obj);
                break;
            case 3:
                this.f3112i.setValue((L) obj);
                break;
            case 4:
                this.f3112i.setValue((EnumC0268w0) obj);
                break;
            case 5:
                this.f3112i.setValue((C0266v0) obj);
                break;
            case 6:
                String str = (String) obj;
                F1.j.e(str, "it");
                this.f3112i.setValue(str);
                break;
            case 7:
                String str2 = (String) obj;
                F1.j.e(str2, "it");
                StringBuilder sb = new StringBuilder();
                int length = str2.length();
                for (int i2 = 0; i2 < length; i2++) {
                    char cCharAt = str2.charAt(i2);
                    if (Character.isDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                }
                String string = sb.toString();
                F1.j.d(string, "toString(...)");
                this.f3112i.setValue(L1.i.q0(string, 6));
                break;
            case 8:
                InterfaceC0119f0 interfaceC0119f0 = this.f3112i;
                F1.j.e((P) obj, "$this$KeyboardActions");
                if (!L1.i.g0((String) interfaceC0119f0.getValue())) {
                    Handler handler = AbstractC0264u0.a;
                    String str3 = (String) interfaceC0119f0.getValue();
                    F1.j.e(str3, "cmd");
                    AbstractC0264u0.a(str3, 0);
                    T.q qVar = AbstractC0264u0.f3812c;
                    if (qVar.isEmpty() || !F1.j.a(p053t1.l.p0(qVar), str3)) {
                        qVar.add(str3);
                    }
                    if (((Boolean) AbstractC0264u0.f3814e.getValue()).booleanValue()) {
                        AbstractC0264u0.a("still running the last command - Ctrl-C to cancel", 2);
                    } else if (((Boolean) AbstractC0264u0.f3813d.getValue()).booleanValue()) {
                        AbstractC0264u0.c(true);
                        AbstractC0264u0.f3815f++;
                        new Thread(new RunnableC0008i(AbstractC0264u0.f3815f, 1, str3)).start();
                    } else {
                        AbstractC0264u0.a("root not reachable - retrying, then type the command again", 2);
                        AbstractC0264u0.d(new C0216h(11));
                    }
                    interfaceC0119f0.setValue("");
                }
                break;
            default:
                String str4 = (String) obj;
                F1.j.e(str4, "it");
                this.f3112i.setValue(str4);
                break;
        }
        return p050s1.m.a;
    }
}
