package l00;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26894a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f26895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f26896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f26897d;

    public /* synthetic */ a() {
    }

    public void a(String str, Object... objArr) {
        if (this.f26897d <= 3) {
            b(str, objArr);
        }
    }

    public String b(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        return this.f26896c.concat(str);
    }

    public void c(String str, Object... objArr) {
        if (this.f26897d <= 2) {
            b(str, objArr);
        }
    }

    public String toString() {
        switch (this.f26894a) {
            case 0:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f26895b);
                sb2.append("://");
                int i11 = -1;
                if (this.f26896c.indexOf(58) != -1) {
                    sb2.append('[');
                    sb2.append(this.f26896c);
                    sb2.append(']');
                } else {
                    sb2.append(this.f26896c);
                }
                int i12 = this.f26897d;
                if (i12 == -1) {
                    String str = this.f26895b;
                    if (str.equals("http")) {
                        i12 = 80;
                    } else {
                        i12 = str.equals("https") ? 443 : -1;
                    }
                }
                String str2 = this.f26895b;
                if (str2.equals("http")) {
                    i11 = 80;
                } else if (str2.equals("https")) {
                    i11 = 443;
                }
                if (i12 != i11) {
                    sb2.append(':');
                    sb2.append(i12);
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public a(String str, String[] strArr) {
        String string;
        if (strArr.length == 0) {
            string = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            for (String str2 : strArr) {
                if (sb2.length() > 1) {
                    sb2.append(",");
                }
                sb2.append(str2);
            }
            sb2.append("] ");
            string = sb2.toString();
        }
        this.f26896c = string;
        this.f26895b = str;
        int length = str.length();
        Object[] objArr = {str, 23};
        if (!(length <= 23)) {
            throw new IllegalArgumentException(String.format("tag \"%s\" is longer than the %d character maximum", objArr));
        }
        int i11 = 2;
        while (i11 <= 7 && !Log.isLoggable(this.f26895b, i11)) {
            i11++;
        }
        this.f26897d = i11;
    }
}
