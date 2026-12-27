package D0;

import java.text.CharacterIterator;

/* JADX INFO: loaded from: classes.dex */
public final class l implements CharacterIterator {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CharSequence f631h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f633j;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f632i = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f634k = 0;

    public l(CharSequence charSequence, int i2) {
        this.f631h = charSequence;
        this.f633j = i2;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i2 = this.f634k;
        if (i2 == this.f633j) {
            return (char) 65535;
        }
        return this.f631h.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.f634k = this.f632i;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return this.f632i;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.f633j;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.f634k;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i2 = this.f632i;
        int i3 = this.f633j;
        if (i2 == i3) {
            this.f634k = i3;
            return (char) 65535;
        }
        int i4 = i3 - 1;
        this.f634k = i4;
        return this.f631h.charAt(i4);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i2 = this.f634k + 1;
        this.f634k = i2;
        int i3 = this.f633j;
        if (i2 < i3) {
            return this.f631h.charAt(i2);
        }
        this.f634k = i3;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i2 = this.f634k;
        if (i2 <= this.f632i) {
            return (char) 65535;
        }
        int i3 = i2 - 1;
        this.f634k = i3;
        return this.f631h.charAt(i3);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i2) {
        if (i2 > this.f633j || this.f632i > i2) {
            throw new IllegalArgumentException("invalid position");
        }
        this.f634k = i2;
        return current();
    }
}
