package ao;

import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class g {
    public static final String COLLECTION_NAME = "libraryTag";
    private Date creationTimestamp;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @re.h
    private String f1337id;
    private Date lastUpdatedTimestamp;
    private String name;
    private double order;
    private String ownerId;

    public Date getCreationTimestamp() {
        return this.creationTimestamp;
    }

    public String getId() {
        return this.f1337id;
    }

    public Date getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp;
    }

    public String getName() {
        return this.name;
    }

    public double getOrder() {
        return this.order;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public void setCreationTimestamp(Date date) {
        this.creationTimestamp = date;
    }

    public void setId(String str) {
        this.f1337id = str;
    }

    public void setLastUpdatedTimestamp(Date date) {
        this.lastUpdatedTimestamp = date;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOrder(double d11) {
        this.order = d11;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }
}
