package f00;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.logging.Logger;
import uc.z3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Logger f18766d = Logger.getLogger(e1.class.getName());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static e1 f18767e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18768a = "unknown";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f18769b = new LinkedHashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public uc.l1 f18770c = z3.f41363i;

    public final synchronized void a() {
        try {
            HashMap map = new HashMap();
            String str = "unknown";
            byte b11 = -2147483648;
            for (d1 d1Var : this.f18769b) {
                d1Var.getClass();
                if (((d1) map.get("dns")) == null) {
                    map.put("dns", d1Var);
                }
                if (b11 < 5) {
                    str = "dns";
                    b11 = 5;
                }
            }
            this.f18770c = uc.l1.e(map);
            this.f18768a = str;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
