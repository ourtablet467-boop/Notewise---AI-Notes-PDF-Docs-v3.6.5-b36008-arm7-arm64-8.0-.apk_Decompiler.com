package n50;

import java.io.Closeable;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class y0 extends z implements Closeable, AutoCloseable {
    static {
        ko.a0 safeCast = new ko.a0(29);
        y baseKey = z.f29898c;
        Intrinsics.checkNotNullParameter(baseKey, "baseKey");
        Intrinsics.checkNotNullParameter(safeCast, "safeCast");
        if (baseKey != null) {
            t40.h hVar = baseKey.f29897c;
        }
    }

    public abstract Executor w();
}
