package s7;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f39032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Map f39033c;

    public l(Map map) {
        this.f39032b = Collections.unmodifiableMap(map);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // s7.i
    public final Map a() {
        if (this.f39033c == null) {
            synchronized (this) {
                try {
                    if (this.f39033c == null) {
                        this.f39033c = Collections.unmodifiableMap(b());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f39033c;
    }

    public final HashMap b() {
        HashMap map = new HashMap();
        while (true) {
            for (Map.Entry entry : this.f39032b.entrySet()) {
                List list = (List) entry.getValue();
                StringBuilder sb2 = new StringBuilder();
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    String str = ((k) list.get(i11)).f39031a;
                    if (!TextUtils.isEmpty(str)) {
                        sb2.append(str);
                        if (i11 != list.size() - 1) {
                            sb2.append(',');
                        }
                    }
                }
                String string = sb2.toString();
                if (!TextUtils.isEmpty(string)) {
                    map.put((String) entry.getKey(), string);
                }
            }
            return map;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return this.f39032b.equals(((l) obj).f39032b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f39032b.hashCode();
    }

    public final String toString() {
        return "LazyHeaders{headers=" + this.f39032b + '}';
    }
}
