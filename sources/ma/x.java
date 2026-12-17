package ma;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x f29090d = new x("", "", false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29093c;

    static {
        new x("\n", "  ", true);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public x(String str, String str2, boolean z5) {
        if (!str.matches("[\r\n]*")) {
            throw new IllegalArgumentException("Only combinations of \\n and \\r are allowed in newline.");
        }
        if (!str2.matches("[ \t]*")) {
            throw new IllegalArgumentException("Only combinations of spaces and tabs are allowed in indent.");
        }
        this.f29091a = str;
        this.f29092b = str2;
        this.f29093c = z5;
    }
}
