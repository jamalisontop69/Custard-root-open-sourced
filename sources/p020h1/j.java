package p020h1;

import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.InterfaceC0279e;
import androidx.lifecycle.InterfaceC0293t;
import androidx.lifecycle.v;

/* JADX INFO: loaded from: classes.dex */
public final class j implements InterfaceC0279e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ v f4849h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ EmojiCompatInitializer f4850i;

    public j(EmojiCompatInitializer emojiCompatInitializer, v vVar) {
        this.f4850i = emojiCompatInitializer;
        this.f4849h = vVar;
    }

    @Override // androidx.lifecycle.InterfaceC0279e
    public final void b(InterfaceC0293t interfaceC0293t) {
        this.f4850i.getClass();
        b.a(Looper.getMainLooper()).postDelayed(new m(), 500L);
        this.f4849h.f(this);
    }
}
