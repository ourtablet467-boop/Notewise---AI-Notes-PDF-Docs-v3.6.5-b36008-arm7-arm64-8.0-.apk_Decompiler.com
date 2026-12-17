package pf;

import java.util.Arrays;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f35407d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35410c;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public s(String str, String str2) {
        String strSubstring = (str2 == null || !str2.startsWith("/topics/")) ? str2 : str2.substring(8);
        if (strSubstring == null || !f35407d.matcher(strSubstring).matches()) {
            throw new IllegalArgumentException(df.f.l("Invalid topic name: ", strSubstring, " does not match the allowed format [a-zA-Z0-9-_.~%]{1,900}."));
        }
        this.f35408a = strSubstring;
        this.f35409b = str;
        this.f35410c = xt.c.d(str, "!", str2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f35408a.equals(sVar.f35408a) && this.f35409b.equals(sVar.f35409b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f35409b, this.f35408a});
    }
}
