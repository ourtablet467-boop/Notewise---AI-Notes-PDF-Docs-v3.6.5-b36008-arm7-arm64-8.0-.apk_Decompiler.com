package i6;

import android.content.Context;
import android.content.SharedPreferences;
import cy.ppZw.ESQJm;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends k5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f23076c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f23077d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context mContext, int i11, int i12) {
        super(i11, i12);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.f23077d = mContext;
    }

    @Override // k5.a
    public final void b(q5.a db2) {
        switch (this.f23076c) {
            case 0:
                Intrinsics.checkNotNullParameter(db2, "db");
                if (this.f25817b >= 10) {
                    db2.g0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
                    return;
                } else {
                    this.f23077d.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                    return;
                }
            default:
                Intrinsics.checkNotNullParameter(db2, ESQJm.mlHZSTgeXGXGZv);
                db2.Q("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                Context context = this.f23077d;
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
                if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                    long j11 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
                    long j12 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
                    db2.beginTransaction();
                    try {
                        db2.g0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j11)});
                        db2.g0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j12)});
                        sharedPreferences.edit().clear().apply();
                        db2.f0();
                        db2.n0();
                    } catch (Throwable th2) {
                        db2.n0();
                        throw th2;
                    }
                }
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(db2, "sqLiteDatabase");
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
                if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                    int i11 = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                    int i12 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                    db2.beginTransaction();
                    try {
                        db2.g0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", Integer.valueOf(i11)});
                        db2.g0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", Integer.valueOf(i12)});
                        sharedPreferences2.edit().clear().apply();
                        db2.f0();
                        return;
                    } finally {
                        db2.n0();
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context) {
        super(9, 10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f23077d = context;
    }
}
