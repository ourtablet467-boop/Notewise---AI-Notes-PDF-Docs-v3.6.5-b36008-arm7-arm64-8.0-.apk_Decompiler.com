package pc;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.internal.GenericIdpActivity;
import com.google.firebase.auth.internal.RecaptchaActivity;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.util.List;
import rd.p;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements OnCompleteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f35296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f35297c;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.f35295a) {
            case 0:
                j jVar = (j) this.f35297c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f35296b;
                synchronized (jVar.f35309f) {
                    jVar.f35308e.remove(taskCompletionSource);
                    break;
                }
                return;
            case 1:
                rc.c cVar = (rc.c) this.f35297c;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.f35296b;
                synchronized (cVar.f37989f) {
                    cVar.f37988e.remove(taskCompletionSource2);
                    break;
                }
                return;
            case 2:
                GenericIdpActivity genericIdpActivity = (GenericIdpActivity) this.f35297c;
                String str = (String) this.f35296b;
                p pVar = GenericIdpActivity.f9529i;
                if (genericIdpActivity.getPackageManager().resolveActivity(new Intent(CommonConstant.ACTION.HWID_SCHEME_URL), 0) == null) {
                    genericIdpActivity.n();
                    return;
                }
                List<ResolveInfo> listQueryIntentServices = genericIdpActivity.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
                if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                    Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, (Uri) task.getResult());
                    intent.putExtra("com.android.browser.application_id", str);
                    intent.addFlags(1073741824);
                    intent.addFlags(268435456);
                    genericIdpActivity.startActivity(intent);
                    return;
                }
                Intent intent2 = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
                if (!intent2.hasExtra("android.support.customtabs.extra.SESSION")) {
                    Bundle bundle = new Bundle();
                    bundle.putBinder("android.support.customtabs.extra.SESSION", null);
                    intent2.putExtras(bundle);
                }
                intent2.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
                intent2.putExtras(new Bundle());
                intent2.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
                intent2.setData((Uri) task.getResult());
                genericIdpActivity.startActivity(intent2, null);
                return;
            default:
                RecaptchaActivity recaptchaActivity = (RecaptchaActivity) this.f35297c;
                String str2 = (String) this.f35296b;
                p pVar2 = RecaptchaActivity.f9532i;
                if (recaptchaActivity.getPackageManager().resolveActivity(new Intent(CommonConstant.ACTION.HWID_SCHEME_URL), 0) == null) {
                    recaptchaActivity.n();
                    return;
                }
                List<ResolveInfo> listQueryIntentServices2 = recaptchaActivity.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
                if (listQueryIntentServices2 == null || listQueryIntentServices2.isEmpty()) {
                    Intent intent3 = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, (Uri) task.getResult());
                    intent3.putExtra("com.android.browser.application_id", str2);
                    intent3.addFlags(1073741824);
                    intent3.addFlags(268435456);
                    recaptchaActivity.startActivity(intent3);
                    return;
                }
                Intent intent4 = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
                if (!intent4.hasExtra("android.support.customtabs.extra.SESSION")) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putBinder("android.support.customtabs.extra.SESSION", null);
                    intent4.putExtras(bundle2);
                }
                intent4.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
                intent4.putExtras(new Bundle());
                intent4.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
                intent4.addFlags(1073741824);
                intent4.addFlags(268435456);
                intent4.setData((Uri) task.getResult());
                recaptchaActivity.startActivity(intent4, null);
                return;
        }
    }

    public /* synthetic */ g(Object obj, TaskCompletionSource taskCompletionSource, int i11) {
        this.f35295a = i11;
        this.f35297c = obj;
        this.f35296b = taskCompletionSource;
    }
}
