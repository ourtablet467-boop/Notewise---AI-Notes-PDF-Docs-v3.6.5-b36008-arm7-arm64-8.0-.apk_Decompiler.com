package vd;

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import yd.h;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f43111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f43112b;

    public e(Context context) {
        this.f43111a = context;
        this.f43112b = null;
    }

    public e a() {
        if (((e) this.f43112b) == null) {
            this.f43112b = new e(this);
        }
        return (e) this.f43112b;
    }

    public e(e eVar) {
        Context context = (Context) eVar.f43111a;
        int iE = h.e(context, "com.google.firebase.crashlytics.unity_version", "string");
        if (iE != 0) {
            this.f43111a = "Unity";
            this.f43112b = context.getResources().getString(iE);
            Log.isLoggable("FirebaseCrashlytics", 2);
            return;
        }
        if (context.getAssets() != null) {
            try {
                InputStream inputStreamOpen = context.getAssets().open("flutter_assets/NOTICES.Z");
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                this.f43111a = "Flutter";
                this.f43112b = null;
                Log.isLoggable("FirebaseCrashlytics", 2);
                return;
            } catch (IOException unused) {
            }
        }
        this.f43111a = null;
        this.f43112b = null;
    }
}
