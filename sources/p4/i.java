package p4;

import androidx.media3.common.ParserException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;
import n2.d0;
import n2.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    static {
        Pattern.compile("^NOTE([ \t].*)?$");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static float a(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static long b(String str) {
        String str2 = d0.f29648a;
        String[] strArrSplit = str.split("\\.", 2);
        long j11 = 0;
        for (String str3 : strArrSplit[0].split(":", -1)) {
            j11 = (j11 * 60) + Long.parseLong(str3);
        }
        long j12 = j11 * 1000;
        if (strArrSplit.length == 2) {
            String strTrim = strArrSplit[1].trim();
            if (strTrim.length() != 3) {
                throw new IllegalArgumentException("Expected 3 decimal places, got: ".concat(strTrim));
            }
            j12 += Long.parseLong(strTrim);
        }
        return j12 * 1000;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void c(r rVar) {
        int i11 = rVar.f29711b;
        Charset charset = StandardCharsets.UTF_8;
        String strN = rVar.n(charset);
        if (strN == null || !strN.startsWith("WEBVTT")) {
            rVar.M(i11);
            throw ParserException.a("Expected WEBVTT. Got " + rVar.n(charset), null);
        }
    }
}
