package t4;

import android.text.Html;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f39807a = Pattern.compile("(&#13;)?&#10;");

    public static String a(CharSequence charSequence) {
        return f39807a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }
}
