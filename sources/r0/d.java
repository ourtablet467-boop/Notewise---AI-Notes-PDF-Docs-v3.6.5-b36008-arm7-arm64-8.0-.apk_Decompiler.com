package r0;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f37218b = new d(new e(new LocaleList(new Locale[0])));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f37219a;

    public d(e eVar) {
        this.f37219a = eVar;
    }

    public static d a(String str) {
        if (str == null || str.isEmpty()) {
            return f37218b;
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i11 = 0; i11 < length; i11++) {
            String str2 = strArrSplit[i11];
            int i12 = c.f37217a;
            localeArr[i11] = Locale.forLanguageTag(str2);
        }
        return new d(new e(new LocaleList(localeArr)));
    }

    public final Locale b(int i11) {
        return this.f37219a.f37220a.get(i11);
    }

    public final int c() {
        return this.f37219a.f37220a.size();
    }

    public final String d() {
        return this.f37219a.f37220a.toLanguageTags();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            if (this.f37219a.equals(((d) obj).f37219a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f37219a.f37220a.hashCode();
    }

    public final String toString() {
        return this.f37219a.f37220a.toString();
    }
}
