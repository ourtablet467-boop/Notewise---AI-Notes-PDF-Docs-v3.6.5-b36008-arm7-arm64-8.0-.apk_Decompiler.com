package g60;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.onesignal.user.internal.operations.impl.executors.jQz.pXMeoIIoiRI;
import java.util.IllegalFormatException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f20350b;

    public static v a(n2.r rVar) {
        String str;
        rVar.N(2);
        int iZ = rVar.z();
        int i11 = iZ >> 1;
        int iZ2 = ((rVar.z() >> 3) & 31) | ((iZ & 1) << 5);
        if (i11 == 4 || i11 == 5 || i11 == 7 || i11 == 8) {
            str = "dvhe";
        } else if (i11 == 9) {
            str = "dvav";
        } else {
            if (i11 != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sbC = z.d.c(str);
        sbC.append(i11 < 10 ? ".0" : ".");
        sbC.append(i11);
        return new v(n2.q.h(iZ2, iZ2 < 10 ? ".0" : ".", sbC), 2);
    }

    public static String d(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException unused) {
                "Unable to format ".concat(String.valueOf(str2));
                str2 = xt.c.e(str2, " [", TextUtils.join(pXMeoIIoiRI.cqyxNsXQyCSm, objArr), "]");
            }
        }
        return xt.c.d(str, " : ", str2);
    }

    public void b(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            d(this.f20350b, str, objArr);
        }
    }

    public void c(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            d(this.f20350b, str, objArr);
        }
    }

    public String toString() {
        switch (this.f20349a) {
            case 1:
                return this.f20350b;
            case 4:
                return n2.q.k(new StringBuilder("<"), this.f20350b, '>');
            default:
                return super.toString();
        }
    }

    public /* synthetic */ v(String str, int i11) {
        this.f20349a = i11;
        this.f20350b = str;
    }

    public v(String str) {
        this.f20349a = 3;
        this.f20350b = ("UID: [" + Process.myUid() + "]  PID: [" + Process.myPid() + "] ").concat(str);
    }
}
