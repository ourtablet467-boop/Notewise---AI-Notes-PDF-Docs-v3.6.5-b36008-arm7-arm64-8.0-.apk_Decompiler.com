package k50;

import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f25818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f25819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f25820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Charset f25821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile Charset f25822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile Charset f25823f;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        f25818a = charsetForName;
        Intrinsics.checkNotNullExpressionValue(Charset.forName("UTF-16"), "forName(...)");
        Charset charsetForName2 = Charset.forName("UTF-16BE");
        Intrinsics.checkNotNullExpressionValue(charsetForName2, "forName(...)");
        f25819b = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16LE");
        Intrinsics.checkNotNullExpressionValue(charsetForName3, "forName(...)");
        f25820c = charsetForName3;
        Intrinsics.checkNotNullExpressionValue(Charset.forName("US-ASCII"), "forName(...)");
        Charset charsetForName4 = Charset.forName("ISO-8859-1");
        Intrinsics.checkNotNullExpressionValue(charsetForName4, "forName(...)");
        f25821d = charsetForName4;
    }
}
