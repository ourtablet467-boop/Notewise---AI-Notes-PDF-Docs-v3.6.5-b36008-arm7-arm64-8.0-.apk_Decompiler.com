package p;

import android.graphics.drawable.Drawable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f33792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f33793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f33794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Field f33795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Field f33796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Field f33797f;

    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x0074  */
    static {
        Method method;
        Field field;
        Field field2;
        Field field3;
        Field field4;
        boolean z5;
        try {
            Class<?> cls = Class.forName("android.graphics.Insets");
            method = Drawable.class.getMethod("getOpticalInsets", null);
            try {
                field = cls.getField("left");
                try {
                    field2 = cls.getField("top");
                    try {
                        field3 = cls.getField("right");
                        try {
                            field4 = cls.getField("bottom");
                            z5 = true;
                        } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused) {
                            field4 = null;
                            z5 = false;
                        }
                    } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused2) {
                        field3 = null;
                    }
                } catch (ClassNotFoundException unused3) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z5 = false;
                    if (z5) {
                        f33793b = method;
                        f33794c = field;
                        f33795d = field2;
                        f33796e = field3;
                        f33797f = field4;
                        f33792a = true;
                        return;
                    }
                    f33793b = null;
                    f33794c = null;
                    f33795d = null;
                    f33796e = null;
                    f33797f = null;
                    f33792a = false;
                } catch (NoSuchFieldException unused4) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z5 = false;
                    if (z5) {
                        f33793b = method;
                        f33794c = field;
                        f33795d = field2;
                        f33796e = field3;
                        f33797f = field4;
                        f33792a = true;
                        return;
                    }
                    f33793b = null;
                    f33794c = null;
                    f33795d = null;
                    f33796e = null;
                    f33797f = null;
                    f33792a = false;
                } catch (NoSuchMethodException unused5) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z5 = false;
                    if (z5) {
                        f33793b = method;
                        f33794c = field;
                        f33795d = field2;
                        f33796e = field3;
                        f33797f = field4;
                        f33792a = true;
                        return;
                    }
                    f33793b = null;
                    f33794c = null;
                    f33795d = null;
                    f33796e = null;
                    f33797f = null;
                    f33792a = false;
                }
            } catch (ClassNotFoundException unused6) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z5 = false;
                if (z5) {
                    f33793b = method;
                    f33794c = field;
                    f33795d = field2;
                    f33796e = field3;
                    f33797f = field4;
                    f33792a = true;
                    return;
                }
                f33793b = null;
                f33794c = null;
                f33795d = null;
                f33796e = null;
                f33797f = null;
                f33792a = false;
            } catch (NoSuchFieldException unused7) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z5 = false;
                if (z5) {
                    f33793b = method;
                    f33794c = field;
                    f33795d = field2;
                    f33796e = field3;
                    f33797f = field4;
                    f33792a = true;
                    return;
                }
                f33793b = null;
                f33794c = null;
                f33795d = null;
                f33796e = null;
                f33797f = null;
                f33792a = false;
            } catch (NoSuchMethodException unused8) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z5 = false;
                if (z5) {
                    f33793b = method;
                    f33794c = field;
                    f33795d = field2;
                    f33796e = field3;
                    f33797f = field4;
                    f33792a = true;
                    return;
                }
                f33793b = null;
                f33794c = null;
                f33795d = null;
                f33796e = null;
                f33797f = null;
                f33792a = false;
            }
        } catch (ClassNotFoundException unused9) {
            method = null;
            field = null;
        } catch (NoSuchFieldException unused10) {
            method = null;
            field = null;
        } catch (NoSuchMethodException unused11) {
            method = null;
            field = null;
        }
        if (z5) {
            f33793b = method;
            f33794c = field;
            f33795d = field2;
            f33796e = field3;
            f33797f = field4;
            f33792a = true;
            return;
        }
        f33793b = null;
        f33794c = null;
        f33795d = null;
        f33796e = null;
        f33797f = null;
        f33792a = false;
    }
}
