package w;

import com.onesignal.user.internal.operations.impl.executors.jQz.pXMeoIIoiRI;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import p40.p;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f43698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i6.i f43699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v7.m f43700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f43701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f43702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f43703f;

    public j(int i11) {
        this.f43698a = i11;
        if (i11 <= 0) {
            x.a.c("maxSize <= 0");
            throw null;
        }
        this.f43699b = new i6.i(1);
        this.f43700c = new v7.m(20);
    }

    public static void e(Object key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
    }

    public Object a(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    public void b(boolean z5, Object key, Object oldValue, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(oldValue, "oldValue");
    }

    public final Object c(Object key) {
        Object value;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.f43700c) {
            i6.i iVar = this.f43699b;
            iVar.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            Object obj = iVar.f23103a.get(key);
            if (obj != null) {
                this.f43702e++;
                return obj;
            }
            this.f43703f++;
            Object value2 = a(key);
            if (value2 == null) {
                return null;
            }
            synchronized (this.f43700c) {
                try {
                    i6.i iVar2 = this.f43699b;
                    iVar2.getClass();
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(value2, "value");
                    value = iVar2.f23103a.put(key, value2);
                    if (value != null) {
                        i6.i iVar3 = this.f43699b;
                        iVar3.getClass();
                        Intrinsics.checkNotNullParameter(key, "key");
                        Intrinsics.checkNotNullParameter(value, "value");
                        iVar3.f23103a.put(key, value);
                    } else {
                        int i11 = this.f43701d;
                        e(key, value2);
                        this.f43701d = i11 + 1;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (value != null) {
                b(false, key, value2, value);
                return value;
            }
            f(this.f43698a);
            return value2;
        }
    }

    public final Object d(Object key, Object value) {
        Object objPut;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (this.f43700c) {
            int i11 = this.f43701d;
            e(key, value);
            this.f43701d = i11 + 1;
            i6.i iVar = this.f43699b;
            iVar.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            objPut = iVar.f23103a.put(key, value);
            if (objPut != null) {
                int i12 = this.f43701d;
                e(key, objPut);
                this.f43701d = i12 - 1;
            }
        }
        if (objPut != null) {
            b(false, key, objPut, value);
        }
        f(this.f43698a);
        return objPut;
    }

    public final String toString() {
        String str;
        synchronized (this.f43700c) {
            try {
                int i11 = this.f43702e;
                int i12 = this.f43703f + i11;
                str = "LruCache[maxSize=" + this.f43698a + ",hits=" + this.f43702e + ",misses=" + this.f43703f + ",hitRate=" + (i12 != 0 ? (i11 * 100) / i12 : 0) + "%]";
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }

    public final void f(int i11) {
        Object key;
        Object value;
        while (true) {
            synchronized (this.f43700c) {
                try {
                    if (this.f43701d < 0 || (this.f43699b.f23103a.isEmpty() && this.f43701d != 0)) {
                        break;
                    }
                    if (this.f43701d > i11 && !this.f43699b.f23103a.isEmpty()) {
                        Set setEntrySet = this.f43699b.f23103a.entrySet();
                        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                        Map.Entry entry = (Map.Entry) p.x(setEntrySet);
                        if (entry == null) {
                            return;
                        }
                        key = entry.getKey();
                        value = entry.getValue();
                        i6.i iVar = this.f43699b;
                        iVar.getClass();
                        Intrinsics.checkNotNullParameter(key, "key");
                        iVar.f23103a.remove(key);
                        int i12 = this.f43701d;
                        e(key, value);
                        this.f43701d = i12 - 1;
                    }
                    return;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            b(true, key, value, null);
        }
        Intrinsics.checkNotNullParameter("LruCache.sizeOf() is reporting inconsistent results!", pXMeoIIoiRI.bfIGMxHaxgfnlIi);
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
    }
}
