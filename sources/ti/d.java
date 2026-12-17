package ti;

import com.huawei.hms.mlsdk.objects.internal.client.GQfX.kcUYe;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p40.m;
import p40.p;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements b {
    public static final a Companion = new a(null);
    private static String indent = "";
    private final Map<Class<?>, List<e>> serviceMap;

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getIndent() {
            return d.indent;
        }

        public final void setIndent(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            d.indent = str;
        }

        private a() {
        }
    }

    public d(List<? extends e> registrations) {
        Intrinsics.checkNotNullParameter(registrations, "registrations");
        this.serviceMap = new LinkedHashMap();
        for (e eVar : registrations) {
            for (Class<?> cls : eVar.getServices()) {
                if (this.serviceMap.containsKey(cls)) {
                    List<e> list = this.serviceMap.get(cls);
                    Intrinsics.checkNotNull(list);
                    list.add(eVar);
                } else {
                    this.serviceMap.put(cls, m.h(eVar));
                }
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // ti.b
    public <T> List<T> getAllServices(Class<T> c8) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(c8, "c");
        synchronized (this.serviceMap) {
            try {
                arrayList = new ArrayList();
                if (this.serviceMap.containsKey(c8)) {
                    Map<Class<?>, List<e>> map = this.serviceMap;
                    Intrinsics.checkNotNull(map);
                    List<e> list = map.get(c8);
                    Intrinsics.checkNotNull(list);
                    for (e eVar : list) {
                        Object objResolve = eVar.resolve(this);
                        if (objResolve == null) {
                            throw new Exception("Could not instantiate service: " + eVar);
                        }
                        arrayList.add(objResolve);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return arrayList;
    }

    public final /* synthetic */ <T> List<T> getAllServices$com_onesignal_core() {
        Intrinsics.reifiedOperationMarker(4, "T");
        return getAllServices(Object.class);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // ti.b
    public <T> T getService(Class<T> c8) throws Exception {
        Intrinsics.checkNotNullParameter(c8, "c");
        T t10 = (T) getServiceOrNull(c8);
        if (t10 != null) {
            return t10;
        }
        throw new Exception("Service " + c8 + " could not be instantiated");
    }

    public final /* synthetic */ <T> T getService$com_onesignal_core() {
        Intrinsics.reifiedOperationMarker(4, kcUYe.WitTJJdmt);
        return (T) getService(Object.class);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // ti.b
    public <T> T getServiceOrNull(Class<T> c8) {
        T t10;
        e eVar;
        Intrinsics.checkNotNullParameter(c8, "c");
        synchronized (this.serviceMap) {
            try {
                List<e> list = this.serviceMap.get(c8);
                t10 = (list == null || (eVar = (e) p.E(list)) == null) ? null : (T) eVar.resolve(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t10;
    }

    public final /* synthetic */ <T> T getServiceOrNull$com_onesignal_core() {
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) getServiceOrNull(Object.class);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // ti.b
    public <T> boolean hasService(Class<T> c8) {
        boolean zContainsKey;
        Intrinsics.checkNotNullParameter(c8, "c");
        synchronized (this.serviceMap) {
            try {
                zContainsKey = this.serviceMap.containsKey(c8);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zContainsKey;
    }

    public final /* synthetic */ <T> boolean hasService$com_onesignal_core() {
        Intrinsics.reifiedOperationMarker(4, "T");
        return hasService(Object.class);
    }
}
