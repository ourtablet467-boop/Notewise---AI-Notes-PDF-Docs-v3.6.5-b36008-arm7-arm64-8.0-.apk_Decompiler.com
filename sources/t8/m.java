package t8;

import com.huawei.hms.network.embedded.m0;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m implements v8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40160a;

    @Override // n40.a
    public final Object get() {
        switch (this.f40160a) {
            case 0:
                return new r6.b(Executors.newSingleThreadExecutor(), 1);
            default:
                ff.f fVar = new ff.f(6);
                HashMap map = new HashMap();
                Set set = Collections.EMPTY_SET;
                if (set == null) {
                    throw new NullPointerException("Null flags");
                }
                map.put(q8.d.f36681b, new z8.b(30000L, m0.f12788j, set));
                if (set == null) {
                    throw new NullPointerException("Null flags");
                }
                map.put(q8.d.f36683d, new z8.b(1000L, m0.f12788j, set));
                if (set == null) {
                    throw new NullPointerException("Null flags");
                }
                Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(z8.c.f47806c)));
                if (setUnmodifiableSet == null) {
                    throw new NullPointerException("Null flags");
                }
                map.put(q8.d.f36682c, new z8.b(m0.f12788j, m0.f12788j, setUnmodifiableSet));
                if (map.keySet().size() < q8.d.values().length) {
                    throw new IllegalStateException("Not all priorities have been configured");
                }
                new HashMap();
                return new z8.a(fVar, map);
        }
    }
}
