package dh;

import com.google.mlkit.common.MlKitException;
import df.f;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f16988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f16989c;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public b(String str, boolean z5) {
        this.f16989c = z5;
        this.f16987a = str;
        try {
            this.f16988b = new a(str);
            eh.c cVar = (eh.c) this;
            eh.c.f18090a0.put(cVar.f16987a, cVar);
            HashMap map = eh.c.f18091b0;
            a aVar = cVar.f16988b;
            a(aVar.f16981a, map).add(cVar);
            String str2 = aVar.f16982b;
            if (str2 != null) {
                a(str2, eh.c.f18092c0).add(cVar);
            }
            String str3 = aVar.f16983c;
            if (str3 != null) {
                a(str3, eh.c.f18094d0).add(cVar);
            }
        } catch (MlKitException e10) {
            InternalError internalError = new InternalError(f.l("Constant initialization failed for languageTag '", str, "'."));
            internalError.initCause(e10);
            throw internalError;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized Set a(String str, Map map) {
        try {
            if (!map.containsKey(str)) {
                map.put(str, new HashSet());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (Set) map.get(str);
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof b) {
                    b bVar = (b) obj;
                    if (this.f16989c == bVar.f16989c && e0.k(this.f16987a, bVar.f16987a) && e0.k(this.f16988b, bVar.f16988b)) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(super.hashCode()), this.f16987a, this.f16988b, Boolean.valueOf(this.f16989c)});
    }
}
