package va;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.f7;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f42913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f42914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f42915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f7 f42916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f42917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f42918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Long f42919g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f42920h;

    public v1(Context context, f7 f7Var, Long l11, Long l12) {
        this.f42917e = true;
        p9.e0.g(context);
        Context applicationContext = context.getApplicationContext();
        p9.e0.g(applicationContext);
        this.f42913a = applicationContext;
        this.f42918f = l11;
        this.f42919g = l12;
        if (f7Var != null) {
            this.f42916d = f7Var;
            this.f42917e = f7Var.f6080d;
            this.f42915c = f7Var.f6079c;
            this.f42920h = f7Var.f6082f;
            Bundle bundle = f7Var.f6081e;
            if (bundle != null) {
                this.f42914b = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
