package ae;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f313a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f314b = 64;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f315c;

    public e(int i11) {
        this.f315c = i11;
    }

    public static String a(int i11, String str) {
        if (str != null) {
            str = str.trim();
            if (str.length() > i11) {
                return str.substring(0, i11);
            }
        }
        return str;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final synchronized boolean b(String str, String str2) {
        boolean zEquals;
        try {
            if (str == null) {
                throw new IllegalArgumentException("Custom attribute key must not be null.");
            }
            String strA = a(this.f315c, str);
            if (this.f313a.size() >= this.f314b && !this.f313a.containsKey(strA)) {
                return false;
            }
            String strA2 = a(this.f315c, str2);
            String str3 = (String) this.f313a.get(strA);
            if (str3 == null) {
                zEquals = strA2 == null;
            } else {
                zEquals = str3.equals(strA2);
            }
            if (zEquals) {
                return false;
            }
            HashMap map = this.f313a;
            if (str2 == null) {
                strA2 = "";
            }
            map.put(strA, strA2);
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized void c(Map map) {
        try {
            Iterator it = map.entrySet().iterator();
            while (true) {
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        String str = (String) entry.getKey();
                        if (str == null) {
                            throw new IllegalArgumentException("Custom attribute key must not be null.");
                        }
                        String strA = a(this.f315c, str);
                        if (this.f313a.size() < this.f314b || this.f313a.containsKey(strA)) {
                            String str2 = (String) entry.getValue();
                            this.f313a.put(strA, str2 == null ? "" : a(this.f315c, str2));
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
