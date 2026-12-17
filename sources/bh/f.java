package bh;

import android.util.Log;
import com.google.android.gms.internal.p000firebaseauthapi.u;
import com.google.android.gms.tasks.OnFailureListener;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements OnFailureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ f f3228a = new f();

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        u uVar = a.f3217f;
        if (Log.isLoggable(uVar.f5697a, 6)) {
            uVar.a("Error preloading model resource");
        }
    }
}
