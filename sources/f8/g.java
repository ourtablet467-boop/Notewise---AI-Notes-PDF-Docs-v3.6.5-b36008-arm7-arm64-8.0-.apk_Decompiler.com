package f8;

import android.content.Context;
import android.graphics.Point;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Integer f19115d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f19116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f19117b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f19118c;

    public g(ImageView imageView) {
        this.f19116a = imageView;
    }

    public final int a(int i11, int i12, int i13) {
        int i14 = i12 - i13;
        if (i14 > 0) {
            return i14;
        }
        int i15 = i11 - i13;
        if (i15 > 0) {
            return i15;
        }
        View view = this.f19116a;
        if (view.isLayoutRequested() || i12 != -2) {
            return 0;
        }
        Log.isLoggable("ViewTarget", 4);
        Context context = view.getContext();
        if (f19115d == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            i8.f.c(windowManager, "Argument must not be null");
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            f19115d = Integer.valueOf(Math.max(point.x, point.y));
        }
        return f19115d.intValue();
    }
}
