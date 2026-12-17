package t00;

import io.realm.v1;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends x00.h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f39493f = Pattern.compile("(?<!\\\\)(\\$+)(.+?)(?<!\\\\)\\1");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f39494g = Pattern.compile("\\\\\\(([\\s\\S]+?)\\\\\\)|\\\\\\[([\\s\\S]+?)\\\\\\]");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f39495e;

    public g(int i11) {
        this.f39495e = i11;
    }

    @Override // x00.h
    public final v1 b() {
        int i11;
        int i12 = this.f39495e;
        String strA = a(i12 == 1 ? f39493f : f39494g);
        if (strA == null) {
            return null;
        }
        if (i12 == 1) {
            i11 = 0;
            while (i11 < strA.length() && strA.charAt(i11) == '$') {
                i11++;
            }
        } else {
            i11 = 2;
        }
        if (i11 <= 0 || strA.length() < i11 * 2) {
            return f(strA);
        }
        int length = strA.length() - i11;
        return i11 >= length ? f(strA) : new h(strA.substring(i11, length));
    }

    @Override // x00.h
    public final char d() {
        return this.f39495e == 2 ? '\\' : '$';
    }
}
