package i0;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.yygg.note.app.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22704a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f22708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f22709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PendingIntent f22710g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public IconCompat f22711h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f22712i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f22713j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public t f22714l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f22715m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f22716n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Bundle f22718p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f22721s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f22723u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Notification f22724v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ArrayList f22725w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f22705b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f22706c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f22707d = new ArrayList();
    public boolean k = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f22717o = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f22719q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f22720r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f22722t = 0;

    public r(Context context, String str) {
        Notification notification = new Notification();
        this.f22724v = notification;
        this.f22704a = context;
        this.f22721s = str;
        notification.when = System.currentTimeMillis();
        this.f22724v.audioStreamType = -1;
        this.f22713j = 0;
        this.f22725w = new ArrayList();
        this.f22723u = true;
    }

    public static CharSequence b(CharSequence charSequence) {
        CharSequence charSequenceSubSequence = charSequence;
        if (charSequenceSubSequence == null) {
            return charSequenceSubSequence;
        }
        if (charSequenceSubSequence.length() > 5120) {
            charSequenceSubSequence = charSequenceSubSequence.subSequence(0, 5120);
        }
        return charSequenceSubSequence;
    }

    public final Notification a() {
        Bundle bundle;
        pf.p pVar = new pf.p(this);
        r rVar = (r) pVar.f35394e;
        t tVar = rVar.f22714l;
        if (tVar != null) {
            tVar.a(pVar);
        }
        Notification notificationBuild = ((Notification.Builder) pVar.f35393d).build();
        if (tVar != null) {
            rVar.f22714l.getClass();
        }
        if (tVar != null && (bundle = notificationBuild.extras) != null) {
            if (tVar.f22726a) {
                bundle.putCharSequence("android.summaryText", (CharSequence) tVar.f22729d);
            }
            CharSequence charSequence = (CharSequence) tVar.f22728c;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", tVar.b());
        }
        return notificationBuild;
    }

    public final void c(int i11) {
        Notification notification = this.f22724v;
        notification.defaults = i11;
        if ((i11 & 4) != 0) {
            notification.flags |= 1;
        }
    }

    public final void d(int i11, boolean z5) {
        if (z5) {
            Notification notification = this.f22724v;
            notification.flags = i11 | notification.flags;
        } else {
            Notification notification2 = this.f22724v;
            notification2.flags = (~i11) & notification2.flags;
        }
    }

    public final void e(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = this.f22704a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
                }
            }
            PorterDuff.Mode mode = IconCompat.k;
            bitmap.getClass();
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.f761b = bitmap;
            iconCompat = iconCompat2;
        }
        this.f22711h = iconCompat;
    }

    public final void f(Uri uri) {
        Notification notification = this.f22724v;
        notification.sound = uri;
        notification.audioStreamType = -1;
        AudioAttributes.Builder builderD = q.d(q.c(q.b(), 4), 5);
        this.f22724v.audioAttributes = q.a(builderD);
    }

    public final void g(t tVar) {
        if (this.f22714l != tVar) {
            this.f22714l = tVar;
            if (tVar != null && ((r) tVar.f22727b) != this) {
                tVar.f22727b = this;
                g(tVar);
            }
        }
    }
}
