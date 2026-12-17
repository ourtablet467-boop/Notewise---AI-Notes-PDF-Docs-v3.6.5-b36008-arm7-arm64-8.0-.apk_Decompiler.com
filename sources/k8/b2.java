package k8;

import java.util.HashMap;
import jr.DA.SBbC;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f25914a;

    static {
        HashMap map = new HashMap(9);
        f25914a = map;
        map.put("xx-small", new d0(7, 0.694f));
        map.put("x-small", new d0(7, 0.833f));
        map.put("small", new d0(7, 10.0f));
        map.put("medium", new d0(7, 12.0f));
        map.put("large", new d0(7, 14.4f));
        map.put("x-large", new d0(7, 17.3f));
        map.put(SBbC.UhFmK, new d0(7, 20.7f));
        map.put("smaller", new d0(9, 83.33f));
        map.put("larger", new d0(9, 120.0f));
    }
}
