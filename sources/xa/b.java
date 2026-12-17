package xa;

import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.api.e;
import com.google.android.gms.internal.measurement.ta;
import com.huawei.hms.support.api.entity.common.CommonConstant;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ta f45109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f45110b;

    static {
        d dVar = new d();
        ta taVar = new ta(10);
        f45109a = taVar;
        new Scope(1, CommonConstant.SCOPE.SCOPE_ACCOUNT_PROFILE);
        new Scope(1, "email");
        f45110b = new e("SignIn.API", taVar, dVar);
    }
}
