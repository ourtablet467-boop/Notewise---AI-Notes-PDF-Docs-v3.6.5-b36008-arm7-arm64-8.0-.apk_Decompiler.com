package gg;

import com.huawei.hms.support.api.push.emHT.IXayQIX;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class n implements fg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20585b;

    public n(String str, int i11) {
        this.f20584a = str;
        this.f20585b = i11;
    }

    public final double b() {
        if (this.f20585b == 0) {
            return 0.0d;
        }
        String strTrim = d().trim();
        try {
            return Double.valueOf(strTrim).doubleValue();
        } catch (NumberFormatException e10) {
            throw new IllegalArgumentException(df.f.l("[Value: ", strTrim, "] cannot be converted to a double."), e10);
        }
    }

    public final long c() {
        if (this.f20585b == 0) {
            return 0L;
        }
        String strTrim = d().trim();
        try {
            return Long.valueOf(strTrim).longValue();
        } catch (NumberFormatException e10) {
            throw new IllegalArgumentException(df.f.l("[Value: ", strTrim, "] cannot be converted to a long."), e10);
        }
    }

    public final String d() {
        return this.f20585b == 0 ? "" : this.f20584a;
    }

    public final boolean a() {
        if (this.f20585b == 0) {
            return false;
        }
        String strTrim = d().trim();
        if (h.f20547e.matcher(strTrim).matches()) {
            return true;
        }
        if (h.f20548f.matcher(strTrim).matches()) {
            return false;
        }
        throw new IllegalArgumentException(df.f.l("[Value: ", strTrim, IXayQIX.ocsdPGmvwwKk));
    }
}
