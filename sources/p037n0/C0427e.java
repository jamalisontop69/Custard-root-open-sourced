package p037n0;

import A.z;
import S1.b;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import java.util.ArrayList;
import p003b0.c;
import p055u0.C0618u;

/* JADX INFO: renamed from: n0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0427e {
    public long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseLongArray f5690b = new SparseLongArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseBooleanArray f5691c = new SparseBooleanArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f5692d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5693e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5694f = -1;

    /* JADX WARN: Code duplicated, block: B:100:0x01be  */
    /* JADX WARN: Code duplicated, block: B:86:0x0168  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a9  */
    public final z a(MotionEvent motionEvent, x xVar) {
        int i2;
        int i3;
        long jValueAt;
        long jA;
        long jF;
        int i4;
        int historySize;
        int i5;
        char c2;
        char c3;
        long jV;
        float historicalX;
        int actionMasked = motionEvent.getActionMasked();
        SparseLongArray sparseLongArray = this.f5690b;
        SparseBooleanArray sparseBooleanArray = this.f5691c;
        if (actionMasked == 3 || actionMasked == 4) {
            sparseLongArray.clear();
            sparseBooleanArray.clear();
            return null;
        }
        if (motionEvent.getPointerCount() == 1) {
            int toolType = motionEvent.getToolType(0);
            int source = motionEvent.getSource();
            if (toolType != this.f5693e || source != this.f5694f) {
                this.f5693e = toolType;
                this.f5694f = source;
                sparseBooleanArray.clear();
                sparseLongArray.clear();
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        long j2 = 1;
        if (actionMasked2 == 0 || actionMasked2 == 5) {
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            if (sparseLongArray.indexOfKey(pointerId) < 0) {
                long j3 = this.a;
                this.a = j3 + 1;
                sparseLongArray.put(pointerId, j3);
                if (motionEvent.getToolType(actionIndex) == 3) {
                    sparseBooleanArray.put(pointerId, true);
                }
            }
        } else if (actionMasked2 == 9) {
            int pointerId2 = motionEvent.getPointerId(0);
            if (sparseLongArray.indexOfKey(pointerId2) < 0) {
                long j4 = this.a;
                this.a = j4 + 1;
                sparseLongArray.put(pointerId2, j4);
            }
        }
        boolean z2 = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        boolean z3 = actionMasked == 8;
        if (z2) {
            i2 = 1;
            sparseBooleanArray.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        } else {
            i2 = 1;
        }
        int actionIndex2 = actionMasked != i2 ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        ArrayList arrayList = this.f5692d;
        arrayList.clear();
        int pointerCount = motionEvent.getPointerCount();
        int i6 = 0;
        while (i6 < pointerCount) {
            boolean z4 = (z2 || i6 == actionIndex2 || (z3 && motionEvent.getButtonState() == 0)) ? false : true;
            int pointerId3 = motionEvent.getPointerId(i6);
            int iIndexOfKey = sparseLongArray.indexOfKey(pointerId3);
            if (iIndexOfKey >= 0) {
                jValueAt = sparseLongArray.valueAt(iIndexOfKey);
            } else {
                long j5 = this.a;
                this.a = j5 + j2;
                sparseLongArray.put(pointerId3, j5);
                jValueAt = j5;
            }
            float pressure = motionEvent.getPressure(i6);
            long jA2 = c.a(b.v(motionEvent.getX(i6), motionEvent.getY(i6)), 0.0f, 3);
            if (i6 == 0) {
                jA = b.v(motionEvent.getRawX(), motionEvent.getRawY());
                jF = ((C0618u) xVar).F(jA);
            } else {
                jA = C0428f.a.a(motionEvent, i6);
                jF = ((C0618u) xVar).F(jA);
            }
            long j6 = jA;
            long j7 = jF;
            int toolType2 = motionEvent.getToolType(i6);
            if (toolType2 != 0) {
                if (toolType2 == 1) {
                    i4 = 1;
                } else if (toolType2 == 2) {
                    i4 = 3;
                } else if (toolType2 == 3) {
                    i4 = 2;
                } else if (toolType2 == 4) {
                    i4 = 4;
                }
                ArrayList arrayList2 = new ArrayList(motionEvent.getHistorySize());
                historySize = motionEvent.getHistorySize();
                for (i5 = 0; i5 < historySize; i5++) {
                    historicalX = motionEvent.getHistoricalX(i6, i5);
                    float historicalY = motionEvent.getHistoricalY(i6, i5);
                    if (Float.isInfinite(historicalX) && !Float.isNaN(historicalX) && !Float.isInfinite(historicalY) && !Float.isNaN(historicalY)) {
                        long jV2 = b.v(historicalX, historicalY);
                        arrayList2.add(new C0426d(motionEvent.getHistoricalEventTime(i5), jV2, jV2));
                    }
                }
                if (motionEvent.getActionMasked() == 8) {
                    c2 = '\n';
                    c3 = '\t';
                    jV = b.v(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
                } else {
                    c2 = '\n';
                    c3 = '\t';
                    jV = 0;
                }
                arrayList.add(new u(jValueAt, motionEvent.getEventTime(), j6, j7, z4, pressure, i4, sparseBooleanArray.get(motionEvent.getPointerId(i6), false), arrayList2, jV, jA2));
                i6++;
                z2 = z2;
                z3 = z3;
                j2 = 1;
            }
            i4 = 0;
            ArrayList arrayList3 = new ArrayList(motionEvent.getHistorySize());
            historySize = motionEvent.getHistorySize();
            while (i5 < historySize) {
                historicalX = motionEvent.getHistoricalX(i6, i5);
                float historicalY2 = motionEvent.getHistoricalY(i6, i5);
                if (Float.isInfinite(historicalX)) {
                }
            }
            if (motionEvent.getActionMasked() == 8) {
                c2 = '\n';
                c3 = '\t';
                jV = b.v(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
            } else {
                c2 = '\n';
                c3 = '\t';
                jV = 0;
            }
            arrayList.add(new u(jValueAt, motionEvent.getEventTime(), j6, j7, z4, pressure, i4, sparseBooleanArray.get(motionEvent.getPointerId(i6), false), arrayList3, jV, jA2));
            i6++;
            z2 = z2;
            z3 = z3;
            j2 = 1;
        }
        int actionMasked3 = motionEvent.getActionMasked();
        if (actionMasked3 == 1 || actionMasked3 == 6) {
            int pointerId4 = motionEvent.getPointerId(motionEvent.getActionIndex());
            i3 = 0;
            if (!sparseBooleanArray.get(pointerId4, false)) {
                sparseLongArray.delete(pointerId4);
                sparseBooleanArray.delete(pointerId4);
            }
        } else {
            i3 = 0;
        }
        if (sparseLongArray.size() > motionEvent.getPointerCount()) {
            for (int size = sparseLongArray.size() - 1; -1 < size; size--) {
                int iKeyAt = sparseLongArray.keyAt(size);
                int pointerCount2 = motionEvent.getPointerCount();
                int i7 = i3;
                while (true) {
                    if (i7 >= pointerCount2) {
                        sparseLongArray.removeAt(size);
                        sparseBooleanArray.delete(iKeyAt);
                        break;
                    }
                    if (motionEvent.getPointerId(i7) == iKeyAt) {
                        break;
                    }
                    i7++;
                }
            }
        }
        motionEvent.getEventTime();
        return new z(arrayList, 12, motionEvent);
    }
}
