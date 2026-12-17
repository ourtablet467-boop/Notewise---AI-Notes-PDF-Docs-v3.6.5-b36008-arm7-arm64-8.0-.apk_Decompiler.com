package g10;

import com.huawei.hms.network.ai.a0;
import es.g;
import g60.v;
import java.util.Locale;
import java.util.Properties;
import wo.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f19836a = new v("suppress_instrumentation", 1);

    public static void a(String str, boolean z5) {
        if (!z5) {
            throw new IllegalArgumentException(str);
        }
    }

    public static String b(String str, String str2) {
        String strReplace = str.toLowerCase(Locale.ROOT).replace(a0.f11194n, ".");
        String str3 = (String) ((Properties) System.getProperties().clone()).entrySet().stream().filter(new ap.d(strReplace, 10)).map(new g(19)).findFirst().orElse(null);
        return str3 != null ? str3 : (String) System.getenv().entrySet().stream().filter(new ap.d(strReplace, 11)).map(new f(4)).findFirst().orElse(str2);
    }

    public static Object c(Object obj, String str) {
        try {
            return Class.forName(str).getDeclaredMethod("getNoop", null).invoke(null, null);
        } catch (Exception unused) {
            return obj;
        }
    }
}
