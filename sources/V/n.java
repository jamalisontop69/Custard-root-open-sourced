package V;

import M1.A;
import M1.C0187v;
import M1.InterfaceC0190y;
import M1.Y;
import M1.b0;
import p033m.E;
import p052t0.AbstractC0534f;
import p052t0.InterfaceC0540l;
import p052t0.Z;
import p052t0.c0;
import p055u0.C0618u;

/* JADX INFO: loaded from: classes.dex */
public abstract class n implements InterfaceC0540l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public R1.d f3045i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3046j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public n f3048l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public n f3049m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public c0 f3050n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Z f3051o;
    public boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3052q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3053r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3054s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3055t;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public n f3044h = this;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3047k = -1;

    public void A0() {
    }

    public void B0() {
    }

    public void C0() {
    }

    public void D0() {
        if (this.f3055t) {
            C0();
        } else {
            S1.b.Y("reset() called on an unattached node");
            throw null;
        }
    }

    public void E0() {
        if (!this.f3055t) {
            S1.b.Y("Must run markAsAttached() prior to runAttachLifecycle");
            throw null;
        }
        if (!this.f3053r) {
            S1.b.Y("Must run runAttachLifecycle() only once after markAsAttached()");
            throw null;
        }
        this.f3053r = false;
        A0();
        this.f3054s = true;
    }

    public void F0() {
        if (!this.f3055t) {
            S1.b.Y("node detached multiple times");
            throw null;
        }
        if (!(this.f3051o != null)) {
            S1.b.Y("detach invoked on a node without a coordinator");
            throw null;
        }
        if (!this.f3054s) {
            S1.b.Y("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            throw null;
        }
        this.f3054s = false;
        B0();
    }

    public void G0(n nVar) {
        this.f3044h = nVar;
    }

    public void H0(Z z2) {
        this.f3051o = z2;
    }

    public final InterfaceC0190y w0() {
        R1.d dVar = this.f3045i;
        if (dVar != null) {
            return dVar;
        }
        R1.d dVarA = A.a(((C0618u) AbstractC0534f.u(this)).getCoroutineContext().j(new b0((Y) ((C0618u) AbstractC0534f.u(this)).getCoroutineContext().n(C0187v.f2280i))));
        this.f3045i = dVarA;
        return dVarA;
    }

    public boolean x0() {
        return !(this instanceof E);
    }

    public void y0() {
        if (!(!this.f3055t)) {
            S1.b.Y("node attached multiple times");
            throw null;
        }
        if (!(this.f3051o != null)) {
            S1.b.Y("attach invoked on a node without a coordinator");
            throw null;
        }
        this.f3055t = true;
        this.f3053r = true;
    }

    public void z0() {
        if (!this.f3055t) {
            S1.b.Y("Cannot detach a node that is not attached");
            throw null;
        }
        if (!(!this.f3053r)) {
            S1.b.Y("Must run runAttachLifecycle() before markAsDetached()");
            throw null;
        }
        if (!(!this.f3054s)) {
            S1.b.Y("Must run runDetachLifecycle() before markAsDetached()");
            throw null;
        }
        this.f3055t = false;
        R1.d dVar = this.f3045i;
        if (dVar != null) {
            A.b(dVar, new J.Y("The Modifier.Node was detached", 2));
            this.f3045i = null;
        }
    }
}
