package df;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.miui.penengine.facade.algorithm.JNIPathEstimateInterface;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f16902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f16903c;

    public /* synthetic */ g(Context context, int i11) {
        this.f16902b = i11;
        this.f16903c = context;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f16902b;
        Context context = this.f16903c;
        switch (i11) {
            case 0:
                ff.f fVar = new ff.f(8);
                n9.f fVar2 = wa.a.f44143a;
                e0.h(context, "Context must not be null");
                if (Looper.getMainLooper() != Looper.myLooper()) {
                    throw new IllegalStateException("Must be called on the UI thread");
                }
                new wa.b(context, fVar).execute(new Void[0]);
                return;
            case 1:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new g(context, 2));
                return;
            case 2:
                e5.d.t(context, new d5.e(0), e5.d.f17776a, false);
                return;
            case 3:
                if (Build.VERSION.SDK_INT >= 33) {
                    ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (j.m.b().f37219a.f37220a.isEmpty()) {
                            String strE = i0.e.e(context);
                            Object systemService = context.getSystemService("locale");
                            if (systemService != null) {
                                j.k.b(systemService, j.j.a(strE));
                            }
                        }
                        context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                    }
                }
                j.m.f24314g = true;
                return;
            case 4:
                j.m.p(context);
                return;
            default:
                JNIPathEstimateInterface.init(context.getAssets(), "predict/estimate.hdb", 0, true);
                return;
        }
    }
}
