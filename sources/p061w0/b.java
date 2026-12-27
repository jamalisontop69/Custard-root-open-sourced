package p061w0;

import E1.a;
import F1.j;
import M1.C0183q;
import android.R;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import p003b0.d;
import p030l.AbstractC0382j;
import p052t0.Y;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f7474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f7475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f7476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f7477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f7478f;

    public b(Y y2) {
        d dVar = d.f4365e;
        this.a = y2;
        this.f7474b = dVar;
        this.f7475c = null;
        this.f7476d = null;
        this.f7477e = null;
        this.f7478f = null;
    }

    public static void a(int i2, Menu menu) {
        int i3;
        int iC = AbstractC0382j.c(i2);
        int iC2 = AbstractC0382j.c(i2);
        if (iC2 == 0) {
            i3 = R.string.copy;
        } else if (iC2 == 1) {
            i3 = R.string.paste;
        } else if (iC2 == 2) {
            i3 = R.string.cut;
        } else {
            if (iC2 != 3) {
                throw new C0183q();
            }
            i3 = R.string.selectAll;
        }
        menu.add(0, iC, AbstractC0382j.c(i2), i3).setShowAsAction(1);
    }

    public static void b(Menu menu, int i2, a aVar) {
        if (aVar != null && menu.findItem(AbstractC0382j.c(i2)) == null) {
            a(i2, menu);
        } else {
            if (aVar != null || menu.findItem(AbstractC0382j.c(i2)) == null) {
                return;
            }
            menu.removeItem(AbstractC0382j.c(i2));
        }
    }

    public final boolean c(ActionMode actionMode, MenuItem menuItem) {
        j.b(menuItem);
        int itemId = menuItem.getItemId();
        if (itemId == 0) {
            a aVar = this.f7475c;
            if (aVar != null) {
                aVar.b();
            }
        } else if (itemId == 1) {
            a aVar2 = this.f7476d;
            if (aVar2 != null) {
                aVar2.b();
            }
        } else if (itemId == 2) {
            a aVar3 = this.f7477e;
            if (aVar3 != null) {
                aVar3.b();
            }
        } else {
            if (itemId != 3) {
                return false;
            }
            a aVar4 = this.f7478f;
            if (aVar4 != null) {
                aVar4.b();
            }
        }
        if (actionMode != null) {
            actionMode.finish();
        }
        return true;
    }

    public final void d(ActionMode actionMode, Menu menu) {
        if (menu == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null menu".toString());
        }
        if (actionMode == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null mode".toString());
        }
        if (this.f7475c != null) {
            a(1, menu);
        }
        if (this.f7476d != null) {
            a(2, menu);
        }
        if (this.f7477e != null) {
            a(3, menu);
        }
        if (this.f7478f != null) {
            a(4, menu);
        }
    }
}
