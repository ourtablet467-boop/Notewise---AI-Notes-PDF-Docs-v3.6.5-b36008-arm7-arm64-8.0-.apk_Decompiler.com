package na;

import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class ge {
    public static q40.c a(q40.c builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.g();
        builder.f36478d = true;
        return builder.f36477c > 0 ? builder : q40.c.f36475e;
    }

    public static q40.c b() {
        return new q40.c(10);
    }

    public static List c(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        Intrinsics.checkNotNullExpressionValue(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static void d(Object[] array, int i11) {
        Intrinsics.checkNotNullParameter(array, "array");
        if (i11 < array.length) {
            array[i11] = null;
        }
    }
}
