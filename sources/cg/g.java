package cg;

import android.os.SystemClock;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import t2.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f4272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4274c;

    public g(long j11) {
        this.f4274c = new LinkedHashMap(100, 0.75f, true);
        this.f4272a = j11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized Object a(Object obj) {
        i8.i iVar;
        try {
            iVar = (i8.i) ((LinkedHashMap) this.f4274c).get(obj);
        } finally {
        }
        return iVar != null ? iVar.f23173a : null;
    }

    public int b(Object obj) {
        return 1;
    }

    public void c(Object obj, Object obj2) {
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized Object d(Object obj, Object obj2) {
        try {
            int iB = b(obj2);
            long j11 = iB;
            Object obj3 = null;
            if (j11 >= this.f4272a) {
                c(obj, obj2);
                return null;
            }
            if (obj2 != null) {
                this.f4273b += j11;
            }
            i8.i iVar = (i8.i) ((LinkedHashMap) this.f4274c).put(obj, obj2 == null ? null : new i8.i(obj2, iB));
            if (iVar != null) {
                this.f4273b -= (long) iVar.f23174b;
                if (!iVar.f23173a.equals(obj2)) {
                    c(obj, iVar.f23173a);
                }
            }
            f(this.f4272a);
            if (iVar != null) {
                obj3 = iVar.f23173a;
            }
            return obj3;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void e(Exception exc) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.f4274c) == null) {
            this.f4274c = exc;
        }
        if (this.f4272a == -9223372036854775807L && e0.f39541c0.get() <= 0) {
            this.f4272a = 200 + jElapsedRealtime;
        }
        long j11 = this.f4272a;
        if (j11 == -9223372036854775807L || jElapsedRealtime < j11) {
            this.f4273b = jElapsedRealtime + 50;
            return;
        }
        Exception exc2 = (Exception) this.f4274c;
        if (exc2 != exc) {
            exc2.addSuppressed(exc);
        }
        Exception exc3 = (Exception) this.f4274c;
        this.f4274c = null;
        this.f4272a = -9223372036854775807L;
        this.f4273b = -9223372036854775807L;
        throw exc3;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void f(long j11) {
        while (this.f4273b > j11) {
            try {
                Iterator it = ((LinkedHashMap) this.f4274c).entrySet().iterator();
                Map.Entry entry = (Map.Entry) it.next();
                i8.i iVar = (i8.i) entry.getValue();
                this.f4273b -= (long) iVar.f23174b;
                Object key = entry.getKey();
                it.remove();
                c(key, iVar.f23173a);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public g(long j11, long j12, TimeUnit timeUnit) {
        this.f4272a = j11;
        this.f4273b = j12;
        this.f4274c = timeUnit;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public g(int i11) {
        switch (i11) {
            case 3:
                this.f4272a = -9223372036854775807L;
                this.f4273b = -9223372036854775807L;
                break;
            default:
                this.f4272a = 0L;
                this.f4273b = -1L;
                this.f4274c = new p6.e(20);
                break;
        }
    }
}
