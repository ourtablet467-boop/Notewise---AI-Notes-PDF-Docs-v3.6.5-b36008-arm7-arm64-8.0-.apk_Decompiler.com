package k2;

import android.os.Build;
import android.os.IBinder;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final UUID f25524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final UUID f25525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final UUID f25526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final UUID f25527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final UUID f25528e;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            IBinder.getSuggestedMaxIpcSizeBytes();
        }
        f25524a = new UUID(0L, 0L);
        f25525b = new UUID(1186680826959645954L, -5988876978535335093L);
        f25526c = new UUID(-2129748144642739255L, 8654423357094679310L);
        f25527d = new UUID(-1301668207276963122L, -6645017420763422227L);
        f25528e = new UUID(-7348484286925749626L, -6083546864340672619L);
    }
}
