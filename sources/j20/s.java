package j20;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f24524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f24525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f24526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f24527d;

    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0039  */
    static {
        long jE;
        long jE2;
        if (r.f24523a) {
            try {
                Field declaredField = String.class.getDeclaredField("value");
                if (declaredField.getType() != byte[].class) {
                    jE = -1;
                } else {
                    jE = r.e(declaredField);
                }
            } catch (Exception unused) {
            }
        } else {
            jE = -1;
        }
        f24524a = jE;
        if (r.f24523a) {
            try {
                Field declaredField2 = String.class.getDeclaredField("coder");
                if (declaredField2.getType() != Byte.TYPE) {
                    jE2 = -1;
                } else {
                    jE2 = r.e(declaredField2);
                }
            } catch (Exception unused2) {
            }
        } else {
            jE2 = -1;
        }
        f24525b = jE2;
        f24526c = r.f24523a ? r.a() : -1;
        f24527d = (jE == -1 || jE2 == -1) ? false : true;
    }
}
