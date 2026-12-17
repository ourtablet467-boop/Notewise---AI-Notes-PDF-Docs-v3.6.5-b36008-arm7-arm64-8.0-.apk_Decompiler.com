package gi;

import android.content.Context;
import android.os.AsyncTask;
import com.pairip.VMRunner;
import la.v8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f20609a;

    public static void a() {
        Context context;
        if (!f20609a && (context = v8.f27588a) != null) {
            f20609a = true;
            long j11 = c.a(context).getLong("lastCheckTime", 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - j11 > 432000000) {
                c.a(context).edit().putLong("lastCheckTime", jCurrentTimeMillis).apply();
                new b().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, v8.f27588a);
            }
        }
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        return VMRunner.invoke("GkIsds9Yj6c1yEK7", new Object[]{this, objArr});
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        ((Boolean) obj).booleanValue();
    }

    @Override // android.os.AsyncTask
    public final void onPreExecute() {
    }

    @Override // android.os.AsyncTask
    public final void onProgressUpdate(Object[] objArr) {
    }
}
