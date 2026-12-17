package la;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class h7 {
    public static final void a(LinkedHashMap linkedHashMap, String str, String str2) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        if (str2 != null) {
            linkedHashMap.put(str, str2);
        }
    }
}
