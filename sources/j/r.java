package j;

import android.content.res.Configuration;
import android.os.LocaleList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (!locales.equals(locales2)) {
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }
    }

    public static r0.d b(Configuration configuration) {
        return r0.d.a(configuration.getLocales().toLanguageTags());
    }

    public static void c(r0.d dVar) {
        LocaleList.setDefault(LocaleList.forLanguageTags(dVar.d()));
    }

    public static void d(Configuration configuration, r0.d dVar) {
        configuration.setLocales(LocaleList.forLanguageTags(dVar.d()));
    }
}
