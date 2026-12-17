package re;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f38134b = Pattern.compile("[~*/\\[\\]]");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final we.j f38135a;

    static {
        we.j jVar = we.j.f44210c;
    }

    public p(List list) {
        we.j jVar = we.j.f44210c;
        this.f38135a = list.isEmpty() ? we.j.f44213f : new we.j(list);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static p a(String str) {
        if (f38134b.matcher(str).find()) {
            throw new IllegalArgumentException("Use FieldPath.of() for field names containing '~*/[]'.");
        }
        try {
            return b(str.split("\\.", -1));
        } catch (IllegalArgumentException unused) {
            throw new IllegalArgumentException(df.f.l("Invalid field path (", str, "). Paths must not be empty, begin with '.', end with '.', or contain '..'"));
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static p b(String... strArr) {
        if (!(strArr.length > 0)) {
            throw new IllegalArgumentException("Invalid field path. Provided path must not be empty.");
        }
        int i11 = 0;
        while (i11 < strArr.length) {
            String str = strArr[i11];
            boolean z5 = (str == null || str.isEmpty()) ? false : true;
            StringBuilder sb2 = new StringBuilder("Invalid field name at argument ");
            i11++;
            sb2.append(i11);
            sb2.append(". Field names must not be null or empty.");
            String string = sb2.toString();
            Object[] objArr = new Object[0];
            if (!z5) {
                throw new IllegalArgumentException(String.format(string, objArr));
            }
        }
        return new p(Arrays.asList(strArr));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        return this.f38135a.equals(((p) obj).f38135a);
    }

    public final int hashCode() {
        return this.f38135a.hashCode();
    }

    public final String toString() {
        return this.f38135a.c();
    }
}
