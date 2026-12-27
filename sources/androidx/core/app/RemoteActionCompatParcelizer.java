package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import p047r1.a;
import p047r1.b;
import p047r1.c;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        c cVarG = remoteActionCompat.a;
        if (aVar.e(1)) {
            cVarG = aVar.g();
        }
        remoteActionCompat.a = (IconCompat) cVarG;
        CharSequence charSequence = remoteActionCompat.f4219b;
        if (aVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f6340e);
        }
        remoteActionCompat.f4219b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f4220c;
        if (aVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f6340e);
        }
        remoteActionCompat.f4220c = charSequence2;
        remoteActionCompat.f4221d = (PendingIntent) aVar.f(remoteActionCompat.f4221d, 4);
        boolean z2 = remoteActionCompat.f4222e;
        if (aVar.e(5)) {
            z2 = ((b) aVar).f6340e.readInt() != 0;
        }
        remoteActionCompat.f4222e = z2;
        boolean z3 = remoteActionCompat.f4223f;
        if (aVar.e(6)) {
            z3 = ((b) aVar).f6340e.readInt() != 0;
        }
        remoteActionCompat.f4223f = z3;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        aVar.h(1);
        aVar.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.f4219b;
        aVar.h(2);
        Parcel parcel = ((b) aVar).f6340e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f4220c;
        aVar.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.f4221d;
        aVar.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z2 = remoteActionCompat.f4222e;
        aVar.h(5);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = remoteActionCompat.f4223f;
        aVar.h(6);
        parcel.writeInt(z3 ? 1 : 0);
    }
}
