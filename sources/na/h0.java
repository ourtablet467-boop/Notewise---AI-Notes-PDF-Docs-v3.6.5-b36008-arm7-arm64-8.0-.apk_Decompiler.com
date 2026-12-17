package na;

import java.io.Serializable;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class h0 {
    public static final Object a(k1.a aVar, k1.d key, Serializable serializable) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        aVar.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        Object objCopyOf = aVar.f25431a.get(key);
        if (objCopyOf instanceof byte[]) {
            byte[] bArr = (byte[]) objCopyOf;
            objCopyOf = Arrays.copyOf(bArr, bArr.length);
            Intrinsics.checkNotNullExpressionValue(objCopyOf, "copyOf(...)");
        }
        return objCopyOf == null ? serializable : objCopyOf;
    }
}
