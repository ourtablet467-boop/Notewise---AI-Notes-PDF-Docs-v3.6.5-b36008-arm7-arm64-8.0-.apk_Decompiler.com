package z60;

import java.util.HashMap;
import org.scilab.forge.jlatexmath.ParseException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f47754a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f47755b = new HashMap();

    public static void a(int i11, String str, String str2) {
        f47754a.put(str, str2);
        q0.f47644f.put(str, new q0(i11));
    }

    public static void b(String str, String str2, String str3, int i11) {
        String strC = xt.c.c(str, "@env");
        StringBuilder sbD = z.d.d(str2, " #");
        int i12 = i11 + 1;
        sbD.append(i12);
        sbD.append(" ");
        sbD.append(str3);
        a(i12, strC, sbD.toString());
    }

    public static void c(int i11, String str, String str2) {
        HashMap map = f47754a;
        if (map.get(str) == null) {
            throw new ParseException(df.f.l("Command ", str, " is not defined ! Use newcommand instead ..."));
        }
        map.put(str, str2);
        q0.f47644f.put(str, new q0(i11));
    }
}
