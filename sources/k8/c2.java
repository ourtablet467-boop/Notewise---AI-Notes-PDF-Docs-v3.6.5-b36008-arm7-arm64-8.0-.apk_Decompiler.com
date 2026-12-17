package k8;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f25926a;

    static {
        HashMap map = new HashMap(13);
        f25926a = map;
        map.put("normal", 400);
        map.put("bold", 700);
        k2.a.d0(1, map, "bolder", -1, "lighter");
        k2.a.d0(100, map, "100", 200, "200");
        map.put("300", 300);
        map.put("400", 400);
        k2.a.d0(500, map, "500", com.huawei.hms.network.embedded.q0.f13307q, "600");
        k2.a.h0(map, "700", 700, 800, "800");
        map.put("900", 900);
    }
}
