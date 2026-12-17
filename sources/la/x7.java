package la;

import android.net.Uri;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class x7 {
    public static Uri a(Uri uri) {
        Uri uriBuild = uri;
        if (uriBuild.isHierarchical() && uriBuild.getQueryParameter("CMCD") != null) {
            Uri.Builder builderBuildUpon = uriBuild.buildUpon();
            builderBuildUpon.clearQuery();
            for (String str : uriBuild.getQueryParameterNames()) {
                if (!str.equals("CMCD")) {
                    Iterator<String> it = uriBuild.getQueryParameters(str).iterator();
                    while (it.hasNext()) {
                        builderBuildUpon.appendQueryParameter(str, it.next());
                    }
                }
            }
            uriBuild = builderBuildUpon.build();
        }
        return uriBuild;
    }
}
