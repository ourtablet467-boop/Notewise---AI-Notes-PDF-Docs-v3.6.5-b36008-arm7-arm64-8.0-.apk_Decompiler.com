package x00;

import io.realm.v1;
import java.util.regex.Pattern;
import na.rf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f44778e = Pattern.compile("`+");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f44779f = Pattern.compile("^`+");

    @Override // x00.h
    public final v1 b() {
        String strA;
        String strA2 = a(f44779f);
        if (strA2 == null) {
            return null;
        }
        int i11 = this.f44787d;
        do {
            strA = a(f44778e);
            if (strA == null) {
                this.f44787d = i11;
                return f(strA2);
            }
        } while (!strA.equals(strA2));
        r60.d dVar = new r60.d();
        String strReplace = this.f44786c.substring(i11, this.f44787d - strA2.length()).replace('\n', ' ');
        if (strReplace.length() >= 3 && strReplace.charAt(0) == ' ' && strReplace.charAt(strReplace.length() - 1) == ' ') {
            int length = strReplace.length();
            if (rf.b(' ', 0, length, strReplace) != length) {
                strReplace = df.f.h(1, 1, strReplace);
            }
        }
        dVar.f37775g = strReplace;
        return dVar;
    }

    @Override // x00.h
    public final char d() {
        return '`';
    }
}
