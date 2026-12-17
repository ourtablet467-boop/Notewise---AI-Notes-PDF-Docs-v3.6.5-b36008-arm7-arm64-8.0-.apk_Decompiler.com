package oa;

import android.util.TypedValue;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class s0 {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static u4.p0 a(TypedValue value, u4.p0 p0Var, u4.p0 expectedNavType, String str, String foundType) throws XmlPullParserException {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(expectedNavType, "expectedNavType");
        Intrinsics.checkNotNullParameter(foundType, "foundType");
        if (p0Var == null || p0Var == expectedNavType) {
            return p0Var == null ? expectedNavType : p0Var;
        }
        StringBuilder sbY = k2.a.Y("Type is ", str, " but found ", foundType, ": ");
        sbY.append(value.data);
        throw new XmlPullParserException(sbY.toString());
    }
}
