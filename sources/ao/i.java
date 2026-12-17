package ao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import re.k0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class i {
    public static final String COLLECTION_NAME = "noteAccess";

    @k0
    private Date creationTimestamp;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @re.h
    private String f1339id;
    private boolean isPublic;

    @k0
    private Date lastUpdatedTimestamp;
    private String ownerId;
    private List<String> editors = new ArrayList();
    private List<String> viewers = new ArrayList();

    public Date getCreationTimestamp() {
        return this.creationTimestamp;
    }

    public List<String> getEditors() {
        return this.editors;
    }

    public String getId() {
        return this.f1339id;
    }

    public boolean getIsPublic() {
        return this.isPublic;
    }

    public Date getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public List<String> getViewers() {
        return this.viewers;
    }

    public void setCreationTimestamp(Date date) {
        this.creationTimestamp = date;
    }

    public void setEditors(List<String> list) {
        this.editors = list;
    }

    public void setId(String str) {
        this.f1339id = str;
    }

    public void setIsPublic(boolean z5) {
        this.isPublic = z5;
    }

    public void setLastUpdatedTimestamp(Date date) {
        this.lastUpdatedTimestamp = date;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setViewers(List<String> list) {
        this.viewers = list;
    }
}
