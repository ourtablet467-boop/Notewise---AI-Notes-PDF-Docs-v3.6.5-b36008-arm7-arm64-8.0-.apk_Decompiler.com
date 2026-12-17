package k50;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ko.b0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Pattern f25845b;

    public i(Pattern nativePattern) {
        Intrinsics.checkNotNullParameter(nativePattern, "nativePattern");
        this.f25845b = nativePattern;
    }

    public static b0 a(i iVar, String input) {
        iVar.getClass();
        Intrinsics.checkNotNullParameter(input, "input");
        Matcher matcher = iVar.f25845b.matcher(input);
        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        if (matcher.find(0)) {
            return new b0(matcher, input);
        }
        return null;
    }

    public final b0 b(int i11, String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        Matcher matcherRegion = this.f25845b.matcher(input).useAnchoringBounds(false).useTransparentBounds(true).region(i11, input.length());
        if (!matcherRegion.lookingAt()) {
            return null;
        }
        Intrinsics.checkNotNull(matcherRegion);
        return new b0(matcherRegion, input);
    }

    public final b0 c(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        Matcher matcher = this.f25845b.matcher(input);
        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        if (matcher.matches()) {
            return new b0(matcher, input);
        }
        return null;
    }

    public final boolean d(CharSequence input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return this.f25845b.matcher(input).matches();
    }

    public final String toString() {
        String string = this.f25845b.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i(String pattern) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        this(patternCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i(String pattern, int i11) {
        j option = j.IGNORE_CASE;
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        Intrinsics.checkNotNullParameter(option, "option");
        Pattern patternCompile = Pattern.compile(pattern, 66);
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        this(patternCompile);
    }
}
