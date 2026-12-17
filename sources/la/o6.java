package la;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class o6 {
    public static void a(d60.d dVar, a60.a serializer, Object obj) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (serializer.getDescriptor().c()) {
            dVar.d(serializer, obj);
        } else if (obj == null) {
            dVar.f();
        } else {
            dVar.d(serializer, obj);
        }
    }
}
