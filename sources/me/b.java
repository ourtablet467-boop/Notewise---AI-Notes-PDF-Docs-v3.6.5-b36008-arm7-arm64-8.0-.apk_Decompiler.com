package me;

import com.huawei.hms.support.sms.common.IRf.AWAT;
import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f29172b;

    public b(String str, Map map) {
        this.f29171a = str;
        this.f29172b = map;
    }

    public static b b(String str) {
        return new b(str, Collections.EMPTY_MAP);
    }

    public final Annotation a(Class cls) {
        return (Annotation) this.f29172b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f29171a.equals(bVar.f29171a) && this.f29172b.equals(bVar.f29172b);
    }

    public final int hashCode() {
        return this.f29172b.hashCode() + (this.f29171a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.f29171a + AWAT.tnsPvhhlnSGjOny + this.f29172b.values() + "}";
    }
}
