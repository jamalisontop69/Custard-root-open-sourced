package L1;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class q extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f2190i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f2191j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(List list, boolean z2) {
        super(2);
        this.f2190i = list;
        this.f2191j = z2;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00de A[EDGE_INSN: B:52:0x00de->B:53:0x00df BREAK  A[LOOP:0: B:24:0x006a->B:35:0x009e]] */
    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        int i2;
        Object next;
        p050s1.f fVar;
        Object next2;
        String str;
        CharSequence charSequence = (CharSequence) obj;
        int iIntValue = ((Number) obj2).intValue();
        F1.j.e(charSequence, "$this$$receiver");
        List list = this.f2190i;
        boolean z2 = this.f2191j;
        if (z2 || list.size() != 1) {
            if (iIntValue < 0) {
                iIntValue = 0;
            }
            boolean z3 = charSequence instanceof String;
            int i3 = new I1.d(iIntValue, charSequence.length(), 1).f1721i;
            if (!z3) {
                if (iIntValue <= i3) {
                    int i4 = iIntValue;
                    while (true) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                i2 = i3;
                                next = null;
                                break;
                            }
                            next = it.next();
                            String str2 = (String) next;
                            i2 = i3;
                            if (i.k0(str2, 0, charSequence, i4, str2.length(), z2)) {
                                break;
                            }
                            i3 = i2;
                        }
                        String str3 = (String) next;
                        if (str3 == null) {
                            if (i4 == i2) {
                                fVar = null;
                                break;
                            }
                            i4++;
                            i3 = i2;
                        } else {
                            fVar = new p050s1.f(Integer.valueOf(i4), str3);
                            break;
                        }
                    }
                } else {
                    fVar = null;
                    break;
                }
            } else if (iIntValue <= i3) {
                while (true) {
                    Iterator it2 = list.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                        str = (String) next2;
                    } while (!p.U(str, 0, (String) charSequence, iIntValue, str.length(), z2));
                    String str4 = (String) next2;
                    if (str4 == null) {
                        if (iIntValue == i3) {
                            fVar = null;
                            break;
                        }
                        iIntValue++;
                    } else {
                        fVar = new p050s1.f(Integer.valueOf(iIntValue), str4);
                        break;
                    }
                }
            } else {
                fVar = null;
                break;
            }
        } else {
            int size = list.size();
            if (size == 0) {
                throw new NoSuchElementException("List is empty.");
            }
            if (size != 1) {
                throw new IllegalArgumentException("List has more than one element.");
            }
            String str5 = (String) list.get(0);
            int iF0 = i.f0(charSequence, str5, iIntValue, false, 4);
            if (iF0 < 0) {
                fVar = null;
                break;
            }
            fVar = new p050s1.f(Integer.valueOf(iF0), str5);
        }
        if (fVar == null) {
            return null;
        }
        return new p050s1.f(fVar.f6499h, Integer.valueOf(((String) fVar.f6500i).length()));
    }
}
