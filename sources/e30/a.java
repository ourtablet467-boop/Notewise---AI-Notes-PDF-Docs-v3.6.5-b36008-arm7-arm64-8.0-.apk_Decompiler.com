package e30;

import com.huawei.hms.network.inner.api.PolicyNetworkService;
import java.util.HashMap;
import k30.e;
import k30.f;
import k30.h;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f17704a;

    static {
        HashMap map = new HashMap();
        map.put(PolicyNetworkService.ProfileConstants.DEFAULT, k30.c.f25771a);
        map.put("sum", h.f25778a);
        map.put("last_value", f.f25776a);
        map.put("drop", k30.d.f25773a);
        e eVar = e.f25774b;
        map.put("explicit_bucket_histogram", eVar);
        map.put("base2_exponential_bucket_histogram", k30.b.f25770a);
        HashMap map2 = new HashMap();
        f17704a = map2;
        map2.put(k30.c.class, PolicyNetworkService.ProfileConstants.DEFAULT);
        map2.put(h.class, "sum");
        map2.put(f.class, "last_value");
        map2.put(k30.d.class, "drop");
        map2.put(eVar.getClass(), "explicit_bucket_histogram");
        map2.put(k30.b.class, "base2_exponential_bucket_histogram");
    }

    public static String a(c30.b bVar) {
        String str = (String) f17704a.get(bVar.getClass());
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Unrecognized aggregation ".concat(bVar.getClass().getName()));
    }
}
