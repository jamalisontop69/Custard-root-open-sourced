package p052t0;

import p030l.AbstractC0382j;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class C {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[5];
        System.arraycopy(AbstractC0382j.a, 0, iArr, 0, 5);
        int[] iArr2 = new int[iArr.length];
        try {
            iArr2[4] = 1;
        } catch (NoSuchFieldError unused) {
        }
        a = iArr2;
    }
}
