package yh;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f46394a = Pattern.compile("[0-9]*[a-z|A-Z]*[一-龥]*");

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        b(str, true);
    }

    public static void b(String str, boolean z5) {
        if (!TextUtils.isEmpty(str) && z5) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int length = str.length();
            int i11 = 1;
            if (1 == length) {
                String.valueOf('*');
                return;
            }
            StringBuilder sb2 = new StringBuilder(length);
            for (int i12 = 0; i12 < length; i12++) {
                char cCharAt = str.charAt(i12);
                if (f46394a.matcher(String.valueOf(cCharAt)).matches()) {
                    if (i11 % 2 == 0) {
                        cCharAt = '*';
                    }
                    i11++;
                }
                sb2.append(cCharAt);
            }
        }
    }
}
