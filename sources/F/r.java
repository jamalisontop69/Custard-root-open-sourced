package F;

import android.content.Context;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import konata.app.R;

/* JADX INFO: loaded from: classes.dex */
public final class r extends ViewGroup {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f737h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f738i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f739j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final A.z f740k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f741l;

    public r(Context context) {
        super(context);
        this.f737h = 5;
        ArrayList arrayList = new ArrayList();
        this.f738i = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f739j = arrayList2;
        this.f740k = new A.z(3);
        setClipChildren(false);
        u uVar = new u(context);
        addView(uVar);
        arrayList.add(uVar);
        arrayList2.add(uVar);
        this.f741l = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    public final u a(s sVar) {
        A.z zVar = this.f740k;
        u uVar = (u) ((LinkedHashMap) zVar.f88i).get(sVar);
        if (uVar != null) {
            return uVar;
        }
        ArrayList arrayList = this.f739j;
        F1.j.e(arrayList, "<this>");
        u uVar2 = (u) (arrayList.isEmpty() ? null : arrayList.remove(0));
        LinkedHashMap linkedHashMap = (LinkedHashMap) zVar.f88i;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) zVar.f89j;
        if (uVar2 == null) {
            int i2 = this.f741l;
            ArrayList arrayList2 = this.f738i;
            if (i2 > p053t1.m.Z(arrayList2)) {
                uVar2 = new u(getContext());
                addView(uVar2);
                arrayList2.add(uVar2);
            } else {
                uVar2 = (u) arrayList2.get(this.f741l);
                s sVar2 = (s) linkedHashMap2.get(uVar2);
                if (sVar2 != null) {
                    sVar2.z();
                    u uVar3 = (u) linkedHashMap.get(sVar2);
                    if (uVar3 != null) {
                    }
                    linkedHashMap.remove(sVar2);
                    uVar2.c();
                }
            }
            int i3 = this.f741l;
            if (i3 < this.f737h - 1) {
                this.f741l = i3 + 1;
            } else {
                this.f741l = 0;
            }
        }
        linkedHashMap.put(sVar, uVar2);
        linkedHashMap2.put(uVar2, sVar);
        return uVar2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }
}
