package gg;

import android.text.format.DateUtils;
import bt.b0;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigFetchThrottledException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import com.huawei.hms.network.embedded.o1;
import io.ably.lib.util.AgentHeaderCreator;
import java.net.HttpURLConnection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f20537i = TimeUnit.HOURS.toSeconds(12);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f20538j = {2, 4, 8, 16, 32, 64, 128, 256};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kf.e f20539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jf.b f20540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f20541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Random f20542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f20543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConfigFetchHttpClient f20544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f20545g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f20546h;

    public g(kf.e eVar, jf.b bVar, Executor executor, Random random, d dVar, ConfigFetchHttpClient configFetchHttpClient, l lVar, HashMap map) {
        this.f20539a = eVar;
        this.f20540b = bVar;
        this.f20541c = executor;
        this.f20542d = random;
        this.f20543e = dVar;
        this.f20544f = configFetchHttpClient;
        this.f20545g = lVar;
        this.f20546h = map;
    }

    public final f a(String str, String str2, Date date, HashMap map) {
        String str3;
        try {
            HttpURLConnection httpURLConnectionB = this.f20544f.b();
            ConfigFetchHttpClient configFetchHttpClient = this.f20544f;
            HashMap mapD = d();
            String string = this.f20545g.f20577a.getString("last_fetch_etag", null);
            hd.b bVar = (hd.b) this.f20540b.get();
            f fVarFetch = configFetchHttpClient.fetch(httpURLConnectionB, str, str2, mapD, string, map, bVar != null ? (Long) ((hd.c) bVar).f22212a.f8706a.a(null, null, true).get("_fot") : null, date, this.f20545g.b());
            e eVar = fVarFetch.f20535b;
            if (eVar != null) {
                l lVar = this.f20545g;
                long j11 = eVar.f20532f;
                synchronized (lVar.f20578b) {
                    lVar.f20577a.edit().putLong("last_template_version", j11).apply();
                }
            }
            String str4 = fVarFetch.f20536c;
            if (str4 != null) {
                l lVar2 = this.f20545g;
                synchronized (lVar2.f20578b) {
                    lVar2.f20577a.edit().putString("last_fetch_etag", str4).apply();
                }
            }
            this.f20545g.d(l.f20576f, 0);
            return fVarFetch;
        } catch (FirebaseRemoteConfigServerException e10) {
            int i11 = e10.f9646b;
            l lVar3 = this.f20545g;
            if (i11 == 429 || i11 == 502 || i11 == 503 || i11 == 504) {
                int i12 = lVar3.a().f20573a + 1;
                TimeUnit timeUnit = TimeUnit.MINUTES;
                int[] iArr = f20538j;
                long millis = timeUnit.toMillis(iArr[Math.min(i12, iArr.length) - 1]);
                lVar3.d(new Date(date.getTime() + (millis / 2) + ((long) this.f20542d.nextInt((int) millis))), i12);
            }
            k kVarA = lVar3.a();
            int i13 = e10.f9646b;
            if (kVarA.f20573a > 1 || i13 == 429) {
                kVarA.f20574b.getTime();
                throw new FirebaseRemoteConfigFetchThrottledException("Fetch was throttled.");
            }
            if (i13 == 401) {
                str3 = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
            } else if (i13 == 403) {
                str3 = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
            } else {
                if (i13 == 429) {
                    throw new FirebaseRemoteConfigClientException("The throttled response from the server was not handled correctly by the FRC SDK.");
                }
                if (i13 != 500) {
                    switch (i13) {
                        case 502:
                        case 503:
                        case o1.f13067g /* 504 */:
                            str3 = "The server is unavailable. Please try again later.";
                            break;
                        default:
                            str3 = "The server returned an unexpected error.";
                            break;
                    }
                } else {
                    str3 = "There was an internal server error.";
                }
            }
            throw new FirebaseRemoteConfigServerException(e10.f9646b, "Fetch failed: ".concat(str3), e10);
        }
    }

    public final Task b(Task task, long j11, HashMap map) {
        Task taskContinueWithTask;
        boolean zBefore;
        Date date = new Date(System.currentTimeMillis());
        boolean zIsSuccessful = task.isSuccessful();
        Date date2 = null;
        l lVar = this.f20545g;
        if (zIsSuccessful) {
            Date date3 = new Date(lVar.f20577a.getLong("last_fetch_time_in_millis", -1L));
            if (date3.equals(l.f20575e)) {
                zBefore = false;
            } else {
                zBefore = date.before(new Date(TimeUnit.SECONDS.toMillis(j11) + date3.getTime()));
            }
            if (zBefore) {
                return Tasks.forResult(new f(2, null, null));
            }
        }
        Date date4 = lVar.a().f20574b;
        if (date.before(date4)) {
            date2 = date4;
        }
        Executor executor = this.f20541c;
        if (date2 != null) {
            String str = "Fetch is throttled. Please wait before calling fetch again: " + DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(date2.getTime() - date.getTime()));
            date2.getTime();
            taskContinueWithTask = Tasks.forException(new FirebaseRemoteConfigFetchThrottledException(str));
        } else {
            kf.d dVar = (kf.d) this.f20539a;
            Task taskC = dVar.c();
            Task taskD = dVar.d();
            taskContinueWithTask = Tasks.whenAllComplete((Task<?>[]) new Task[]{taskC, taskD}).continueWithTask(executor, new b0(this, taskC, taskD, date, map, 2));
        }
        return taskContinueWithTask.continueWithTask(executor, new a9.g(10, this, date));
    }

    public final Task c(int i11) {
        HashMap map = new HashMap(this.f20546h);
        map.put("X-Firebase-RC-Fetch-Type", "REALTIME" + AgentHeaderCreator.AGENT_DIVIDER + i11);
        return this.f20543e.b().continueWithTask(this.f20541c, new a9.g(9, this, map));
    }

    public final HashMap d() {
        HashMap map = new HashMap();
        hd.b bVar = (hd.b) this.f20540b.get();
        if (bVar != null) {
            for (Map.Entry entry : ((hd.c) bVar).f22212a.f8706a.a(null, null, false).entrySet()) {
                map.put((String) entry.getKey(), entry.getValue().toString());
            }
        }
        return map;
    }
}
