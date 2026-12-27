package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class[] f4244f = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};
    public final LinkedHashMap a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f4245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f4246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f4247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p041o1.d f4248e;

    public G(HashMap map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.a = linkedHashMap;
        this.f4245b = new LinkedHashMap();
        this.f4246c = new LinkedHashMap();
        this.f4247d = new LinkedHashMap();
        this.f4248e = new F(this, 0);
        linkedHashMap.putAll(map);
    }

    public static Bundle a(G g2) {
        Map mapSingletonMap;
        F1.j.e(g2, "this$0");
        LinkedHashMap linkedHashMap = g2.f4245b;
        F1.j.e(linkedHashMap, "<this>");
        int size = linkedHashMap.size();
        if (size == 0) {
            mapSingletonMap = p053t1.u.f6912h;
        } else if (size != 1) {
            mapSingletonMap = new LinkedHashMap(linkedHashMap);
        } else {
            Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
            mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
            F1.j.d(mapSingletonMap, "with(...)");
        }
        Iterator it = mapSingletonMap.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            LinkedHashMap linkedHashMap2 = g2.a;
            int i2 = 0;
            if (!zHasNext) {
                Set<String> setKeySet = linkedHashMap2.keySet();
                ArrayList arrayList = new ArrayList(setKeySet.size());
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                for (String str : setKeySet) {
                    arrayList.add(str);
                    arrayList2.add(linkedHashMap2.get(str));
                }
                p050s1.f[] fVarArr = {new p050s1.f("keys", arrayList), new p050s1.f("values", arrayList2)};
                Bundle bundle = new Bundle(2);
                while (i2 < 2) {
                    p050s1.f fVar = fVarArr[i2];
                    String str2 = (String) fVar.f6499h;
                    Object obj = fVar.f6500i;
                    if (obj == null) {
                        bundle.putString(str2, null);
                    } else if (obj instanceof Boolean) {
                        bundle.putBoolean(str2, ((Boolean) obj).booleanValue());
                    } else if (obj instanceof Byte) {
                        bundle.putByte(str2, ((Number) obj).byteValue());
                    } else if (obj instanceof Character) {
                        bundle.putChar(str2, ((Character) obj).charValue());
                    } else if (obj instanceof Double) {
                        bundle.putDouble(str2, ((Number) obj).doubleValue());
                    } else if (obj instanceof Float) {
                        bundle.putFloat(str2, ((Number) obj).floatValue());
                    } else if (obj instanceof Integer) {
                        bundle.putInt(str2, ((Number) obj).intValue());
                    } else if (obj instanceof Long) {
                        bundle.putLong(str2, ((Number) obj).longValue());
                    } else if (obj instanceof Short) {
                        bundle.putShort(str2, ((Number) obj).shortValue());
                    } else if (obj instanceof Bundle) {
                        bundle.putBundle(str2, (Bundle) obj);
                    } else if (obj instanceof CharSequence) {
                        bundle.putCharSequence(str2, (CharSequence) obj);
                    } else if (obj instanceof Parcelable) {
                        bundle.putParcelable(str2, (Parcelable) obj);
                    } else if (obj instanceof boolean[]) {
                        bundle.putBooleanArray(str2, (boolean[]) obj);
                    } else if (obj instanceof byte[]) {
                        bundle.putByteArray(str2, (byte[]) obj);
                    } else if (obj instanceof char[]) {
                        bundle.putCharArray(str2, (char[]) obj);
                    } else if (obj instanceof double[]) {
                        bundle.putDoubleArray(str2, (double[]) obj);
                    } else if (obj instanceof float[]) {
                        bundle.putFloatArray(str2, (float[]) obj);
                    } else if (obj instanceof int[]) {
                        bundle.putIntArray(str2, (int[]) obj);
                    } else if (obj instanceof long[]) {
                        bundle.putLongArray(str2, (long[]) obj);
                    } else if (obj instanceof short[]) {
                        bundle.putShortArray(str2, (short[]) obj);
                    } else if (obj instanceof Object[]) {
                        Class<?> componentType = obj.getClass().getComponentType();
                        F1.j.b(componentType);
                        if (Parcelable.class.isAssignableFrom(componentType)) {
                            bundle.putParcelableArray(str2, (Parcelable[]) obj);
                        } else if (String.class.isAssignableFrom(componentType)) {
                            bundle.putStringArray(str2, (String[]) obj);
                        } else if (CharSequence.class.isAssignableFrom(componentType)) {
                            bundle.putCharSequenceArray(str2, (CharSequence[]) obj);
                        } else {
                            if (!Serializable.class.isAssignableFrom(componentType)) {
                                throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str2 + '\"');
                            }
                            bundle.putSerializable(str2, (Serializable) obj);
                        }
                    } else if (obj instanceof Serializable) {
                        bundle.putSerializable(str2, (Serializable) obj);
                    } else if (obj instanceof IBinder) {
                        bundle.putBinder(str2, (IBinder) obj);
                    } else if (obj instanceof Size) {
                        Z0.a.a(bundle, str2, (Size) obj);
                    } else {
                        if (!(obj instanceof SizeF)) {
                            throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str2 + '\"');
                        }
                        Z0.a.b(bundle, str2, (SizeF) obj);
                    }
                    i2++;
                }
                return bundle;
            }
            Map.Entry entry2 = (Map.Entry) it.next();
            String str3 = (String) entry2.getKey();
            Object objA = ((p041o1.d) entry2.getValue()).a();
            F1.j.e(str3, "key");
            if (objA != null) {
                Class[] clsArr = f4244f;
                while (true) {
                    if (i2 >= 29) {
                        throw new IllegalArgumentException("Can't put value with type " + objA.getClass() + " into saved state");
                    }
                    Class cls = clsArr[i2];
                    F1.j.b(cls);
                    if (cls.isInstance(objA)) {
                        break;
                    }
                    i2++;
                }
            }
            g2.f4246c.get(str3);
            linkedHashMap2.put(str3, objA);
            P1.s sVar = (P1.s) g2.f4247d.get(str3);
            if (sVar != null) {
                P1.K k2 = (P1.K) sVar;
                if (objA == null) {
                    objA = Q1.c.f2542b;
                }
                k2.j(null, objA);
            }
        }
    }

    public G() {
        this.a = new LinkedHashMap();
        this.f4245b = new LinkedHashMap();
        this.f4246c = new LinkedHashMap();
        this.f4247d = new LinkedHashMap();
        this.f4248e = new F(this, 0);
    }
}
