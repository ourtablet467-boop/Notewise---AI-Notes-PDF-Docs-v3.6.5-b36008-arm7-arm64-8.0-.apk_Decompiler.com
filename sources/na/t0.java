package na;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class t0 {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void a(int i11) {
        if (2 > i11 || i11 >= 37) {
            StringBuilder sbM = a2.b.m(i11, "radix ", " was not in valid range ");
            sbM.append(new h50.f(2, 36, 1));
            throw new IllegalArgumentException(sbM.toString());
        }
    }

    public static final boolean b(char c8, char c11, boolean z5) {
        if (c8 == c11) {
            return true;
        }
        if (!z5) {
            return false;
        }
        char upperCase = Character.toUpperCase(c8);
        char upperCase2 = Character.toUpperCase(c11);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static final boolean c(char c8) {
        return Character.isWhitespace(c8) || Character.isSpaceChar(c8);
    }
}
