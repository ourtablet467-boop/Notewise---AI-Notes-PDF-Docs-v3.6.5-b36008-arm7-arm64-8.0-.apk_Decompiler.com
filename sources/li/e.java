package li;

import com.miui.penengine.auth.MiuiAuthHelper;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f27729a;

    public e(f fVar) {
        this.f27729a = fVar;
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        boolean zBooleanValue = obj instanceof Boolean ? ((Boolean) obj).booleanValue() : false;
        MiuiAuthHelper.AuthResultListener authResultListener = this.f27729a.f27737c;
        if (authResultListener != null) {
            authResultListener.onAuthComplete(zBooleanValue);
        }
    }
}
