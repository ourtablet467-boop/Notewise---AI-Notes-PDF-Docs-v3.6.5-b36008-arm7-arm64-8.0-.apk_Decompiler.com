package p;

import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import es.wMBu.UeRcSHE;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f33850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f33851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Method f33852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f33853d;

    static {
        try {
            Class cls = Integer.TYPE;
            Class cls2 = Boolean.TYPE;
            Class cls3 = Float.TYPE;
            Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
            f33850a = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
            f33851b = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Method declaredMethod3 = AdapterView.class.getDeclaredMethod(UeRcSHE.lerOLAwQlqcbSYn, cls);
            f33852c = declaredMethod3;
            declaredMethod3.setAccessible(true);
            f33853d = true;
        } catch (NoSuchMethodException e10) {
            e10.printStackTrace();
        }
    }
}
