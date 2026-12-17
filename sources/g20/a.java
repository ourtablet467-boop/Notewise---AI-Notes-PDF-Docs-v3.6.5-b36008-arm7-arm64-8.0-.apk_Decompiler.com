package g20;

import com.huawei.hms.network.embedded.g1;
import com.huawei.hms.network.embedded.o1;
import es.g;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f19849a = Collections.unmodifiableSet(new HashSet(Arrays.asList(Integer.valueOf(g1.f12183i), 502, 503, Integer.valueOf(o1.f13067g))));

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        hashSet.add(4);
        hashSet.add(8);
        hashSet.add(10);
        hashSet.add(11);
        hashSet.add(14);
        hashSet.add(15);
        Collections.unmodifiableSet((Set) hashSet.stream().map(new g(20)).collect(Collectors.toSet()));
    }
}
