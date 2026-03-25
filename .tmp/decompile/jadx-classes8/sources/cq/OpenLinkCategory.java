package cq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cq.m, reason: from toString */
/* JADX INFO: compiled from: OpenLinkCategory.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcq/m;", "", "", "id", "Lcq/n;", "name", "", "icon", "<init>", "(JLcq/n;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "Lcq/n;", "c", "()Lcq/n;", "Ljava/lang/String;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OpenLinkCategory {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final OpenLinkCategoryName name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String icon;

    public OpenLinkCategory(long j, OpenLinkCategoryName openLinkCategoryName, String str) {
        this.id = j;
        this.name = openLinkCategoryName;
        this.icon = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final OpenLinkCategoryName getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenLinkCategory)) {
            return false;
        }
        OpenLinkCategory openLinkCategory = (OpenLinkCategory) other;
        return this.id == openLinkCategory.id && Intrinsics.e(this.name, openLinkCategory.name) && Intrinsics.e(this.icon, openLinkCategory.icon);
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.id) * 31;
        OpenLinkCategoryName openLinkCategoryName = this.name;
        int iHashCode2 = (iHashCode + (openLinkCategoryName == null ? 0 : openLinkCategoryName.hashCode())) * 31;
        String str = this.icon;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "OpenLinkCategory(id=" + this.id + ", name=" + this.name + ", icon=" + this.icon + ")";
    }
}
