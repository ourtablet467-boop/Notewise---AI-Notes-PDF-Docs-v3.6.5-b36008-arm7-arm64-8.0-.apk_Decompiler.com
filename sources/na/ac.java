package na;

import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class ac {
    public static final boolean a(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return bundle.containsKey(key);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static final int b(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        int i11 = bundle.getInt(key, IntCompanionObject.MIN_VALUE);
        if (i11 != Integer.MIN_VALUE || bundle.getInt(key, Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i11;
        }
        bc.a(key);
        throw null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static final Bundle c(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundle2 = bundle.getBundle(key);
        if (bundle2 != null) {
            return bundle2;
        }
        bc.a(key);
        throw null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static final ArrayList d(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        i50.c parcelableClass = Reflection.getOrCreateKotlinClass(Bundle.class);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(parcelableClass, "parcelableClass");
        ArrayList arrayListF = Build.VERSION.SDK_INT >= 34 ? e.k.f(bundle, la.r.a(parcelableClass), key) : bundle.getParcelableArrayList(key);
        if (arrayListF != null) {
            return arrayListF;
        }
        bc.a(key);
        throw null;
    }

    public static final boolean e(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return a(bundle, key) && bundle.get(key) == null;
    }

    public static final q40.f f(Bundle bundle) {
        q40.f builder = new q40.f(bundle.size());
        for (String str : bundle.keySet()) {
            Intrinsics.checkNotNull(str);
            builder.put(str, bundle.get(str));
        }
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.b();
    }
}
