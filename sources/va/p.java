package va;

import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p extends n1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f42772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f42773f;

    @Override // va.n1
    public final boolean G() {
        Calendar calendar = Calendar.getInstance();
        this.f42772e = TimeUnit.MINUTES.convert(calendar.get(16) + calendar.get(15), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        String lowerCase = language.toLowerCase(locale2);
        String lowerCase2 = locale.getCountry().toLowerCase(locale2);
        this.f42773f = df.f.m(new StringBuilder(String.valueOf(lowerCase).length() + 1 + String.valueOf(lowerCase2).length()), lowerCase, com.huawei.hms.network.ai.a0.f11194n, lowerCase2);
        return false;
    }

    public final long J() {
        H();
        return this.f42772e;
    }

    public final String K() {
        H();
        return this.f42773f;
    }
}
