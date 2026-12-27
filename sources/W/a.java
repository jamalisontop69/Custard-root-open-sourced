package W;

import android.view.View;
import android.view.autofill.AutofillManager;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {
    public final View a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f3185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AutofillManager f3186c;

    public a(View view, f fVar) {
        this.a = view;
        this.f3185b = fVar;
        AutofillManager autofillManager = (AutofillManager) view.getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw new IllegalStateException("Autofill service could not be located.".toString());
        }
        this.f3186c = autofillManager;
        view.setImportantForAutofill(1);
    }
}
