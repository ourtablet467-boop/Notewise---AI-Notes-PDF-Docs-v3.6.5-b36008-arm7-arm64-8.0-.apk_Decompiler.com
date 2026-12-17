package h6;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import la.t9;
import na.fe;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f22102b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f22103a;

    static {
        j jVar = new j(new LinkedHashMap());
        t9.c(jVar);
        f22102b = jVar;
    }

    public j(j other) {
        Intrinsics.checkNotNullParameter(other, "other");
        this.f22103a = new HashMap(other.f22103a);
    }

    public final int a() {
        Intrinsics.checkNotNullParameter("android_notif_id", SubscriberAttributeKt.JSON_NAME_KEY);
        Object obj = 0;
        Object obj2 = this.f22103a.get("android_notif_id");
        if (obj2 instanceof Integer) {
            obj = obj2;
        }
        return ((Number) obj).intValue();
    }

    public final long b(long j11) {
        Intrinsics.checkNotNullParameter(DiagnosticsEntry.TIMESTAMP_KEY, SubscriberAttributeKt.JSON_NAME_KEY);
        Object objValueOf = Long.valueOf(j11);
        Object obj = this.f22103a.get(DiagnosticsEntry.TIMESTAMP_KEY);
        if (obj instanceof Long) {
            objValueOf = obj;
        }
        return ((Number) objValueOf).longValue();
    }

    public final String c(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = this.f22103a.get(key);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final boolean d(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(String.class, "klass");
        Object obj = this.f22103a.get(key);
        return obj != null && String.class.isAssignableFrom(obj.getClass());
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007e  */
    public final boolean equals(Object obj) {
        boolean zAreEqual;
        if (this != obj) {
            if (obj != null && Intrinsics.areEqual(j.class, obj.getClass())) {
                HashMap map = ((j) obj).f22103a;
                HashMap map2 = this.f22103a;
                Set<String> setKeySet = map2.keySet();
                if (Intrinsics.areEqual(setKeySet, map.keySet())) {
                    for (String str : setKeySet) {
                        Object obj2 = map2.get(str);
                        Object obj3 = map.get(str);
                        if (obj2 == null || obj3 == null) {
                            zAreEqual = obj2 == obj3;
                        } else if (obj2 instanceof Object[]) {
                            Object[] objArr = (Object[]) obj2;
                            if (obj3 instanceof Object[]) {
                                zAreEqual = fe.b(objArr, (Object[]) obj3);
                            } else {
                                zAreEqual = Intrinsics.areEqual(obj2, obj3);
                            }
                        } else {
                            zAreEqual = Intrinsics.areEqual(obj2, obj3);
                        }
                        if (!zAreEqual) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 0;
        for (Map.Entry entry : this.f22103a.entrySet()) {
            Object value = entry.getValue();
            iHashCode += value instanceof Object[] ? Objects.hashCode(entry.getKey()) ^ Arrays.deepHashCode((Object[]) value) : entry.hashCode();
        }
        return iHashCode * 31;
    }

    public final String toString() {
        return a2.b.k(new StringBuilder("Data {"), p40.p.D(this.f22103a.entrySet(), null, null, null, new c60.k(8), 31), "}");
    }

    public j(LinkedHashMap values) {
        Intrinsics.checkNotNullParameter(values, "values");
        this.f22103a = new HashMap(values);
    }
}
