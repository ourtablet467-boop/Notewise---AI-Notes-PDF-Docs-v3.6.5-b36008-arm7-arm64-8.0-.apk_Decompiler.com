package tc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f40211c = Integer.numberOfLeadingZeros(31);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f40212d = new h("CharMatcher.whitespace()");

    @Override // tc.i
    public final boolean b(char c8) {
        return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c8) >>> f40211c) == c8;
    }
}
