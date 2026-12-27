package M1;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class b0 extends i0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f2234j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(Y y2) {
        super(true);
        boolean z2 = true;
        U(y2);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i0.f2260i;
        InterfaceC0176j interfaceC0176j = (InterfaceC0176j) atomicReferenceFieldUpdater.get(this);
        C0177k c0177k = interfaceC0176j instanceof C0177k ? (C0177k) interfaceC0176j : null;
        if (c0177k == null) {
            z2 = false;
            break;
        }
        i0 i0VarK = c0177k.k();
        while (!i0VarK.O()) {
            InterfaceC0176j interfaceC0176j2 = (InterfaceC0176j) atomicReferenceFieldUpdater.get(i0VarK);
            C0177k c0177k2 = interfaceC0176j2 instanceof C0177k ? (C0177k) interfaceC0176j2 : null;
            if (c0177k2 == null) {
                z2 = false;
                break;
            }
            i0VarK = c0177k2.k();
        }
        this.f2234j = z2;
    }

    @Override // M1.i0
    public final boolean O() {
        return this.f2234j;
    }

    @Override // M1.i0
    public final boolean P() {
        return true;
    }
}
