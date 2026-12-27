package A0;

/* JADX INFO: loaded from: classes.dex */
public final class t {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E1.e f181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f182c;

    public t(String str, E1.e eVar) {
        this.a = str;
        this.f181b = eVar;
    }

    public final void a(i iVar, Object obj) {
        iVar.c(this, obj);
    }

    public final String toString() {
        return "AccessibilityKey: " + this.a;
    }

    public /* synthetic */ t(String str) {
        this(str, o.f148u);
    }

    public t(String str, boolean z2, E1.e eVar) {
        this(str, eVar);
        this.f182c = z2;
    }
}
