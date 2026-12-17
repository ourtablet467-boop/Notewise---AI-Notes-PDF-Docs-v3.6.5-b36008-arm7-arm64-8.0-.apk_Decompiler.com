package kf;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import ka.u;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f26268b = TimeUnit.HOURS.toSeconds(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f26269c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static j f26270d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f26271a;

    public j(u uVar) {
        this.f26271a = uVar;
    }

    public final boolean a(lf.b bVar) {
        if (!TextUtils.isEmpty(bVar.f27688c)) {
            long j11 = bVar.f27691f + bVar.f27690e;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.f26271a.getClass();
            if (j11 >= timeUnit.toSeconds(System.currentTimeMillis()) + f26268b) {
                return false;
            }
        }
        return true;
    }
}
