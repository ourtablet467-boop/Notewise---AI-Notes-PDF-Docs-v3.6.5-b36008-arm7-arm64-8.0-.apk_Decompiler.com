package oa;

import java.util.LinkedHashMap;
import jr.DA.SBbC;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v0 {
    public static String a(Class cls) {
        Intrinsics.checkNotNullParameter(cls, SBbC.rJvOVpxOXwcXh);
        LinkedHashMap linkedHashMap = u4.t0.f40936b;
        String strValue = (String) linkedHashMap.get(cls);
        if (strValue == null) {
            u4.r0 r0Var = (u4.r0) cls.getAnnotation(u4.r0.class);
            strValue = r0Var != null ? r0Var.value() : null;
            if (strValue == null || strValue.length() <= 0) {
                throw new IllegalArgumentException("No @Navigator.Name annotation found for ".concat(cls.getSimpleName()).toString());
            }
            linkedHashMap.put(cls, strValue);
        }
        Intrinsics.checkNotNull(strValue);
        return strValue;
    }
}
