package bf;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.gms.internal.mlkit_vision_digital_ink.lw;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3097b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3098c;

    public /* synthetic */ h(Object obj, int i11) {
        this.f3096a = i11;
        this.f3098c = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.f3096a) {
            case 0:
                lw lwVar = (lw) this.f3098c;
                boolean zS = lwVar.s();
                if (lwVar.s() && !this.f3097b) {
                    lwVar.A(true);
                } else if (!zS && this.f3097b) {
                    lwVar.A(false);
                }
                this.f3097b = zS;
                break;
            default:
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                boolean z5 = this.f3097b;
                boolean z11 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
                this.f3097b = z11;
                if (z11 && !z5) {
                    ((g00.a) this.f3098c).f19588d.t();
                }
                break;
        }
    }
}
