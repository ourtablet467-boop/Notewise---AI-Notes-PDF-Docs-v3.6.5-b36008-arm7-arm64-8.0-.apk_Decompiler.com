package wb;

import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.huawei.hms.network.ai.z;
import com.yygg.note.app.R;
import oa.ya;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PathInterpolator f44148a = new PathInterpolator(0.1f, 0.1f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f44149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f44150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f44151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f44152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e.c f44153f;

    public a(View view) {
        this.f44149b = view;
        Context context = view.getContext();
        this.f44150c = ya.c(context, R.attr.motionDurationMedium2, 300);
        this.f44151d = ya.c(context, R.attr.motionDurationShort3, z.f11586t);
        this.f44152e = ya.c(context, R.attr.motionDurationShort2, 100);
    }
}
