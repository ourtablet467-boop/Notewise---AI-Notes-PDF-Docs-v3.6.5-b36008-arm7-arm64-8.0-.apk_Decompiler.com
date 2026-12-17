package m9;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.internal.p000firebaseauthapi.d4;
import java.util.Objects;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f28647a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(b bVar, Looper looper) {
        super(looper);
        this.f28647a = bVar;
        Looper.getMainLooper();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        b bVar = this.f28647a;
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                intent.setExtrasClassLoader(new g());
                if (intent.hasExtra("google.messenger")) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                    if (parcelableExtra instanceof h) {
                        bVar.f28638g = (h) parcelableExtra;
                    }
                    if (parcelableExtra instanceof Messenger) {
                        bVar.f28637f = (Messenger) parcelableExtra;
                    }
                }
                Intent intent2 = (Intent) message.obj;
                String action = intent2.getAction();
                if (Objects.equals(action, "com.google.android.c2dm.intent.REGISTRATION")) {
                    String stringExtra = intent2.getStringExtra("registration_id");
                    if (stringExtra == null) {
                        stringExtra = intent2.getStringExtra("unregistered");
                    }
                    if (stringExtra == null) {
                        String stringExtra2 = intent2.getStringExtra("error");
                        if (stringExtra2 == null) {
                            "Unexpected response, no error or registration id ".concat(String.valueOf(intent2.getExtras()));
                            return;
                        }
                        if (Log.isLoggable("Rpc", 3)) {
                            "Received InstanceID error ".concat(stringExtra2);
                        }
                        if (stringExtra2.startsWith("|")) {
                            String[] strArrSplit = stringExtra2.split("\\|");
                            if (strArrSplit.length <= 2 || !Objects.equals(strArrSplit[1], "ID")) {
                                "Unexpected structured response ".concat(stringExtra2);
                                return;
                            }
                            String str = strArrSplit[2];
                            String strSubstring = strArrSplit[3];
                            if (strSubstring.startsWith(":")) {
                                strSubstring = strSubstring.substring(1);
                            }
                            bVar.c(intent2.putExtra("error", strSubstring).getExtras(), str);
                            return;
                        }
                        synchronized (bVar.f28632a) {
                            int i11 = 0;
                            while (true) {
                                try {
                                    w.k kVar = bVar.f28632a;
                                    if (i11 < kVar.f43706d) {
                                        bVar.c(intent2.getExtras(), (String) kVar.g(i11));
                                        i11++;
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                        return;
                    }
                    Matcher matcher = b.f28631j.matcher(stringExtra);
                    if (matcher.matches()) {
                        String strGroup = matcher.group(1);
                        String strGroup2 = matcher.group(2);
                        if (strGroup != null) {
                            Bundle extras = intent2.getExtras();
                            extras.putString("registration_id", strGroup2);
                            bVar.c(extras, strGroup);
                        }
                    } else if (Log.isLoggable("Rpc", 3)) {
                        "Unexpected response string: ".concat(stringExtra);
                    }
                } else if (Log.isLoggable("Rpc", 3)) {
                    "Unexpected response action: ".concat(String.valueOf(action));
                }
            }
        }
    }
}
