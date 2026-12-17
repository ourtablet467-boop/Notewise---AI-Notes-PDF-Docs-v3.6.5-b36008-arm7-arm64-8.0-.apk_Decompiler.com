package r70;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends a {
    @Override // r70.a
    public final List b(Executor executor) {
        return Arrays.asList(new j(0), new o(executor));
    }

    @Override // r70.a
    public final List c() {
        return Collections.singletonList(new b(1));
    }
}
