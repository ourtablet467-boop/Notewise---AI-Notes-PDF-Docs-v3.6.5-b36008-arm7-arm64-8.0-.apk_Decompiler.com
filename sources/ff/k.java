package ff;

import android.content.Context;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import h5.r0;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import n50.e0;
import na.h0;
import na.q0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k1.d f19272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k1.d f19273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k1.d f19274d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final je.c f19275a;

    static {
        Intrinsics.checkNotNullParameter("fire-global", DiagnosticsEntry.NAME_KEY);
        f19272b = new k1.d("fire-global");
        Intrinsics.checkNotNullParameter("fire-count", DiagnosticsEntry.NAME_KEY);
        f19273c = new k1.d("fire-count");
        Intrinsics.checkNotNullParameter("last-used-date", DiagnosticsEntry.NAME_KEY);
        f19274d = new k1.d("last-used-date");
    }

    public k(Context context, String str) {
        this.f19275a = new je.c(context, df.f.k("FirebaseHeartBeat", str));
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final synchronized ArrayList a() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            String strB = b(System.currentTimeMillis());
            je.c cVar = this.f19275a;
            cVar.getClass();
            Iterator it = ((Map) e0.x(t40.j.f39952b, new r0(cVar, null, 2))).entrySet().iterator();
            while (true) {
                while (true) {
                    if (!it.hasNext()) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        synchronized (this) {
                            try {
                                this.f19275a.a(new j(jCurrentTimeMillis, 0));
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        return arrayList;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!(entry.getValue() instanceof Set)) {
                        break;
                    }
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(strB);
                    if (hashSet.isEmpty()) {
                        break;
                    }
                    arrayList.add(new a(((k1.d) entry.getKey()).f25438a, new ArrayList(hashSet)));
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return arrayList;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized String b(long j11) {
        try {
        } catch (Throwable th2) {
            throw th2;
        }
        return new Date(j11).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized k1.d c(k1.a aVar, String str) {
        try {
            Iterator it = aVar.a().entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    return null;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (entry.getValue() instanceof Set) {
                    Iterator it2 = ((Set) entry.getValue()).iterator();
                    while (it2.hasNext()) {
                        if (str.equals((String) it2.next())) {
                            return q0.a(((k1.d) entry.getKey()).f25438a);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized void d(k1.a aVar, String str) {
        try {
            k1.d key = c(aVar, str);
            if (key == null) {
                return;
            }
            HashSet hashSet = new HashSet((Collection) h0.a(aVar, key, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                aVar.c(key);
            } else {
                Intrinsics.checkNotNullParameter(key, "key");
                aVar.e(key, hashSet);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final synchronized boolean e(k1.d key, long j11) {
        t40.c cVar;
        t40.j jVar;
        long jLongValue;
        je.c cVar2 = this.f19275a;
        cVar2.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        cVar = null;
        c5.c cVar3 = new c5.c(cVar2, key, cVar, 12);
        jVar = t40.j.f39952b;
        jLongValue = ((Long) e0.x(jVar, cVar3)).longValue();
        synchronized (this) {
            try {
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (b(jLongValue).equals(b(j11))) {
            return false;
        }
        je.c cVar4 = this.f19275a;
        Long lValueOf = Long.valueOf(j11);
        cVar4.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        return true;
    }
}
