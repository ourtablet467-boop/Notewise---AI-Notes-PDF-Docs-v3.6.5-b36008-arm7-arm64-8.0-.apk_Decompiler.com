package yg;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final sd.b f46380b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f46381a;

    static {
        sd.a aVarA = sd.b.a(k.class);
        aVarA.a(sd.j.c(g.class));
        aVarA.a(sd.j.c(Context.class));
        aVarA.f39241f = new v.a(22);
        f46380b = aVarA.b();
    }

    public k(Context context) {
        this.f46381a = context;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized String a() {
        try {
            String string = b().getString("ml_sdk_instance_id", null);
            if (string != null) {
                return string;
            }
            String string2 = UUID.randomUUID().toString();
            b().edit().putString("ml_sdk_instance_id", string2).apply();
            return string2;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final SharedPreferences b() {
        return this.f46381a.getSharedPreferences("com.google.mlkit.internal", 0);
    }
}
