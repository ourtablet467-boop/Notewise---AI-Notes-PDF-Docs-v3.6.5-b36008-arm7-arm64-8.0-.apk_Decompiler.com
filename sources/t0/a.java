package t0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f39462e = new byte[1792];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f39463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f39465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char f39466d;

    static {
        for (int i11 = 0; i11 < 1792; i11++) {
            f39462e[i11] = Character.getDirectionality(i11);
        }
    }

    public a(CharSequence charSequence) {
        this.f39463a = charSequence;
        this.f39464b = charSequence.length();
    }

    public final byte a() {
        int i11 = this.f39465c - 1;
        CharSequence charSequence = this.f39463a;
        char cCharAt = charSequence.charAt(i11);
        this.f39466d = cCharAt;
        if (Character.isLowSurrogate(cCharAt)) {
            int iCodePointBefore = Character.codePointBefore(charSequence, this.f39465c);
            this.f39465c -= Character.charCount(iCodePointBefore);
            return Character.getDirectionality(iCodePointBefore);
        }
        this.f39465c--;
        char c8 = this.f39466d;
        return c8 < 1792 ? f39462e[c8] : Character.getDirectionality(c8);
    }
}
